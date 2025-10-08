package eu1;

import bv4.n0;
import com.tencent.mm.feature.emoji.b0;
import com.tencent.mm.modelbase.p0;
import com.tencent.mm.modelbase.r0;
import com.tencent.mm.sdk.platformtools.da;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.r4;
import java.util.ArrayList;
import java.util.Map;
import nt0.ac;
import wq4.b4;
import yy0.j1;

/* loaded from: classes7.dex */
public class i implements ac {
    @Override // nt0.ac
    public void D0(p0 p0Var) {
        b4 b4Var = p0Var.f66635a;
        int i16 = b4Var.f395286g;
        if (i16 != 10002) {
            m2.j("MicroMsg.emoji.EmojiRecommnedSysCmdMsgListener", "not new xml type:%d ", Integer.valueOf(i16));
            return;
        }
        String strG = j1.g(b4Var.f395287h);
        if (x8.K0(strG)) {
            m2.s("MicroMsg.emoji.EmojiRecommnedSysCmdMsgListener", "msg content is null", null);
            return;
        }
        Map mapC = da.c(strG, "sysmsg", null);
        if (mapC == null || mapC.size() <= 0) {
            return;
        }
        String str = (String) mapC.get(".sysmsg.$type");
        if (x8.K0(str) || !str.equalsIgnoreCase("NewRecommendEmotion")) {
            m2.e("MicroMsg.emoji.EmojiRecommnedSysCmdMsgListener", "not emoji message type :" + str, null);
            return;
        }
        ArrayList arrayListA = h.a(strG);
        ((b0) n0.c(b0.class)).getClass();
        r4.f().b().f376117d.delete("EmojiGroupInfo", "recommand=? and type!=? and status!=?", new String[]{"1", "2", "7"});
        ((b0) n0.c(b0.class)).getClass();
        uu4.d dVarB = r4.f().b();
        dVarB.getClass();
        m2.j("MicroMsg.emoji.EmojiGroupInfoStorage", "[insertRecommendEmojiGroupInfo]", null);
        dVarB.v2(arrayListA);
    }

    @Override // nt0.ac
    public void U0(r0 r0Var) {
    }
}
