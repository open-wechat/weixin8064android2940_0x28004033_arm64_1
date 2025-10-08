package b45;

import android.content.res.Resources;

/* loaded from: classes7.dex */
public class s0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f12324d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ u0 f12325e;

    public s0(u0 u0Var, int i16) {
        this.f12325e = u0Var;
        this.f12324d = i16;
    }

    @Override // java.lang.Runnable
    public void run() throws Resources.NotFoundException {
        this.f12325e.u(this.f12324d);
    }
}
