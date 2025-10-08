package com.tencent.mm.plugin.appbrand.keepalive;

import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import com.tencent.mm.ipcinvoker.r;
import com.tencent.mm.ipcinvoker.type.IPCString;
import com.tencent.mm.ipcinvoker.type.IPCVoid;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.regex.Pattern;

@ve0.a
/* loaded from: classes11.dex */
final class h implements com.tencent.mm.ipcinvoker.j {
    private h() {
    }

    @Override // com.tencent.mm.ipcinvoker.j
    public void invoke(Object obj, r rVar) throws Throwable {
        d dVar;
        boolean z16;
        Class<?> cls;
        e eVar = e.f79219b;
        String string = ((IPCString) obj).toString();
        eVar.getClass();
        if (!TextUtils.isEmpty(string)) {
            synchronized (eVar.f79220a) {
                dVar = (d) eVar.f79220a.get(string);
                if (dVar == null) {
                    dVar = new d(string);
                    eVar.f79220a.put(string, dVar);
                }
            }
            synchronized (dVar) {
                dVar.f79216a++;
                z16 = dVar.f79216a == 1;
            }
            if (z16) {
                m2.j("MicroMsg.AppBrandKeepAliveMMSavior.KeepAliveServiceConnector", "bindKeepAliveService, processName:%s", dVar.f79217b);
                String strReplaceFirst = dVar.f79217b;
                Class<?> cls2 = null;
                try {
                    try {
                        if (TextUtils.isEmpty(strReplaceFirst)) {
                            m2.j("MicroMsg.AppBrandKeepAliveMMSavior.KeepAliveServiceConnector", "bindKeepAliveService, processName:%s, service:%s, bindRet:%b", strReplaceFirst, null, Boolean.FALSE);
                        } else {
                            strReplaceFirst = strReplaceFirst.replaceFirst(Pattern.quote(a3.f181961b), "");
                            cls = (Class) d.f79215d.get(strReplaceFirst);
                            if (cls == null) {
                                m2.j("MicroMsg.AppBrandKeepAliveMMSavior.KeepAliveServiceConnector", "bindKeepAliveService, processName:%s, service:%s, bindRet:%b", strReplaceFirst, cls, Boolean.FALSE);
                            } else {
                                try {
                                    Context context = a3.f181960a;
                                    Intent intent = new Intent();
                                    intent.setClass(context, cls);
                                    m2.j("MicroMsg.AppBrandKeepAliveMMSavior.KeepAliveServiceConnector", "bindKeepAliveService, processName:%s, service:%s, bindRet:%b", strReplaceFirst, cls, Boolean.valueOf(context.bindService(intent, dVar.f79218c, 1)));
                                } catch (Exception e16) {
                                    e = e16;
                                    cls2 = cls;
                                    m2.j("MicroMsg.AppBrandKeepAliveMMSavior.KeepAliveServiceConnector", "bindKeepAliveService, processName:%s, service:%s, exception:%s", strReplaceFirst, cls2, e);
                                    m2.j("MicroMsg.AppBrandKeepAliveMMSavior.KeepAliveServiceConnector", "bindKeepAliveService, processName:%s, service:%s, bindRet:%b", strReplaceFirst, cls2, Boolean.FALSE);
                                    rVar.a(IPCVoid.f64407d);
                                } catch (Throwable th6) {
                                    th = th6;
                                    m2.j("MicroMsg.AppBrandKeepAliveMMSavior.KeepAliveServiceConnector", "bindKeepAliveService, processName:%s, service:%s, bindRet:%b", strReplaceFirst, cls, Boolean.FALSE);
                                    throw th;
                                }
                            }
                        }
                    } catch (Throwable th7) {
                        th = th7;
                        cls = cls2;
                    }
                } catch (Exception e17) {
                    e = e17;
                }
            }
        }
        try {
            rVar.a(IPCVoid.f64407d);
        } catch (SecurityException unused) {
        }
    }
}
