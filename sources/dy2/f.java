package dy2;

import android.content.Intent;
import android.view.MenuItem;
import com.tencent.mm.plugin.honey_pay.ui.HoneyPayCheckPwdUI;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.wallet_core.ui.r1;
import java.io.IOException;
import tw4.t4;
import wq4.da4;

/* loaded from: classes4.dex */
public class f implements t4 {

    /* renamed from: d */
    public final /* synthetic */ g f217012d;

    public f(g gVar) {
        this.f217012d = gVar;
    }

    @Override // tw4.t4
    public void onMMMenuItemSelected(MenuItem menuItem, int i16) throws ClassNotFoundException {
        g gVar = this.f217012d;
        da4 da4Var = (da4) gVar.f217014e.f410744d.get(i16);
        if (x8.K0(da4Var.f397250f)) {
            return;
        }
        if (!da4Var.f397250f.equals("weixin://wcpay/honeypay/unbind") || x8.K0(gVar.f217015f) || gVar.f217016g == null) {
            r1.Y(gVar.f217013d, da4Var.f397250f, false);
            return;
        }
        m2.j("MicroMsg.HoneyPayUtil", "go to unbind", null);
        Intent intent = new Intent(gVar.f217013d, (Class<?>) HoneyPayCheckPwdUI.class);
        intent.putExtra("key_scene", 3);
        intent.putExtra("key_card_no", gVar.f217015f);
        try {
            intent.putExtra("key_toke_mess", gVar.f217016g.toByteArray());
        } catch (IOException e16) {
            m2.n("MicroMsg.HoneyPayUtil", e16, "", new Object[0]);
        }
        gVar.f217013d.startActivityForResult(intent, gVar.f217017h);
    }
}
