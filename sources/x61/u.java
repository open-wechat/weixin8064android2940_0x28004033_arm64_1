package x61;

import android.telephony.PhoneStateListener;
import android.telephony.TelephonyManager;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes8.dex */
public class u implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.appbrand.jsapi.l f420984d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ z f420985e;

    public u(z zVar, com.tencent.mm.plugin.appbrand.jsapi.l lVar) {
        this.f420985e = zVar;
        this.f420984d = lVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        PhoneStateListener phoneStateListener;
        try {
            TelephonyManager telephonyManager = (TelephonyManager) this.f420984d.getContext().getApplicationContext().getSystemService("phone");
            x xVar = this.f420985e.f421013n;
            synchronized (xVar) {
                if (xVar.f420996a == null) {
                    xVar.f420996a = new w(xVar);
                }
                phoneStateListener = xVar.f420996a;
            }
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(256);
            arrayList.add(phoneStateListener);
            Collections.reverse(arrayList);
            ie0.a.d(telephonyManager, arrayList.toArray(), "com/tencent/mm/plugin/appbrand/jsapi/system/JsApiGetNetworkType$3", "run", "()V", "android/telephony/TelephonyManager_EXEC_", "listen", "(Landroid/telephony/PhoneStateListener;I)V");
            telephonyManager.listen((PhoneStateListener) arrayList.get(0), ((Integer) arrayList.get(1)).intValue());
            ie0.a.f(telephonyManager, "com/tencent/mm/plugin/appbrand/jsapi/system/JsApiGetNetworkType$3", "run", "()V", "android/telephony/TelephonyManager_EXEC_", "listen", "(Landroid/telephony/PhoneStateListener;I)V");
        } catch (RuntimeException e16) {
            m2.n("MicroMsg.JsApiGetNetworkType", e16, "", new Object[0]);
        }
    }
}
