package u21;

/* loaded from: classes8.dex */
public class w implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ x f369171d;

    public w(x xVar, u uVar) {
        this.f369171d = xVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            x.a(this.f369171d);
        } catch (Exception e16) {
            if (e16.getCause() != null) {
                int i16 = x.f369172h;
                r21.b.a("x", e16.getCause().toString());
            }
        }
    }
}
