package eu1;

import android.text.TextUtils;
import bv4.n0;
import com.tencent.mm.modelbase.p0;
import com.tencent.mm.modelbase.r0;
import com.tencent.mm.sdk.platformtools.c4;
import com.tencent.mm.sdk.platformtools.da;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.y2;
import java.util.Map;
import nt0.ac;
import rg0.j1;
import wq4.b4;

/* loaded from: classes9.dex */
public class e implements ac {
    public static void b(d dVar) {
        if (dVar == null) {
            m2.s("MicroMsg.emoji.EmojiNewFreeSysCmdMsgListener", "xml is null.", null);
            return;
        }
        if (dVar.f223976a > 0) {
            j1.u().d().w(208899, Boolean.TRUE);
            ((w20.e) ((x20.i) n0.c(x20.i.class))).getClass();
            ke0.a.g().r(262147, true);
        }
        if (dVar.f223977b > 0) {
            j1.u().d().w(208913, Boolean.TRUE);
            ((w20.e) ((x20.i) n0.c(x20.i.class))).getClass();
            ke0.a.g().r(262149, true);
        }
        String str = dVar.f223978c;
        if (x8.K0(str)) {
            j1.u().d().w(229633, "");
            j1.u().d().w(229634, "");
            return;
        }
        j1.u().d().w(229633, str);
        j1.u().d().w(229634, System.currentTimeMillis() + "");
    }

    @Override // nt0.ac
    public void D0(p0 p0Var) {
        b4 b4Var = p0Var.f66635a;
        int i16 = b4Var.f395286g;
        if (i16 != 10002) {
            m2.j("MicroMsg.emoji.EmojiNewFreeSysCmdMsgListener", "not new xml type:%d ", Integer.valueOf(i16));
            return;
        }
        String strG = yy0.j1.g(b4Var.f395287h);
        if (x8.K0(strG)) {
            m2.s("MicroMsg.emoji.EmojiNewFreeSysCmdMsgListener", "msg content is null", null);
            return;
        }
        Map mapC = da.c(strG, "sysmsg", null);
        if (mapC == null || mapC.size() <= 0) {
            return;
        }
        String str = (String) mapC.get(".sysmsg.$type");
        if (x8.K0(str) || !str.equalsIgnoreCase("emotionstore")) {
            m2.e("MicroMsg.emoji.EmojiNewFreeSysCmdMsgListener", "not emoji message type :" + str, null);
            return;
        }
        try {
            String str2 = (String) mapC.get(".sysmsg.emotionstore.productid");
            String str3 = (String) mapC.get(".sysmsg.emotionstore.newcount");
            String str4 = (String) mapC.get(".sysmsg.emotionstore.freecount");
            d dVar = new d(this, !x8.K0(str3) ? Integer.valueOf(str3).intValue() : 0, !TextUtils.isEmpty(str4) ? Integer.valueOf(str4).intValue() : 0, (String) mapC.get(".sysmsg.emotionstore.thumburl"), str2);
            if (x8.K0(str2)) {
                b(dVar);
            } else {
                m2.j("MicroMsg.emoji.EmojiNewFreeSysCmdMsgListener", "new xml productid is %s. now try to get download flag", str2);
                j1.n().f345592b.g(new du1.p(str2, dVar));
            }
            String str5 = (String) mapC.get(".sysmsg.personalemotion.newcount");
            if (!x8.K0(str5) && Integer.valueOf(str5).intValue() > 0) {
                j1.u().d().x(y2.USERINFO_EMOJI_STORE_NEW_ORIGINAL_BOOLEAN, Boolean.TRUE);
            }
            String str6 = (String) mapC.get(".sysmsg.personalemoji.emojicount");
            if (x8.K0(str6) || Integer.valueOf(str6).intValue() <= 0) {
                return;
            }
            j1.u().d().x(y2.USERINFO_EMOJI_STORE_NEW_DESIGNER_EMOJI_BOOLEAN, Boolean.TRUE);
        } catch (Exception e16) {
            m2.e("MicroMsg.emoji.EmojiNewFreeSysCmdMsgListener", "onRecieveMsg:%s", c4.c(e16));
        }
    }

    @Override // nt0.ac
    public void U0(r0 r0Var) {
    }
}
