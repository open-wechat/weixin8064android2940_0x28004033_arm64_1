package p62;

/* loaded from: classes8.dex */
public final class j2 implements t21.i {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ k2 f324846a;

    public j2(k2 k2Var) {
        this.f324846a = k2Var;
    }

    @Override // t21.i
    public void a(t21.h hVar, boolean z16) {
        t21.c cVar;
        t21.c cVar2;
        t21.c cVar3;
        t21.c cVar4;
        k2 k2Var = this.f324846a;
        String str = k2Var.f324878e;
        StringBuilder sb6 = new StringBuilder("onMute mute:");
        sb6.append(z16);
        sb6.append(" device[");
        sb6.append((hVar == null || (cVar4 = hVar.f360317a) == null) ? null : cVar4.f360309g);
        sb6.append(',');
        sb6.append((hVar == null || (cVar3 = hVar.f360317a) == null) ? null : cVar3.f360311i);
        sb6.append("] liveData.business(LiveCastScreenSlice::class.java).selectedDevice[");
        t21.h hVar2 = ((h62.i) k2Var.f324877d.a(h62.i.class)).f259273f;
        sb6.append((hVar2 == null || (cVar2 = hVar2.f360317a) == null) ? null : cVar2.f360309g);
        sb6.append(',');
        t21.h hVar3 = ((h62.i) k2Var.f324877d.a(h62.i.class)).f259273f;
        sb6.append((hVar3 == null || (cVar = hVar3.f360317a) == null) ? null : cVar.f360311i);
        sb6.append(']');
        com.tencent.mm.sdk.platformtools.m2.j(str, sb6.toString(), null);
        kotlin.jvm.internal.o.b(hVar, ((h62.i) k2Var.f324877d.a(h62.i.class)).f259273f);
    }

    @Override // t21.i
    public void b(t21.h hVar) {
        t21.c cVar;
        t21.c cVar2;
        t21.c cVar3;
        t21.c cVar4;
        k2 k2Var = this.f324846a;
        String str = k2Var.f324878e;
        StringBuilder sb6 = new StringBuilder("onPause device[");
        sb6.append((hVar == null || (cVar4 = hVar.f360317a) == null) ? null : cVar4.f360309g);
        sb6.append(',');
        sb6.append((hVar == null || (cVar3 = hVar.f360317a) == null) ? null : cVar3.f360311i);
        sb6.append("] liveData.business(LiveCastScreenSlice::class.java).selectedDevice[");
        t21.h hVar2 = ((h62.i) k2Var.f324877d.a(h62.i.class)).f259273f;
        sb6.append((hVar2 == null || (cVar2 = hVar2.f360317a) == null) ? null : cVar2.f360309g);
        sb6.append(',');
        t21.h hVar3 = ((h62.i) k2Var.f324877d.a(h62.i.class)).f259273f;
        sb6.append((hVar3 == null || (cVar = hVar3.f360317a) == null) ? null : cVar.f360311i);
        sb6.append(']');
        com.tencent.mm.sdk.platformtools.m2.j(str, sb6.toString(), null);
        kotlin.jvm.internal.o.b(hVar, ((h62.i) k2Var.f324877d.a(h62.i.class)).f259273f);
    }

    @Override // t21.i
    public void c(t21.h hVar) {
        t21.c cVar;
        t21.c cVar2;
        t21.c cVar3;
        t21.c cVar4;
        k2 k2Var = this.f324846a;
        String str = k2Var.f324878e;
        StringBuilder sb6 = new StringBuilder("onStop device[");
        sb6.append((hVar == null || (cVar4 = hVar.f360317a) == null) ? null : cVar4.f360309g);
        sb6.append(',');
        sb6.append((hVar == null || (cVar3 = hVar.f360317a) == null) ? null : cVar3.f360311i);
        sb6.append("] liveData.business(LiveCastScreenSlice::class.java).selectedDevice[");
        tb2.e eVar = k2Var.f324877d;
        t21.h hVar2 = ((h62.i) eVar.a(h62.i.class)).f259273f;
        sb6.append((hVar2 == null || (cVar2 = hVar2.f360317a) == null) ? null : cVar2.f360309g);
        sb6.append(',');
        t21.h hVar3 = ((h62.i) eVar.a(h62.i.class)).f259273f;
        sb6.append((hVar3 == null || (cVar = hVar3.f360317a) == null) ? null : cVar.f360311i);
        sb6.append(']');
        com.tencent.mm.sdk.platformtools.m2.j(str, sb6.toString(), null);
        if (kotlin.jvm.internal.o.b(hVar, ((h62.i) eVar.a(h62.i.class)).f259273f)) {
            t21.h hVar4 = ((h62.i) eVar.a(h62.i.class)).f259273f;
            if (hVar4 != null) {
                hVar4.f360321e.f360333a = t21.j.Stopped;
            }
            ((zd2.v0) eVar.a(zd2.v0.class)).f444230u4 = null;
            c2 c2Var = k2Var.f324882i;
            if (c2Var != null) {
                ah0.v.V(new t2((b3) c2Var, ((h62.i) eVar.a(h62.i.class)).f259273f));
            }
            ((h62.i) eVar.a(h62.i.class)).f259273f = null;
        }
    }

    @Override // t21.i
    public void d(t21.h hVar) {
        t21.c cVar;
        t21.c cVar2;
        t21.c cVar3;
        t21.c cVar4;
        k2 k2Var = this.f324846a;
        String str = k2Var.f324878e;
        StringBuilder sb6 = new StringBuilder("onPlay device[");
        sb6.append((hVar == null || (cVar4 = hVar.f360317a) == null) ? null : cVar4.f360309g);
        sb6.append(',');
        sb6.append((hVar == null || (cVar3 = hVar.f360317a) == null) ? null : cVar3.f360311i);
        sb6.append("] liveData.business(LiveCastScreenSlice::class.java).selectedDevice[");
        t21.h hVar2 = ((h62.i) k2Var.f324877d.a(h62.i.class)).f259273f;
        sb6.append((hVar2 == null || (cVar2 = hVar2.f360317a) == null) ? null : cVar2.f360309g);
        sb6.append(',');
        t21.h hVar3 = ((h62.i) k2Var.f324877d.a(h62.i.class)).f259273f;
        sb6.append((hVar3 == null || (cVar = hVar3.f360317a) == null) ? null : cVar.f360311i);
        sb6.append(']');
        com.tencent.mm.sdk.platformtools.m2.j(str, sb6.toString(), null);
        kotlin.jvm.internal.o.b(hVar, ((h62.i) k2Var.f324877d.a(h62.i.class)).f259273f);
    }

    @Override // t21.i
    public void e(t21.h hVar, int i16) {
        t21.c cVar;
        t21.c cVar2;
        t21.c cVar3;
        t21.c cVar4;
        k2 k2Var = this.f324846a;
        String str = k2Var.f324878e;
        StringBuilder sb6 = new StringBuilder("onProgress progress:");
        sb6.append(i16);
        sb6.append(" device[");
        sb6.append((hVar == null || (cVar4 = hVar.f360317a) == null) ? null : cVar4.f360309g);
        sb6.append(',');
        sb6.append((hVar == null || (cVar3 = hVar.f360317a) == null) ? null : cVar3.f360311i);
        sb6.append("] liveData.business(LiveCastScreenSlice::class.java).selectedDevice[");
        t21.h hVar2 = ((h62.i) k2Var.f324877d.a(h62.i.class)).f259273f;
        sb6.append((hVar2 == null || (cVar2 = hVar2.f360317a) == null) ? null : cVar2.f360309g);
        sb6.append(',');
        t21.h hVar3 = ((h62.i) k2Var.f324877d.a(h62.i.class)).f259273f;
        sb6.append((hVar3 == null || (cVar = hVar3.f360317a) == null) ? null : cVar.f360311i);
        sb6.append(']');
        com.tencent.mm.sdk.platformtools.m2.j(str, sb6.toString(), null);
        kotlin.jvm.internal.o.b(hVar, ((h62.i) k2Var.f324877d.a(h62.i.class)).f259273f);
    }

    @Override // t21.i
    public void f(t21.h hVar, int i16) {
        t21.c cVar;
        t21.c cVar2;
        t21.c cVar3;
        t21.c cVar4;
        k2 k2Var = this.f324846a;
        String str = k2Var.f324878e;
        StringBuilder sb6 = new StringBuilder("onVolume vol:");
        sb6.append(i16);
        sb6.append(" device[");
        sb6.append((hVar == null || (cVar4 = hVar.f360317a) == null) ? null : cVar4.f360309g);
        sb6.append(',');
        sb6.append((hVar == null || (cVar3 = hVar.f360317a) == null) ? null : cVar3.f360311i);
        sb6.append("] liveData.business(LiveCastScreenSlice::class.java).selectedDevice[");
        t21.h hVar2 = ((h62.i) k2Var.f324877d.a(h62.i.class)).f259273f;
        sb6.append((hVar2 == null || (cVar2 = hVar2.f360317a) == null) ? null : cVar2.f360309g);
        sb6.append(',');
        t21.h hVar3 = ((h62.i) k2Var.f324877d.a(h62.i.class)).f259273f;
        sb6.append((hVar3 == null || (cVar = hVar3.f360317a) == null) ? null : cVar.f360311i);
        sb6.append(']');
        com.tencent.mm.sdk.platformtools.m2.j(str, sb6.toString(), null);
        kotlin.jvm.internal.o.b(hVar, ((h62.i) k2Var.f324877d.a(h62.i.class)).f259273f);
    }
}
