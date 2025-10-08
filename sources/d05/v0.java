package d05;

import androidx.lifecycle.l1;
import java.lang.reflect.Field;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;

/* loaded from: classes8.dex */
public final class v0 extends l1 {

    /* renamed from: b */
    public boolean f207376b;

    /* renamed from: c */
    public final Object f207377c;

    /* renamed from: d */
    public boolean f207378d;

    /* renamed from: e */
    public final HashMap f207379e;

    /* renamed from: f */
    public final oh5.g f207380f;

    public v0(boolean z16) throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
        this.f207376b = z16;
        this.f207377c = new Object();
        this.f207380f = oh5.h.a(u0.f207373d);
        Field declaredField = l1.class.getDeclaredField("a");
        declaredField.setAccessible(true);
        t0 t0Var = new t0(this);
        this.f207379e = t0Var;
        declaredField.set(this, t0Var);
    }

    public final void b(di5.l isExecuteOnCleared) {
        kotlin.jvm.internal.o.g(isExecuteOnCleared, "isExecuteOnCleared");
        HashMap map = this.f207379e;
        if (map != null) {
            synchronized (this.f207377c) {
                this.f207376b = true;
                HashMap map2 = new HashMap(map);
                HashMap map3 = new HashMap();
                Set<Map.Entry> setEntrySet = map.entrySet();
                kotlin.jvm.internal.o.f(setEntrySet, "<get-entries>(...)");
                for (Map.Entry entry : setEntrySet) {
                    Object value = entry.getValue();
                    kotlin.jvm.internal.o.f(value, "<get-value>(...)");
                    if (((Boolean) isExecuteOnCleared.invoke(value)).booleanValue()) {
                        Object key = entry.getKey();
                        kotlin.jvm.internal.o.f(key, "<get-key>(...)");
                        Object value2 = entry.getValue();
                        kotlin.jvm.internal.o.f(value2, "<get-value>(...)");
                        map3.put(key, value2);
                    }
                }
                map.clear();
                map.putAll(map3);
                a();
                map.putAll(map2);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x000d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.String toString() {
        /*
            r2 = this;
            java.lang.Object r0 = r2.f207377c
            monitor-enter(r0)
            java.util.HashMap r1 = r2.f207379e     // Catch: java.lang.Throwable -> L11
            if (r1 == 0) goto Ld
            java.lang.String r1 = r1.toString()     // Catch: java.lang.Throwable -> L11
            if (r1 != 0) goto Lf
        Ld:
            java.lang.String r1 = "null"
        Lf:
            monitor-exit(r0)
            return r1
        L11:
            r1 = move-exception
            monitor-exit(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: d05.v0.toString():java.lang.String");
    }

    public /* synthetic */ v0(boolean z16, int i16, kotlin.jvm.internal.i iVar) {
        this((i16 & 1) != 0 ? false : z16);
    }
}
