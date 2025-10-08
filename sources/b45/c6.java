package b45;

/* loaded from: classes2.dex */
public class c6 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ boolean f12004d;

    /* renamed from: e */
    public final /* synthetic */ boolean f12005e;

    /* renamed from: f */
    public final /* synthetic */ d6 f12006f;

    public c6(d6 d6Var, boolean z16, boolean z17) {
        this.f12006f = d6Var;
        this.f12004d = z16;
        this.f12005e = z17;
    }

    @Override // java.lang.Runnable
    public void run() {
        p53.x0 x0Var = this.f12006f.f12029e;
        boolean z16 = this.f12004d && this.f12005e;
        com.tencent.mm.plugin.finder.assist.m4 m4Var = (com.tencent.mm.plugin.finder.assist.m4) x0Var;
        com.tencent.mm.plugin.finder.assist.h4 h4Var = m4Var.f96900a;
        h4Var.f96725l = !z16;
        m4Var.f96901b.invoke(h4Var);
    }
}
