package oa1;

import com.tencent.mm.plugin.appbrand.jsruntime.t;
import com.tencent.mm.plugin.appbrand.t8;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.vfs.w6;
import d31.l;
import java.io.IOException;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import ma1.i;
import na1.f;
import zc1.h;

/* loaded from: classes8.dex */
public abstract class b {

    /* renamed from: a, reason: collision with root package name */
    public i f317497a;

    static {
        e.f317498a = new a();
    }

    public String a() throws Throwable {
        String strN;
        if (this.f317497a == null) {
            throw new IllegalStateException("You had not called whenCreateJsRuntime!");
        }
        StringBuffer stringBuffer = new StringBuffer(";const _switchTimer = true;");
        if (((Boolean) l.i("debugNode").e()).booleanValue()) {
            try {
                m2.j("MicroMsg.AppBrandNodeJSInstallHelperWC", "hy: inject local node script!", null);
                strN = w6.N(vj0.b.D() + "nodjs_debug/node_jsapi.js");
            } catch (IOException e16) {
                m2.n("MicroMsg.AppBrandNodeJSInstallHelperWC", e16, "hy: can not find node script in sdcard!!", new Object[0]);
                strN = "";
            }
        } else {
            strN = h.e("wxa_library/node_jsapi.js");
        }
        stringBuffer.append(strN);
        return stringBuffer.toString();
    }

    public void b() {
        m2.j("MicroMsg.AppBrandNodeJSInstallHelper", "whenCleanUp", null);
        i iVar = this.f317497a;
        if (iVar == null) {
            throw new IllegalStateException("You had not called whenCreateJsRuntime!");
        }
        iVar.getClass();
        m2.j("MicroMsg.NodeJavaBroker", "shutdown", null);
        ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) iVar.f303681d;
        Iterator it = concurrentHashMap.entrySet().iterator();
        while (it.hasNext()) {
            iVar.unListen(((Integer) ((Map.Entry) it.next()).getKey()).intValue());
        }
        concurrentHashMap.clear();
    }

    public void c(t8 t8Var, t tVar, f fVar) {
        m2.j("MicroMsg.AppBrandNodeJSInstallHelper", "whenCreateJsRuntime, serviceId:%d, type:%s", Integer.valueOf(t8Var.hashCode()), fVar);
        i iVar = new i(t8Var, tVar, fVar);
        this.f317497a = iVar;
        tVar.addJavascriptInterface(iVar, "gJavaBroker");
    }
}
