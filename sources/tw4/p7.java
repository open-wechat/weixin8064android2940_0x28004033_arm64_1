package tw4;

/* loaded from: classes4.dex */
public class p7 implements com.tencent.mm.sdk.platformtools.d4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ u7 f367755d;

    public p7(u7 u7Var) {
        this.f367755d = u7Var;
    }

    @Override // com.tencent.mm.sdk.platformtools.d4
    public boolean onTimerExpired() {
        u7 u7Var = this.f367755d;
        if (u7Var.f367816c == -1) {
            u7Var.show();
            return true;
        }
        int i16 = u7Var.f367815b - 1;
        u7Var.f367815b = i16;
        if (i16 >= 0) {
            u7Var.show();
            return true;
        }
        u7Var.cancel();
        return false;
    }
}
