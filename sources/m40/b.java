package m40;

import android.os.Build;
import bv4.n0;
import com.tencent.mm.modelbase.l;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.o;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.network.l0;
import com.tencent.mm.network.s;
import com.tencent.mm.network.v0;
import com.tencent.mm.sdk.platformtools.a0;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.w4;
import com.tencent.mm.sdk.platformtools.z;
import com.tencent.thumbplayer.core.downloadproxy.api.TPDownloadProxyEnum;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import java.util.TimeZone;
import l40.e;
import l40.g;
import nt0.b2;
import rf4.x1;
import rg0.j1;
import ru0.p;
import tq4.lf;
import tq4.qg;
import wq4.ht4;
import wq4.kf;
import wq4.m35;
import wq4.sd3;
import wq4.te;
import wq4.ue;
import wq4.ve;
import wq4.zj6;

/* loaded from: classes4.dex */
public class b extends n1 implements l0 {

    /* renamed from: d, reason: collision with root package name */
    public u0 f302206d;

    /* renamed from: e, reason: collision with root package name */
    public final o f302207e;

    /* renamed from: f, reason: collision with root package name */
    public final e f302208f;

    public b(List list, e eVar) {
        this.f302208f = eVar;
        l lVar = new l();
        lVar.f66574a = new ue();
        lVar.f66575b = new ve();
        lVar.f66576c = "/cgi-bin/mmpay-bin/ops/batch_get_liteapp_resource_description";
        lVar.f66577d = 4570;
        lVar.f66588o = 2;
        o oVarA = lVar.a();
        this.f302207e = oVarA;
        ue ueVar = (ue) oVarA.f66620a.f66594a;
        ueVar.BaseRequest = qg.a(oVarA.getReqObj());
        te teVar = new te();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            g gVar = (g) it.next();
            Iterator it5 = it;
            sd3 sd3Var = new sd3();
            sd3Var.f409814d = gVar.f295637a;
            sd3Var.f409815e = gVar.f295638b;
            sd3Var.f409816f = gVar.f295639c;
            LinkedList linkedList = new LinkedList();
            sd3Var.f409817g = linkedList;
            ht4 ht4Var = new ht4();
            ht4Var.f401034d = "package_type";
            zj6 zj6Var = new zj6();
            zj6Var.f416068f = "wechat_android";
            ht4Var.f401035e = zj6Var;
            linkedList.add(ht4Var);
            LinkedList linkedList2 = sd3Var.f409817g;
            ht4 ht4Var2 = new ht4();
            ht4Var2.f401034d = "uin";
            zj6 zj6Var2 = new zj6();
            zj6Var2.f416070h = Long.parseLong(j1.b().j());
            ht4Var2.f401035e = zj6Var2;
            linkedList2.add(ht4Var2);
            LinkedList linkedList3 = sd3Var.f409817g;
            ht4 ht4Var3 = new ht4();
            ht4Var3.f401034d = "client_version";
            zj6 zj6Var3 = new zj6();
            zj6Var3.f416070h = z.f182623h;
            ht4Var3.f401035e = zj6Var3;
            linkedList3.add(ht4Var3);
            LinkedList linkedList4 = sd3Var.f409817g;
            ht4 ht4Var4 = new ht4();
            ht4Var4.f401034d = TPDownloadProxyEnum.USER_OS_VERSION;
            zj6 zj6Var4 = new zj6();
            zj6Var4.f416068f = String.valueOf(Build.VERSION.SDK_INT);
            ht4Var4.f401035e = zj6Var4;
            linkedList4.add(ht4Var4);
            LinkedList linkedList5 = sd3Var.f409817g;
            ht4 ht4Var5 = new ht4();
            ht4Var5.f401034d = TPDownloadProxyEnum.USER_DEVICE_MODEL;
            zj6 zj6Var5 = new zj6();
            zj6Var5.f416068f = String.valueOf(lf.f366622c);
            ht4Var5.f401035e = zj6Var5;
            linkedList5.add(ht4Var5);
            String strC = w4.c(a3.f181960a);
            int i16 = Objects.equals(strC, "2G") ? 1 : Objects.equals(strC, "3G") ? 2 : Objects.equals(strC, "4G") ? 3 : Objects.equals(strC, "WIFI") ? 4 : 0;
            LinkedList linkedList6 = sd3Var.f409817g;
            ht4 ht4Var6 = new ht4();
            ht4Var6.f401034d = TPDownloadProxyEnum.USER_NETWORK_TYPE;
            zj6 zj6Var6 = new zj6();
            zj6Var6.f416070h = i16;
            ht4Var6.f401035e = zj6Var6;
            linkedList6.add(ht4Var6);
            teVar.f410697d.add(sd3Var);
            it = it5;
        }
        ueVar.f411557e = teVar;
        m35 m35Var = new m35();
        LinkedList linkedList7 = new LinkedList();
        m35Var.f404635d = linkedList7;
        ht4 ht4Var7 = new ht4();
        ht4Var7.f401034d = "package_type";
        zj6 zj6Var7 = new zj6();
        zj6Var7.f416068f = "wechat_android";
        ht4Var7.f401035e = zj6Var7;
        linkedList7.add(ht4Var7);
        LinkedList linkedList8 = m35Var.f404635d;
        ht4 ht4Var8 = new ht4();
        ht4Var8.f401034d = "uin";
        zj6 zj6Var8 = new zj6();
        zj6Var8.f416070h = Long.parseLong(j1.b().j());
        ht4Var8.f401035e = zj6Var8;
        linkedList8.add(ht4Var8);
        LinkedList linkedList9 = m35Var.f404635d;
        ht4 ht4Var9 = new ht4();
        ht4Var9.f401034d = "client_version";
        zj6 zj6Var9 = new zj6();
        zj6Var9.f416070h = z.f182623h;
        ht4Var9.f401035e = zj6Var9;
        linkedList9.add(ht4Var9);
        LinkedList linkedList10 = m35Var.f404635d;
        ht4 ht4Var10 = new ht4();
        ht4Var10.f401034d = TPDownloadProxyEnum.USER_OS_VERSION;
        zj6 zj6Var10 = new zj6();
        zj6Var10.f416068f = String.valueOf(Build.VERSION.SDK_INT);
        ht4Var10.f401035e = zj6Var10;
        linkedList10.add(ht4Var10);
        LinkedList linkedList11 = m35Var.f404635d;
        ht4 ht4Var11 = new ht4();
        ht4Var11.f401034d = TPDownloadProxyEnum.USER_DEVICE_MODEL;
        zj6 zj6Var11 = new zj6();
        zj6Var11.f416068f = String.valueOf(lf.f366622c);
        ht4Var11.f401035e = zj6Var11;
        linkedList11.add(ht4Var11);
        String strC2 = w4.c(a3.f181960a);
        int i17 = Objects.equals(strC2, "2G") ? 1 : Objects.equals(strC2, "3G") ? 2 : Objects.equals(strC2, "4G") ? 3 : Objects.equals(strC2, "WIFI") ? 4 : 0;
        LinkedList linkedList12 = m35Var.f404635d;
        ht4 ht4Var12 = new ht4();
        ht4Var12.f401034d = TPDownloadProxyEnum.USER_NETWORK_TYPE;
        zj6 zj6Var12 = new zj6();
        zj6Var12.f416070h = i17;
        ht4Var12.f401035e = zj6Var12;
        linkedList12.add(ht4Var12);
        Integer numValueOf = Integer.valueOf(TimeZone.getDefault().getOffset(System.currentTimeMillis()) / 1000);
        LinkedList linkedList13 = m35Var.f404635d;
        ht4 ht4Var13 = new ht4();
        ht4Var13.f401034d = "time_zone";
        zj6 zj6Var13 = new zj6();
        zj6Var13.f416068f = numValueOf.toString();
        ht4Var13.f401035e = zj6Var13;
        linkedList13.add(ht4Var13);
        LinkedList linkedList14 = m35Var.f404635d;
        ht4 ht4Var14 = new ht4();
        ht4Var14.f401034d = "oversea";
        zj6 zj6Var14 = new zj6();
        zj6Var14.f416066d = b2.X() ? 1L : 0L;
        ht4Var14.f401035e = zj6Var14;
        linkedList14.add(ht4Var14);
        LinkedList linkedList15 = m35Var.f404635d;
        ht4 ht4Var15 = new ht4();
        ht4Var15.f401034d = "gp";
        zj6 zj6Var15 = new zj6();
        zj6Var15.f416066d = a0.c() ? 1L : 0L;
        ht4Var15.f401035e = zj6Var15;
        linkedList15.add(ht4Var15);
        x1 x1VarMa = ((pb0.a3) n0.c(pb0.a3.class)).Ma();
        int i18 = x1VarMa.r().field_is_reg == 2 ? 2 : x1VarMa.r().field_is_reg == 1 ? 1 : 0;
        LinkedList linkedList16 = m35Var.f404635d;
        ht4 ht4Var16 = new ht4();
        ht4Var16.f401034d = "pay_reg_flag";
        zj6 zj6Var16 = new zj6();
        zj6Var16.f416066d = i18;
        ht4Var16.f401035e = zj6Var16;
        linkedList16.add(ht4Var16);
        LinkedList linkedList17 = m35Var.f404635d;
        ht4 ht4Var17 = new ht4();
        ht4Var17.f401034d = "pay_card_flag";
        zj6 zj6Var17 = new zj6();
        zj6Var17.f416066d = x1VarMa.r().field_isDomesticUser ? 2L : 1L;
        ht4Var17.f401035e = zj6Var17;
        linkedList17.add(ht4Var17);
        ArrayList arrayListX0 = ((pb0.a3) n0.c(pb0.a3.class)).sa().x0();
        int i19 = (arrayListX0 == null || arrayListX0.size() <= 0) ? 0 : 1;
        LinkedList linkedList18 = m35Var.f404635d;
        ht4 ht4Var18 = new ht4();
        ht4Var18.f401034d = "pay_had_card_flag";
        zj6 zj6Var18 = new zj6();
        zj6Var18.f416066d = i19;
        ht4Var18.f401035e = zj6Var18;
        linkedList18.add(ht4Var18);
        double[] dArr = {0.0d};
        double[] dArr2 = {0.0d};
        if (n0.h(o20.g.class)) {
            ((n20.e) ((o20.g) n0.c(o20.g.class))).getClass();
            p pVarD = p.d();
            if (pVarD == null || !pVarD.f()) {
                m2.e("MicroMsg.WxPay.NetSceneGetPayLiteAppResource", "isGetWgs84LocationIn10Minutes false", null);
            } else {
                pVarD.e(new a(this, dArr2, dArr));
            }
        }
        LinkedList linkedList19 = m35Var.f404635d;
        ht4 ht4Var19 = new ht4();
        ht4Var19.f401034d = "cred_info_type";
        zj6 zj6Var19 = new zj6();
        zj6Var19.f416068f = String.format(Locale.CHINA, "%d", Integer.valueOf(x1VarMa.r().field_cre_type));
        ht4Var19.f401035e = zj6Var19;
        linkedList19.add(ht4Var19);
        LinkedList linkedList20 = m35Var.f404635d;
        ht4 ht4Var20 = new ht4();
        ht4Var20.f401034d = "cred_info_name";
        zj6 zj6Var20 = new zj6();
        zj6Var20.f416068f = x1VarMa.r().field_cre_name;
        ht4Var20.f401035e = zj6Var20;
        linkedList20.add(ht4Var20);
        ueVar.f411558f = m35Var;
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(s sVar, u0 u0Var) {
        this.f302206d = u0Var;
        return dispatch(sVar, this.f302207e, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 4570;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, v0 v0Var, byte[] bArr) {
        ve veVar = (ve) ((o) v0Var).f66621b.f66604a;
        e eVar = this.f302208f;
        if (i17 == 0 && i18 == 0) {
            m2.j("MicroMsg.WxPay.NetSceneGetPayLiteAppResource", "pay BatchGetResourceDescriptionResp: %s", veVar);
            kf kfVar = veVar.f412430d;
            kf kfVar2 = veVar.f412431e;
            if (eVar != null) {
                eVar.b(kfVar, kfVar2);
            }
        } else if (eVar != null) {
            eVar.a(i17, i18, str);
        }
        u0 u0Var = this.f302206d;
        if (u0Var != null) {
            u0Var.onSceneEnd(i17, i18, str, this);
        }
    }
}
