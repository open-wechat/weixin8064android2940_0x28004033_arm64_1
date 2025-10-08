package com.tencent.mm.plugin.appbrand.launching;

/* loaded from: classes8.dex */
public final class t implements zc1.k {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f80309a;

    public t(String str) {
        this.f80309a = str;
    }

    @Override // zc1.k
    public boolean invoke(Object obj) {
        v task = (v) obj;
        kotlin.jvm.internal.o.g(task, "task");
        boolean zB = kotlin.jvm.internal.o.b(task.f80371a, this.f80309a);
        if (zB) {
            try {
                task.f80376f.cancel(true);
            } catch (Exception unused) {
            }
        }
        return zB;
    }
}
