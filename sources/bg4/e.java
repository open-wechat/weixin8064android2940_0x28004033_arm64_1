package bg4;

import android.content.Intent;
import android.os.Bundle;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.wallet_core.ui.WalletBaseUI;
import tw4.e1;
import w95.b0;
import wq4.un4;

/* loaded from: classes10.dex */
public class e extends w95.g {

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ r f15713c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(r rVar, MMActivity mMActivity, b0 b0Var) {
        super(mMActivity, b0Var);
        this.f15713c = rVar;
    }

    @Override // w95.g
    public void b(int i16, int i17, Intent intent) {
        m2.j("MicroMsg.OpenECardProcess", "reqCode: %s, resCode: %s", Integer.valueOf(i16), Integer.valueOf(i17));
        Bundle bundle = new Bundle();
        bundle.putInt("key_process_result_code", 0);
        this.f15713c.f(this.f390010a, bundle);
    }

    @Override // w95.g
    public boolean d(Object... objArr) {
        String str = (String) objArr[0];
        r rVar = this.f15713c;
        int i16 = rVar.f200444c.getInt("key_open_scene");
        b0 b0Var = this.f390011b;
        b0Var.c(1958);
        b0Var.a(new ag4.i(r.F(rVar), str, i16, null), true);
        rVar.f200444c.putString("key_pwd1", str);
        return true;
    }

    @Override // w95.g
    public boolean e(int i16, int i17, String str, n1 n1Var) {
        if (!(n1Var instanceof ag4.i)) {
            return false;
        }
        this.f390011b.i(1958);
        ag4.i iVar = (ag4.i) n1Var;
        MMActivity mMActivity = this.f390010a;
        if (i16 == 0 && i17 == 0) {
            un4 un4Var = iVar.f3197f;
            if (un4Var.f411795d == 0) {
                Bundle bundle = new Bundle();
                un4 un4Var2 = iVar.f3197f;
                m2.j("MicroMsg.OpenECardProcess", "req_serial: %s, is_reuse_existing_ecard: %s", un4Var2.f411798g, Boolean.valueOf(un4Var2.f411801m));
                r rVar = this.f15713c;
                rVar.f200444c.putString("key_req_serial", iVar.f3197f.f411798g);
                if (iVar.f3197f.f411801m) {
                    bundle.putBoolean("key_is_reuse_existing_ecard", true);
                }
                rVar.o(mMActivity, 0, bundle);
            } else if (!ag4.f.c((WalletBaseUI) mMActivity, un4Var.f411799h)) {
                int i18 = iVar.f3198g;
                String str2 = iVar.f3199h;
                un4 un4Var3 = iVar.f3197f;
                if (!ag4.f.b((WalletBaseUI) mMActivity, iVar, i18, str2, un4Var3.f411795d, un4Var3.f411796e)) {
                    e1.F(mMActivity, ag4.f.a(mMActivity, iVar.f3197f.f411796e, iVar.f3199h, str), "", false, new c(this));
                }
            }
        } else {
            m2.s("MicroMsg.OpenECardProcess", "net error: %s", iVar);
            e1.F(mMActivity, ag4.f.a(mMActivity, str), "", false, new d(this));
        }
        return true;
    }
}
