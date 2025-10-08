package m40;

import android.os.Build;
import com.tencent.mm.modelbase.l;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.o;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.network.l0;
import com.tencent.mm.network.s;
import com.tencent.mm.network.v0;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.w4;
import com.tencent.mm.sdk.platformtools.z;
import com.tencent.thumbplayer.core.downloadproxy.api.TPDownloadProxyEnum;
import java.util.LinkedList;
import java.util.Objects;
import l40.f;
import rg0.j1;
import tq4.lf;
import tq4.qg;
import wq4.ht4;
import wq4.nf5;
import wq4.sd3;
import wq4.td3;
import wq4.ud3;
import wq4.zj6;

/* loaded from: classes4.dex */
public class c extends n1 implements l0 {

    /* renamed from: d, reason: collision with root package name */
    public u0 f302209d;

    /* renamed from: e, reason: collision with root package name */
    public final o f302210e;

    /* renamed from: f, reason: collision with root package name */
    public final f f302211f;

    public c(String str, String str2, LinkedList linkedList, f fVar) {
        this.f302211f = fVar;
        l lVar = new l();
        lVar.f66574a = new td3();
        lVar.f66575b = new ud3();
        lVar.f66576c = "/cgi-bin/mmpay-bin/ops/get_liteapp_resource_description";
        lVar.f66577d = 4873;
        int i16 = 2;
        lVar.f66588o = 2;
        o oVarA = lVar.a();
        this.f302210e = oVarA;
        td3 td3Var = (td3) oVarA.f66620a.f66594a;
        td3Var.BaseRequest = qg.a(oVarA.getReqObj());
        sd3 sd3Var = new sd3();
        sd3Var.f409814d = str;
        sd3Var.f409815e = str2;
        sd3Var.f409816f = linkedList;
        LinkedList linkedList2 = new LinkedList();
        sd3Var.f409817g = linkedList2;
        ht4 ht4Var = new ht4();
        ht4Var.f401034d = "package_type";
        zj6 zj6Var = new zj6();
        zj6Var.f416068f = "wechat_android";
        ht4Var.f401035e = zj6Var;
        linkedList2.add(ht4Var);
        LinkedList linkedList3 = sd3Var.f409817g;
        ht4 ht4Var2 = new ht4();
        ht4Var2.f401034d = "uin";
        zj6 zj6Var2 = new zj6();
        zj6Var2.f416070h = Long.parseLong(j1.b().j());
        ht4Var2.f401035e = zj6Var2;
        linkedList3.add(ht4Var2);
        LinkedList linkedList4 = sd3Var.f409817g;
        ht4 ht4Var3 = new ht4();
        ht4Var3.f401034d = "client_version";
        zj6 zj6Var3 = new zj6();
        zj6Var3.f416070h = z.f182623h;
        ht4Var3.f401035e = zj6Var3;
        linkedList4.add(ht4Var3);
        LinkedList linkedList5 = sd3Var.f409817g;
        ht4 ht4Var4 = new ht4();
        ht4Var4.f401034d = TPDownloadProxyEnum.USER_OS_VERSION;
        zj6 zj6Var4 = new zj6();
        zj6Var4.f416068f = String.valueOf(Build.VERSION.SDK_INT);
        ht4Var4.f401035e = zj6Var4;
        linkedList5.add(ht4Var4);
        LinkedList linkedList6 = sd3Var.f409817g;
        ht4 ht4Var5 = new ht4();
        ht4Var5.f401034d = TPDownloadProxyEnum.USER_DEVICE_MODEL;
        zj6 zj6Var5 = new zj6();
        zj6Var5.f416068f = String.valueOf(lf.f366622c);
        ht4Var5.f401035e = zj6Var5;
        linkedList6.add(ht4Var5);
        String strC = w4.c(a3.f181960a);
        if (Objects.equals(strC, "2G")) {
            i16 = 1;
        } else if (!Objects.equals(strC, "3G")) {
            i16 = Objects.equals(strC, "4G") ? 3 : Objects.equals(strC, "WIFI") ? 4 : 0;
        }
        LinkedList linkedList7 = sd3Var.f409817g;
        ht4 ht4Var6 = new ht4();
        ht4Var6.f401034d = TPDownloadProxyEnum.USER_NETWORK_TYPE;
        zj6 zj6Var6 = new zj6();
        zj6Var6.f416070h = i16;
        ht4Var6.f401035e = zj6Var6;
        linkedList7.add(ht4Var6);
        td3Var.f410687e = sd3Var;
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(s sVar, u0 u0Var) {
        this.f302209d = u0Var;
        return dispatch(sVar, this.f302210e, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 4873;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, v0 v0Var, byte[] bArr) {
        ud3 ud3Var = (ud3) ((o) v0Var).f66621b.f66604a;
        f fVar = this.f302211f;
        if (i17 == 0 && i18 == 0) {
            m2.j("MicroMsg.WxPay.NetSceneGetPayLiteAppResource", "pay GetResourceDescriptionResp: %s", ud3Var);
            nf5 nf5Var = ud3Var.f411548d;
            if (fVar != null) {
                fVar.b(nf5Var);
            }
        } else if (fVar != null) {
            fVar.a(i17, i18, str);
        }
        u0 u0Var = this.f302209d;
        if (u0Var != null) {
            u0Var.onSceneEnd(i17, i18, str, this);
        }
    }
}
