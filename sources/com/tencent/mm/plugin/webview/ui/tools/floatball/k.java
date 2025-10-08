package com.tencent.mm.plugin.webview.ui.tools.floatball;

import bv4.n0;
import com.tencent.matrix.lifecycle.supervisor.AppExplicitBackgroundOwner;
import com.tencent.mm.plugin.webview.core.c3;
import com.tencent.mm.sdk.platformtools.m2;
import java.lang.ref.SoftReference;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;

/* loaded from: classes6.dex */
public final class k {

    /* renamed from: a */
    public static final k f174155a = new k();

    /* renamed from: b */
    public static final LinkedHashMap f174156b;

    static {
        AppExplicitBackgroundOwner.INSTANCE.addLifecycleCallback(new j());
        f174156b = new LinkedHashMap();
    }

    public final void a(String id6, c3 controller, ik4.x jsapi) {
        kotlin.jvm.internal.o.g(id6, "id");
        kotlin.jvm.internal.o.g(controller, "controller");
        kotlin.jvm.internal.o.g(jsapi, "jsapi");
        int iSa = ((oy1.e) ((iw1.e0) n0.c(iw1.e0.class))).sa(iw1.c0.clicfg_android_search_minimize_keepalive_count, 0);
        LinkedHashMap linkedHashMap = f174156b;
        int size = linkedHashMap.size();
        m2.j("MicroMsg.SearchFloatBallMgr", "cacheSearchWebView " + id6 + ", current:" + size + ", limit:" + iSa, null);
        if (iSa <= 0) {
            return;
        }
        if (iSa <= size) {
            Iterator it = linkedHashMap.entrySet().iterator();
            if (it.hasNext()) {
                Map.Entry entry = (Map.Entry) it.next();
                oh5.o oVar = (oh5.o) ((SoftReference) entry.getValue()).get();
                if (kotlin.jvm.internal.o.b(oVar != null ? (c3) oVar.f319915d : null, controller)) {
                    linkedHashMap.remove(entry.getKey());
                } else {
                    k kVar = f174155a;
                    Object key = entry.getKey();
                    kotlin.jvm.internal.o.f(key, "<get-key>(...)");
                    kVar.c((String) key);
                }
            }
        }
        linkedHashMap.put(id6, new SoftReference(new oh5.o(controller, jsapi, Long.valueOf(System.currentTimeMillis()))));
    }

    public final c3 b(String id6) {
        oh5.o oVar;
        kotlin.jvm.internal.o.g(id6, "id");
        SoftReference softReference = (SoftReference) f174156b.get(id6);
        if (softReference == null || (oVar = (oh5.o) softReference.get()) == null) {
            return null;
        }
        return (c3) oVar.f319915d;
    }

    public final void c(String id6) {
        oh5.o oVar;
        c3 c3Var;
        boolean z16;
        kotlin.jvm.internal.o.g(id6, "id");
        m2.j("MicroMsg.SearchFloatBallMgr", "removeCacheSearchWebView ".concat(id6), null);
        SoftReference softReference = (SoftReference) f174156b.remove(id6);
        if (softReference == null || (oVar = (oh5.o) softReference.get()) == null || (c3Var = (c3) oVar.f319915d) == null || !(z16 = c3Var.K) || !z16) {
            return;
        }
        c3Var.y1();
    }
}
