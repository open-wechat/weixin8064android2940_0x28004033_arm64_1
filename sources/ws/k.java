package ws;

import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.a3;
import kotlin.jvm.internal.o;
import xn4.v;

/* loaded from: classes7.dex */
public final class k extends us.a {
    @Override // qs.e
    public boolean a(g73.f simpleMsgInfo, xn4.h recordDataItem) {
        String strM;
        v vVar;
        v vVar2;
        String strK;
        String strM2;
        v vVar3;
        v vVar4;
        o.g(simpleMsgInfo, "simpleMsgInfo");
        o.g(recordDataItem, "recordDataItem");
        qn4.c cVar = new qn4.c();
        cVar.fromXml(simpleMsgInfo.getString(simpleMsgInfo.f236587d + 13));
        bn4.b bVarM = cVar.m();
        boolean z16 = false;
        if (bVarM != null && (vVar4 = (v) bVarM.getCustom(bVarM.f17155e + 37)) != null && vVar4.p() == 1) {
            z16 = true;
        }
        String str = "";
        int i16 = recordDataItem.f329097d;
        if (z16) {
            StringBuilder sb6 = new StringBuilder();
            sb6.append(a3.f181960a.getString(R.string.mje));
            bn4.b bVarM2 = cVar.m();
            if (bVarM2 == null || (vVar3 = (v) bVarM2.getCustom(bVarM2.f17155e + 37)) == null || (strM2 = vVar3.m()) == null) {
                strM2 = "";
            }
            sb6.append(strM2);
            recordDataItem.set(i16 + 0, sb6.toString());
        } else {
            bn4.b bVarM3 = cVar.m();
            if (bVarM3 == null || (vVar = (v) bVarM3.getCustom(bVarM3.f17155e + 37)) == null || (strM = vVar.m()) == null) {
                strM = "";
            }
            recordDataItem.set(i16 + 0, strM);
        }
        bn4.b bVarM4 = cVar.m();
        if (bVarM4 != null && (vVar2 = (v) bVarM4.getCustom(bVarM4.f17155e + 37)) != null && (strK = vVar2.k()) != null) {
            str = strK;
        }
        recordDataItem.set(i16 + 1, str);
        recordDataItem.set(i16 + 2, 27);
        bn4.b bVarM5 = cVar.m();
        recordDataItem.D0(bVarM5 != null ? (v) bVarM5.getCustom(bVarM5.f17155e + 37) : null);
        return true;
    }
}
