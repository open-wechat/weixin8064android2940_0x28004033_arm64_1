package com.tencent.mm.feature.performance.adpf;

/* loaded from: classes10.dex */
public final class a implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ b f63442d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f63443e;

    public a(b bVar, int i16) {
        this.f63442d = bVar;
        this.f63443e = i16;
    }

    @Override // java.lang.Runnable
    public final void run() {
        StringBuilder sb6 = new StringBuilder();
        b bVar = this.f63442d;
        sb6.append(bVar.f63450e);
        sb6.append('(');
        sb6.append(bVar.f63448c.e());
        sb6.append(')');
        zn.a.a(10002, "ThreadProfiler", null, null, "AdpfInspect", "alert", sb6.toString(), c.b(this.f63443e));
    }
}
