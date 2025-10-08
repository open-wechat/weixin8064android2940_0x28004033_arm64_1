package com.tencent.mm.ui.mmfb.sdk;

import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Bundle;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.xweb.WebView;
import com.tencent.xweb.h1;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes11.dex */
public class r extends h1 {

    /* renamed from: a */
    public boolean f196082a = true;

    /* renamed from: b */
    public final /* synthetic */ s f196083b;

    public r(s sVar, p pVar) {
        this.f196083b = sVar;
    }

    @Override // com.tencent.xweb.h1
    public boolean C(WebView webView, String str) {
        Bundle bundle;
        boolean zStartsWith = str.startsWith("fbconnect://success");
        s sVar = this.f196083b;
        if (zStartsWith) {
            try {
                URL url = new URL(str.replace("fbconnect", "http"));
                bundle = o.a(url.getQuery());
                bundle.putAll(o.a(url.getRef()));
            } catch (MalformedURLException unused) {
                bundle = new Bundle();
            }
            String string = bundle.getString("error");
            if (string == null) {
                string = bundle.getString("error_type");
            }
            if (string == null) {
                sVar.f196086e.b(bundle);
            } else if (string.equals("access_denied") || string.equals("OAuthAccessDeniedException")) {
                sVar.f196086e.onCancel();
            } else {
                sVar.f196086e.d(new n(string));
            }
            sVar.dismiss();
            return true;
        }
        if (str.startsWith("fbconnect://cancel")) {
            sVar.f196086e.onCancel();
            try {
                sVar.dismiss();
            } catch (Exception e16) {
                m2.n("MicroMsg.FbDialog", e16, "", new Object[0]);
            }
            return true;
        }
        if (str.contains("touch")) {
            return false;
        }
        Context context = sVar.getContext();
        Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(str));
        ArrayList arrayList = new ArrayList();
        arrayList.add(intent);
        Collections.reverse(arrayList);
        ie0.a.d(context, arrayList.toArray(), "com/tencent/mm/ui/mmfb/sdk/FbDialog$FbWebViewClient", "shouldOverrideUrlLoading", "(Lcom/tencent/xweb/WebView;Ljava/lang/String;)Z", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        context.startActivity((Intent) arrayList.get(0));
        ie0.a.f(context, "com/tencent/mm/ui/mmfb/sdk/FbDialog$FbWebViewClient", "shouldOverrideUrlLoading", "(Lcom/tencent/xweb/WebView;Ljava/lang/String;)Z", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        return true;
    }

    @Override // com.tencent.xweb.h1
    public void o(WebView webView, String str) {
        s sVar = this.f196083b;
        this.f196082a = false;
        try {
            sVar.f196087f.dismiss();
        } catch (Exception e16) {
            m2.n("MicroMsg.FbDialog", e16, "", new Object[0]);
        }
        sVar.f196090i.setBackgroundColor(0);
        sVar.f196089h.setVisibility(0);
        sVar.f196088g.setVisibility(0);
    }

    @Override // com.tencent.xweb.h1
    public void p(WebView webView, String str, Bitmap bitmap) {
        s sVar = this.f196083b;
        try {
            sVar.f196087f.show();
            sVar.f196087f.setOnDismissListener(new q(this));
        } catch (Exception e16) {
            m2.n("MicroMsg.FbDialog", e16, "", new Object[0]);
        }
    }

    @Override // com.tencent.xweb.h1
    public void q(WebView webView, int i16, String str, String str2) {
        this.f196082a = false;
        s sVar = this.f196083b;
        sVar.f196086e.c(new h(str, i16, str2));
        try {
            sVar.dismiss();
            sVar.f196087f.dismiss();
        } catch (Exception e16) {
            m2.n("MicroMsg.FbDialog", e16, "", new Object[0]);
        }
    }
}
