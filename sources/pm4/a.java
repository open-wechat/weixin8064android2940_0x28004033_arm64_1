package pm4;

import com.tencent.mm.modelbase.l;
import com.tencent.mm.sdk.platformtools.m2;
import kotlin.jvm.internal.o;
import wq4.kd;
import wq4.oh5;

/* loaded from: classes4.dex */
public class a extends com.tencent.mm.modelbase.i {
    public a(String wtId, String wxId, String token) {
        o.g(wtId, "wtId");
        o.g(wxId, "wxId");
        o.g(token, "token");
        l lVar = new l();
        c cVar = new c();
        e eVar = new e();
        eVar.f328917d = wtId;
        eVar.f328918e = wxId;
        eVar.f328919f = token;
        cVar.f328915d = eVar;
        d dVar = new d();
        dVar.setBaseResponse(new kd());
        dVar.getBaseResponse().f403045e = new oh5();
        lVar.f66574a = cVar;
        lVar.f66575b = dVar;
        lVar.f66576c = "/cgi-bin/micromsg-bin/keyboardverifywxtoken";
        lVar.f66577d = 11329;
        k(lVar.a());
        m2.j("MicroMsg.CgiKeyBoardVerifyWxToken", "request wtId:" + wtId + ", wxId:" + wxId + ", token:" + token, null);
    }
}
