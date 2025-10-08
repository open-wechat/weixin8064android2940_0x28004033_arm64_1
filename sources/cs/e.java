package cs;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.Signature;
import com.tencent.mm.R;
import com.tencent.mm.pluginsdk.model.app.a5;
import com.tencent.mm.pluginsdk.model.app.k1;
import com.tencent.mm.pluginsdk.model.app.z4;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.k2;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import org.json.JSONException;
import tq4.lf;

@cv4.b
/* loaded from: classes9.dex */
public class e extends bv4.w implements ds.m0 {
    /* JADX WARN: Removed duplicated region for block: B:76:0x0044  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.String aa(java.lang.String r13, java.lang.String r14) {
        /*
            Method dump skipped, instructions count: 308
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: cs.e.aa(java.lang.String, java.lang.String):java.lang.String");
    }

    public String da(Context context, String str, String str2) {
        if (str == null || str.length() == 0 || str2 == null || str2.length() == 0) {
            m2.e("MicroMsg.AppUtil", "buildUnistallUrl fail, invalid arguments", null);
            return null;
        }
        String strN = k2.n(context.getSharedPreferences(a3.e(), 0), context);
        if (strN == null || strN.length() == 0) {
            strN = "zh_CN";
        } else if (strN.equals("en")) {
            strN = "en_US";
        }
        return context.getString(R.string.hfa, str, Integer.valueOf(lf.f366626g), strN, vn.q.f384892a, str2, 0);
    }

    public String fa(Context context, String str) {
        Signature[] signatureArrA = com.tencent.mm.pluginsdk.model.app.c.a(context, str, false);
        if (signatureArrA != null && signatureArrA.length != 0) {
            return k1.e(rj.k.g(signatureArrA[0].toByteArray()));
        }
        m2.e("MicroMsg.AppUtil", "signs is null", null);
        return null;
    }

    public z4 ga(String str) {
        rj.l lVar = a5.f178601a;
        z4 z4Var = new z4();
        z4Var.f178951e = false;
        if (!si.f.f(str)) {
            z4 z4Var2 = (z4) a5.f178601a.remove(str);
            if (z4Var2 != null) {
                z4Var = z4Var2;
            }
            if (!x8.K0(z4Var.f178948b)) {
                final String str2 = z4Var.f178948b;
                ((rd5.t0) rd5.t0.f344539d).h(new Runnable() { // from class: com.tencent.mm.pluginsdk.model.app.a5$$a
                    @Override // java.lang.Runnable
                    public final void run() {
                        List list = (List) a5.f178602b.remove(str2);
                        if (list != null) {
                            list.size();
                        }
                        if (list == null || list.isEmpty()) {
                            return;
                        }
                        Iterator it = list.iterator();
                        while (it.hasNext()) {
                            a5.f178601a.remove((String) it.next());
                        }
                    }
                }, "OpenSDKTokenTask");
            }
        }
        return z4Var;
    }

    public boolean ma(Context context, com.tencent.mm.pluginsdk.model.app.m mVar) throws JSONException {
        m2.j("MicroMsg.AppUtil", "check the signature of the Application.", null);
        if (context == null) {
            m2.e("MicroMsg.AppUtil", "context is null.", null);
            return true;
        }
        if (mVar == null) {
            m2.e("MicroMsg.AppUtil", "appInfo is null.", null);
            return true;
        }
        if (x8.K0(mVar.field_packageName)) {
            m2.e("MicroMsg.AppUtil", "packageName is null.", null);
            return true;
        }
        if (x8.K0(mVar.field_signature)) {
            m2.e("MicroMsg.AppUtil", "app.field_signature is null. app.field_packageName is %s", mVar.field_packageName);
            return true;
        }
        Signature[] signatureArrA = com.tencent.mm.pluginsdk.model.app.c.a(context, mVar.field_packageName, false);
        if (signatureArrA == null || signatureArrA.length == 0) {
            m2.e("MicroMsg.AppUtil", "apk signatures is null", null);
        } else {
            List listK0 = mVar.K0(mVar.field_packageName);
            m2.j("MicroMsg.AppUtil", "apk server signatures:%s", listK0);
            for (Signature signature : signatureArrA) {
                String strE = k1.e(rj.k.g(signature.toByteArray()));
                if (((ArrayList) listK0).contains(strE)) {
                    m2.j("MicroMsg.AppUtil", "app_name : %s ,signature : %s", mVar.field_appName, strE);
                    return true;
                }
            }
            m2.s("MicroMsg.AppUtil", "signature is diff.(app_name:%s)", mVar.field_appName);
        }
        return false;
    }

    public void sa(String str) {
        if (x8.K0(str)) {
            m2.e("MicroMsg.AppUtil", "appid is null", null);
            return;
        }
        SharedPreferences sharedPreferencesD = a3.d();
        if (sharedPreferencesD != null) {
            String string = sharedPreferencesD.getString("key_app_ids_registion_while_not_login", "");
            if (string.contains(str)) {
                m2.j("MicroMsg.AppUtil", "this app has been saved : %s in %s", str, string);
                return;
            }
            sharedPreferencesD.edit().putString("key_app_ids_registion_while_not_login", str + "|" + string).commit();
        }
    }

    public void ya(Context context, final String str, final String str2, int i16) {
        rj.l lVar = a5.f178601a;
        String strD = k1.d(context, str2);
        z4 z4Var = new z4();
        z4Var.f178947a = str;
        z4Var.f178948b = str2;
        z4Var.f178949c = strD;
        z4Var.f178950d = i16;
        z4Var.f178951e = true;
        a5.f178601a.put(str, z4Var);
        ((rd5.t0) rd5.t0.f344539d).h(new Runnable() { // from class: com.tencent.mm.pluginsdk.model.app.a5$$b
            @Override // java.lang.Runnable
            public final void run() {
                HashMap map = a5.f178602b;
                String str3 = str2;
                List arrayList = (List) map.get(str3);
                if (arrayList != null) {
                    arrayList.size();
                }
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                arrayList.add(str);
                map.put(str3, arrayList);
            }
        }, "OpenSDKTokenTask");
    }
}
