package hp1;

import android.content.Context;
import com.tencent.mm.plugin.appbrand.launching.oc;
import java.util.Iterator;
import java.util.LinkedList;
import org.json.JSONObject;
import wq4.ca4;
import wq4.e85;
import wq4.ft3;
import wq4.yh5;

/* loaded from: classes10.dex */
public final class l6 {

    /* renamed from: a */
    public static final l6 f264005a = new l6();

    public static final void b(yh5 yh5Var, String str, Context context) {
        if (yh5Var == null || context == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.WalletCollectQrCodeUIHelp", "navigateToBusinessQRCodePageForPersonal: saveSuccJumpInfo or context is null", null);
            return;
        }
        ca4 ca4Var = yh5Var.f415202e;
        if ((ca4Var != null ? ca4Var.f396283h : null) == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.WalletCollectQrCodeUIHelp", "navigateToBusinessQRCodePageForPersonal: waapp_path is null", null);
            return;
        }
        StringBuilder sb6 = new StringBuilder("navigateToBusinessQRCodePageForPersonal - username: ");
        ca4 ca4Var2 = yh5Var.f415202e;
        sb6.append(ca4Var2 != null ? ca4Var2.f396282g : null);
        sb6.append(", path: ");
        ca4 ca4Var3 = yh5Var.f415202e;
        sb6.append(ca4Var3 != null ? ca4Var3.f396283h : null);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletCollectQrCodeUIHelp", sb6.toString(), null);
        j11.w0 w0Var = new j11.w0();
        ca4 ca4Var4 = yh5Var.f415202e;
        w0Var.f275950a = ca4Var4 != null ? ca4Var4.f396282g : null;
        w0Var.f275960f = ca4Var4 != null ? ca4Var4.f396283h : null;
        w0Var.f275967k = 1001;
        w0Var.f275965i = new f6(str);
        com.tencent.mm.plugin.appbrand.service.b5 b5Var = (com.tencent.mm.plugin.appbrand.service.b5) bv4.n0.c(com.tencent.mm.plugin.appbrand.service.b5.class);
        if (b5Var != null) {
            ((oc) b5Var).Ia(context, w0Var);
        }
    }

    public static final String c(ep1.a3 a3Var) {
        JSONObject jSONObject = new JSONObject();
        String str = a3Var != null ? a3Var.f222657i : null;
        if (str == null) {
            str = "";
        }
        jSONObject.put("key_collect_pay_url", str);
        jSONObject.put("key_collect_fee", a3Var != null ? Double.valueOf(a3Var.f222659k) : null);
        String str2 = a3Var != null ? a3Var.f222660l : null;
        if (str2 == null) {
            str2 = "";
        }
        jSONObject.put("key_collect_fee_type", str2);
        String str3 = a3Var != null ? a3Var.f222661m : null;
        if (str3 == null) {
            str3 = "";
        }
        jSONObject.put("key_collect_fee_desc", str3);
        jSONObject.put("key_collect_error_level", a3Var != null ? Integer.valueOf(a3Var.f222664p) : null);
        String str4 = a3Var != null ? a3Var.f222665q : null;
        if (str4 == null) {
            str4 = "";
        }
        jSONObject.put("key_collect_currenct_unit", str4);
        jSONObject.put("key_collect_desc_required", a3Var != null ? Boolean.valueOf(a3Var.f222663o) : null);
        String str5 = a3Var != null ? a3Var.f222662n : null;
        if (str5 == null) {
            str5 = "";
        }
        jSONObject.put("key_collect_fee_desc_placeholder", str5);
        String string = jSONObject.toString();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletCollectQrCodeUIHelp", "Parsed extra data: " + string, null);
        return string == null ? "" : string;
    }

    public final ft3 a(ep1.a3 a3Var) {
        e85 e85Var;
        Object next;
        e85 e85Var2;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletCollectQrCodeUIHelp", "getCurrentJumpInfo", null);
        if (a3Var != null && !a3Var.S) {
            e85 e85Var3 = a3Var.f222648a0;
            if (e85Var3 != null) {
                return e85Var3.f398032e;
            }
            return null;
        }
        Long lValueOf = a3Var != null ? Long.valueOf(a3Var.T) : null;
        LinkedList linkedList = (a3Var == null || (e85Var2 = a3Var.f222648a0) == null) ? null : e85Var2.f398033f;
        if (linkedList != null) {
            Iterator it = linkedList.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                if (lValueOf != null && ((ft3) next).f399362d == lValueOf.longValue()) {
                    break;
                }
            }
            ft3 ft3Var = (ft3) next;
            if (ft3Var != null) {
                return ft3Var;
            }
        }
        if (a3Var == null || (e85Var = a3Var.f222648a0) == null) {
            return null;
        }
        return e85Var.f398032e;
    }
}
