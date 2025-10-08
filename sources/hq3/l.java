package hq3;

/* loaded from: classes9.dex */
public class l implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ m f264385d;

    public l(m mVar) {
        this.f264385d = mVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        m mVar = this.f264385d;
        if (mVar.f264394o) {
            return;
        }
        mVar.f();
    }
}
