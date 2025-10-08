package d43;

import android.app.Dialog;
import bv4.n0;
import com.tencent.mm.plugin.mall.ui.MallWalletUI;
import com.tencent.mm.plugin.mall.ui.s2;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.y2;
import com.tencent.mm.wallet_core.ui.g1;
import com.tencent.mm.wallet_core.ui.r1;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Pattern;
import nt0.z9;
import rg0.j1;
import wq4.v55;

/* loaded from: classes4.dex */
public abstract class q {

    /* renamed from: a */
    public static boolean f208127a;

    /* renamed from: b */
    public static final List f208128b = new ArrayList();

    public static void a(p pVar, boolean z16, boolean z17, int i16) {
        m2.j("MicroMsg.QueryWeChatWalletManager", "do query wechat wallet: %s", Boolean.valueOf(z16));
        if (!j1.a()) {
            m2.s("MicroMsg.QueryWeChatWalletManager", "account not ready", null);
            return;
        }
        v55 v55Var = new v55();
        String str = (String) ((com.tencent.mm.plugin.wxpay.g) ((qm4.f) n0.c(qm4.f.class))).aa().i(y2.USERINFO_WALLET_RESP_CACHE_STRING_SYNC, null);
        boolean z18 = false;
        if (!x8.K0(str)) {
            try {
                v55Var.parseFrom(str.getBytes(wm5.a.f393986a));
            } catch (IOException e16) {
                m2.n("MicroMsg.QueryWeChatWalletManager", e16, "", new Object[0]);
            }
        }
        if (z17) {
            if (pVar != null) {
                m2.j("MicroMsg.MallWalletUI", "cache callback", null);
                MallWalletUI mallWalletUI = ((s2) pVar).f139709a;
                Dialog dialog = mallWalletUI.f139546n;
                if (dialog != null) {
                    dialog.dismiss();
                    mallWalletUI.f139546n = null;
                }
                mallWalletUI.f139544i = v55Var.f412279d;
                mallWalletUI.M6(true);
            }
            z18 = true;
        }
        if ((!z17 || z18) && !z16) {
            return;
        }
        if (pVar != null) {
            ArrayList arrayList = (ArrayList) f208128b;
            if (!arrayList.contains(pVar)) {
                arrayList.add(pVar);
            }
        }
        if (f208127a) {
            m2.j("MicroMsg.QueryWeChatWalletManager", "is quering", null);
        } else {
            f208127a = true;
            m mVar = new m(i16, v55Var);
            Pattern pattern = r1.f200865a;
            j1.i();
            j1.n().f345592b.g(new z9(new g1("wallet_balance_version", mVar), null));
        }
        if (z18 || z16) {
            return;
        }
        g0.INSTANCE.y(997, 1);
    }
}
