package com.tencent.mm.plugin.appbrand.jsruntime;

import java.util.ArrayList;

/* loaded from: classes8.dex */
public class e implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ b f79069d;

    public e(b bVar) {
        this.f79069d = bVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        ArrayList arrayList;
        synchronized (this.f79069d) {
            arrayList = new ArrayList(this.f79069d.f79056i);
            arrayList.addAll(this.f79069d.f79057m);
            this.f79069d.f79056i.clear();
            this.f79069d.f79057m.clear();
        }
        for (int i16 = 0; i16 < arrayList.size(); i16++) {
            x xVar = (x) arrayList.get(i16);
            if (xVar != null) {
                xVar.onDestroy();
            }
        }
        String str = com.tencent.mm.sdk.platformtools.z.f182616a;
    }
}
