package pe4;

import com.tencent.mm.modelbase.n1;
import com.tencent.mm.wallet_core.ui.WalletBaseUI;
import me4.f1;
import w95.b0;

/* loaded from: classes10.dex */
public class n extends t {

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ u f326775c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(u uVar, WalletBaseUI walletBaseUI, b0 b0Var) {
        super(uVar, walletBaseUI, b0Var);
        this.f326775c = uVar;
    }

    @Override // w95.g
    public boolean c(Object... objArr) {
        u uVar = this.f326775c;
        if (uVar.f200444c.getInt("key_pay_scene", 0) == 11) {
            uVar.f200444c.putParcelable("key_history_bankcard", f1.aa().da().f345169g);
        }
        return false;
    }

    @Override // w95.g
    public boolean d(Object... objArr) {
        return false;
    }

    @Override // w95.g
    public boolean e(int i16, int i17, String str, n1 n1Var) {
        return false;
    }
}
