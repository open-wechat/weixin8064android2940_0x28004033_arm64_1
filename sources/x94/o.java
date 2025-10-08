package x94;

/* loaded from: classes14.dex */
public class o implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ k94.j f421731d;

    /* renamed from: e */
    public final /* synthetic */ p f421732e;

    public o(p pVar, k94.j jVar) {
        this.f421732e = pVar;
        this.f421731d = jVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        e eVarY0 = this.f421732e.f421734d.y0();
        k94.j jVar = this.f421731d;
        m mVarA = eVarY0.A(jVar.f287870g);
        if (mVarA != null) {
            if (mVarA instanceof z94.d0) {
                mVarA.o();
            } else if (mVarA instanceof y94.d0) {
                ((y94.c0) mVarA.h().getControlBar()).E(jVar.f287870g);
            }
        }
    }
}
