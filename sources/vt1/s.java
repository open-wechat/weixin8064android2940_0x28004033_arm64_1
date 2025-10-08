package vt1;

import android.app.Activity;
import android.util.Range;
import android.view.View;
import com.tencent.mm.plugin.emoji.editor.widgets.EmojiEditorPreviewLayout;
import com.tencent.mm.plugin.emoji.editor.widgets.EmojiEditorTrimView;
import com.tencent.mm.plugin.thumbplayer.view.MMTPEffectVideoLayout;
import java.io.File;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import kotlinx.coroutines.y0;
import y64.v;

/* loaded from: classes10.dex */
public class s extends d {

    /* renamed from: g, reason: collision with root package name */
    public l65.k f386049g;

    /* renamed from: h, reason: collision with root package name */
    public EmojiEditorTrimView f386050h;

    /* renamed from: i, reason: collision with root package name */
    public final x0 f386051i;

    /* renamed from: j, reason: collision with root package name */
    public final MMTPEffectVideoLayout f386052j;

    /* renamed from: k, reason: collision with root package name */
    public Range f386053k;

    /* renamed from: l, reason: collision with root package name */
    public final r f386054l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s(Activity activity, EmojiEditorPreviewLayout previewLayout) {
        super(activity, previewLayout);
        kotlin.jvm.internal.o.g(activity, "activity");
        kotlin.jvm.internal.o.g(previewLayout, "previewLayout");
        this.f386051i = y0.b();
        this.f386052j = new MMTPEffectVideoLayout(activity);
        this.f386053k = new Range(0, 0);
        this.f386054l = new r(this);
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x01cb  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0200  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0269  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x026d A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.lang.Object f(vt1.s r20, kotlin.coroutines.Continuation r21) {
        /*
            Method dump skipped, instructions count: 622
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: vt1.s.f(vt1.s, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // vt1.d
    public View a() {
        return this.f386052j;
    }

    @Override // vt1.d
    public void b() {
        l65.k kVar = this.f386049g;
        if (kVar != null) {
            kVar.destroy();
        }
        this.f386049g = null;
        MMTPEffectVideoLayout mMTPEffectVideoLayout = this.f386052j;
        y64.b player = mMTPEffectVideoLayout.getPlayer();
        kotlin.jvm.internal.o.d(player);
        y64.b.i(player, null, 1, null);
        v vVar = (v) player;
        vVar.R();
        vVar.P();
        player.recycle();
        mMTPEffectVideoLayout.g();
        y0.e(this.f386051i, null, 1, null);
    }

    @Override // vt1.d
    public Object c(Continuation continuation) {
        return f(this, continuation);
    }

    public rt1.a d() {
        if (this.f386019c > 5000) {
            Range range = new Range(0, 5000);
            this.f386021e = range;
            this.f386053k = range;
            g(true);
            return rt1.a.f349409e;
        }
        Range range2 = new Range(0, Integer.valueOf(this.f386019c));
        this.f386021e = range2;
        this.f386053k = range2;
        g(false);
        return rt1.a.f349410f;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object e(java.lang.String r5, kotlin.coroutines.Continuation r6) {
        /*
            r4 = this;
            boolean r0 = r6 instanceof vt1.e
            if (r0 == 0) goto L13
            r0 = r6
            vt1.e r0 = (vt1.e) r0
            int r1 = r0.f386027h
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f386027h = r1
            goto L18
        L13:
            vt1.e r0 = new vt1.e
            r0.<init>(r4, r6)
        L18:
            java.lang.Object r6 = r0.f386025f
            uh5.a r1 = uh5.a.f373049d
            int r2 = r0.f386027h
            r3 = 1
            if (r2 == 0) goto L37
            if (r2 != r3) goto L2f
            java.lang.Object r5 = r0.f386024e
            tt1.n r5 = (tt1.n) r5
            java.lang.Object r0 = r0.f386023d
            vt1.s r0 = (vt1.s) r0
            kotlin.ResultKt.throwOnFailure(r6)
            goto L56
        L2f:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L37:
            kotlin.ResultKt.throwOnFailure(r6)
            java.io.File r6 = new java.io.File
            r6.<init>(r5)
            r4.f386022f = r6
            tt1.n r6 = new tt1.n
            r2 = 0
            r6.<init>(r5, r2)
            r0.f386023d = r4
            r0.f386024e = r6
            r0.f386027h = r3
            java.lang.Object r5 = r6.b(r0)
            if (r5 != r1) goto L54
            return r1
        L54:
            r0 = r4
            r5 = r6
        L56:
            kotlinx.coroutines.flow.i2 r6 = r0.f386020d
            kotlinx.coroutines.flow.i2 r1 = r5.f366967d
            kotlinx.coroutines.flow.g3 r1 = (kotlinx.coroutines.flow.g3) r1
            java.lang.Object r1 = r1.getValue()
            kotlinx.coroutines.flow.g3 r6 = (kotlinx.coroutines.flow.g3) r6
            r6.i(r1)
            int r5 = r5.f366966c
            r0.f386019c = r5
            oh5.f0 r5 = oh5.f0.f319900a
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: vt1.s.e(java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final void g(boolean z16) {
        r64.a aVar = new r64.a();
        File file = this.f386022f;
        aVar.f342883s = file != null ? file.getAbsolutePath() : null;
        aVar.f342869e = true;
        File file2 = this.f386022f;
        aVar.f342884t = file2 != null ? file2.getAbsolutePath() : null;
        y64.b player = this.f386052j.getPlayer();
        kotlin.jvm.internal.o.d(player);
        v vVar = (v) player;
        vVar.B(aVar);
        vVar.f432468k = true;
        vVar.A(true);
        vVar.C(true);
        vVar.G(j.f386037d);
        vVar.D(k.f386038d);
        vVar.f432478u = l.f386039d;
        vVar.f432476s = new m(this);
        if (z16) {
            vVar.H(0L, 5000L);
            vVar.I(new o(this), 16L);
        }
        vVar.O();
    }
}
