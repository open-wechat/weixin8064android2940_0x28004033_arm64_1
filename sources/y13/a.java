package y13;

import com.tencent.mm.modelbase.l;
import com.tencent.mm.modelbase.o;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.wallet_core.model.h1;
import wq4.mv2;
import wq4.nv2;

/* loaded from: classes8.dex */
public class a extends h1 {
    public a(String str, String str2, int i16, int i17, int i18, int i19) {
        mv2 mv2Var = new mv2();
        mv2Var.f405191d = str;
        mv2Var.f405194g = str2;
        mv2Var.f405192e = i16;
        mv2Var.f405193f = i17;
        mv2Var.f405195h = i18;
        mv2Var.f405196i = i19;
        l lVar = new l();
        lVar.f66574a = mv2Var;
        lVar.f66575b = new nv2();
        lVar.f66577d = 4889;
        lVar.f66576c = "/cgi-bin/mmpay-bin/foreignhbdetail";
        o oVarA = lVar.a();
        oVarA.setIsUserCmd(true);
        k(oVarA);
        m2.j("MicroMsg.CgiHKHbDetail", "nativeurl: %s, sendid: %s, limit: %s, offset: %s, scene: %s", str, str2, Integer.valueOf(i16), Integer.valueOf(i17), Integer.valueOf(i19));
    }
}
