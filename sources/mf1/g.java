package mf1;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes13.dex */
public final class g implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ h f304739d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f304740e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ di5.a f304741f;

    public g(h hVar, int i16, di5.a aVar) {
        this.f304739d = hVar;
        this.f304740e = i16;
        this.f304741f = aVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        h hVar = this.f304739d;
        Integer numValueOf = Integer.valueOf(hVar.e());
        int i16 = this.f304740e;
        m2.j("MicroMsg.BaseAudioManager", "set mode from %d to %d", numValueOf, Integer.valueOf(i16));
        hVar.c().setMode(i16);
        di5.a aVar = this.f304741f;
        if (aVar != null) {
        }
    }
}
