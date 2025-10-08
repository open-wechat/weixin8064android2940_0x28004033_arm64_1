package jm4;

import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.plugin.wallet_core.model.Bankcard;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.MMActivity;
import jf4.e0;
import jf4.w;
import pb0.a3;
import rf4.z0;
import w95.b0;

/* loaded from: classes10.dex */
public class k extends w95.g {

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ q f281361c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(q qVar, MMActivity mMActivity, b0 b0Var) {
        super(mMActivity, b0Var);
        this.f281361c = qVar;
    }

    @Override // w95.g
    public CharSequence a(int i16) {
        q qVar = this.f281361c;
        boolean z16 = qVar.f200444c.getBoolean("key_is_bank_user", false);
        MMActivity mMActivity = this.f390010a;
        if (!z16) {
            return mMActivity.getString(R.string.l0x, qVar.f200444c.getString("key_mobile"));
        }
        String str = ((Bankcard) qVar.f200444c.getParcelable("key_bankcard")).field_bankName;
        return mMActivity.getString(R.string.l0w, str, str, qVar.f200444c.getString("key_mobile"));
    }

    @Override // w95.g
    public boolean d(Object... objArr) {
        String str = (String) objArr[0];
        q qVar = this.f281361c;
        qVar.f200444c.putString("key_verify_code", str);
        boolean zW = ((a3) n0.c(a3.class)).Ma().w();
        b0 b0Var = this.f390011b;
        if (zW) {
            if (!qVar.f200444c.getBoolean("key_need_bind_deposit", true) || qVar.f200444c.getBoolean("key_is_bank_user")) {
                b0Var.d(new km4.g(str, qVar.f200444c.getString("KEY_SESSION_KEY"), qVar.f200444c.getString("key_pwd1"), qVar.f200444c.getString("key_bind_serial"), qVar.f200444c.getString("key_bank_type")), true);
            } else {
                z0 z0Var = (z0) objArr[1];
                z0Var.f345193a = "2";
                b0Var.d(new w(z0Var), true);
            }
        } else if (qVar.f200444c.getBoolean("key_is_bank_user", false)) {
            qVar.f200444c.putString("key_verify_code", str);
            b0Var.d(new km4.h(str, qVar.f200444c.getString("KEY_SESSION_KEY"), qVar.f200444c.getString("key_pwd1"), qVar.f200444c.getString("key_bind_serial"), qVar.f200444c.getString("key_bank_type")), true);
        } else {
            z0 z0Var2 = (z0) objArr[1];
            z0Var2.f345193a = "1";
            b0Var.d(new w(z0Var2), true);
        }
        return true;
    }

    @Override // w95.g
    public boolean e(int i16, int i17, String str, n1 n1Var) {
        if (i16 == 0 && i17 == 0) {
            boolean z16 = n1Var instanceof km4.g;
            MMActivity mMActivity = this.f390010a;
            q qVar = this.f281361c;
            if (z16) {
                String str2 = ((km4.g) n1Var).f291535d;
                if (!x8.K0(str2)) {
                    qVar.f200444c.putString("key_bank_username", str2);
                }
                qVar.o(mMActivity, 0, qVar.f200444c);
                return true;
            }
            if (n1Var instanceof km4.h) {
                qVar.o(mMActivity, 0, qVar.f200444c);
                return true;
            }
            boolean z17 = n1Var instanceof w;
            b0 b0Var = this.f390011b;
            if (z17) {
                if (((a3) n0.c(a3.class)).Ma().w()) {
                    b0Var.d(new e0(null, 0), true);
                    return true;
                }
                qVar.o(mMActivity, 0, qVar.f200444c);
                return true;
            }
            if (n1Var instanceof e0) {
                b0Var.d(new km4.g(qVar.f200444c.getString("key_verify_code"), qVar.f200444c.getString("KEY_SESSION_KEY"), qVar.f200444c.getString("key_pwd1"), ((a3) n0.c(a3.class)).Ma().d(), qVar.f200444c.getString("key_bank_type")), true);
                return true;
            }
        }
        return false;
    }
}
