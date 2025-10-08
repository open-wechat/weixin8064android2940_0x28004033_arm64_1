package com.tencent.mm.plugin.appbrand.ipc;

import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.BadParcelableException;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.support.v4.os.ResultReceiver;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes8.dex */
public abstract class d {

    /* renamed from: a */
    public static final Map f73986a;

    static {
        HashMap map = new HashMap();
        map.put(":appbrand0", AppBrandTaskProxyUI.class);
        map.put(":appbrand1", AppBrandTaskProxyUI1.class);
        map.put(":appbrand2", AppBrandTaskProxyUI2.class);
        map.put(":appbrand3", AppBrandTaskProxyUI3.class);
        map.put(":appbrand4", AppBrandTaskProxyUI4.class);
        f73986a = Collections.unmodifiableMap(map);
    }

    public static void a(Context context, String str, String str2, String str3, String str4, DialogInterface.OnClickListener onClickListener, DialogInterface.OnClickListener onClickListener2, DialogInterface.OnClickListener onClickListener3) {
        int i16 = AppBrandProcessProxyUI.f73934q;
        Context context2 = context == null ? a3.f181960a : context;
        Intent intentPutExtra = new Intent(context2, (Class<?>) AppBrandProcessProxyUI.class).putExtra("key_running_mode", 2).putExtra("key_result_receiver", u0.a(new ResultReceiver(q3.createFreeHandler(Looper.getMainLooper())) { // from class: com.tencent.mm.plugin.appbrand.ipc.AppBrandProcessProxyUI.3

            /* renamed from: g */
            public final /* synthetic */ DialogInterface.OnClickListener f73945g;

            /* renamed from: h */
            public final /* synthetic */ DialogInterface.OnClickListener f73946h;

            /* renamed from: i */
            public final /* synthetic */ DialogInterface.OnClickListener f73947i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass3(Handler handler, DialogInterface.OnClickListener onClickListener4, DialogInterface.OnClickListener onClickListener22, DialogInterface.OnClickListener onClickListener32) {
                super(handler);
                onClickListener = onClickListener4;
                onClickListener = onClickListener22;
                onClickListener = onClickListener32;
            }

            @Override // android.support.v4.os.ResultReceiver
            public void a(int i17, Bundle bundle) {
                DialogInterface.OnClickListener onClickListener4;
                DialogInterface.OnClickListener onClickListener5;
                DialogInterface.OnClickListener onClickListener6;
                if (-1 == i17 && (onClickListener6 = onClickListener) != null) {
                    onClickListener6.onClick(null, i17);
                }
                if (-2 == i17 && (onClickListener5 = onClickListener) != null) {
                    onClickListener5.onClick(null, i17);
                }
                if (-3 != i17 || (onClickListener4 = onClickListener) == null) {
                    return;
                }
                onClickListener4.onClick(null, i17);
            }
        }, context2)).putExtra("key_alert_message", str).putExtra("key_alert_title", str2).putExtra("key_alert_confirm", str3).putExtra("key_alert_deny", str4);
        if (!(context2 instanceof Activity)) {
            intentPutExtra.addFlags(268435456);
        }
        try {
            ArrayList arrayList = new ArrayList();
            arrayList.add(intentPutExtra);
            Collections.reverse(arrayList);
            ie0.a.d(context2, arrayList.toArray(), "com/tencent/mm/plugin/appbrand/ipc/AppBrandProcessProxyUI", "showAlert", "(Landroid/content/Context;Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Landroid/content/DialogInterface$OnClickListener;Landroid/content/DialogInterface$OnClickListener;Landroid/content/DialogInterface$OnClickListener;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            context2.startActivity((Intent) arrayList.get(0));
            ie0.a.f(context2, "com/tencent/mm/plugin/appbrand/ipc/AppBrandProcessProxyUI", "showAlert", "(Landroid/content/Context;Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Landroid/content/DialogInterface$OnClickListener;Landroid/content/DialogInterface$OnClickListener;Landroid/content/DialogInterface$OnClickListener;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        } catch (BadParcelableException e16) {
            m2.n("MicroMsg.AppBrandProcessProxyUI", e16, "showAlert get BadParcelableException", new Object[0]);
        }
    }

    public static void b(Context context, AppBrandProxyUIProcessTask$ProcessRequest appBrandProxyUIProcessTask$ProcessRequest, u uVar) {
        Class<AppBrandProcessProxyUI> cls = (Class) f73986a.get(com.tencent.mm.app.z.f51272c.replaceFirst(a3.f181961b, ""));
        if (cls == null) {
            cls = AppBrandProcessProxyUI.class;
        }
        AppBrandProcessProxyUI.N6(context, cls, appBrandProxyUIProcessTask$ProcessRequest, uVar, null);
    }
}
