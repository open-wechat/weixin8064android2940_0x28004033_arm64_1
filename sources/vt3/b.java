package vt3;

import android.os.Bundle;
import android.text.TextUtils;
import bv3.b0;
import com.tencent.mm.plugin.sns.ad.remote.ipc.impl.IPCRemoteProxy;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.c2;
import com.tencent.mm.sdk.platformtools.m2;
import java.lang.reflect.Method;
import or4.e;
import rd5.t0;

/* loaded from: classes4.dex */
public final class b implements ut3.b, ut3.a {

    /* renamed from: a, reason: collision with root package name */
    public tt3.b f386130a;

    /* renamed from: b, reason: collision with root package name */
    public tt3.a f386131b;

    /* renamed from: c, reason: collision with root package name */
    public IPCRemoteProxy f386132c;

    public final void a(Bundle bundle) {
        Method[] methods;
        SnsMethodCalculate.markStartTimeMs("callbackFromServer", "com.tencent.mm.plugin.sns.ad.remote.ipc.impl.IPCRequestImpl");
        tt3.a aVar = this.f386131b;
        if (bundle != null && aVar != null) {
            bundle.setClassLoader(b.class.getClassLoader());
            SnsMethodCalculate.markStartTimeMs("shouldCallbackToClientInMainThread", "com.tencent.mm.plugin.sns.ad.remote.ipc.impl.IPCRequestImpl");
            tt3.a aVar2 = this.f386131b;
            boolean zValue = false;
            if (aVar2 == null) {
                SnsMethodCalculate.markEndTimeMs("shouldCallbackToClientInMainThread", "com.tencent.mm.plugin.sns.ad.remote.ipc.impl.IPCRequestImpl");
            } else {
                try {
                    methods = tt3.a.class.getMethods();
                } catch (Throwable th6) {
                    m2.n("SimpleRemoteRequest", th6, "shouldCallbackToClientInMainThread error", new Object[0]);
                }
                if (b0.d(methods)) {
                    m2.e("SimpleRemoteRequest", "shouldCallbackToClientInMainThread, the interface is empty!", null);
                    SnsMethodCalculate.markEndTimeMs("shouldCallbackToClientInMainThread", "com.tencent.mm.plugin.sns.ad.remote.ipc.impl.IPCRequestImpl");
                } else {
                    Method method = aVar2.getClass().getMethod(methods[0].getName(), Bundle.class);
                    m2.j("SimpleRemoteRequest", "shouldCallbackToClientInMainThread, onCallbackFromServerMethod is " + method, null);
                    if (method == null) {
                        SnsMethodCalculate.markEndTimeMs("shouldCallbackToClientInMainThread", "com.tencent.mm.plugin.sns.ad.remote.ipc.impl.IPCRequestImpl");
                    } else {
                        st3.b bVar = (st3.b) method.getAnnotation(st3.b.class);
                        if (bVar != null) {
                            zValue = bVar.value();
                            SnsMethodCalculate.markEndTimeMs("shouldCallbackToClientInMainThread", "com.tencent.mm.plugin.sns.ad.remote.ipc.impl.IPCRequestImpl");
                        } else {
                            m2.e("SimpleRemoteRequest", "shouldCallbackToClientInMainThread, annotation is null", null);
                            SnsMethodCalculate.markEndTimeMs("shouldCallbackToClientInMainThread", "com.tencent.mm.plugin.sns.ad.remote.ipc.impl.IPCRequestImpl");
                        }
                    }
                }
            }
            if (zValue) {
                ((t0) t0.f344539d).B(new a(this, aVar, bundle));
            } else {
                aVar.onCallbackFromServer(bundle);
            }
        }
        SnsMethodCalculate.markEndTimeMs("callbackFromServer", "com.tencent.mm.plugin.sns.ad.remote.ipc.impl.IPCRequestImpl");
    }

    public final Bundle b(ut3.b bVar, Bundle bundle) {
        Object objNewInstance;
        SnsMethodCalculate.markStartTimeMs("calledOnServer", "com.tencent.mm.plugin.sns.ad.remote.ipc.impl.IPCRequestImpl");
        if (bundle != null) {
            bundle.setClassLoader(b.class.getClassLoader());
            String strK = c2.k(bundle, "key_server_class");
            if (!TextUtils.isEmpty(strK)) {
                SnsMethodCalculate.markStartTimeMs("objectFromString", "com.tencent.mm.plugin.sns.ad.remote.ipc.impl.IPCRequestImpl");
                try {
                    objNewInstance = Class.forName(strK).newInstance();
                    SnsMethodCalculate.markEndTimeMs("objectFromString", "com.tencent.mm.plugin.sns.ad.remote.ipc.impl.IPCRequestImpl");
                } catch (Throwable th6) {
                    m2.n("SimpleRemoteRequest", th6, "objectFromString error", new Object[0]);
                    SnsMethodCalculate.markEndTimeMs("objectFromString", "com.tencent.mm.plugin.sns.ad.remote.ipc.impl.IPCRequestImpl");
                    objNewInstance = null;
                }
                if (objNewInstance instanceof tt3.b) {
                    m2.j("SimpleRemoteRequest", "calledOnServer the onServer is called.", null);
                    Bundle bundleA = ((tt3.b) objNewInstance).a(bVar, bundle);
                    SnsMethodCalculate.markEndTimeMs("calledOnServer", "com.tencent.mm.plugin.sns.ad.remote.ipc.impl.IPCRequestImpl");
                    return bundleA;
                }
                m2.s("SimpleRemoteRequest", "calledOnServer the object is not IOnIPCServerCall" + strK, null);
            }
        }
        m2.s("SimpleRemoteRequest", "calledOnServer the params is null ", null);
        SnsMethodCalculate.markEndTimeMs("calledOnServer", "com.tencent.mm.plugin.sns.ad.remote.ipc.impl.IPCRequestImpl");
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0062  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final android.os.Bundle c(android.os.Bundle r9) {
        /*
            r8 = this;
            java.lang.String r0 = "clientRequestToServer"
            java.lang.String r1 = "com.tencent.mm.plugin.sns.ad.remote.ipc.impl.IPCRequestImpl"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r0, r1)
            java.lang.String r2 = "SimpleRemoteRequest"
            r3 = 0
            if (r9 == 0) goto L7c
            java.lang.String r4 = "getServerName"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r4, r1)
            tt3.b r5 = r8.f386130a
            if (r5 == 0) goto L21
            java.lang.Class r5 = r5.getClass()
            java.lang.String r5 = r5.getName()
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r4, r1)
            goto L26
        L21:
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r4, r1)
            java.lang.String r5 = ""
        L26:
            java.lang.String r4 = "put serverName = "
            java.lang.String r4 = r4.concat(r5)
            com.tencent.mm.sdk.platformtools.m2.j(r2, r4, r3)
            java.lang.String r4 = "key_server_class"
            r9.putCharSequence(r4, r5)
            java.lang.String r4 = "callToRemoteServer"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r4, r1)
            com.tencent.mm.plugin.sns.ad.remote.ipc.impl.IPCRemoteProxy r5 = r8.f386132c
            if (r5 == 0) goto L62
            java.lang.String r6 = "getClassName"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r6, r1)
            java.lang.Class<vt3.b> r7 = vt3.b.class
            java.lang.String r7 = r7.getName()
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r6, r1)
            java.lang.Object[] r9 = new java.lang.Object[]{r7, r9}
            java.lang.String r6 = "calledOnServer"
            java.lang.Object r9 = r5.REMOTE_CALL(r6, r9)
            boolean r5 = r9 instanceof android.os.Bundle
            if (r5 == 0) goto L62
            r3 = r9
            android.os.Bundle r3 = (android.os.Bundle) r3
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r4, r1)
            goto L78
        L62:
            java.lang.StringBuilder r9 = new java.lang.StringBuilder
            java.lang.String r5 = "callToRemoteServer return null with mRemoteProxy = "
            r9.<init>(r5)
            com.tencent.mm.plugin.sns.ad.remote.ipc.impl.IPCRemoteProxy r5 = r8.f386132c
            r9.append(r5)
            java.lang.String r9 = r9.toString()
            com.tencent.mm.sdk.platformtools.m2.e(r2, r9, r3)
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r4, r1)
        L78:
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r0, r1)
            return r3
        L7c:
            java.lang.String r9 = "the input args is null, are you sure?"
            com.tencent.mm.sdk.platformtools.m2.s(r2, r9, r3)
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r0, r1)
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: vt3.b.c(android.os.Bundle):android.os.Bundle");
    }

    public e d() {
        e eVar;
        SnsMethodCalculate.markStartTimeMs("getClientCallback", "com.tencent.mm.plugin.sns.ad.remote.ipc.impl.IPCRequestImpl");
        IPCRemoteProxy iPCRemoteProxy = this.f386132c;
        if (iPCRemoteProxy != null && (eVar = iPCRemoteProxy.f321515e) != null) {
            SnsMethodCalculate.markEndTimeMs("getClientCallback", "com.tencent.mm.plugin.sns.ad.remote.ipc.impl.IPCRequestImpl");
            return eVar;
        }
        m2.e("SimpleRemoteRequest", "getClientCallback return null with mRemoteProxy = " + this.f386132c, null);
        SnsMethodCalculate.markEndTimeMs("getClientCallback", "com.tencent.mm.plugin.sns.ad.remote.ipc.impl.IPCRequestImpl");
        return null;
    }

    public final void e(Bundle bundle) {
        IPCRemoteProxy iPCRemoteProxy;
        SnsMethodCalculate.markStartTimeMs("serverResponseToClient", "com.tencent.mm.plugin.sns.ad.remote.ipc.impl.IPCRequestImpl");
        if (bundle != null && (iPCRemoteProxy = this.f386132c) != null) {
            iPCRemoteProxy.CLIENT_CALL("callbackFromServer", bundle);
        }
        SnsMethodCalculate.markEndTimeMs("serverResponseToClient", "com.tencent.mm.plugin.sns.ad.remote.ipc.impl.IPCRequestImpl");
    }
}
