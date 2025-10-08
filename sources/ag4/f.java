package ag4;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import bg4.r;
import com.tencent.mm.R;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.wallet_core.ui.WalletBaseUI;
import tw4.e1;
import w95.t;
import wq4.dy4;

/* loaded from: classes10.dex */
public abstract class f {
    public static String a(Context context, String... strArr) {
        String string = context.getString(R.string.l0g);
        if (strArr == null || strArr.length <= 0) {
            return string;
        }
        for (String str : strArr) {
            if (!x8.K0(str)) {
                return str;
            }
        }
        return string;
    }

    public static boolean b(WalletBaseUI walletBaseUI, n1 n1Var, int i16, String str, int i17, String str2) {
        if (i17 == 0) {
            str2 = str;
        } else {
            i16 = i17;
        }
        m2.j("MicroMsg.ECardUtil", "finalRetCode: %s, finalRetMsg: %s", Integer.valueOf(i16), str2);
        if (i16 != 269293577) {
            return t.a(walletBaseUI, n1Var, 1000, i16, str2);
        }
        e1.F(walletBaseUI, str, "", false, new d());
        return true;
    }

    public static boolean c(WalletBaseUI walletBaseUI, dy4 dy4Var) {
        if (dy4Var == null) {
            m2.j("MicroMsg.ECardUtil", "no popItem", null);
            return false;
        }
        if (x8.K0(dy4Var.f397758d)) {
            return false;
        }
        if (!x8.K0(dy4Var.f397760f) && !x8.K0(dy4Var.f397759e)) {
            m2.j("MicroMsg.ECardUtil", "show guide info 1", null);
            e1.B(walletBaseUI, dy4Var.f397758d, "", dy4Var.f397760f, dy4Var.f397759e, false, new a(dy4Var, walletBaseUI, null), new b(dy4Var, walletBaseUI));
        } else {
            if (x8.K0(dy4Var.f397759e)) {
                return false;
            }
            m2.j("MicroMsg.ECardUtil", "show guide info 2", null);
            e1.D(walletBaseUI, dy4Var.f397758d, "", dy4Var.f397759e, false, new c(dy4Var, walletBaseUI));
        }
        return true;
    }

    public static void d(int i16, String str, String str2, String str3, Context context, com.tencent.mm.wallet_core.g gVar) {
        m2.j("MicroMsg.ECardUtil", "start open ecard process, scene: %s, token==null%s, eCardType: %s, extraData: %s", Integer.valueOf(i16), Boolean.valueOf(x8.K0(str)), str2, str3);
        Bundle bundle = new Bundle();
        bundle.putInt("key_open_scene", i16);
        bundle.putString("key_open_token", str);
        bundle.putString("key_ecard_type", str2);
        bundle.putString("key_open_extra_data", str3);
        com.tencent.mm.wallet_core.a.j((Activity) context, r.class, bundle, gVar);
    }
}
