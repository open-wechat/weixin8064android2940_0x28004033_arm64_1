package av1;

import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Matrix;
import android.view.KeyEvent;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.api.IEmojiInfo;
import com.tencent.mm.plugin.emojicapture.api.EmojiCaptureReporter;
import com.tencent.mm.plugin.emojicapture.ui.EmojiVideoPlayTextureView;
import com.tencent.mm.plugin.emojicapture.ui.editor.CaptureEditorContainer;
import com.tencent.mm.plugin.emojicapture.ui.editor.EditorItemContainer;
import com.tencent.mm.plugin.emojicapture.ui.editor.EmojiEditorItemView;
import com.tencent.mm.plugin.emojicapture.ui.editor.TextEditorItemView;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x3;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.emotion.EmojiInfo;
import com.tencent.mm.ui.widget.dialog.r3;
import com.tencent.mm.vfs.w6;
import fv1.c0;
import fv1.y;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.h0;
import tw4.u7;

/* loaded from: classes10.dex */
public final class v implements vu1.c {

    /* renamed from: a */
    public final Context f9591a;

    /* renamed from: b */
    public final vu1.d f9592b;

    /* renamed from: c */
    public final cv1.h f9593c;

    /* renamed from: d */
    public final String f9594d;

    /* renamed from: e */
    public final EmojiCaptureReporter f9595e;

    /* renamed from: f */
    public String f9596f;

    /* renamed from: g */
    public int f9597g;

    /* renamed from: h */
    public boolean f9598h;

    /* renamed from: i */
    public boolean f9599i;

    /* renamed from: j */
    public boolean f9600j;

    /* renamed from: k */
    public boolean f9601k;

    /* renamed from: l */
    public final bv1.c f9602l;

    /* renamed from: m */
    public yu1.b f9603m;

    /* renamed from: n */
    public zu1.g f9604n;

    /* renamed from: o */
    public final o f9605o;

    /* renamed from: p */
    public final Runnable f9606p;

    public v(Context context, vu1.d view, cv1.h uiNavigation, String str, EmojiCaptureReporter reporter) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(view, "view");
        kotlin.jvm.internal.o.g(uiNavigation, "uiNavigation");
        kotlin.jvm.internal.o.g(reporter, "reporter");
        this.f9591a = context;
        this.f9592b = view;
        this.f9593c = uiNavigation;
        this.f9594d = str;
        this.f9595e = reporter;
        this.f9602l = new bv1.c();
        this.f9603m = new yu1.b();
        this.f9605o = new o(this);
        this.f9606p = new l(this);
    }

    public static final void a(v vVar, String str, int i16, boolean z16) throws Resources.NotFoundException {
        h0 h0Var = new h0();
        vu1.d dVar = vVar.f9592b;
        TextEditorItemView textItem = dVar.getF93156i().getTextItem();
        h0Var.f292782d = textItem;
        if (textItem == null) {
            EditorItemContainer f93156i = dVar.getF93156i();
            TextEditorItemView textEditorItemView = new TextEditorItemView(f93156i.getContext(), null);
            f93156i.f93186g.addView(textEditorItemView, new RelativeLayout.LayoutParams(-1, -1));
            textEditorItemView.b(f93156i.getValidRect(), f93156i.getContext().getResources().getDimension(R.dimen.vc));
            f93156i.f93187h.a(f93156i.getValidRect(), f93156i.getContext().getResources().getDimension(R.dimen.vc));
            h0Var.f292782d = textEditorItemView;
            textEditorItemView.setOnClickListener(new u(vVar, h0Var));
        }
        ((TextEditorItemView) h0Var.f292782d).e(str, i16, z16);
        dVar.getF93156i().setEditing((c0) h0Var.f292782d);
    }

    public void b(IEmojiInfo emojiInfo, Matrix matrix) {
        kotlin.jvm.internal.o.g(emojiInfo, "emojiInfo");
        if (emojiInfo instanceof EmojiInfo) {
            vu1.d dVar = this.f9592b;
            int size = dVar.getF93156i().getAllEmojiMd5().size();
            Context context = this.f9591a;
            if (size >= 8) {
                u7.makeText(context, R.string.bus, 0).show();
                return;
            }
            EmojiEditorItemView emojiEditorItemView = new EmojiEditorItemView(context);
            emojiEditorItemView.setEmojiInfo(emojiInfo);
            emojiEditorItemView.resume();
            EditorItemContainer f93156i = dVar.getF93156i();
            f93156i.getClass();
            f93156i.c(new y(f93156i, emojiEditorItemView, matrix));
        }
    }

    public final void c(String str, di5.l lVar) {
        if (x8.K0(str)) {
            if (lVar != null) {
                lVar.invoke(Boolean.FALSE);
                return;
            }
            return;
        }
        k kVar = new k(lVar);
        bv1.c cVar = this.f9602l;
        cVar.getClass();
        m2.j("MicroMsg.CgiEmojiTextSpam", "cgiEmojiTextSpam " + str, null);
        x3.h(new bv1.b(str, cVar, kVar));
    }

    /* JADX WARN: Removed duplicated region for block: B:123:0x0105  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x0108  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x010d  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x0110  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x0189 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:150:0x01a3 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:162:? A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final com.tencent.mm.storage.emotion.EmojiInfo d(java.lang.String r10, int r11, java.util.ArrayList r12) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 444
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: av1.v.d(java.lang.String, int, java.util.ArrayList):com.tencent.mm.storage.emotion.EmojiInfo");
    }

    public final void e() throws Throwable {
        int i16;
        boolean z16;
        int i17;
        int i18;
        StringBuilder sb6 = new StringBuilder("start mix ");
        vu1.d dVar = this.f9592b;
        EmojiVideoPlayTextureView f93155h = dVar.getF93155h();
        sb6.append(f93155h != null ? f93155h.getF93083n() : null);
        m2.j("MicroMsg.EditorPresenter", sb6.toString(), null);
        zu1.a aVar = new zu1.a(dVar.getF93156i().getValidRect());
        List<c0> allItemViews = dVar.getF93156i().getAllItemViews();
        ArrayList<String> allEmojiMd5 = dVar.getF93156i().getAllEmojiMd5();
        TextEditorItemView textItem = dVar.getF93156i().getTextItem();
        int textColor = textItem != null ? textItem.getTextColor() : 0;
        String attachedText = dVar.getF93156i().getAttachedText();
        Iterator<c0> it = allItemViews.iterator();
        while (it.hasNext()) {
            lj3.a aVarG = kj3.n.g(it.next(), null, 1, null);
            if (aVarG != null) {
                ((ArrayList) aVar.f447464a).add(aVarG);
            }
        }
        zu1.g gVar = this.f9604n;
        EmojiCaptureReporter emojiCaptureReporter = this.f9595e;
        if (gVar == null) {
            emojiCaptureReporter.f93051q = dVar.getF93156i().getAttachedText();
            emojiCaptureReporter.f93052r = textColor;
            emojiCaptureReporter.f93053s = this.f9601k;
            emojiCaptureReporter.f93054t = this.f9600j;
            emojiCaptureReporter.f93055u = allEmojiMd5.size();
            int i19 = textColor;
            emojiCaptureReporter.f93050p = System.currentTimeMillis() - emojiCaptureReporter.f93041d;
            ou4.j jVar = this.f9603m.f439724e;
            emojiCaptureReporter.A = jVar != null ? jVar.f322568a : null;
            if (!x8.K0(emojiCaptureReporter.f93051q)) {
                emojiCaptureReporter.f93051q = emojiCaptureReporter.f93051q.replace(",", " ");
            }
            g0 g0Var = g0.INSTANCE;
            Object[] objArr = new Object[20];
            objArr[0] = Long.valueOf(emojiCaptureReporter.f93041d);
            objArr[1] = Long.valueOf(emojiCaptureReporter.f93050p);
            objArr[2] = Long.valueOf(emojiCaptureReporter.f93048n);
            objArr[3] = Long.valueOf(emojiCaptureReporter.f93049o);
            objArr[4] = 0;
            objArr[5] = 0;
            objArr[6] = emojiCaptureReporter.f93051q;
            objArr[7] = Integer.toHexString(emojiCaptureReporter.f93052r & 16777215);
            objArr[8] = Integer.valueOf(emojiCaptureReporter.f93053s ? 1 : 0);
            objArr[9] = Integer.valueOf(emojiCaptureReporter.f93054t ? 1 : 0);
            objArr[10] = Integer.valueOf(emojiCaptureReporter.f93055u);
            objArr[11] = Integer.valueOf(emojiCaptureReporter.f93056v ? 1 : 0);
            objArr[12] = Integer.valueOf(emojiCaptureReporter.f93057w);
            objArr[13] = emojiCaptureReporter.f93058x;
            objArr[14] = "";
            objArr[15] = "";
            objArr[16] = Integer.valueOf(emojiCaptureReporter.f93059y ? 2 : 1);
            objArr[17] = emojiCaptureReporter.f93060z;
            objArr[18] = emojiCaptureReporter.A;
            objArr[19] = emojiCaptureReporter.D;
            g0Var.c(15989, objArr);
            EmojiInfo emojiInfoD = d(attachedText, i19, allEmojiMd5);
            zu1.j jVar2 = zu1.j.f447495a;
            yu1.b bVar = this.f9603m;
            int i26 = bVar.f439720a;
            long j16 = emojiInfoD.field_captureEnterTime;
            String str = bVar.f439722c;
            EmojiVideoPlayTextureView f93155h2 = dVar.getF93155h();
            i16 = 3;
            int playRate = f93155h2 != null ? (int) f93155h2.getPlayRate() : 1;
            i17 = 4;
            z16 = true;
            this.f9604n = jVar2.a(i26, j16, str, aVar, playRate, this.f9601k, this.f9603m.f439724e, emojiInfoD);
            i18 = 5;
        } else {
            int i27 = textColor;
            i16 = 3;
            z16 = true;
            long j17 = emojiCaptureReporter.f93041d;
            m2.j("MicroMsg.EmojiCapture", "deleteEmojiInfoByEnterTime: " + j17, null);
            uu4.l lVarC = ((gz.g) ((qt1.s) n0.c(qt1.s.class))).da().c();
            lVarC.getClass();
            if (j17 != 0) {
                if (lVarC.f376137d.delete("EmojiInfo", "captureEnterTime=" + j17, null) > 0) {
                    lVarC.doNotify("event_update_emoji");
                }
            }
            EmojiInfo emojiInfoD2 = d(attachedText, i27, allEmojiMd5);
            zu1.j jVar3 = zu1.j.f447495a;
            yu1.b bVar2 = this.f9603m;
            int i28 = bVar2.f439720a;
            long j18 = emojiInfoD2.field_captureEnterTime;
            String str2 = bVar2.f439722c;
            EmojiVideoPlayTextureView f93155h3 = dVar.getF93155h();
            int playRate2 = f93155h3 != null ? (int) f93155h3.getPlayRate() : 1;
            i17 = 4;
            i18 = 5;
            this.f9604n = jVar3.a(i28, j18, str2, aVar, playRate2, this.f9601k, this.f9603m.f439724e, emojiInfoD2);
        }
        g();
        int i29 = this.f9603m.f439720a;
        boolean z17 = (i29 == i16 || i29 == i17 || i29 == i18) ? z16 : false;
        cv1.h hVar = this.f9593c;
        if (!z17) {
            cv1.h.a(hVar, z16, null, 2, null);
            return;
        }
        Runnable runnable = this.f9606p;
        x3.l(runnable);
        x3.i(runnable, 60000L);
        Context context = this.f9591a;
        String string = context.getString(R.string.bwc);
        kotlin.jvm.internal.o.f(string, "getString(...)");
        ((cv1.m) hVar).f(context, string, false, 0, null);
        kq.e eVar = kq.e.f293510a;
        long j19 = this.f9603m.f439721b;
        o callback = this.f9605o;
        kotlin.jvm.internal.o.g(callback, "callback");
        ah0.v.V(new kq.c(j19, callback));
    }

    public boolean f() {
        StringBuilder sb6 = new StringBuilder("onBack: ");
        vu1.d dVar = this.f9592b;
        CaptureEditorContainer captureEditorContainer = (CaptureEditorContainer) dVar;
        sb6.append(captureEditorContainer.getVisibility() == 0);
        sb6.append(' ');
        sb6.append(captureEditorContainer.f93157m.getVisibility() == 0);
        sb6.append(' ');
        sb6.append(captureEditorContainer.f93165u.getVisibility() == 0);
        m2.j("MicroMsg.EditorPresenter", sb6.toString(), null);
        if (!(captureEditorContainer.getVisibility() == 0)) {
            return false;
        }
        if (captureEditorContainer.f93157m.getVisibility() == 0) {
            captureEditorContainer.b(false, null, 0);
            return true;
        }
        if (captureEditorContainer.f93165u.getVisibility() == 0) {
            captureEditorContainer.a(false);
            return true;
        }
        this.f9601k = false;
        this.f9600j = false;
        this.f9596f = null;
        this.f9598h = false;
        this.f9599i = false;
        EmojiVideoPlayTextureView f93155h = dVar.getF93155h();
        w6.h(f93155h != null ? f93155h.getF93083n() : null);
        CaptureEditorContainer captureEditorContainer2 = (CaptureEditorContainer) dVar;
        captureEditorContainer2.f93159o.setSelected(false);
        captureEditorContainer2.f93160p.setSelected(false);
        captureEditorContainer2.f93162r.setImageDrawable(captureEditorContainer2.f93167w);
        captureEditorContainer2.f93163s.setImageDrawable(captureEditorContainer2.f93169y);
        EmojiVideoPlayTextureView emojiVideoPlayTextureView = captureEditorContainer2.f93155h;
        if (emojiVideoPlayTextureView != null) {
            emojiVideoPlayTextureView.stop();
        }
        captureEditorContainer2.f93154g.removeView(captureEditorContainer2.f93155h);
        captureEditorContainer2.f93155h = null;
        EditorItemContainer f93156i = dVar.getF93156i();
        f93156i.b();
        f93156i.f93186g.removeAllViews();
        this.f9604n = null;
        i(true);
        ((cv1.m) this.f9593c).d();
        EmojiCaptureReporter emojiCaptureReporter = this.f9595e;
        EmojiCaptureReporter.b(9, emojiCaptureReporter.f93041d, 0L, 0L, 0L, 0L, 0L, 0, 0, emojiCaptureReporter.G);
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x001f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void g() {
        /*
            r5 = this;
            java.lang.String r0 = "MicroMsg.EditorPresenter"
            java.lang.String r1 = "pause"
            r2 = 0
            com.tencent.mm.sdk.platformtools.m2.j(r0, r1, r2)
            vu1.d r0 = r5.f9592b
            com.tencent.mm.plugin.emojicapture.ui.EmojiVideoPlayTextureView r1 = r0.getF93155h()
            r2 = 0
            if (r1 == 0) goto L1f
            h63.j r1 = r1.f93084o
            if (r1 == 0) goto L1a
            boolean r1 = r1.e()
            goto L1b
        L1a:
            r1 = r2
        L1b:
            r3 = 1
            if (r1 != r3) goto L1f
            goto L20
        L1f:
            r3 = r2
        L20:
            if (r3 == 0) goto L45
            com.tencent.mm.plugin.emojicapture.ui.EmojiVideoPlayTextureView r1 = r0.getF93155h()
            if (r1 == 0) goto L45
            h63.j r3 = r1.f93084o
            if (r3 == 0) goto L43
            boolean r3 = r3.e()
            if (r3 == 0) goto L43
            h63.j r3 = r1.f93084o
            if (r3 == 0) goto L39
            r3.f()
        L39:
            cv1.q r3 = new cv1.q
            r3.<init>(r1)
            cv1.g r4 = r1.f93082m
            r4.b(r3)
        L43:
            r1.f93092w = r2
        L45:
            com.tencent.mm.plugin.emojicapture.ui.editor.EditorItemContainer r0 = r0.getF93156i()
            r0.b()
            r5.i(r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: av1.v.g():void");
    }

    public void h() {
        m2.j("MicroMsg.EditorPresenter", "resume", null);
        vu1.d dVar = this.f9592b;
        EmojiVideoPlayTextureView f93155h = dVar.getF93155h();
        if (f93155h != null) {
            f93155h.start();
        }
        ViewGroup viewGroup = dVar.getF93156i().f93186g;
        int childCount = viewGroup.getChildCount();
        for (int i16 = 0; i16 < childCount; i16++) {
            KeyEvent.Callback childAt = viewGroup.getChildAt(i16);
            if (childAt instanceof c0) {
                ((c0) childAt).resume();
            }
        }
        i(true);
    }

    public final void i(boolean z16) {
        m2.j("MicroMsg.EditorPresenter", "toggleTouch: " + z16, null);
        Context context = this.f9591a;
        if (context instanceof Activity) {
            kotlin.jvm.internal.o.e(context, "null cannot be cast to non-null type android.app.Activity");
            Activity activity = (Activity) context;
            if (z16) {
                activity.getWindow().clearFlags(16);
            } else {
                activity.getWindow().addFlags(16);
            }
        }
    }

    public void j(String str, int i16, boolean z16) {
        m2.j("MicroMsg.EditorPresenter", "updateText " + str, null);
        Context context = this.f9591a;
        c(str, new t(r3.g(context, context.getString(R.string.ggc), true, 0, null), this, str, i16, z16));
    }
}
