package bg4;

import android.os.Bundle;
import com.tencent.mm.compatible.util.Exif;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.plugin.wallet_core.model.ElementQuery;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.wallet_core.ui.WalletBaseUI;
import java.io.IOException;
import jf4.z;
import tw4.e1;
import w95.b0;
import wq4.cq4;
import wq4.wn4;

/* loaded from: classes10.dex */
public class b extends w95.g {

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ r f15710c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(r rVar, MMActivity mMActivity, b0 b0Var) {
        super(mMActivity, b0Var);
        this.f15710c = rVar;
    }

    @Override // w95.g
    public boolean d(Object... objArr) {
        String str = (String) objArr[0];
        String str2 = (String) objArr[1];
        r rVar = this.f15710c;
        rVar.f200444c.putString("key_bind_new_card_no", str);
        rVar.f200444c.putString("key_bind_new_card_mobile", str2);
        this.f390011b.a(new z("", str, null), true);
        return true;
    }

    @Override // w95.g
    public boolean e(int i16, int i17, String str, n1 n1Var) {
        boolean z16 = n1Var instanceof z;
        b0 b0Var = this.f390011b;
        r rVar = this.f15710c;
        MMActivity mMActivity = this.f390010a;
        if (z16) {
            z zVar = (z) n1Var;
            if (i16 == 0 && i17 == 0) {
                Bundle bundle = new Bundle();
                ElementQuery elementQuery = zVar.f279763e;
                if (elementQuery == null || !elementQuery.f169624p) {
                    bundle.putBoolean("key_check_other_card_need_input_card_elem", true);
                    rVar.o(mMActivity, 0, bundle);
                } else {
                    String string = rVar.f200444c.getString("key_bind_new_card_no");
                    String string2 = rVar.f200444c.getString("key_bind_new_card_mobile");
                    String str2 = zVar.f279763e.f169627s;
                    rVar.f200444c.putString("key_bind_new_card_bank_type", str2);
                    b0Var.c(Exif.PARSE_EXIF_ERROR_CORRUPT);
                    b0Var.a(new ag4.h(r.F(rVar), rVar.H(), string, string2, str2, rVar.G(), false, false, 0, ""), true);
                }
            } else {
                m2.s("MicroMsg.OpenECardProcess", "net error: %s", zVar);
                e1.E(mMActivity, ag4.f.a(mMActivity, str), "", false);
            }
        } else if (n1Var instanceof ag4.h) {
            b0Var.i(Exif.PARSE_EXIF_ERROR_CORRUPT);
            ag4.h hVar = (ag4.h) n1Var;
            if (i16 == 0 && i17 == 0) {
                wn4 wn4Var = hVar.f3189f;
                if (wn4Var.f413563d == 0) {
                    Bundle bundle2 = new Bundle();
                    bundle2.putBoolean("key_check_other_card_need_input_card_elem", false);
                    cq4 cq4Var = hVar.f3189f.f413569m;
                    if (cq4Var == null || x8.K0(cq4Var.f396672d)) {
                        m2.j("MicroMsg.OpenECardProcess", "need verfiy sms", null);
                        bundle2.putBoolean("key_need_verify_sms", true);
                        bundle2.putString("key_open_card_bind_token", hVar.f3189f.f413566g);
                        bundle2.putString("key_open_card_verify_msg_desc", hVar.f3189f.f413567h);
                    } else {
                        m2.j("MicroMsg.OpenECardProcess", "no need verify sms", null);
                        bundle2.putBoolean("key_need_verify_sms", false);
                        try {
                            rVar.f200444c.putByteArray("key_open_card_finish_title", hVar.f3189f.f413569m.toByteArray());
                        } catch (IOException e16) {
                            m2.n("MicroMsg.OpenECardProcess", e16, "", new Object[0]);
                        }
                    }
                    rVar.o(mMActivity, 0, bundle2);
                } else if (!ag4.f.c((WalletBaseUI) mMActivity, wn4Var.f413568i)) {
                    int i18 = hVar.f3193m;
                    String str3 = hVar.f3194n;
                    wn4 wn4Var2 = hVar.f3189f;
                    if (!ag4.f.b((WalletBaseUI) mMActivity, hVar, i18, str3, wn4Var2.f413563d, wn4Var2.f413564e)) {
                        e1.E(mMActivity, ag4.f.a(mMActivity, hVar.f3189f.f413564e, hVar.f3194n, str), "", false);
                    }
                }
            } else {
                m2.s("MicroMsg.OpenECardProcess", "net error: %s", hVar);
                e1.E(mMActivity, ag4.f.a(mMActivity, str), "", false);
            }
            return true;
        }
        return false;
    }
}
