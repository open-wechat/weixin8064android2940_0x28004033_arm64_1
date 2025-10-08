package rg0;

/* loaded from: classes11.dex */
public class w1 implements ma5.b {

    /* renamed from: a */
    public final /* synthetic */ y1 f345588a;

    public w1(y1 y1Var) {
        this.f345588a = y1Var;
    }

    @Override // ma5.b
    public void a(Object obj) {
        sg0.t tVar = (sg0.t) obj;
        tVar.getClass();
        tVar.b();
        y1 y1Var = this.f345588a;
        if (y1Var.f345597f) {
            z55.b bVar = new z55.b(tVar, y1Var);
            synchronized (y1Var) {
                y1Var.f442006d.remove(bVar);
            }
        }
    }
}
