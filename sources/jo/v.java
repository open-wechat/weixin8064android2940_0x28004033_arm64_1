package jo;

import android.content.Context;
import bv4.n0;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.y2;
import java.util.HashMap;
import pb0.a3;
import qb0.b0;
import rg0.j1;

/* loaded from: classes9.dex */
public class v implements so4.a {

    /* renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int f281555a = 0;

    static {
        so4.b.b(new v(), "//pay");
    }

    @Override // so4.a
    public boolean a(Context context, String[] strArr, String str) {
        if (strArr.length < 2) {
            return true;
        }
        String str2 = strArr[1];
        str2.getClass();
        switch (str2) {
            case "forcenewcashier":
                if (strArr.length >= 3) {
                    j1.u().d().x(y2.USERINFO_FORCE_USE_NEW_CASHIER_INT_SYNC, Integer.valueOf(x8.O(strArr[2], 0)));
                }
                return true;
            case "resethbguide":
                j1.u().d().x(y2.USERINFO_LUCKY_MONEY_STORY_GUIDE_TIME_INT_SYNC, 0);
                j1.u().d().x(y2.USERINFO_LUCKY_MONEY_STORY_PREVIEW_GUIDE_TIME_INT_SYNC, 0);
                return true;
            case "dorder":
                oq4.l.h(context, "wallet", ".pwd.ui.WalletUniversalPayOrderUI");
                return true;
            case "kindatest":
                ((mq4.p) n0.c(mq4.p.class)).startUiTest("");
                return true;
            case "dot":
                ((w20.e) ((x20.i) n0.c(x20.i.class))).getClass();
                ke0.a.g().q(y2.USERINFO_WALLET_New_MY_ENTRY_TAB_REDDOT_STRING_SYNC, true);
                return true;
            case "sethassource":
                j1.u().d().x(y2.USERINFO_LUCKY_MONEY_ENVELOPE_HAS_SOURCE_INT_SYNC, 1);
                return true;
            case "fackchatting":
                ((a3) ((b0) n0.c(b0.class))).da(context, new HashMap(), new u(this));
                return true;
            default:
                return false;
        }
    }
}
