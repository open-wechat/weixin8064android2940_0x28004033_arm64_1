package tw4;

/* loaded from: classes3.dex */
public class w6 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ String f367859d;

    /* renamed from: e */
    public final /* synthetic */ x6 f367860e;

    public w6(x6 x6Var, String str) {
        this.f367860e = x6Var;
        this.f367859d = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        x6 x6Var = this.f367860e;
        x6Var.f367870f.F.setText("");
        x6Var.f367870f.F.append(this.f367859d);
    }
}
