package kf4;

import com.tencent.mm.R;
import com.tencent.mm.modelbase.l;
import com.tencent.mm.modelbase.o;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.network.s;
import com.tencent.mm.network.v0;
import com.tencent.mm.plugin.wallet_core.model.Orders;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.wallet_core.model.d1;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import wq4.ak6;
import wq4.ct5;
import wq4.hu4;
import wq4.iu4;
import wq4.lu4;
import wq4.su4;
import wq4.tu4;
import wq4.wu4;

/* loaded from: classes10.dex */
public class c extends d1 {

    /* renamed from: d, reason: collision with root package name */
    public u0 f289121d;

    /* renamed from: e, reason: collision with root package name */
    public final o f289122e;

    /* renamed from: f, reason: collision with root package name */
    public Orders f289123f;

    /* renamed from: g, reason: collision with root package name */
    public int f289124g = 0;

    public c(String str, String str2, String str3, String str4, String str5, String str6, String str7) {
        l lVar = new l();
        lVar.f66574a = new su4();
        lVar.f66575b = new tu4();
        lVar.f66576c = "/cgi-bin/mmpay-bin/payibgjsgettransaction";
        lVar.f66577d = 1565;
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        o oVarA = lVar.a();
        this.f289122e = oVarA;
        su4 su4Var = (su4) oVarA.f66620a.f66594a;
        su4Var.f410183d = str;
        su4Var.f410186g = str4;
        su4Var.f410184e = str2;
        su4Var.f410187h = str5;
        su4Var.f410188i = str6;
        su4Var.f410185f = str3;
        su4Var.f410189m = str7;
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(s sVar, u0 u0Var) {
        this.f289121d = u0Var;
        return dispatch(sVar, this.f289122e, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 1565;
    }

    @Override // com.tencent.mm.wallet_core.model.d1
    public void onGYNetEnd(int i16, int i17, int i18, String str, v0 v0Var, byte[] bArr, long j16) {
        m2.j("MicroMsg.NetSceneIbgGetTransaction", "hy: get h5 transaction: errType: %d, errCode: %d, errMsg: %s", Integer.valueOf(i17), Integer.valueOf(i18), str);
        tu4 tu4Var = (tu4) ((o) v0Var).f66621b.f66604a;
        if (i18 == 0 && i17 == 0) {
            i18 = tu4Var.f411063d;
            str = tu4Var.f411064e;
        }
        m2.j("MicroMsg.NetSceneIbgGetTransaction", "resp.IsUseNewPage: %s", Integer.valueOf(tu4Var.f411068i));
        this.f289124g = tu4Var.f411068i;
        Orders orders = new Orders();
        this.f289123f = orders;
        orders.f169647i = 1;
        if (tu4Var.f411065f == null) {
            m2.e("MicroMsg.NetSceneIbgGetTransaction", "hy: info not valid", null);
        } else {
            orders.X = tu4Var.f411070n;
            orders.Z = new ArrayList();
            Iterator it = tu4Var.f411069m.iterator();
            while (it.hasNext()) {
                ct5 ct5Var = (ct5) it.next();
                Orders.ShowInfo showInfo = new Orders.ShowInfo();
                showInfo.f169775d = ct5Var.f396766d;
                showInfo.f169776e = ct5Var.f396767e;
                showInfo.f169777f = ct5Var.f396769g;
                showInfo.f169778g = ct5Var.f396770h;
                ak6 ak6Var = ct5Var.f396768f;
                if (ak6Var != null) {
                    showInfo.f169779h = ak6Var.f394853d;
                    showInfo.f169780i = ak6Var.f394854e;
                    showInfo.f169781m = ak6Var.f394855f;
                    showInfo.f169782n = ak6Var.f394856g;
                    showInfo.f169783o = ak6Var.f394857h;
                }
                this.f289123f.Z.add(showInfo);
            }
            this.f289123f.f169646h = tu4Var.f411065f.f413732g;
            Orders.Commodity commodity = new Orders.Commodity();
            wu4 wu4Var = tu4Var.f411065f;
            commodity.f169684r = wu4Var.f413735m;
            commodity.f169677h = wu4Var.f413737o;
            commodity.f169679m = wu4Var.f413732g / 100.0d;
            commodity.f169681o = String.valueOf(wu4Var.f413736n);
            wu4 wu4Var2 = tu4Var.f411065f;
            commodity.f169682p = wu4Var2.f413738p;
            commodity.f169685s = wu4Var2.f413730e;
            commodity.f169683q = wu4Var2.f413729d;
            commodity.f169686t = wu4Var2.f413733h;
            commodity.f169676g = wu4Var2.f413734i;
            commodity.f169680n = wu4Var2.f413739q / 100.0d;
            iu4 iu4Var = tu4Var.f411066g;
            if (iu4Var != null) {
                String str2 = iu4Var.f401882h;
                commodity.f169687u = str2;
                Orders.Promotions promotions = new Orders.Promotions();
                String str3 = iu4Var.f401881g;
                promotions.f169743f = str3;
                promotions.f169746i = str2;
                commodity.f169688v = str2;
                promotions.f169742e = iu4Var.f401883i;
                commodity.f169692z = iu4Var.f401879e;
                promotions.f169741d = 0;
                if (!x8.K0(str3)) {
                    commodity.H.add(promotions);
                    commodity.I = true;
                }
                this.f289123f.A = tu4Var.f411066g.f401879e;
            } else {
                m2.j("MicroMsg.NetSceneIbgGetTransaction", "hy: no biz info", null);
                this.f289123f.A = 0;
            }
            LinkedList linkedList = tu4Var.f411065f.f413740r;
            if (linkedList != null && linkedList.size() > 0) {
                commodity.A = new ArrayList();
                Iterator it5 = tu4Var.f411065f.f413740r.iterator();
                while (it5.hasNext()) {
                    lu4 lu4Var = (lu4) it5.next();
                    Orders.DiscountInfo discountInfo = new Orders.DiscountInfo();
                    discountInfo.f169711e = lu4Var.f404416d;
                    commodity.A.add(discountInfo);
                }
            }
            LinkedList linkedList2 = tu4Var.f411067h;
            if (linkedList2 != null && linkedList2.size() > 0) {
                Iterator it6 = linkedList2.iterator();
                while (it6.hasNext()) {
                    hu4 hu4Var = (hu4) it6.next();
                    Orders.Promotions promotions2 = new Orders.Promotions();
                    promotions2.f169741d = 1;
                    promotions2.f169745h = hu4Var.f401057d;
                    promotions2.f169743f = hu4Var.f401058e;
                    promotions2.f169742e = hu4Var.f401059f;
                    promotions2.f169744g = hu4Var.f401060g;
                    promotions2.f169748n = x8.O(hu4Var.f401063m, 0);
                    promotions2.f169747m = hu4Var.f401064n;
                    promotions2.f169749o = hu4Var.f401065o;
                    promotions2.f169750p = (int) hu4Var.f401066p;
                    promotions2.f169754t = hu4Var.f401067q;
                    promotions2.f169751q = (int) hu4Var.f401068r;
                    promotions2.f169752r = hu4Var.f401069s;
                    promotions2.f169753s = hu4Var.f401070t;
                    promotions2.f169755u = hu4Var.f401071u;
                    promotions2.f169756v = hu4Var.f401072v;
                    promotions2.f169757w = hu4Var.f401073w;
                    promotions2.f169758x = hu4Var.f401074x;
                    commodity.H.add(promotions2);
                }
            }
            this.f289123f.M = new ArrayList();
            this.f289123f.M.add(commodity);
            Orders orders2 = this.f289123f;
            orders2.C = tu4Var.f411065f.f413738p;
            m2.j("MicroMsg.NetSceneIbgGetTransaction", "formatOrders finish, mOrder.commoditys.size: %s, mOrder: %s", Integer.valueOf(orders2.M.size()), this.f289123f);
        }
        if (x8.K0(str)) {
            str = a3.f181960a.getString(R.string.kkk);
        }
        this.f289121d.onSceneEnd(i17, i18, str, this);
    }
}
