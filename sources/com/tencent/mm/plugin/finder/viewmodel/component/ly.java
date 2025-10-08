package com.tencent.mm.plugin.finder.viewmodel.component;

/* loaded from: classes8.dex */
public final class ly implements t21.i {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ qy f127055a;

    public ly(qy qyVar) {
        this.f127055a = qyVar;
    }

    @Override // t21.i
    public void a(t21.h hVar, boolean z16) {
        t21.c cVar;
        t21.c cVar2;
        t21.c cVar3;
        t21.c cVar4;
        StringBuilder sb6 = new StringBuilder("subEventListener: onMute mute=");
        sb6.append(z16);
        sb6.append(" device[");
        sb6.append((hVar == null || (cVar4 = hVar.f360317a) == null) ? null : cVar4.f360309g);
        sb6.append(',');
        sb6.append((hVar == null || (cVar3 = hVar.f360317a) == null) ? null : cVar3.f360311i);
        sb6.append("] selectedDevice[");
        qy qyVar = this.f127055a;
        t21.h hVar2 = qyVar.f127555w;
        sb6.append((hVar2 == null || (cVar2 = hVar2.f360317a) == null) ? null : cVar2.f360309g);
        sb6.append(',');
        t21.h hVar3 = qyVar.f127555w;
        sb6.append((hVar3 == null || (cVar = hVar3.f360317a) == null) ? null : cVar.f360311i);
        sb6.append(']');
        com.tencent.mm.sdk.platformtools.m2.j("FinderProjectionScreenUIC", sb6.toString(), null);
        kotlin.jvm.internal.o.b(hVar, qyVar.f127555w);
    }

    @Override // t21.i
    public void b(t21.h hVar) {
        t21.c cVar;
        t21.c cVar2;
        t21.c cVar3;
        t21.c cVar4;
        StringBuilder sb6 = new StringBuilder("subEventListener: onPause device[");
        sb6.append((hVar == null || (cVar4 = hVar.f360317a) == null) ? null : cVar4.f360309g);
        sb6.append(',');
        sb6.append((hVar == null || (cVar3 = hVar.f360317a) == null) ? null : cVar3.f360311i);
        sb6.append("] selectedDevice[");
        qy qyVar = this.f127055a;
        t21.h hVar2 = qyVar.f127555w;
        sb6.append((hVar2 == null || (cVar2 = hVar2.f360317a) == null) ? null : cVar2.f360309g);
        sb6.append(',');
        t21.h hVar3 = qyVar.f127555w;
        sb6.append((hVar3 == null || (cVar = hVar3.f360317a) == null) ? null : cVar.f360311i);
        sb6.append(']');
        com.tencent.mm.sdk.platformtools.m2.j("FinderProjectionScreenUIC", sb6.toString(), null);
        kotlin.jvm.internal.o.b(hVar, qyVar.f127555w);
    }

    @Override // t21.i
    public void c(t21.h hVar) {
        t21.c cVar;
        t21.c cVar2;
        t21.c cVar3;
        t21.c cVar4;
        StringBuilder sb6 = new StringBuilder("subEventListener: onStop device[");
        sb6.append((hVar == null || (cVar4 = hVar.f360317a) == null) ? null : cVar4.f360309g);
        sb6.append(',');
        sb6.append((hVar == null || (cVar3 = hVar.f360317a) == null) ? null : cVar3.f360311i);
        sb6.append("] selectedDevice[");
        qy qyVar = this.f127055a;
        t21.h hVar2 = qyVar.f127555w;
        sb6.append((hVar2 == null || (cVar2 = hVar2.f360317a) == null) ? null : cVar2.f360309g);
        sb6.append(',');
        t21.h hVar3 = qyVar.f127555w;
        sb6.append((hVar3 == null || (cVar = hVar3.f360317a) == null) ? null : cVar.f360311i);
        sb6.append(']');
        com.tencent.mm.sdk.platformtools.m2.j("FinderProjectionScreenUIC", sb6.toString(), null);
        if (kotlin.jvm.internal.o.b(hVar, qyVar.f127555w)) {
            ah0.v.V(new ky(qyVar));
        }
    }

    @Override // t21.i
    public void d(t21.h hVar) {
        t21.c cVar;
        t21.c cVar2;
        t21.c cVar3;
        t21.c cVar4;
        StringBuilder sb6 = new StringBuilder("subEventListener: onPlay device[");
        sb6.append((hVar == null || (cVar4 = hVar.f360317a) == null) ? null : cVar4.f360309g);
        sb6.append(',');
        sb6.append((hVar == null || (cVar3 = hVar.f360317a) == null) ? null : cVar3.f360311i);
        sb6.append("] selectedDevice[");
        qy qyVar = this.f127055a;
        t21.h hVar2 = qyVar.f127555w;
        sb6.append((hVar2 == null || (cVar2 = hVar2.f360317a) == null) ? null : cVar2.f360309g);
        sb6.append(',');
        t21.h hVar3 = qyVar.f127555w;
        sb6.append((hVar3 == null || (cVar = hVar3.f360317a) == null) ? null : cVar.f360311i);
        sb6.append(']');
        com.tencent.mm.sdk.platformtools.m2.j("FinderProjectionScreenUIC", sb6.toString(), null);
        kotlin.jvm.internal.o.b(hVar, qyVar.f127555w);
    }

    @Override // t21.i
    public void e(t21.h hVar, int i16) {
        t21.c cVar;
        t21.c cVar2;
        t21.c cVar3;
        t21.c cVar4;
        StringBuilder sb6 = new StringBuilder("subEventListener: onProgress progress=");
        sb6.append(i16);
        sb6.append(" device[");
        sb6.append((hVar == null || (cVar4 = hVar.f360317a) == null) ? null : cVar4.f360309g);
        sb6.append(',');
        sb6.append((hVar == null || (cVar3 = hVar.f360317a) == null) ? null : cVar3.f360311i);
        sb6.append("] selectedDevice[");
        qy qyVar = this.f127055a;
        t21.h hVar2 = qyVar.f127555w;
        sb6.append((hVar2 == null || (cVar2 = hVar2.f360317a) == null) ? null : cVar2.f360309g);
        sb6.append(',');
        t21.h hVar3 = qyVar.f127555w;
        sb6.append((hVar3 == null || (cVar = hVar3.f360317a) == null) ? null : cVar.f360311i);
        sb6.append(']');
        com.tencent.mm.sdk.platformtools.m2.j("FinderProjectionScreenUIC", sb6.toString(), null);
        kotlin.jvm.internal.o.b(hVar, qyVar.f127555w);
    }

    @Override // t21.i
    public void f(t21.h hVar, int i16) {
        t21.c cVar;
        t21.c cVar2;
        t21.c cVar3;
        t21.c cVar4;
        StringBuilder sb6 = new StringBuilder("subEventListener: onVolume vol=");
        sb6.append(i16);
        sb6.append(" device[");
        sb6.append((hVar == null || (cVar4 = hVar.f360317a) == null) ? null : cVar4.f360309g);
        sb6.append(',');
        sb6.append((hVar == null || (cVar3 = hVar.f360317a) == null) ? null : cVar3.f360311i);
        sb6.append("] selectedDevice[");
        qy qyVar = this.f127055a;
        t21.h hVar2 = qyVar.f127555w;
        sb6.append((hVar2 == null || (cVar2 = hVar2.f360317a) == null) ? null : cVar2.f360309g);
        sb6.append(',');
        t21.h hVar3 = qyVar.f127555w;
        sb6.append((hVar3 == null || (cVar = hVar3.f360317a) == null) ? null : cVar.f360311i);
        sb6.append(']');
        com.tencent.mm.sdk.platformtools.m2.j("FinderProjectionScreenUIC", sb6.toString(), null);
        kotlin.jvm.internal.o.b(hVar, qyVar.f127555w);
    }
}
