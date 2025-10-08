package ws;

import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.a3;
import kotlin.jvm.internal.o;
import wk5.n0;
import xn4.t;
import xn4.v;

/* loaded from: classes7.dex */
public final class a extends us.a {
    @Override // qs.e
    public boolean a(g73.f simpleMsgInfo, xn4.h recordDataItem) {
        Object objM;
        String strK;
        dn4.k kVar;
        dn4.j jVarK;
        v vVarK;
        dn4.k kVar2;
        dn4.j jVarK2;
        dn4.k kVar3;
        dn4.j jVarK3;
        v vVarK2;
        String strM;
        dn4.k kVar4;
        dn4.j jVarK4;
        v vVarK3;
        String strM2;
        dn4.k kVar5;
        o.g(simpleMsgInfo, "simpleMsgInfo");
        o.g(recordDataItem, "recordDataItem");
        qn4.c cVar = new qn4.c();
        cVar.fromXml(simpleMsgInfo.getString(simpleMsgInfo.f236587d + 13));
        bn4.b bVarM = cVar.m();
        boolean z16 = false;
        int type = (bVarM == null || (kVar5 = (dn4.k) bVarM.getCustom(bVarM.f17155e + 67)) == null) ? 0 : kVar5.getType();
        String str = "";
        int i16 = recordDataItem.f329097d;
        if (type == 3 || type == 4 || type == 5) {
            recordDataItem.set(i16 + 2, 30);
            bn4.b bVarM2 = cVar.m();
            t tVarO = null;
            v vVarK4 = (bVarM2 == null || (kVar2 = (dn4.k) bVarM2.getCustom(bVarM2.f17155e + 67)) == null || (jVarK2 = kVar2.k()) == null) ? null : jVarK2.k();
            bn4.b bVarM3 = cVar.m();
            if (bVarM3 != null && (kVar = (dn4.k) bVarM3.getCustom(bVarM3.f17155e + 67)) != null && (jVarK = kVar.k()) != null && (vVarK = jVarK.k()) != null) {
                tVarO = vVarK.o();
            }
            if (vVarK4 != null && vVarK4.p() == 7) {
                z16 = true;
            }
            if (!z16 || tVarO == null) {
                if (vVarK4 == null || (objM = vVarK4.m()) == null) {
                    objM = "";
                }
                recordDataItem.set(i16 + 0, objM);
            } else if (n0.K(tVarO.k()) || (tVarO.m() & 1) == 1) {
                recordDataItem.set(i16 + 0, tVarO.o());
            } else {
                Object string = a3.f181960a.getString(R.string.o3n, tVarO.k(), tVarO.o());
                o.f(string, "getString(...)");
                recordDataItem.set(i16 + 0, string);
            }
            if (vVarK4 != null && (strK = vVarK4.k()) != null) {
                str = strK;
            }
            recordDataItem.set(i16 + 1, str);
            recordDataItem.D0(vVarK4);
        } else {
            recordDataItem.set(i16 + 2, 1);
            bn4.b bVarM4 = cVar.m();
            if (bVarM4 != null && (kVar4 = (dn4.k) bVarM4.getCustom(bVarM4.f17155e + 67)) != null && (jVarK4 = kVar4.k()) != null && (vVarK3 = jVarK4.k()) != null && (strM2 = vVarK3.m()) != null && (!n0.K(strM2))) {
                z16 = true;
            }
            if (z16) {
                StringBuilder sb6 = new StringBuilder();
                sb6.append(a3.j(R.string.f46561za));
                sb6.append(' ');
                bn4.b bVarM5 = cVar.m();
                if (bVarM5 != null && (kVar3 = (dn4.k) bVarM5.getCustom(bVarM5.f17155e + 67)) != null && (jVarK3 = kVar3.k()) != null && (vVarK2 = jVarK3.k()) != null && (strM = vVarK2.m()) != null) {
                    str = strM;
                }
                sb6.append(str);
                recordDataItem.set(i16 + 1, sb6.toString());
            } else {
                Object objJ = a3.j(R.string.f46561za);
                o.f(objJ, "getString(...)");
                recordDataItem.set(i16 + 1, objJ);
            }
        }
        return true;
    }
}
