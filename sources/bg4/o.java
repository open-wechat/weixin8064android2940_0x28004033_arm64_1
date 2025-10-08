package bg4;

import android.os.Bundle;
import com.tencent.mm.compatible.util.Exif;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.plugin.wallet_core.model.ElementQuery;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.wallet_core.ui.WalletBaseUI;
import java.io.IOException;
import tw4.e1;
import w95.b0;
import wq4.cq4;
import wq4.wn4;

/* loaded from: classes10.dex */
public class o extends w95.g {

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ r f15727c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o(r rVar, MMActivity mMActivity, b0 b0Var) {
        super(mMActivity, b0Var);
        this.f15727c = rVar;
    }

    @Override // w95.g
    public boolean d(Object... objArr) {
        String str = ((ElementQuery) objArr[0]).f169627s;
        r rVar = this.f15727c;
        String string = rVar.f200444c.getString("key_bind_new_card_no");
        String string2 = rVar.f200444c.getString("key_bind_new_card_mobile");
        b0 b0Var = this.f390011b;
        b0Var.c(Exif.PARSE_EXIF_ERROR_CORRUPT);
        b0Var.a(new ag4.h(r.F(rVar), rVar.H(), string, string2, str, rVar.G(), false, false, 0, ""), true);
        return true;
    }

    @Override // w95.g
    public boolean e(int i16, int i17, String str, n1 n1Var) {
        if (!(n1Var instanceof ag4.h)) {
            return false;
        }
        this.f390011b.i(Exif.PARSE_EXIF_ERROR_CORRUPT);
        ag4.h hVar = (ag4.h) n1Var;
        MMActivity mMActivity = this.f390010a;
        if (i16 == 0 && i17 == 0) {
            wn4 wn4Var = hVar.f3189f;
            if (wn4Var.f413563d == 0) {
                Bundle bundle = new Bundle();
                cq4 cq4Var = hVar.f3189f.f413569m;
                r rVar = this.f15727c;
                if (cq4Var != null) {
                    m2.j("MicroMsg.OpenECardProcess", "no need verify sms", null);
                    bundle.putBoolean("key_need_verify_sms", false);
                    try {
                        rVar.f200444c.putByteArray("key_open_card_finish_title", hVar.f3189f.f413569m.toByteArray());
                    } catch (IOException e16) {
                        m2.n("MicroMsg.OpenECardProcess", e16, "", new Object[0]);
                    }
                } else {
                    m2.j("MicroMsg.OpenECardProcess", "need verfiy sms", null);
                    bundle.putBoolean("key_need_verify_sms", true);
                    bundle.putString("key_open_card_bind_token", hVar.f3189f.f413566g);
                    bundle.putString("key_open_card_verify_msg_desc", hVar.f3189f.f413567h);
                }
                rVar.o(mMActivity, 0, bundle);
            } else if (!ag4.f.c((WalletBaseUI) mMActivity, wn4Var.f413568i)) {
                int i18 = hVar.f3193m;
                String str2 = hVar.f3194n;
                wn4 wn4Var2 = hVar.f3189f;
                if (!ag4.f.b((WalletBaseUI) mMActivity, hVar, i18, str2, wn4Var2.f413563d, wn4Var2.f413564e)) {
                    e1.E(mMActivity, ag4.f.a(mMActivity, hVar.f3189f.f413564e, hVar.f3194n, str), "", false);
                }
            }
        } else {
            m2.s("MicroMsg.OpenECardProcess", "net error: %s", hVar);
            e1.E(mMActivity, ag4.f.a(mMActivity, str), "", false);
        }
        return true;
    }
}
