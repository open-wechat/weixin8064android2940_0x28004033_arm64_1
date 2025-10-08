package ou;

/* loaded from: classes8.dex */
public final class n0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ o0 f322414d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f322415e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f322416f;

    public n0(o0 o0Var, String str, String str2) {
        this.f322414d = o0Var;
        this.f322415e = str;
        this.f322416f = str2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        c0 c0Var = this.f322414d.f322418e;
        if (c0Var != null) {
            lf0.g gVar = new lf0.g();
            String frameSetName = this.f322415e;
            gVar.h("frameSetName", frameSetName);
            gVar.o("preLayoutScene", 3);
            String string = gVar.toString();
            kotlin.jvm.internal.o.g(frameSetName, "frameSetName");
            String data = this.f322416f;
            kotlin.jvm.internal.o.g(data, "data");
            ah0.v.V(new a0(3, c0Var, frameSetName, data, string));
        }
    }
}
