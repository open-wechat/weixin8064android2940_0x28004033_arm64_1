package com.tencent.mm.plugin.webview.webcompt;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import wq4.zr3;

/* loaded from: classes6.dex */
public final class l0 extends HashMap {

    /* renamed from: d */
    public final int f177667d;

    /* renamed from: e */
    public int f177668e;

    /* renamed from: f */
    public final k f177669f;

    /* renamed from: g */
    public final HashMap f177670g;

    public l0() {
        int iCurrentTimeMillis = (int) (System.currentTimeMillis() % 1000);
        this.f177667d = iCurrentTimeMillis;
        this.f177668e = -1;
        this.f177669f = new k(iCurrentTimeMillis, true, false, 4, null);
        this.f177670g = new HashMap();
    }

    public final void a(s1 reporter) {
        int i16;
        kotlin.jvm.internal.o.g(reporter, "reporter");
        h0 h0Var = f1.f177608e;
        m2.j("MicroMsg.WebComponent", "clear workerManager#" + this.f177667d, null);
        Iterator it = entrySet().iterator();
        int i17 = -1;
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            k0 k0Var = (k0) entry.getValue();
            boolean z16 = k0Var.f177652d;
            int i18 = k0Var.f177649a;
            zr3 zr3Var = k0Var.f177650b;
            if (!z16 && k0Var.f177653e) {
                HashMap map = this.f177670g;
                if (!map.containsKey(entry.getKey())) {
                    k0Var.f177654f = true;
                    k0Var.f177660l = null;
                    h0 h0Var2 = f1.f177608e;
                    m2.j("MicroMsg.WebComponent", "WebComptWorker.recycle " + k0Var.f177655g + '@' + zr3Var.f416346d + ':' + i18, null);
                    map.put(entry.getKey(), k0Var);
                    reporter.a(b.Q);
                }
            }
            if (k0Var.f177652d || i18 != (i16 = this.f177668e)) {
                String name = zr3Var.f416346d;
                kotlin.jvm.internal.o.f(name, "name");
                k0Var.f177651c.e(name, "onWebComptDestroy", "{}");
                k0Var.a().destroy();
            } else {
                i17 = i16;
            }
        }
        this.f177668e = i17;
        clear();
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ boolean containsKey(Object obj) {
        if (obj instanceof String) {
            return super.containsKey((String) obj);
        }
        return false;
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ boolean containsValue(Object obj) {
        if (obj instanceof k0) {
            return super.containsValue((k0) obj);
        }
        return false;
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ Object get(Object obj) {
        if (obj instanceof String) {
            return (k0) super.get((String) obj);
        }
        return null;
    }

    @Override // java.util.HashMap, java.util.Map
    public final /* bridge */ Object getOrDefault(Object obj, Object obj2) {
        return !(obj instanceof String) ? obj2 : (k0) super.getOrDefault((String) obj, (k0) obj2);
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ Object remove(Object obj) {
        if (obj instanceof String) {
            return (k0) super.remove((String) obj);
        }
        return null;
    }

    @Override // java.util.HashMap, java.util.Map
    public final /* bridge */ boolean remove(Object obj, Object obj2) {
        if ((obj instanceof String) && (obj2 instanceof k0)) {
            return super.remove((String) obj, (k0) obj2);
        }
        return false;
    }
}
