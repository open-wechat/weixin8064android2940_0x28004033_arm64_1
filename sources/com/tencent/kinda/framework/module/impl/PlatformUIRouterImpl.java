package com.tencent.kinda.framework.module.impl;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import com.tencent.kinda.gen.KPlatformUIRouter;
import com.tencent.mm.autogen.events.KindaGotoExternAppEvent;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import dl.gi;
import ie0.a;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes9.dex */
public class PlatformUIRouterImpl implements KPlatformUIRouter {
    public static final String TAG = "MicroMsg.PlatformUIRouterImpl";
    private byte _hellAccFlag_;

    @Override // com.tencent.kinda.gen.KPlatformUIRouter
    public void gotoExternApp(String str, int i16, String str2, String str3, String str4, int i17, int i18, byte[] bArr) {
        KindaGotoExternAppEvent kindaGotoExternAppEvent = new KindaGotoExternAppEvent();
        gi giVar = kindaGotoExternAppEvent.f51803g;
        giVar.f212928a = i16;
        giVar.f212929b = str2;
        giVar.getClass();
        kindaGotoExternAppEvent.e();
    }

    @Override // com.tencent.kinda.gen.KPlatformUIRouter
    public void jointpayGotoExternApp(String str, int i16, String str2, String str3, String str4, int i17, int i18, byte[] bArr) {
        KindaGotoExternAppEvent kindaGotoExternAppEvent = new KindaGotoExternAppEvent();
        gi giVar = kindaGotoExternAppEvent.f51803g;
        giVar.f212928a = i16;
        giVar.f212929b = str2;
        giVar.getClass();
        kindaGotoExternAppEvent.e();
    }

    @Override // com.tencent.kinda.gen.KPlatformUIRouter
    public void openUrlScheme(String str) {
        if (x8.K0(str)) {
            return;
        }
        if (!str.startsWith("telprompt://")) {
            m2.j(TAG, "startOuterApp callbackUrl is ".concat(str), null);
            Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(str));
            intent.addFlags(268435456);
            if (x8.I0(a3.f181960a, intent, true, false)) {
                try {
                    Context context = a3.f181960a;
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(intent);
                    Collections.reverse(arrayList);
                    a.d(context, arrayList.toArray(), "com/tencent/kinda/framework/module/impl/PlatformUIRouterImpl", "openUrlScheme", "(Ljava/lang/String;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                    context.startActivity((Intent) arrayList.get(0));
                    a.f(context, "com/tencent/kinda/framework/module/impl/PlatformUIRouterImpl", "openUrlScheme", "(Ljava/lang/String;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                    return;
                } catch (Exception e16) {
                    m2.n(TAG, e16, "", new Object[0]);
                    return;
                }
            }
            return;
        }
        m2.j(TAG, "call dial: %s", str);
        String strReplace = str.replace("telprompt://", "");
        Intent intent2 = new Intent("android.intent.action.DIAL");
        intent2.setFlags(268435456);
        intent2.setData(Uri.parse("tel:" + strReplace));
        if (x8.I0(a3.f181960a, intent2, true, false)) {
            try {
                Context context2 = a3.f181960a;
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add(intent2);
                Collections.reverse(arrayList2);
                a.d(context2, arrayList2.toArray(), "com/tencent/kinda/framework/module/impl/PlatformUIRouterImpl", "openUrlScheme", "(Ljava/lang/String;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                context2.startActivity((Intent) arrayList2.get(0));
                a.f(context2, "com/tencent/kinda/framework/module/impl/PlatformUIRouterImpl", "openUrlScheme", "(Ljava/lang/String;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            } catch (Exception e17) {
                m2.n(TAG, e17, "", new Object[0]);
            }
        }
    }
}
