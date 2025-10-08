package gh4;

import android.content.pm.PackageManager;
import com.tencent.mm.R;
import com.tencent.mm.plugin.wear.model.c0;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.d3;
import com.tencent.mm.storage.i8;
import java.io.IOException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import javax.crypto.NoSuchPaddingException;
import rn0.q;
import wq4.wv6;

/* loaded from: classes8.dex */
public class g extends b {

    /* renamed from: d, reason: collision with root package name */
    public final i8 f247214d;

    public g(i8 i8Var) {
        this.f247214d = i8Var;
    }

    @Override // gh4.d
    public String b() {
        return "WearLuckyCreateTask";
    }

    @Override // gh4.c
    public void c() throws NoSuchPaddingException, NoSuchAlgorithmException, PackageManager.NameNotFoundException, InvalidKeyException {
        wv6 wv6Var = new wv6();
        i8 i8Var = this.f247214d;
        String strX1 = i8Var.X1();
        if (strX1 == null) {
            m2.s("MicroMsg.Wear.WearLuckyCreateTask", "xml is null!", null);
            return;
        }
        q qVarU = q.u(strX1);
        if (qVarU == null || !qVarU.f347465p1.startsWith("wxpay://c2cbizmessagehandler/hongbao/receivehongbao")) {
            m2.j("MicroMsg.Wear.WearLuckyCreateTask", "biz c2c message, do not send to watch!", null);
            return;
        }
        wv6Var.f413785g = i8Var.getMsgId();
        wv6Var.f413782d = i8Var.V0();
        String str = i8Var.J0() == 1 ? qVarU.f347441j1 : qVarU.f347437i1;
        wv6Var.f413783e = c0.b(i8Var.V0());
        if (d3.E4(i8Var.V0())) {
            wv6Var.f413784f = String.format(a3.f181960a.getString(R.string.hb8), c0.b(d(i8Var.V0(), i8Var)), '\u200b', str);
        } else {
            wv6Var.f413784f = str;
        }
        try {
            com.tencent.mm.plugin.wear.model.g.sa().b(20014, wv6Var.toByteArray(), true);
            dh4.a.b(10, 0);
            dh4.a.a(10);
        } catch (IOException unused) {
        }
    }
}
