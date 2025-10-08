package com.tencent.mm.plugin.appbrand.av_device_usage;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes8.dex */
public final class u implements androidx.lifecycle.k0 {

    /* renamed from: d */
    public final b41.h f72328d;

    /* renamed from: e */
    public final ArrayList f72329e;

    /* renamed from: f */
    public boolean f72330f;

    public u(b41.h onStatusChange) {
        kotlin.jvm.internal.o.g(onStatusChange, "onStatusChange");
        this.f72328d = onStatusChange;
        this.f72329e = new ArrayList();
    }

    @Override // androidx.lifecycle.k0
    public void onChanged(Object obj) {
        b41.c aVar;
        Object obj2 = null;
        m2.j("MicroMsg.AVDeviceUsageMainService", "onStatusChange, value: " + ((Boolean) obj), null);
        Iterator it = this.f72329e.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            if (((i) next).a()) {
                obj2 = next;
                break;
            }
        }
        i iVar = (i) obj2;
        boolean z16 = iVar != null;
        if (this.f72330f != z16) {
            if (z16) {
                kotlin.jvm.internal.o.d(iVar);
                aVar = new b41.a(s.a(iVar.f72300a));
            } else {
                aVar = b41.b.f11846a;
            }
            this.f72328d.a(aVar);
            this.f72330f = z16;
        }
    }
}
