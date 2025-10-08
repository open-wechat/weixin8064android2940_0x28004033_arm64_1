package r60;

import bv4.m;
import bv4.n0;
import com.tencent.mm.modelimage.e0;
import com.tencent.mm.plugin.appbrand.openmaterial.model.MaterialModel;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.sdk.platformtools.y1;
import com.tencent.mm.sdk.platformtools.z;
import com.tencent.mm.storage.d3;
import com.tencent.mm.storage.i8;
import iw1.c0;
import java.util.ArrayList;
import kotlin.jvm.internal.o;
import nt0.g9;
import nt0.w1;
import oh5.l;
import p53.t0;
import rn0.q;
import v55.w;

/* loaded from: classes6.dex */
public final class g {

    /* renamed from: a */
    public static final g f342738a = new g();

    public final void a(ArrayList arrayList, MaterialModel materialModel, i8 i8Var, String str) {
        String str2;
        boolean zE4 = d3.E4(str);
        boolean z16 = i8Var.J0() == 1;
        String strS = z16 ? w1.s() : zE4 ? g9.s(i8Var.j()) : i8Var.V0();
        if (x8.K0(materialModel.f81227d)) {
            arrayList.add(new ta1.h("unsupported", null, null, 0, null, null, 0L, 0L, null, x41.g.CTRL_INDEX, null));
            return;
        }
        if (!o.b(materialModel.f81227d, "text/message")) {
            String mimeType = materialModel.f81227d;
            o.f(mimeType, "mimeType");
            String materialPath = materialModel.f81229f;
            o.f(materialPath, "materialPath");
            arrayList.add(new ta1.h(mimeType, null, materialPath, 0, null, strS == null ? "" : strS, i8Var.getCreateTime(), i8Var.getMsgId(), null, 282, null));
            return;
        }
        String mimeType2 = materialModel.f81227d;
        o.f(mimeType2, "mimeType");
        String strJ = i8Var.j();
        if (x8.K0(strS) || x8.K0(strJ)) {
            str2 = "";
        } else {
            if (!z16) {
                o.d(strS);
                int length = strS.length() + 2;
                o.d(strJ);
                if (length <= strJ.length()) {
                    strJ = strJ.substring(length);
                    o.f(strJ, "substring(...)");
                }
            } else if (strJ == null) {
                strJ = "";
            }
            str2 = strJ;
        }
        arrayList.add(new ta1.h(mimeType2, null, null, 0, str2, strS == null ? "" : strS, i8Var.getCreateTime(), i8Var.getMsgId(), null, 270, null));
    }

    public final MaterialModel b(i8 i8Var) {
        l lVarC = c(i8Var, false);
        if (lVarC != null) {
            return (MaterialModel) lVarC.f319907d;
        }
        return null;
    }

    public final l c(i8 i8Var, boolean z16) {
        boolean zBooleanValue;
        MaterialModel materialModelC;
        if (i8Var == null) {
            m2.j("MicroMsg.OpenMsgHelper", "covertMsgToMaterialModel fail, msgInfo is null", null);
            return null;
        }
        sy4.e eVar = (sy4.e) ((t60.i) n0.c(t60.i.class));
        eVar.getClass();
        if (com.tencent.mm.ui.chatting.gallery.n0.K(i8Var)) {
            e0 e0VarV = com.tencent.mm.ui.chatting.gallery.w1.v(i8Var);
            String strX = e0VarV == null ? null : com.tencent.mm.ui.chatting.gallery.w1.x(i8Var, e0VarV, false);
            if (x8.K0(strX)) {
                m2.s("MicroMsg.OpenMsgHelper", "covertMsgToMaterialModel fail, imagePath is null, return", null);
                return null;
            }
            if (y1.g(strX)) {
                o.d(strX);
                materialModelC = new MaterialModel("image/jpeg", "jpg", strX);
            } else {
                o.d(strX);
                materialModelC = MaterialModel.c(strX);
            }
            return new l(materialModelC, ta1.g.IMAGE);
        }
        if (com.tencent.mm.ui.chatting.gallery.n0.O(i8Var)) {
            m mVarC = n0.c(t0.class);
            o.f(mVarC, "getService(...)");
            String strG5 = t0.G5((t0) mVarC, i8Var, w.f378991s, i8Var.I0(), false, 8, null);
            if (x8.K0(strG5)) {
                m2.s("MicroMsg.OpenMsgHelper", "covertMsgToMaterialModel fail, videoPath is null, return", null);
                return null;
            }
            o.d(strG5);
            return new l(MaterialModel.a(strG5), z16 ? ta1.g.VIDEO : null);
        }
        boolean zQ2 = i8Var.q2();
        ta1.g gVar = ta1.g.ATTACH;
        if (zQ2) {
            h65.b bVarAa = eVar.aa(i8Var);
            if (bVarAa == null) {
                m2.s("MicroMsg.OpenMsgHelper", "covertMsgToMaterialModel fail, filePathAndExt is null, return", null);
                return null;
            }
            String str = (String) bVarAa.a(0);
            String str2 = (String) bVarAa.a(1);
            if (!x8.K0(str2)) {
                return new l(MaterialModel.b(str, str2), z16 ? gVar : null);
            }
            m2.s("MicroMsg.OpenMsgHelper", "covertMsgToMaterialModel fail, fileExt is null", null);
            return null;
        }
        if (i8Var.a3()) {
            return new l(new MaterialModel("text/message", "text/message", ""), z16 ? gVar : null);
        }
        if (i8Var.n2()) {
            String str3 = z.f182616a;
            Boolean bool = f.f342737b;
            if (bool != null) {
                zBooleanValue = bool.booleanValue();
            } else {
                f.f342737b = Boolean.valueOf(((oy1.e) ((iw1.e0) n0.c(iw1.e0.class))).sa(c0.clicfg_android_wxa_material_open_msg_webview, 0) == 1);
                m2.j("MicroMsg.OpenMsgABTest", "enableWebViewOpenABTest:" + f.f342737b, null);
                Boolean bool2 = f.f342737b;
                o.d(bool2);
                zBooleanValue = bool2.booleanValue();
            }
            if (zBooleanValue) {
                String strJ = i8Var.j();
                if (d3.E4(i8Var.V0()) && i8Var.J0() == 0) {
                    strJ = g9.u(i8Var.j());
                }
                q qVarU = q.u(strJ);
                h65.b bVarC = (qVarU == null || qVarU.f347435i != 5) ? null : h65.j.c(Boolean.TRUE, qVarU.f347439j);
                if (bVarC != null) {
                    Object objA = bVarC.a(0);
                    o.f(objA, "$1(...)");
                    if (((Boolean) objA).booleanValue()) {
                        return new l(new MaterialModel("text/html", "html", (String) bVarC.a(1)), z16 ? ta1.g.WEB_VIEW : null);
                    }
                }
            }
        }
        m2.s("MicroMsg.OpenMsgHelper", "covertMsgToMaterialModel fail, msg:" + i8Var.getType() + " not support", null);
        return null;
    }
}
