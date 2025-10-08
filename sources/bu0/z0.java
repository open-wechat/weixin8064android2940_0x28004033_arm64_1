package bu0;

import wq4.yo5;

/* loaded from: classes7.dex */
public class z0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ yo5 f18002d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f18003e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ a1 f18004f;

    public z0(a1 a1Var, yo5 yo5Var, String str) {
        this.f18004f = a1Var;
        this.f18002d = yo5Var;
        this.f18003e = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f18004f.e(this.f18002d, this.f18003e);
        this.f18004f.b(this.f18003e, 12, 0, 0.0f, 0.0f, 0, null, 0, this.f18002d, null);
        x2.Ca().f17788d = "";
    }
}
