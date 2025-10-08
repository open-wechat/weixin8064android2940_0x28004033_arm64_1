package com.tencent.mm.plugin.scanner.model;

/* loaded from: classes10.dex */
public final class e implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ j1 f149515d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f149516e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ g f149517f;

    public e(j1 j1Var, int i16, g gVar) {
        this.f149515d = j1Var;
        this.f149516e = i16;
        this.f149517f = gVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        c cVar;
        j1 result = this.f149515d;
        int i16 = this.f149516e;
        result.f149632h = i16;
        Integer numValueOf = Integer.valueOf(i16);
        Boolean boolValueOf = Boolean.valueOf(result.f149625a);
        g gVar = this.f149517f;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AiScanImageUploader", "onScanSuccess source: %d, showResult: %b, isFinish: %b, isCancelled: %b", numValueOf, boolValueOf, Boolean.valueOf(gVar.f149537c), Boolean.valueOf(gVar.f149538d));
        if (gVar.f149537c || gVar.f149538d || (cVar = gVar.f149539e) == null) {
            return;
        }
        kotlin.jvm.internal.o.g(result, "result");
        wn3.b bVar = ((wn3.a) cVar).f394003a.f394004g;
        if (bVar != null) {
            bVar.c(result);
        }
    }
}
