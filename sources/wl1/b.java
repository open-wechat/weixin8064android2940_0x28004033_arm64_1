package wl1;

import bv4.n0;
import com.tencent.mm.pluginsdk.model.app.l5;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.i8;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONObject;
import p53.t0;
import rn0.q;

/* loaded from: classes7.dex */
public class b implements c {
    @Override // wl1.c
    public List b(i8 i8Var) {
        String string = null;
        if (i8Var == null) {
            return null;
        }
        String strJ = i8Var.j();
        boolean z16 = x8.f182599a;
        q qVarU = strJ != null ? q.u(strJ) : null;
        if (qVarU == null) {
            m2.e("MicroMsg.AppMsgMsgHandler", "content is null", null);
            return null;
        }
        ArrayList arrayList = new ArrayList();
        int i16 = qVarU.f347435i;
        if (i16 == 2) {
            com.tencent.mm.pluginsdk.model.app.d dVarO0 = l5.aa().O0(qVarU.f347459o);
            if (dVarO0 != null) {
                c.a(arrayList, i8Var, dVarO0.field_fileFullPath, 30);
            }
            d(arrayList, i8Var, 31);
        } else if (i16 == 19 || i16 == 24) {
            try {
                e(arrayList, i16 == 24 ? 60 : 50, i8Var, qVarU.f347428g0, 1, new ArrayList());
            } catch (Exception e16) {
                m2.n("MicroMsg.AppMsgMsgHandler", e16, "Cannot parse record", new Object[0]);
            }
        } else if (i16 == 6) {
            com.tencent.mm.pluginsdk.model.app.d dVarO02 = l5.aa().O0(qVarU.f347459o);
            if (dVarO02 == null) {
                dVarO02 = l5.aa().R0(i8Var.getMsgId(), i8Var.V0());
            }
            if (dVarO02 != null) {
                try {
                    string = new JSONObject().put("t", qVarU.f347423f).toString();
                } catch (Exception unused) {
                }
                c.c(arrayList, i8Var, dVarO02.field_fileFullPath, 34, 0, string);
            }
            d(arrayList, i8Var, 35);
        } else if (i16 != 7) {
            d(arrayList, i8Var, 38);
        } else {
            com.tencent.mm.pluginsdk.model.app.d dVarO03 = l5.aa().O0(qVarU.f347459o);
            if (dVarO03 != null) {
                try {
                    string = new JSONObject().put("t", qVarU.f347423f).toString();
                } catch (Exception unused2) {
                }
                c.c(arrayList, i8Var, dVarO03.field_fileFullPath, 32, 0, string);
            }
            d(arrayList, i8Var, 33);
        }
        return arrayList;
    }

    public final void d(List list, i8 i8Var, int i16) {
        c.a(list, i8Var, ((y40.b) ((t0) n0.c(t0.class))).Pa(i8Var, i8Var.I0(), true), i16);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00e3  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00f6  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0105  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final int e(java.util.List r17, int r18, com.tencent.mm.storage.i8 r19, java.lang.String r20, int r21, java.util.ArrayList r22) throws org.json.JSONException, org.xml.sax.SAXException, java.io.IOException {
        /*
            Method dump skipped, instructions count: 268
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: wl1.b.e(java.util.List, int, com.tencent.mm.storage.i8, java.lang.String, int, java.util.ArrayList):int");
    }
}
