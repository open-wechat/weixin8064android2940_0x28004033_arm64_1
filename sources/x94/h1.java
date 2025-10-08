package x94;

/* loaded from: classes14.dex */
public class h1 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ String f421688d;

    /* renamed from: e */
    public final /* synthetic */ int f421689e;

    /* renamed from: f */
    public final /* synthetic */ i1 f421690f;

    public h1(i1 i1Var, String str, int i16) {
        this.f421690f = i1Var;
        this.f421688d = str;
        this.f421689e = i16;
    }

    @Override // java.lang.Runnable
    public void run() {
        b bVar;
        i1 i1Var = this.f421690f;
        l1 l1Var = i1Var.f421696f;
        if (l1Var.f421712b == null || (bVar = l1Var.f421720j) == null) {
            return;
        }
        j94.d dVar = bVar.q4().f421618f;
        if (dVar != null && dVar.f278712m == 0) {
            dVar.f278712m = System.currentTimeMillis() - dVar.f278700a;
        }
        c1 c1Var = i1Var.f421696f.f421712b;
        String str = this.f421688d;
        int i16 = this.f421689e;
        c1Var.n(str, i16);
        if (i16 != 0) {
            oh4.a.a(9);
        } else {
            oh4.a.a(27);
        }
    }
}
