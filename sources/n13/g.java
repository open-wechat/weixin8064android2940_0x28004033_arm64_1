package n13;

import android.content.Intent;
import com.tencent.mm.plugin.luckymoney.appbrand.ui.detail.WxaLuckyMoneyDetailUI;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.LinkedList;
import java.util.List;
import wq4.x55;

/* loaded from: classes10.dex */
public abstract class g implements a65.a {
    @Override // a65.a
    public Object call(Object obj) {
        j jVar;
        p13.h hVar = (p13.h) this;
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        p13.i iVar = hVar.f323687b;
        iVar.f323692e = false;
        if (iVar.f323688a == null) {
            m2.e("MicroMsg.WxaLuckyMoneyLogicDetail", "CgiQueryWxaHB got its response. but ui is destroyed.", null);
        } else {
            int i16 = fVar.f66520a;
            if (i16 == 0 && fVar.f66521b == 0) {
                x55 x55Var = (x55) fVar.f66523d;
                int i17 = x55Var.f414052x;
                if (i17 != 0) {
                    m2.e("MicroMsg.WxaLuckyMoneyLogicDetail", "CgiQueryWxaHB error wxahb_status = [%d] errorwording = [%s]", Integer.valueOf(i17), ((x55) fVar.f66523d).f414053y);
                    p13.i.a(iVar, ((x55) fVar.f66523d).f414053y, new Intent().putExtra("result_error_code", -1).putExtra("result_error_msg", "fail:system error {{service error query red packet fail errStatus = " + ((x55) fVar.f66523d).f414052x + ",errMsg" + ((x55) fVar.f66523d).f414053y + "}}"));
                } else {
                    Integer numValueOf = Integer.valueOf(x55Var.f414048t);
                    Integer numValueOf2 = Integer.valueOf(((x55) fVar.f66523d).f414041m.size());
                    List list = iVar.f323693f;
                    LinkedList linkedList = (LinkedList) list;
                    m2.j("MicroMsg.WxaLuckyMoneyLogicDetail", "CgiQueryWxaHB succeed. hasmore = [%b] rcvd_user_list.size() = [%d], currentlist.size = [%d]", numValueOf, numValueOf2, Integer.valueOf(linkedList.size()));
                    x55 x55Var2 = (x55) fVar.f66523d;
                    iVar.f323691d = x55Var2.f414048t;
                    linkedList.addAll(x55Var2.f414041m);
                    ((WxaLuckyMoneyDetailUI) iVar.f323688a).M6();
                    if (hVar.f323686a == 0) {
                        p13.b bVar = iVar.f323688a;
                        x55 x55Var3 = (x55) fVar.f66523d;
                        WxaLuckyMoneyDetailUI wxaLuckyMoneyDetailUI = (WxaLuckyMoneyDetailUI) bVar;
                        if (x55Var3 == null) {
                            jVar = null;
                        } else {
                            wxaLuckyMoneyDetailUI.getClass();
                            jVar = new j();
                            jVar.f308208a = x55Var3.f414043o;
                            jVar.f308209b = x55Var3.f414045q;
                            jVar.f308210c = x55Var3.f414044p;
                            jVar.f308211d = x55Var3.f414035d;
                            jVar.f308215h = x55Var3.f414049u;
                            jVar.f308216i = x55Var3.f414047s;
                            jVar.f308213f = x55Var3.f414040i;
                            jVar.f308212e = x55Var3.f414051w;
                            jVar.f308214g = x55Var3.f414042n;
                        }
                        wxaLuckyMoneyDetailUI.L6(jVar);
                        int i18 = x55Var3.f414048t;
                        LinkedList linkedList2 = x55Var3.f414041m;
                        wxaLuckyMoneyDetailUI.N6(i18, linkedList2, linkedList2);
                    } else {
                        ((WxaLuckyMoneyDetailUI) iVar.f323688a).N6(iVar.f323691d, ((x55) fVar.f66523d).f414041m, list);
                    }
                }
            } else {
                m2.e("MicroMsg.WxaLuckyMoneyLogicDetail", "CgiQueryWxaHB failed [%d, %d, %s]", Integer.valueOf(i16), Integer.valueOf(fVar.f66521b), fVar.f66522c);
                p13.i.a(iVar, fVar.f66522c, new Intent().putExtra("result_error_code", -1).putExtra("result_error_msg", "fail:system error {{service error query errType = " + fVar.f66520a + ",errCode" + fVar.f66521b + "}}"));
            }
        }
        return null;
    }
}
