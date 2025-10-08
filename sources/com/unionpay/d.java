package com.unionpay;

import android.content.Context;
import android.text.TextUtils;
import android.util.Base64;
import com.unionpay.utils.UPUtils;
import org.json.JSONObject;

/* loaded from: classes11.dex */
public final class d implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ wg5.c f204677d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Context f204678e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f204679f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f204680g;

    public d(wg5.c cVar, Context context, String str, String str2) {
        this.f204677d = cVar;
        this.f204678e = context;
        this.f204679f = str;
        this.f204680g = str2;
    }

    @Override // java.lang.Runnable
    public final void run() throws NumberFormatException {
        int i16;
        String str = this.f204680g;
        String str2 = this.f204679f;
        Context context = this.f204678e;
        try {
            wg5.b bVar = new wg5.b(this.f204677d, xg5.b.b(context));
            if (bVar.a() == 0) {
                String str3 = bVar.f391936a;
                if (context == null || TextUtils.isEmpty(str3)) {
                    return;
                }
                JSONObject jSONObject = new JSONObject(str3);
                String strB = xg5.e.b(jSONObject, "sign");
                String strB2 = xg5.e.b(jSONObject, "configs");
                if (TextUtils.isEmpty(strB) || TextUtils.isEmpty(strB2)) {
                    return;
                }
                try {
                    i16 = Integer.parseInt(str2);
                } catch (Exception unused) {
                    i16 = 0;
                }
                String strG = xg5.b.g(UPUtils.b(new String(Base64.decode(strB2, 2)) + str));
                String strForConfig = UPUtils.forConfig(i16, strB);
                if (TextUtils.isEmpty(strForConfig) || !strForConfig.equals(strG)) {
                    return;
                }
                UPUtils.c(context, str3, "scan_configs");
                UPUtils.c(context, str2, "scan_mode");
                UPUtils.c(context, str, "scan_random");
            }
        } catch (Exception unused2) {
        }
    }
}
