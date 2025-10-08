package k83;

/* loaded from: classes13.dex */
public class q4 extends androidx.recyclerview.widget.t0 {

    /* renamed from: b */
    public final /* synthetic */ d f287588b;

    /* renamed from: c */
    public final /* synthetic */ a5 f287589c;

    public q4(a5 a5Var, d dVar) {
        this.f287589c = a5Var;
        this.f287588b = dVar;
    }

    @Override // androidx.recyclerview.widget.t0
    public int c(int i16) {
        d dVar = this.f287588b;
        if (i16 < dVar.f287338n || i16 > (dVar.getItemCount() - dVar.f287339o) - 1) {
            return this.f287589c.f287293h.f7537w;
        }
        return 1;
    }
}
