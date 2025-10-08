package nt0;

import android.content.Intent;
import android.util.LruCache;
import wq4.i70;
import wq4.sj5;
import wq4.uj5;

@cv4.b
/* loaded from: classes7.dex */
public class h0 extends bv4.w implements vj.s6 {

    /* renamed from: d, reason: collision with root package name */
    public final LruCache f314241d = new LruCache(3);

    public void aa(Intent intent, sj5 sj5Var, int i16) {
        String strG = yy0.j1.g(sj5Var.f409907d);
        intent.putExtra("Contact_User", strG);
        intent.putExtra("Contact_Nick", yy0.j1.g(sj5Var.f409908e));
        intent.putExtra("Contact_PyInitial", yy0.j1.g(sj5Var.f409909f));
        intent.putExtra("Contact_QuanPin", yy0.j1.g(sj5Var.f409910g));
        intent.putExtra("Contact_Alias", sj5Var.f409920t);
        intent.putExtra("Contact_Sex", sj5Var.f409911h);
        intent.putExtra("Contact_VUser_Info", sj5Var.f409918r);
        intent.putExtra("Contact_VUser_Info_Flag", sj5Var.f409917q);
        intent.putExtra("Contact_KWeibo_flag", sj5Var.f409922v);
        intent.putExtra("Contact_KWeibo", sj5Var.f409919s);
        intent.putExtra("Contact_KWeiboNick", sj5Var.f409921u);
        intent.putExtra("Contact_Scene", i16);
        intent.putExtra("Contact_KHideExpose", true);
        intent.putExtra("Contact_RegionCode", com.tencent.mm.storage.e9.q(sj5Var.A, sj5Var.f409913m, sj5Var.f409914n));
        intent.putExtra("Contact_Signature", sj5Var.f409915o);
        intent.putExtra("Contact_BrandList", sj5Var.B);
        intent.putExtra("Contact_KSnsIFlag", sj5Var.f409926z.f399500d);
        intent.putExtra("Contact_KSnsBgId", sj5Var.f409926z.f399502f);
        intent.putExtra("Contact_KSnsBgUrl", sj5Var.f409926z.f399501e);
        intent.putExtra("AntispamTicket", sj5Var.F);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.BizInfoLogicImp", "[tomys] anti, content: %s", sj5Var.F);
        vj.o oVar = new vj.o();
        oVar.field_username = strG;
        oVar.field_brandList = sj5Var.B;
        i70 i70Var = sj5Var.C;
        if (i70Var != null) {
            oVar.field_brandFlag = i70Var.f401386d;
            oVar.field_brandInfo = i70Var.f401388f;
            oVar.field_extInfo = i70Var.f401387e;
            oVar.field_attrSyncVersion = null;
            oVar.field_brandIconURL = i70Var.f401389g;
        }
        if (bu0.x2.Ka().replace(oVar)) {
            return;
        }
        bu0.x2.Ka().insert(oVar);
    }

    public void da(Intent intent, uj5 uj5Var, int i16) {
        String strG = yy0.j1.g(uj5Var.f411670d);
        intent.putExtra("Contact_User", strG);
        intent.putExtra("Contact_Nick", yy0.j1.g(uj5Var.f411671e));
        intent.putExtra("Contact_PyInitial", yy0.j1.g(uj5Var.f411672f));
        intent.putExtra("Contact_QuanPin", yy0.j1.g(uj5Var.f411673g));
        intent.putExtra("Contact_Alias", uj5Var.f411683t);
        intent.putExtra("Contact_Sex", uj5Var.f411674h);
        intent.putExtra("Contact_VUser_Info", uj5Var.f411681r);
        intent.putExtra("Contact_VUser_Info_Flag", uj5Var.f411680q);
        intent.putExtra("Contact_KWeibo_flag", uj5Var.f411685v);
        intent.putExtra("Contact_KWeibo", uj5Var.f411682s);
        intent.putExtra("Contact_KWeiboNick", uj5Var.f411684u);
        intent.putExtra("Contact_Scene", i16);
        intent.putExtra("Contact_KHideExpose", true);
        intent.putExtra("Contact_RegionCode", com.tencent.mm.storage.e9.q(uj5Var.A, uj5Var.f411676m, uj5Var.f411677n));
        intent.putExtra("Contact_Signature", uj5Var.f411678o);
        intent.putExtra("Contact_BrandList", uj5Var.B);
        intent.putExtra("Contact_KSnsIFlag", uj5Var.f411689z.f399500d);
        intent.putExtra("Contact_KSnsBgId", uj5Var.f411689z.f399502f);
        intent.putExtra("Contact_KSnsBgUrl", uj5Var.f411689z.f399501e);
        intent.putExtra("Contact_BIZ_KF_WORKER_ID", uj5Var.f411669J);
        intent.putExtra("AntispamTicket", uj5Var.I);
        intent.putExtra("Contact_BIZ_PopupInfoMsg", uj5Var.L);
        intent.putExtra("Contact_Ext_Flag", uj5Var.P);
        i70 i70Var = uj5Var.C;
        if (i70Var != null && i70Var.f401387e != null) {
            try {
                intent.putExtra("biz_type", new lf0.g(uj5Var.C.f401387e).optInt("ServiceType", 0));
            } catch (lf0.f e16) {
                com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.BizInfoLogicImp", "CustomizedInfo.ExternalInfo parse json failed [%s]", e16.getMessage());
            }
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.BizInfoLogicImp", "[tomys] anti, content: %s", uj5Var.I);
        vj.o oVar = new vj.o();
        oVar.field_username = strG;
        oVar.field_brandList = uj5Var.B;
        oVar.field_kfWorkerId = uj5Var.f411669J;
        i70 i70Var2 = uj5Var.C;
        if (i70Var2 != null) {
            oVar.field_brandFlag = i70Var2.f401386d;
            oVar.field_brandInfo = i70Var2.f401388f;
            oVar.field_extInfo = i70Var2.f401387e;
            oVar.field_attrSyncVersion = null;
            oVar.field_brandIconURL = i70Var2.f401389g;
        }
        if (bu0.x2.Ka().replace(oVar)) {
            return;
        }
        bu0.x2.Ka().insert(oVar);
    }
}
