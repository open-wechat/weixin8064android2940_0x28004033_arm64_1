package u01;

/* loaded from: classes9.dex */
public final class k extends com.tencent.mm.modelbase.i {

    /* renamed from: m, reason: collision with root package name */
    public final long f368722m;

    public k(gf5.j request) {
        kotlin.jvm.internal.o.g(request, "request");
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        int i16 = request.f241146o;
        boolean[] zArr = request.f241148q;
        if (i16 > 0) {
            lVar.f66574a = new y0((zArr[4] ? request.f241138d : com.tencent.mm.protobuf.g.f181695b).g(), request.b().f240481d, request.f241146o);
        } else {
            lVar.f66574a = new o0((zArr[4] ? request.f241138d : com.tencent.mm.protobuf.g.f181695b).g(), request.b().f240481d);
        }
        lVar.f66575b = new z0();
        lVar.f66577d = request.b().f240481d;
        gf5.h hVarB = request.b();
        lVar.f66576c = hVarB.f240483f[2] ? hVarB.f240482e : "";
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        lVar.f66583j = request.f241139e;
        lVar.f66584k = request.f241140f;
        int i17 = request.f241144m;
        if (i17 > 0) {
            lVar.f66582i = i17;
        }
        k(lVar.a());
        this.f368722m = request.f241145n;
    }
}
