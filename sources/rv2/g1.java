package rv2;

/* loaded from: classes6.dex */
public class g1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ i1 f349820d;

    public g1(i1 i1Var) {
        this.f349820d = i1Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f349820d.notifyDataSetChanged();
    }
}
