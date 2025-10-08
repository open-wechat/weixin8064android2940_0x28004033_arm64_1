package com.tencent.matrix.lifecycle.supervisor;

import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes11.dex */
public final class v {

    /* renamed from: f, reason: collision with root package name */
    public static final v f34296f = new v();

    /* renamed from: a, reason: collision with root package name */
    public static final oh5.g f34291a = oh5.h.a(s.f34284d);

    /* renamed from: b, reason: collision with root package name */
    public static final oh5.g f34292b = oh5.h.a(t.f34286d);

    /* renamed from: c, reason: collision with root package name */
    public static final ArrayList f34293c = new ArrayList();

    /* renamed from: d, reason: collision with root package name */
    public static final ArrayList f34294d = new ArrayList();

    /* renamed from: e, reason: collision with root package name */
    public static final d f34295e = new u();

    public static final String a(v vVar) {
        vVar.getClass();
        return (String) ((oh5.n) f34291a).getValue();
    }

    public static final boolean b(v vVar, ArrayList arrayList, String str, String str2, Integer num) {
        boolean zBooleanValue;
        vVar.getClass();
        Iterator it = arrayList.iterator();
        while (true) {
            boolean z16 = false;
            while (it.hasNext()) {
                di5.q qVar = (di5.q) it.next();
                d0 d0Var = d0.f34247k;
                String strB = d0Var.b();
                try {
                    zBooleanValue = ((Boolean) qVar.invoke(str, str2, num)).booleanValue();
                    if (zBooleanValue) {
                        vi.j.b(d0Var.b(), qVar.getClass() + " try to rescue process", new Object[0]);
                    }
                } catch (Throwable th6) {
                    vi.j.d(strB, th6, "", new Object[0]);
                }
                if (z16 || zBooleanValue) {
                    z16 = true;
                }
            }
            return z16;
        }
    }

    public final p c() {
        return (p) ((oh5.n) f34292b).getValue();
    }
}
