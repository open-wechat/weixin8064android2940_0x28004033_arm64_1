package ff;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes8.dex */
public class x0 implements ze.e {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ i0 f228616a;

    public x0(i0 i0Var) {
        this.f228616a = i0Var;
    }

    @Override // ze.e
    public void a(final int i16) {
        final i0 i0Var = this.f228616a;
        m2.j(i0Var.x(), "onBackground, type: " + i16, null);
        i0Var.getClass();
        i0Var.G(new Runnable() { // from class: ff.i0$$o
            /* JADX WARN: Removed duplicated region for block: B:36:0x0097  */
            /* JADX WARN: Removed duplicated region for block: B:41:0x00a0  */
            /* JADX WARN: Removed duplicated region for block: B:44:0x00be  */
            /* JADX WARN: Removed duplicated region for block: B:45:0x00c8  */
            @Override // java.lang.Runnable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            public final void run() {
                /*
                    Method dump skipped, instructions count: 242
                    To view this dump change 'Code comments level' option to 'DEBUG'
                */
                throw new UnsupportedOperationException("Method not decompiled: ff.i0$$o.run():void");
            }
        });
    }

    @Override // ze.e
    public void b() {
        final i0 i0Var = this.f228616a;
        m2.j(i0Var.x(), "onForeground", null);
        i0Var.getClass();
        i0Var.G(new Runnable() { // from class: ff.i0$$d
            @Override // java.lang.Runnable
            public final void run() {
                i0 i0Var2 = i0Var;
                m2.j(i0Var2.x(), "*** handler(%s) handleWebViewForeground", i0Var2.q());
                gf.c cVar = i0Var2.f228512o;
                if (cVar != null) {
                    m2.j("MicroMsg.SameLayer.AppBrandLivePusherCustomHandler", "clearVoipPageBackgroundButNotPipState", null);
                    ((p81.h) cVar).f325765d = false;
                }
                i0Var2.L = false;
                o oVar = i0Var2.f228509i;
                if (oVar != null) {
                    ((n1) oVar).j();
                }
                i0Var2.B.enable();
            }
        });
    }

    @Override // ze.e
    public void onDestroy() {
        final i0 i0Var = this.f228616a;
        i0Var.getClass();
        i0Var.G(new Runnable() { // from class: ff.i0$$c
            @Override // java.lang.Runnable
            public final void run() {
                i0 i0Var2 = i0Var;
                m2.j(i0Var2.x(), "*** handler(%s) handleWebViewDestroy", i0Var2.q());
                i0Var2.E();
            }
        });
    }
}
