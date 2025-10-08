package xd3;

import android.content.Context;
import android.text.TextUtils;
import com.tencent.mm.R;
import com.tencent.mm.plugin.order.model.MallTransactionObject;
import com.tencent.mm.plugin.wallet_core.utils.y1;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.base.preference.PreferenceSmallCategory;
import com.tencent.mm.wallet_core.ui.r1;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes10.dex */
public class n implements ud3.f {
    @Override // ud3.f
    public List a(Context context, com.tencent.mm.ui.base.preference.r rVar, MallTransactionObject mallTransactionObject) {
        String str;
        boolean z16;
        ArrayList arrayList = new ArrayList();
        boolean z17 = mallTransactionObject.f143981f == 2;
        if (!x8.K0(mallTransactionObject.E) && !x8.K0(mallTransactionObject.F)) {
            p pVar = new p(context);
            pVar.N = mallTransactionObject.F;
            pVar.M = mallTransactionObject.E;
            pVar.L = new l(this, mallTransactionObject, context);
            arrayList.add(pVar);
            arrayList.add(new PreferenceSmallCategory(context, null));
        }
        m2.j("MicroMsg.FetchOrderPrefFactory", "getOrderPrefList() chargeFee is " + mallTransactionObject.V + " and fetchTotalFee is " + mallTransactionObject.f143993q1, null);
        boolean zIsEmpty = TextUtils.isEmpty(mallTransactionObject.V);
        int i16 = R.string.ksb;
        if (zIsEmpty) {
            w wVar = new w(context);
            wVar.M = r1.n(mallTransactionObject.f143992q, mallTransactionObject.B);
            if (z17) {
                i16 = R.string.krx;
            }
            wVar.S(context.getString(i16));
            if (!x8.K0(mallTransactionObject.f143994r)) {
                try {
                    wVar.L = y1.b(mallTransactionObject.f143994r, true);
                } catch (Exception unused) {
                    wVar.L = -1;
                }
            }
            arrayList.add(wVar);
            double d16 = mallTransactionObject.f143992q;
            double d17 = mallTransactionObject.f143978J;
            if (d16 == d17 || d17 <= 0.0d) {
                str = "MicroMsg.FetchOrderPrefFactory";
                z16 = false;
            } else {
                v vVar = new v(context);
                vVar.L = false;
                vVar.M = true;
                arrayList.add(vVar);
                s sVar = new s(context);
                sVar.T(r1.n(mallTransactionObject.f143978J, mallTransactionObject.B));
                sVar.R(R.string.ksl);
                arrayList.add(sVar);
                if (x8.K0(mallTransactionObject.I)) {
                    str = "MicroMsg.FetchOrderPrefFactory";
                } else {
                    u uVar = new u(context);
                    uVar.R(R.string.ks7);
                    uVar.L = rVar;
                    String[] strArrSplit = mallTransactionObject.I.split("\n");
                    if (strArrSplit.length == 1) {
                        uVar.M = strArrSplit[0];
                        str = "MicroMsg.FetchOrderPrefFactory";
                    } else {
                        str = "MicroMsg.FetchOrderPrefFactory";
                        uVar.M = context.getString(R.string.ks9, Integer.valueOf(strArrSplit.length), r1.n(mallTransactionObject.f143978J - mallTransactionObject.f143992q, mallTransactionObject.B));
                        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.MIDDLE;
                        uVar.N = strArrSplit;
                        uVar.P = truncateAt;
                        uVar.Q = true;
                    }
                    arrayList.add(uVar);
                }
                z16 = true;
            }
            v vVar2 = new v(context);
            vVar2.L = z16;
            vVar2.M = true;
            arrayList.add(vVar2);
        } else {
            w wVar2 = new w(context);
            wVar2.M = r1.n(mallTransactionObject.f143993q1, mallTransactionObject.B);
            wVar2.S(context.getString(R.string.kry));
            if (!x8.K0(mallTransactionObject.f143995r1)) {
                try {
                    wVar2.L = y1.b(mallTransactionObject.f143995r1, true);
                } catch (Exception unused2) {
                    wVar2.L = -1;
                }
            }
            arrayList.add(wVar2);
            v vVar3 = new v(context);
            vVar3.L = false;
            vVar3.M = true;
            arrayList.add(vVar3);
            s sVar2 = new s(context);
            sVar2.R(R.string.ksb);
            sVar2.T(r1.n(mallTransactionObject.f143992q, mallTransactionObject.B));
            arrayList.add(sVar2);
            s sVar3 = new s(context);
            sVar3.R(R.string.krz);
            sVar3.T(mallTransactionObject.V);
            arrayList.add(sVar3);
            str = "MicroMsg.FetchOrderPrefFactory";
        }
        if (!x8.K0(mallTransactionObject.f143987n)) {
            if (z17) {
                s sVar4 = new s(context);
                sVar4.R(R.string.ksh);
                sVar4.T(mallTransactionObject.f143987n);
                arrayList.add(sVar4);
            } else {
                s sVar5 = new s(context);
                sVar5.R(R.string.ks5);
                if (x8.K0(mallTransactionObject.f143988o)) {
                    sVar5.T(mallTransactionObject.f143987n);
                } else {
                    String string = context.getString(R.string.f49312ks0);
                    String str2 = mallTransactionObject.f143987n + " " + string;
                    int length = mallTransactionObject.f143987n.length() + 1;
                    int length2 = mallTransactionObject.f143987n.length() + 1 + string.length();
                    m mVar = new m(this, mallTransactionObject, sVar5, rVar);
                    sVar5.L = str2;
                    sVar5.N = true;
                    sVar5.P = length;
                    sVar5.Q = length2;
                    sVar5.R = mVar;
                }
                arrayList.add(sVar5);
            }
        }
        if (!x8.K0(mallTransactionObject.f143986m)) {
            s sVar6 = new s(context);
            sVar6.R(R.string.ksk);
            sVar6.T(mallTransactionObject.f143986m);
            arrayList.add(sVar6);
        }
        if (!x8.K0(mallTransactionObject.f143998t)) {
            s sVar7 = new s(context);
            sVar7.R(R.string.f49317kt0);
            sVar7.T(mallTransactionObject.f143998t);
            if (!x8.K0(mallTransactionObject.f144000u)) {
                try {
                    sVar7.M = y1.b(mallTransactionObject.f144000u, true);
                } catch (Exception unused3) {
                    sVar7.M = Integer.MAX_VALUE;
                }
            }
            arrayList.add(sVar7);
        }
        s sVar8 = new s(context);
        sVar8.R(R.string.kse);
        sVar8.T(r1.p(mallTransactionObject.f144001v));
        arrayList.add(sVar8);
        if (mallTransactionObject.R > 0) {
            s sVar9 = new s(context);
            sVar9.R(R.string.ksc);
            sVar9.T(r1.p(mallTransactionObject.R));
            arrayList.add(sVar9);
        } else if (mallTransactionObject.Q > 0) {
            s sVar10 = new s(context);
            sVar10.R(R.string.ksf);
            sVar10.T(r1.p(mallTransactionObject.Q));
            arrayList.add(sVar10);
        } else {
            m2.e(str, "hy: is fetch but no arrive time or fetch time", null);
        }
        if (!x8.K0(mallTransactionObject.f144007z)) {
            s sVar11 = new s(context);
            sVar11.R(R.string.ksd);
            String str3 = mallTransactionObject.f144007z;
            if (!x8.K0(mallTransactionObject.A)) {
                str3 = str3 + "(" + mallTransactionObject.A + ")";
            }
            sVar11.T(str3);
            arrayList.add(sVar11);
        }
        if (!x8.K0(mallTransactionObject.f144005y)) {
            s sVar12 = new s(context);
            sVar12.R(R.string.ksg);
            sVar12.T(mallTransactionObject.f144005y);
            arrayList.add(sVar12);
        }
        if (x8.K0(mallTransactionObject.N) && x8.K0(mallTransactionObject.C) && x8.K0(mallTransactionObject.D)) {
            v vVar4 = new v(context);
            vVar4.L = true;
            vVar4.N = false;
            arrayList.add(vVar4);
        } else {
            v vVar5 = new v(context);
            vVar5.L = true;
            arrayList.add(vVar5);
            arrayList.add(ud3.g.a(context, mallTransactionObject));
        }
        return arrayList;
    }
}
