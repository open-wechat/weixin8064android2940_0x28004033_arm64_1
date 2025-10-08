package com.tencent.mm.ipcinvoker;

import android.os.Bundle;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.WeakHashMap;

/* loaded from: classes6.dex */
public class b0 extends ue0.e implements ye0.b {

    /* renamed from: g */
    public static final Map f64332g = new WeakHashMap();

    /* renamed from: d */
    public final String f64333d;

    /* renamed from: e */
    public r f64334e;

    /* renamed from: f */
    public final boolean f64335f;

    public b0(String str, r rVar, boolean z16) {
        Set hashSet;
        this.f64334e = rVar;
        this.f64333d = str;
        this.f64335f = z16;
        Set set = ye0.a.f435040a;
        if (str != null && str.length() != 0) {
            Map map = ye0.a.f435041b;
            synchronized (map) {
                hashSet = (Set) ((HashMap) map).get(str);
                if (hashSet == null) {
                    hashSet = new HashSet();
                    ((HashMap) map).put(str, hashSet);
                }
            }
            af0.c.b("IPC.ObjectRecycler", "addIntoSet(%s)", str);
            synchronized (hashSet) {
                hashSet.add(this);
            }
        }
        af0.c.b("IPC.IPCInvokeCallbackWrapper", "keep ref of callback(%s)", Integer.valueOf(rVar.hashCode()));
        Map map2 = f64332g;
        synchronized (map2) {
            ((WeakHashMap) map2).put(rVar, new WeakReference(this));
        }
    }

    public void e() {
        Set set;
        r rVar = this.f64334e;
        if (rVar != null) {
            Map map = f64332g;
            synchronized (map) {
                ((WeakHashMap) map).remove(rVar);
            }
        }
        this.f64334e = null;
        String str = this.f64333d;
        Set set2 = ye0.a.f435040a;
        if (str == null || str.length() == 0) {
            return;
        }
        Map map2 = ye0.a.f435041b;
        synchronized (map2) {
            set = (Set) ((HashMap) map2).get(str);
        }
        if (set == null) {
            return;
        }
        af0.c.b("IPC.ObjectRecycler", "removeFromSet(%s)", str);
        synchronized (set) {
            set.remove(this);
        }
    }

    @Override // ue0.f
    public void f(Bundle bundle) {
        boolean z16 = this.f64335f;
        r rVar = this.f64334e;
        if (rVar == null) {
            af0.c.c("IPC.IPCInvokeCallbackWrapper", "callback failed, ref has been release", new Object[0]);
            return;
        }
        if (bundle == null) {
            rVar.a(null);
            return;
        }
        bundle.setClassLoader(d0.class.getClassLoader());
        if (bundle.getBoolean("__command_release_ref")) {
            af0.c.b("IPC.IPCInvokeCallbackWrapper", "release ref of callback(%s)", Integer.valueOf(rVar.hashCode()));
            e();
            return;
        }
        try {
            rVar.a(bundle.getParcelable("__remote_task_result_data"));
        } finally {
            if (z16) {
                e();
            }
        }
    }

    public void finalize() throws Throwable {
        e();
        af0.c.b("IPC.IPCInvokeCallbackWrapper", "finalize(%s)", Integer.valueOf(hashCode()));
        super.finalize();
    }
}
