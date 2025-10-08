package m8;

/* loaded from: classes15.dex */
public class a0 implements w {

    /* renamed from: a, reason: collision with root package name */
    public final j9.o f303064a = new j9.o(new byte[4], 4);

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ c0 f303065b;

    public a0(c0 c0Var) {
        this.f303065b = c0Var;
    }

    @Override // m8.w
    public void a(j9.p pVar) {
        c0 c0Var;
        if (pVar.m() != 0) {
            return;
        }
        pVar.x(7);
        int i16 = (pVar.f278623c - pVar.f278622b) / 4;
        int i17 = 0;
        while (true) {
            c0Var = this.f303065b;
            if (i17 >= i16) {
                break;
            }
            j9.o oVar = this.f303064a;
            pVar.b(oVar.f278617a, 0, 4);
            oVar.e(0);
            int iD = oVar.d(16);
            oVar.f(3);
            if (iD == 0) {
                oVar.f(13);
            } else {
                int iD2 = oVar.d(13);
                c0Var.f303096f.put(iD2, new x(new b0(c0Var, iD2)));
                c0Var.f303099i++;
            }
            i17++;
        }
        if (c0Var.f303091a != 2) {
            c0Var.f303096f.remove(0);
        }
    }

    @Override // m8.w
    public void c(j9.a0 a0Var, g8.g gVar, g0 g0Var) {
    }
}
