package op1;

/* loaded from: classes13.dex */
public class q implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ r f321323d;

    public q(r rVar) {
        this.f321323d = rVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        r rVar = this.f321323d;
        if (rVar.f321324d.f338706j != 0) {
            int i16 = rVar.f321325e.f321326e.getSelection().f385345d;
            if (i16 == rVar.f321324d.f338724s.length()) {
                rVar.f321325e.f321326e.v();
                rVar.f321325e.f321326e.getText().append((CharSequence) "\n");
                rVar.f321325e.f321326e.A();
                rVar.f321325e.f321326e.setSelection(i16);
            }
            qp1.l lVar = rVar.f321324d;
            lVar.f338706j = 0;
            int i17 = lVar.f338707k;
            if (i17 == 1) {
                rVar.f321325e.f321326e.s(xp1.v.f425836c, Boolean.TRUE);
            } else if (i17 == 3) {
                rVar.f321325e.f321326e.s(xp1.v.f425835b, Boolean.TRUE);
            } else if (i17 == 2) {
                rVar.f321325e.f321326e.s(xp1.v.f425837d, Boolean.TRUE);
            }
        }
    }
}
