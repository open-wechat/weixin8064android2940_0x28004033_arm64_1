package mf1;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes13.dex */
public final class f implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ h f304736d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f304737e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ di5.a f304738f;

    public f(h hVar, int i16, di5.a aVar) {
        this.f304736d = hVar;
        this.f304737e = i16;
        this.f304738f = aVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        h hVar = this.f304736d;
        Integer numValueOf = Integer.valueOf(hVar.e());
        int i16 = this.f304737e;
        m2.j("MicroMsg.BaseAudioManager", "set mode from %d to %d", numValueOf, Integer.valueOf(i16));
        hVar.c().setMode(i16);
        di5.a aVar = this.f304738f;
        if (aVar != null) {
        }
    }
}
