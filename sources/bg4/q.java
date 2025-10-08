package bg4;

import android.content.Intent;
import android.os.Bundle;
import com.tencent.mm.compatible.util.Exif;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.wallet_core.ui.WalletBaseUI;
import java.io.IOException;
import tw4.e1;
import w95.b0;
import wq4.cq4;
import wq4.kg;
import wq4.wn4;

/* loaded from: classes10.dex */
public class q extends w95.g {

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ r f15729c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q(r rVar, MMActivity mMActivity, b0 b0Var) {
        super(mMActivity, b0Var);
        this.f15729c = rVar;
    }

    @Override // w95.g
    public CharSequence a(int i16) {
        return this.f390010a.getIntent().getStringExtra("key_open_card_verify_msg_desc");
    }

    @Override // w95.g
    public void b(int i16, int i17, Intent intent) {
        m2.j("MicroMsg.OpenECardProcess", "reqCode: %s, resCode: %s", Integer.valueOf(i16), Integer.valueOf(i17));
        this.f15729c.f(this.f390010a, new Bundle());
    }

    @Override // w95.g
    public boolean d(Object... objArr) {
        r rVar = this.f15729c;
        String string = rVar.f200444c.getString("key_pwd1");
        String string2 = rVar.f200444c.getString("key_verify_code");
        String strH = rVar.H();
        int i16 = rVar.f200444c.getInt("key_open_scene");
        ag4.g gVar = new ag4.g(r.F(rVar), strH, string2, this.f390010a.getIntent().getStringExtra("key_open_card_bind_token"), string, i16);
        b0 b0Var = this.f390011b;
        b0Var.c(1986);
        b0Var.e(gVar, true, 3, 0);
        return true;
    }

    @Override // w95.g
    public boolean e(int i16, int i17, String str, n1 n1Var) {
        boolean z16 = n1Var instanceof ag4.g;
        b0 b0Var = this.f390011b;
        MMActivity mMActivity = this.f390010a;
        if (z16) {
            b0Var.i(1986);
            ag4.g gVar = (ag4.g) n1Var;
            if (i16 == 0 && i17 == 0) {
                kg kgVar = gVar.f3186f;
                if (kgVar.f403089d == 0) {
                    Bundle bundle = new Bundle();
                    cq4 cq4Var = gVar.f3186f.f403092g;
                    r rVar = this.f15729c;
                    if (cq4Var != null) {
                        m2.j("MicroMsg.OpenECardProcess", "succ title: %s", cq4Var.f396672d);
                        try {
                            rVar.f200444c.putByteArray("key_open_card_finish_title", gVar.f3186f.f403092g.toByteArray());
                        } catch (IOException e16) {
                            m2.n("MicroMsg.OpenECardProcess", e16, "", new Object[0]);
                        }
                    }
                    rVar.o(mMActivity, 0, bundle);
                } else if (!ag4.f.c((WalletBaseUI) mMActivity, kgVar.f403091f)) {
                    e1.E(mMActivity, ag4.f.a(mMActivity, gVar.f3186f.f403090e, str), "", false);
                }
            }
            return true;
        }
        if (!(n1Var instanceof ag4.h)) {
            return false;
        }
        b0Var.i(Exif.PARSE_EXIF_ERROR_CORRUPT);
        ag4.h hVar = (ag4.h) n1Var;
        if (i16 == 0 && i17 == 0) {
            wn4 wn4Var = hVar.f3189f;
            if (wn4Var.f413563d == 0) {
                mMActivity.getIntent().putExtra("key_open_card_bind_token", hVar.f3189f.f413566g);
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

    @Override // w95.g
    public boolean f(Object... objArr) {
        ag4.h hVar;
        r rVar = this.f15729c;
        int i16 = rVar.f200444c.getInt("key_select_card_action");
        String strH = rVar.H();
        int i17 = rVar.f200444c.getInt("key_verify_scene");
        m2.j("MicroMsg.OpenECardProcess", "bind action: %s, %s", Integer.valueOf(i16), Integer.valueOf(i17));
        if (i16 == 1) {
            hVar = new ag4.h(r.F(rVar), strH, rVar.f200444c.getString("key_bind_card_no"), rVar.f200444c.getString("key_bind_mobile_no"), rVar.f200444c.getString("key_bind_bank_type"), rVar.G(), true, true, false, i17, "");
        } else {
            hVar = new ag4.h(r.F(rVar), strH, rVar.f200444c.getString("key_bind_new_card_no"), rVar.f200444c.getString("key_bind_new_card_mobile"), rVar.f200444c.getString("key_bind_new_card_bank_type"), rVar.G(), false, true, false, i17, "");
        }
        b0 b0Var = this.f390011b;
        b0Var.c(Exif.PARSE_EXIF_ERROR_CORRUPT);
        b0Var.a(hVar, true);
        return true;
    }
}
