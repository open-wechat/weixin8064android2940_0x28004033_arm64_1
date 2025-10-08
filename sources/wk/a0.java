package wk;

/* loaded from: classes13.dex */
public class a0 implements Runnable {

    /* renamed from: d */
    public final int f392551d;

    /* renamed from: e */
    public final byte[] f392552e;

    /* renamed from: f */
    public final /* synthetic */ d0 f392553f;

    public a0(d0 d0Var) {
        this.f392553f = d0Var;
        int i16 = d0Var.f392557e;
        this.f392551d = i16;
        this.f392552e = new byte[i16 * 2];
    }

    @Override // java.lang.Runnable
    public void run() {
        int i16;
        int iA;
        int iB;
        this.f392553f.getClass();
        d0 d0Var = this.f392553f;
        synchronized (d0Var.f392567o) {
            sn.b bVar = d0Var.f392565m;
            i16 = bVar != null ? bVar.f357559a : -1;
        }
        int i17 = (int) (i16 * 0.8d);
        d0 d0Var2 = this.f392553f;
        int i18 = d0Var2.f392557e;
        if (i17 < i18 * 8) {
            i17 = i18 * 8;
        }
        synchronized (d0Var2.f392567o) {
            sn.b bVar2 = d0Var2.f392565m;
            iA = bVar2 != null ? bVar2.a() : -1;
        }
        int i19 = iA <= i17 ? 1 : 8;
        for (int i26 = 0; i26 < i19; i26++) {
            d0 d0Var3 = this.f392553f;
            byte[] bArr = this.f392552e;
            int i27 = this.f392551d;
            synchronized (d0Var3.f392567o) {
                sn.b bVar3 = d0Var3.f392565m;
                iB = bVar3 != null ? bVar3.b(bArr, i27) : -1;
            }
            c cVar = this.f392553f.f392566n;
            if (cVar != null && iB == 0) {
                cVar.b(this.f392552e, this.f392551d);
            }
        }
    }
}
