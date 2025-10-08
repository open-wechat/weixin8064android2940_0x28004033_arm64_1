package com.tencent.mm.plugin.webview.luggage;

import android.content.res.Resources;
import android.graphics.Color;
import android.webkit.ValueCallback;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes6.dex */
public class t0 implements ValueCallback {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ u0 f172588a;

    public t0(u0 u0Var) {
        this.f172588a = u0Var;
    }

    @Override // android.webkit.ValueCallback
    public void onReceiveValue(Object obj) throws Resources.NotFoundException {
        String str = (String) obj;
        if (x8.K0(str)) {
            return;
        }
        u0 u0Var = this.f172588a;
        int color = u0Var.f172593d.f443406d.getResources().getColor(R.color.aak);
        String str2 = "";
        if (e0.f172142v1.matcher(str).matches()) {
            String[] strArrSplit = str.replaceAll("\"", "").replaceFirst("rgba", "").replaceFirst("\\(", "").replaceFirst("\\)", "").split(",");
            if (strArrSplit.length != 4) {
                return;
            }
            try {
                String str3 = strArrSplit[0];
                if (str3 == null) {
                    str3 = "";
                }
                int iO = x8.O(str3.trim(), 0);
                String str4 = strArrSplit[1];
                if (str4 == null) {
                    str4 = "";
                }
                int iO2 = x8.O(str4.trim(), 0);
                String str5 = strArrSplit[2];
                if (str5 == null) {
                    str5 = "";
                }
                int iO3 = x8.O(str5.trim(), 0);
                String str6 = strArrSplit[3];
                if (str6 != null) {
                    str2 = str6;
                }
                color = Color.argb(x8.O(str2.trim(), 0), iO, iO2, iO3);
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.LuggageMMWebPage", "handle bgColor from html, bgColor = %s, exception = %s", str, e16);
                return;
            }
        } else if (e0.f172143w1.matcher(str).matches()) {
            String[] strArrSplit2 = str.replaceAll("\"", "").replaceFirst("rgb", "").replaceFirst("\\(", "").replaceFirst("\\)", "").split(",");
            if (strArrSplit2.length != 3) {
                return;
            }
            try {
                String str7 = strArrSplit2[0];
                if (str7 == null) {
                    str7 = "";
                }
                int iO4 = x8.O(str7.trim(), 0);
                String str8 = strArrSplit2[1];
                if (str8 == null) {
                    str8 = "";
                }
                int iO5 = x8.O(str8.trim(), 0);
                String str9 = strArrSplit2[2];
                if (str9 != null) {
                    str2 = str9;
                }
                color = Color.argb(255, iO4, iO5, x8.O(str2.trim(), 0));
            } catch (Exception e17) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.LuggageMMWebPage", "handle bgColor from html, bgColor = %s, exception = %s", str, e17);
                return;
            }
        }
        e0 e0Var = u0Var.f172593d;
        e0Var.f172149q.setBackgroundColor(color);
        e0Var.f172149q.setPullDownViewVisibility(8);
    }
}
