package qe1;

/* loaded from: classes8.dex */
public class b implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ t f336010d;

    public b(t tVar) {
        this.f336010d = tVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        int i16 = 0;
        while (true) {
            t tVar = this.f336010d;
            if (i16 >= tVar.f336059i.size()) {
                return;
            }
            tVar.g(tVar.f336055e.getChildAt(i16), (r) tVar.f336059i.get(i16));
            i16++;
        }
    }
}
