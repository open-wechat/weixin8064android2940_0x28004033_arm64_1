package com.tencent.mm.plugin.appbrand.launch.magicbrush_frame;

import com.tencent.mm.plugin.appbrand.task.w1;
import java.util.Iterator;
import java.util.concurrent.ConcurrentSkipListSet;

/* loaded from: classes8.dex */
public final class k0 implements w1 {

    /* renamed from: a */
    public static final k0 f79429a = new k0();

    /* renamed from: b */
    public static final ConcurrentSkipListSet f79430b = new ConcurrentSkipListSet(j0.f79421d);

    public void a(String appId, int i16) {
        kotlin.jvm.internal.o.g(appId, "appId");
        Iterator it = f79430b.iterator();
        kotlin.jvm.internal.o.f(it, "iterator(...)");
        while (it.hasNext()) {
            vb1.y yVar = (vb1.y) it.next();
            if (kotlin.jvm.internal.o.b(yVar.c(), appId) && yVar.f380787g == i16) {
                try {
                    yVar.b();
                } finally {
                    it.remove();
                }
            }
        }
    }
}
