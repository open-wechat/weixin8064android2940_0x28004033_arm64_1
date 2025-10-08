package com.tencent.mm.plugin.appbrand.ipc;

import android.app.Activity;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import com.tencent.matrix.lifecycle.owners.ProcessExplicitBackgroundOwner;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes6.dex */
public class h implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Class f73992d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Context f73993e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Intent f73994f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ AppBrandProxyUIProcessTask$ProcessRequest f73995g;

    public h(Class cls, Context context, Intent intent, AppBrandProxyUIProcessTask$ProcessRequest appBrandProxyUIProcessTask$ProcessRequest) {
        this.f73992d = cls;
        this.f73993e = context;
        this.f73994f = intent;
        this.f73995g = appBrandProxyUIProcessTask$ProcessRequest;
    }

    @Override // java.lang.Runnable
    public void run() throws PendingIntent.CanceledException {
        Class cls = this.f73992d;
        Context context = this.f73993e;
        Intent intent = this.f73994f;
        final AppBrandProxyUIProcessTask$ProcessRequest appBrandProxyUIProcessTask$ProcessRequest = this.f73995g;
        if (AppBrandProcessProxyUI.class != cls && (context instanceof Activity)) {
            Activity activity = (Activity) context;
            int startActivityRequestCode = appBrandProxyUIProcessTask$ProcessRequest.getStartActivityRequestCode();
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(Integer.valueOf(startActivityRequestCode));
            arrayList.add(intent);
            Collections.reverse(arrayList);
            ie0.a.k(activity, arrayList.toArray(), "com/tencent/mm/plugin/appbrand/ipc/AppBrandProcessProxyUI$2", "run", "()V", "android/app/Activity", "startActivityForResult", "(Landroid/content/Intent;I)V");
            return;
        }
        if (Build.VERSION.SDK_INT >= 29 && ProcessExplicitBackgroundOwner.INSTANCE.isBackground() && appBrandProxyUIProcessTask$ProcessRequest.usePendingIntentOnBackground()) {
            try {
                PendingIntent.getActivity(context, -1, intent, 201326592).send(je.a.a(appBrandProxyUIProcessTask$ProcessRequest), new PendingIntent.OnFinished() { // from class: com.tencent.mm.plugin.appbrand.ipc.h$$a
                    @Override // android.app.PendingIntent.OnFinished
                    public final void onSendFinished(PendingIntent pendingIntent, Intent intent2, int i16, String str, Bundle bundle) {
                        m2.j("MicroMsg.AppBrandProcessProxyUI", "startLogicProxy start with pendingIntent finished for req:%s", appBrandProxyUIProcessTask$ProcessRequest);
                    }
                }, (Handler) null);
                return;
            } catch (Exception e16) {
                m2.e("MicroMsg.AppBrandProcessProxyUI", "startLogicProxy start with pendingIntent get exception:%s for req:%s", e16, appBrandProxyUIProcessTask$ProcessRequest);
            }
        }
        Context context2 = this.f73993e;
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(intent);
        Collections.reverse(arrayList2);
        ie0.a.d(context2, arrayList2.toArray(), "com/tencent/mm/plugin/appbrand/ipc/AppBrandProcessProxyUI$2", "run", "()V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        context2.startActivity((Intent) arrayList2.get(0));
        ie0.a.f(context2, "com/tencent/mm/plugin/appbrand/ipc/AppBrandProcessProxyUI$2", "run", "()V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
    }
}
