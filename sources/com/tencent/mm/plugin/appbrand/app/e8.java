package com.tencent.mm.plugin.appbrand.app;

import java.util.List;

/* loaded from: classes4.dex */
public class e8 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ List f70735d;

    public e8(f8 f8Var, List list) {
        this.f70735d = list;
    }

    @Override // java.lang.Runnable
    public void run() {
        i21.d dVar = (i21.d) h9.Ma(i21.d.class);
        if (dVar != null) {
            dVar.x0(this.f70735d);
        }
    }
}
