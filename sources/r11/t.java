package r11;

import android.os.Message;

/* loaded from: classes8.dex */
public abstract class t extends j0 {

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ f0 f341442e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t(f0 f0Var, k0 k0Var) {
        super(k0Var);
        this.f341442e = f0Var;
    }

    @Override // gt4.c
    public boolean c(Message message) {
        int iOrdinal = u.a(message.what).ordinal();
        f0 f0Var = this.f341442e;
        if (iOrdinal == 2) {
            f0Var.y(f0Var.f341395i);
            return true;
        }
        if (iOrdinal == 3) {
            if (f0Var.f341406w) {
                f0.s(f0Var);
            } else {
                f0Var.y(f0Var.f341397n);
            }
            return true;
        }
        if (iOrdinal != 4 && iOrdinal != 15 && iOrdinal != 19) {
            return false;
        }
        f0Var.y(f0Var.f341396m);
        return true;
    }
}
