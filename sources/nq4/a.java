package nq4;

import com.tencent.mm.modelbase.l;
import com.tencent.mm.sdk.platformtools.m2;
import kotlin.jvm.internal.o;
import wq4.hu3;
import wq4.iu3;
import wq4.kd;
import wq4.nl6;
import wq4.oh5;

/* loaded from: classes4.dex */
public class a extends com.tencent.mm.modelbase.i {
    public a(String wtId, String wxId, String token) {
        o.g(wtId, "wtId");
        o.g(wxId, "wxId");
        o.g(token, "token");
        l lVar = new l();
        hu3 hu3Var = new hu3();
        nl6 nl6Var = new nl6();
        nl6Var.f405747d = wtId;
        nl6Var.f405748e = wxId;
        nl6Var.f405749f = token;
        hu3Var.f401056d = nl6Var;
        iu3 iu3Var = new iu3();
        iu3Var.setBaseResponse(new kd());
        iu3Var.getBaseResponse().f403045e = new oh5();
        lVar.f66574a = hu3Var;
        lVar.f66575b = iu3Var;
        lVar.f66576c = "/cgi-bin/micromsg-bin/keyboardverifywxtoken";
        lVar.f66577d = 11329;
        k(lVar.a());
        m2.j("MicroMsg.CgiKeyBoardVerifyWxToken", "request wtId:" + wtId + ", wxId:" + wxId + ", token:" + token, null);
    }
}
