package q23;

import android.view.Surface;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes8.dex */
public final class m0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ b1 f332620d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f332621e;

    public m0(b1 b1Var, int i16) {
        this.f332620d = b1Var;
        this.f332621e = i16;
    }

    @Override // java.lang.Runnable
    public final void run() {
        n23.a aVar = (n23.a) this.f332620d.f332568s.get(Integer.valueOf(this.f332621e));
        if (aVar != null) {
            Surface surface = aVar.f308336e;
            if (surface == null) {
                m2.s("MicroMsg.MBRendererView", "destroyService: try to destroy an empty surface", null);
                return;
            }
            aVar.f308336e = null;
            ng.t tVar = aVar.f308335d;
            if (tVar != null) {
                tVar.a(surface, false);
            }
        }
    }
}
