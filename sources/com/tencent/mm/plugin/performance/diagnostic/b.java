package com.tencent.mm.plugin.performance.diagnostic;

import java.util.ArrayList;

/* loaded from: classes11.dex */
public class b extends sg0.x {
    @Override // sg0.t
    public void b() {
        ArrayList arrayList = c.f144109a;
        synchronized (arrayList) {
            c.f144110b = true;
            ql3.f.INSTANCE.b(arrayList, false);
            arrayList.clear();
        }
    }
}
