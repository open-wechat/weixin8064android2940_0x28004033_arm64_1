package com.tencent.mm.plugin.emojicapture.ui.capture;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.RelativeLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.emojicapture.api.EmojiCaptureReporter;
import com.tencent.mm.plugin.emojicapture.ui.layout.StickerLayoutManager;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.vfs.w6;
import di5.p;
import dv1.l;
import ev1.a0;
import ev1.b0;
import ev1.c0;
import ev1.f0;
import ev1.w;
import ev1.x;
import iv1.b;
import iv1.e;
import java.util.LinkedList;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import o9.i;
import org.json.JSONException;
import ou4.d;
import ou4.j;
import pj0.u;
import su4.f;
import wq4.dw3;
import yu1.a;
import yu1.k;
import yu1.n;
import yu1.r;
import yu1.t;

@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\u0018\u00002\u00020\u00012\u00020\u0002B!\u0012\u0006\u0010\u001d\u001a\u00020\u001c\u0012\b\u0010\u001f\u001a\u0004\u0018\u00010\u001e\u0012\u0006\u0010!\u001a\u00020 \u00a2\u0006\u0004\b\"\u0010#B\u001b\b\u0016\u0012\u0006\u0010\u001d\u001a\u00020\u001c\u0012\b\u0010\u001f\u001a\u0004\u0018\u00010\u001e\u00a2\u0006\u0004\b\"\u0010$J\u0010\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0003H\u0016J\u001e\u0010\t\u001a\u00020\u00052\u0014\u0010\b\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0007H\u0016R:\u0010\u0013\u001a\u001a\u0012\u0006\u0012\u0004\u0018\u00010\u000b\u0012\u0006\u0012\u0004\u0018\u00010\f\u0012\u0004\u0012\u00020\u0005\u0018\u00010\n8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R$\u0010\u001b\u001a\u0004\u0018\u00010\u00148\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001a\u00a8\u0006%"}, d2 = {"Lcom/tencent/mm/plugin/emojicapture/ui/capture/EditorStickerView;", "Landroid/widget/RelativeLayout;", "", "", "show", "Loh5/f0;", "setShow", "Lkotlin/Function1;", "callback", "setOnVisibleChangeCallback", "Lkotlin/Function2;", "Lou4/j;", "Lwq4/dw3;", "i", "Ldi5/p;", "getSelectionCallback", "()Ldi5/p;", "setSelectionCallback", "(Ldi5/p;)V", "selectionCallback", "Lcom/tencent/mm/plugin/emojicapture/api/EmojiCaptureReporter;", "m", "Lcom/tencent/mm/plugin/emojicapture/api/EmojiCaptureReporter;", "getReporter", "()Lcom/tencent/mm/plugin/emojicapture/api/EmojiCaptureReporter;", "setReporter", "(Lcom/tencent/mm/plugin/emojicapture/api/EmojiCaptureReporter;)V", "reporter", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "plugin-emojicapture_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes10.dex */
public final class EditorStickerView extends RelativeLayout {

    /* renamed from: d, reason: collision with root package name */
    public final String f93124d;

    /* renamed from: e, reason: collision with root package name */
    public final StickerSelectFrame f93125e;

    /* renamed from: f, reason: collision with root package name */
    public final RecyclerView f93126f;

    /* renamed from: g, reason: collision with root package name */
    public final l f93127g;

    /* renamed from: h, reason: collision with root package name */
    public int f93128h;

    /* renamed from: i, reason: collision with root package name and from kotlin metadata */
    public p selectionCallback;

    /* renamed from: m, reason: collision with root package name and from kotlin metadata */
    public EmojiCaptureReporter reporter;

    /* renamed from: n, reason: collision with root package name */
    public final r f93131n;

    /* renamed from: o, reason: collision with root package name */
    public final t f93132o;

    /* renamed from: p, reason: collision with root package name */
    public final a f93133p;

    /* renamed from: q, reason: collision with root package name */
    public MoreStickerView f93134q;

    /* renamed from: r, reason: collision with root package name */
    public i f93135r;

    /* renamed from: s, reason: collision with root package name */
    public dw3 f93136s;

    /* renamed from: t, reason: collision with root package name */
    public String f93137t;

    /* renamed from: u, reason: collision with root package name */
    public dw3 f93138u;

    /* renamed from: v, reason: collision with root package name */
    public final c0 f93139v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EditorStickerView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        o.g(context, "context");
        this.f93124d = "MicroMsg.EditorStickerView";
        this.f93128h = -1;
        a aVar = new a();
        this.f93133p = aVar;
        this.f93139v = new c0(this);
        View.inflate(context, R.layout.a69, this);
        setLayerType(1, null);
        View viewFindViewById = findViewById(R.id.dae);
        o.f(viewFindViewById, "findViewById(...)");
        StickerSelectFrame stickerSelectFrame = (StickerSelectFrame) viewFindViewById;
        this.f93125e = stickerSelectFrame;
        stickerSelectFrame.setSelected(true);
        stickerSelectFrame.setVisibility(8);
        View viewFindViewById2 = findViewById(R.id.dad);
        o.f(viewFindViewById2, "findViewById(...)");
        RecyclerView recyclerView = (RecyclerView) viewFindViewById2;
        this.f93126f = recyclerView;
        recyclerView.setVisibility(8);
        recyclerView.setLayoutManager(new StickerLayoutManager(context, 0));
        l lVar = new l();
        this.f93127g = lVar;
        e eVar = new e();
        eVar.b(recyclerView);
        eVar.f272643i = new w(this);
        recyclerView.setAdapter(lVar);
        recyclerView.setItemAnimator(null);
        recyclerView.setFocusable(false);
        lVar.f216485e = new x(this);
        recyclerView.N(new b(context));
        t tVar = new t(new a0(this), lVar);
        this.f93132o = tVar;
        this.f93131n = new r((MMActivity) context, new k(tVar, aVar));
        recyclerView.f(new b0(this));
    }

    public static final void a(EditorStickerView editorStickerView) {
        StringBuilder sb6 = new StringBuilder();
        StringBuilder sb7 = new StringBuilder();
        RecyclerView recyclerView = editorStickerView.f93126f;
        int childCount = recyclerView.getChildCount();
        boolean z16 = true;
        for (int i16 = 0; i16 < childCount; i16++) {
            d dVarV = editorStickerView.f93127g.v(recyclerView.t0(recyclerView.getChildAt(i16)));
            if (dVarV != null) {
                dw3 dw3Var = dVarV.f322550a;
                if (!x8.K0(dw3Var.f397704d)) {
                    if (!z16) {
                        sb6.append("#");
                        sb7.append("#");
                    }
                    sb6.append(dw3Var.f397704d);
                    sb7.append(dw3Var.f397706f);
                    z16 = false;
                }
            }
        }
        EmojiCaptureReporter emojiCaptureReporter = editorStickerView.reporter;
        if (emojiCaptureReporter != null) {
            emojiCaptureReporter.a(sb6.toString(), sb7.toString());
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x004b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void b(com.tencent.mm.plugin.emojicapture.ui.capture.EditorStickerView r4, int r5) throws org.json.JSONException {
        /*
            r4.getClass()
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "selectItem: "
            r0.<init>(r1)
            r0.append(r5)
            java.lang.String r0 = r0.toString()
            java.lang.String r1 = r4.f93124d
            r2 = 0
            com.tencent.mm.sdk.platformtools.m2.j(r1, r0, r2)
            dv1.l r0 = r4.f93127g
            ou4.d r0 = r0.v(r5)
            if (r0 == 0) goto L27
            wq4.dw3 r1 = r0.f322550a
            if (r1 == 0) goto L27
            java.lang.String r1 = r1.f397704d
            goto L28
        L27:
            r1 = r2
        L28:
            r4.f93137t = r1
            com.tencent.mm.plugin.emojicapture.ui.capture.StickerSelectFrame r3 = r4.f93125e
            r3.a(r1)
            if (r0 == 0) goto L4b
            yu1.l r1 = yu1.r.f439752p
            wq4.dw3 r3 = r0.f322550a
            boolean r1 = r1.a(r3)
            if (r1 == 0) goto L4b
            r4.f93136s = r3
            pu4.i r1 = pu4.i.f330806a
            pj0.u r1 = r1.c(r3)
            pj0.u r3 = pj0.u.f327774f
            if (r1 != r3) goto L54
            r4.c(r1)
            goto L54
        L4b:
            r4.f93136s = r2
            di5.p r1 = r4.selectionCallback
            if (r1 == 0) goto L54
            r1.invoke(r2, r2)
        L54:
            int r1 = r4.f93128h
            if (r1 == r5) goto L84
            if (r0 == 0) goto L60
            wq4.dw3 r1 = r0.f322550a
            if (r1 == 0) goto L60
            java.lang.String r2 = r1.f397704d
        L60:
            boolean r1 = com.tencent.mm.sdk.platformtools.x8.K0(r2)
            if (r1 != 0) goto L84
            com.tencent.mm.plugin.emojicapture.api.EmojiCaptureReporter r1 = r4.reporter
            if (r1 == 0) goto L84
            kotlin.jvm.internal.o.d(r0)
            wq4.dw3 r2 = r0.f322550a
            java.lang.String r3 = r2.f397704d
            java.lang.String r2 = r2.f397706f
            r1.A = r3
            r1.D = r2
            int r2 = r0.f322551b
            r1.B = r2
            int r0 = r0.f322552c
            r1.C = r0
            r0 = 23
            r1.e(r0)
        L84:
            r4.f93128h = r5
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.emojicapture.ui.capture.EditorStickerView.b(com.tencent.mm.plugin.emojicapture.ui.capture.EditorStickerView, int):void");
    }

    public final void c(u uVar) throws JSONException {
        String str = "notifyStatus: " + this.f93137t;
        String str2 = this.f93124d;
        m2.j(str2, str, null);
        String str3 = this.f93137t;
        if (str3 == null || uVar != u.f327774f) {
            p pVar = this.selectionCallback;
            if (pVar != null) {
                pVar.invoke(null, null);
                return;
            }
            return;
        }
        pu4.i iVar = pu4.i.f330806a;
        o.d(str3);
        String packDir = iVar.b(str3);
        o.g(packDir, "packDir");
        j jVar = new j();
        jVar.f322570c = packDir;
        jVar.b(packDir);
        if (!jVar.a()) {
            m2.j(str2, "onLoaderFin: sticker is not valid", null);
            w6.f(packDir);
            return;
        }
        if (x8.K0(jVar.f322568a)) {
            String str4 = this.f93137t;
            o.d(str4);
            jVar.f322568a = str4;
        }
        p pVar2 = this.selectionCallback;
        if (pVar2 != null) {
            pVar2.invoke(jVar, this.f93136s);
        }
    }

    public final EmojiCaptureReporter getReporter() {
        return this.reporter;
    }

    public final p getSelectionCallback() {
        return this.selectionCallback;
    }

    public void setOnVisibleChangeCallback(di5.l lVar) {
    }

    public final void setReporter(EmojiCaptureReporter emojiCaptureReporter) {
        this.reporter = emojiCaptureReporter;
    }

    public final void setSelectionCallback(p pVar) {
        this.selectionCallback = pVar;
    }

    public void setShow(boolean z16) {
        if (!z16) {
            if (getVisibility() == 0) {
                if (getAlpha() == 0.0f) {
                    return;
                }
                animate().cancel();
                animate().alpha(0.0f).withEndAction(new f0(this)).start();
                return;
            }
            return;
        }
        r rVar = this.f93131n;
        if (!rVar.f439767i) {
            rVar.f439767i = true;
            rVar.f439770l.clear();
            rVar.d();
            rVar.e();
            rVar.c();
            rVar.b();
            qu4.e.f340420h = new n(rVar);
            m2.j("MicroMsg.LensInfoUserCache", "checkHistory: " + qu4.e.f340419g, null);
            if (qu4.e.f340419g <= 0) {
                LinkedList<dw3> lensInfoList = qu4.e.f340418f.f398555d;
                o.f(lensInfoList, "lensInfoList");
                for (dw3 dw3Var : lensInfoList) {
                    qu4.e.f340419g++;
                    m2.j("MicroMsg.LensInfoUserCache", "checkHistory: " + dw3Var.f397704d, null);
                    String LensId = dw3Var.f397704d;
                    o.f(LensId, "LensId");
                    qu4.d dVar = new qu4.d(dw3Var);
                    if (a3.q()) {
                        new f(null, LensId, dVar);
                    } else {
                        new su4.i(null, LensId, dVar);
                    }
                }
            }
        }
        if (getVisibility() == 0) {
            if (getAlpha() == 1.0f) {
                return;
            }
        }
        setVisibility(0);
        animate().cancel();
        animate().alpha(1.0f).start();
        MoreStickerView moreStickerView = this.f93134q;
        if (moreStickerView == null || o.b(moreStickerView.B, null)) {
            return;
        }
        dv1.f fVar = moreStickerView.f93143y;
        int i16 = fVar.f216476e;
        if (i16 != -1) {
            fVar.notifyItemChanged(i16);
            fVar.f216476e = -1;
            fVar.notifyItemChanged(-1);
        }
        di5.l lVar = moreStickerView.selectionCallback;
        if (lVar != null) {
            lVar.invoke(null);
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public EditorStickerView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        o.g(context, "context");
    }
}
