package df4;

import com.tencent.mm.plugin.wallet.wecoin.ui.WeCoinIncomeDetailView;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.LinkedList;
import wq4.ip1;
import wq4.j7;
import wq4.kw0;
import wq4.y11;

/* loaded from: classes6.dex */
public final class q extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ s f211040d;

    /* renamed from: e */
    public final /* synthetic */ WeCoinIncomeDetailView f211041e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q(s sVar, WeCoinIncomeDetailView weCoinIncomeDetailView) {
        super(1);
        this.f211040d = sVar;
        this.f211041e = weCoinIncomeDetailView;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // di5.l
    public Object invoke(Object obj) {
        ip1 ip1Var;
        kw0 kw0Var;
        LinkedList list;
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        StringBuilder sb6 = new StringBuilder("getIncomePageInfoRequest errorType: ");
        sb6.append(fVar != null ? Integer.valueOf(fVar.f66520a) : null);
        sb6.append(", errorCode: ");
        sb6.append(fVar != null ? Integer.valueOf(fVar.f66521b) : null);
        sb6.append(", errorMsg: ");
        sb6.append(fVar != null ? fVar.f66522c : null);
        m2.j("MicroMsg.WeCoinIncomeDetailViewModel", sb6.toString(), null);
        byte b16 = fVar != null && fVar.f66520a == 0;
        s sVar = this.f211040d;
        if (b16 == true && fVar.f66521b == 0) {
            y11 y11Var = (y11) fVar.f66523d;
            if (y11Var == null || (list = y11Var.getList(1)) == null) {
                ip1Var = null;
            } else {
                ArrayList arrayList = new ArrayList();
                for (Object obj2 : list) {
                    if ((((ip1) obj2).getInteger(0) == 4) != false) {
                        arrayList.add(obj2);
                    }
                }
                ip1Var = (ip1) ph5.n0.X(arrayList);
            }
            StringBuilder sb7 = new StringBuilder("cgiBack item:");
            sb7.append(ip1Var);
            sb7.append(", pending_income_balance:");
            sb7.append((ip1Var == null || (kw0Var = (kw0) ip1Var.getCustom(9)) == null) ? null : Long.valueOf(kw0Var.getLong(2)));
            m2.j("MicroMsg.WeCoinIncomeDetailViewModel", sb7.toString(), null);
            kw0 kw0Var2 = ip1Var != null ? (kw0) ip1Var.getCustom(9) : null;
            com.tencent.mm.protobuf.f fVar2 = fVar.f66523d;
            if (fVar2 == null || kw0Var2 == null) {
                sVar.f211053m.postValue(new a(3, -1, "", null, 8, null));
                this.f211040d.C3("", 9, 3, 3, "callback resp is null");
            } else {
                y11 y11Var2 = (y11) fVar2;
                ff4.h.k("MicroMsg.WeCoinIncomeDetailViewModel", y11Var2);
                sVar.B3(y11Var2.getBoolean(5), kw0Var2);
                j7 j7Var = (j7) y11Var2.getCustom(4);
                WeCoinIncomeDetailView weCoinIncomeDetailView = this.f211041e;
                weCoinIncomeDetailView.E = j7Var;
                weCoinIncomeDetailView.O6();
                sVar.C3("", 9, 3, 0, "");
            }
        } else {
            androidx.lifecycle.j0 j0Var = sVar.f211053m;
            int i16 = fVar != null ? fVar.f66520a : 0;
            int i17 = fVar != null ? fVar.f66521b : 0;
            String str = fVar != null ? fVar.f66522c : null;
            j0Var.postValue(new a(i16, i17, str == null ? "" : str, null, 8, null));
            s sVar2 = this.f211040d;
            int i18 = fVar != null ? fVar.f66521b : 0;
            String str2 = fVar != null ? fVar.f66522c : null;
            sVar2.C3("", 9, 3, i18, str2 == null ? "" : str2);
        }
        return oh5.f0.f319900a;
    }
}
