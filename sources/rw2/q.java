package rw2;

import bv4.n0;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes8.dex */
public class q implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ v93.a f350342d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ u f350343e;

    public q(u uVar, v93.a aVar) {
        this.f350343e = uVar;
        this.f350342d = aVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        u uVar = this.f350343e;
        Map map = uVar.f350359a.f350299i;
        v93.a aVar = this.f350342d;
        Short shValueOf = Short.valueOf(aVar.f380350a);
        boolean zBooleanValue = ((Boolean) ((oh5.n) ((j20.u) n0.c(j20.u.class)).f276171d).getValue()).booleanValue();
        short s16 = aVar.f380350a;
        ((HashMap) map).put(shValueOf, new q31.b(s16, zBooleanValue));
        m2.j("MicroMsg.GameLiveAppbrandAudioMgrService", "[hilive] AbstractAudioOutputListener onStart sessionId: " + ((int) s16) + " audioType: " + aVar.f380351b + " audioId: " + aVar.f380352c + " streams: " + ((HashMap) uVar.f350359a.f350299i).size(), null);
    }
}
