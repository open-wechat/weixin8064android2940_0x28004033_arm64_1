package dv0;

/* loaded from: classes7.dex */
public class s0 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ String f216413d;

    /* renamed from: e */
    public final /* synthetic */ t0 f216414e;

    public s0(t0 t0Var, String str) {
        this.f216414e = t0Var;
        this.f216413d = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        new com.tencent.mm.modelsimple.m1(5, "", "", "", "", false, 1, false).doScene(this.f216414e.dispatcher(), new r0(this));
    }
}
