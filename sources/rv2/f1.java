package rv2;

/* loaded from: classes6.dex */
public class f1 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ i1 f349815d;

    public f1(i1 i1Var) {
        this.f349815d = i1Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f349815d.notifyDataSetChanged();
    }
}
