package rz0;

/* loaded from: classes11.dex */
public class j1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f350945d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ l1 f350946e;

    public j1(l1 l1Var, int i16) {
        this.f350946e = l1Var;
        this.f350945d = i16;
    }

    @Override // java.lang.Runnable
    public void run() {
        new com.tencent.mm.modelsimple.k0(this.f350945d).doScene(this.f350946e.dispatcher(), new i1(this));
    }
}
