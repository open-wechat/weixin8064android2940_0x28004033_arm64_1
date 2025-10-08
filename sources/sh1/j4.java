package sh1;

/* loaded from: classes7.dex */
public final class j4 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ k4 f356276d;

    public j4(k4 k4Var) {
        this.f356276d = k4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        k4 k4Var = this.f356276d;
        if (k4Var.f356291e.size() == 1) {
            k4Var.y(((com.tencent.wechat.aff.affroam.g) k4Var.f356291e.get(0)).f202440d);
            k4Var.notifyDataSetChanged();
        }
    }
}
