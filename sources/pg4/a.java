package pg4;

import android.os.Bundle;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.MMActivity;
import w95.b0;

/* loaded from: classes10.dex */
public abstract class a extends w95.g {

    /* renamed from: c, reason: collision with root package name */
    public final Bundle f327114c;

    public a(MMActivity mMActivity, b0 b0Var, Bundle bundle) {
        super(mMActivity, b0Var);
        this.f327114c = bundle;
    }

    @Override // w95.g
    public boolean d(Object... objArr) {
        String str = (String) objArr[0];
        Bundle bundle = this.f327114c;
        bundle.putString("key_pwd1", str);
        this.f390011b.a(new c(bundle.getString("key_pwd1")), true);
        return true;
    }

    @Override // w95.g
    public boolean e(int i16, int i17, String str, n1 n1Var) {
        if (!(n1Var instanceof c)) {
            return false;
        }
        c cVar = (c) n1Var;
        if (x8.K0(cVar.f327115d)) {
            m2.s("MicroMsg.CommonCheckPwdController", "hy: check pwd failed", null);
            return false;
        }
        String str2 = cVar.f327115d;
        Bundle bundle = this.f327114c;
        bundle.putString("payu_reference", str2);
        com.tencent.mm.wallet_core.a.d(this.f390010a, bundle);
        return false;
    }
}
