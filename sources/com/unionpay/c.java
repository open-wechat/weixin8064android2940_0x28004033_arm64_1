package com.unionpay;

import android.content.Context;
import android.text.TextUtils;
import android.util.Base64;
import com.unionpay.utils.UPUtils;
import org.json.JSONObject;

/* loaded from: classes11.dex */
public final class c implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ Context f204676d;

    public c(Context context) {
        this.f204676d = context;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Context context = this.f204676d;
        try {
            wg5.b bVar = new wg5.b(a.f204669f, xg5.b.b(context));
            bVar.a();
            String str = bVar.f391936a;
            if (str != null) {
                JSONObject jSONObject = new JSONObject(str);
                String strB = xg5.e.b(jSONObject, "sign");
                int iA = xg5.b.a(a.f204667d);
                String str2 = new String(Base64.decode(jSONObject.getString("configs"), 2));
                String str3 = "";
                String str4 = jSONObject.has("sePayConf") ? new String(Base64.decode(jSONObject.getString("sePayConf"), 2)) : "";
                if (!TextUtils.isEmpty(str4)) {
                    str3 = str4;
                }
                String strG = xg5.b.g(UPUtils.b(str2 + str3 + a.f204664a));
                String strForConfig = UPUtils.forConfig(iA, strB);
                if (TextUtils.isEmpty(strForConfig) || !strForConfig.equals(strG)) {
                    return;
                }
                UPUtils.c(context, str, "configs");
                UPUtils.c(context, a.f204667d, "mode");
                UPUtils.c(context, a.f204664a, "or");
            }
        } catch (Exception unused) {
        }
    }
}
