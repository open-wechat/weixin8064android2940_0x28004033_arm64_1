package jk;

import android.media.AudioManager;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes10.dex */
public final class e implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f280444d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ g f280445e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ di5.a f280446f;

    public e(int i16, g gVar, di5.a aVar) {
        this.f280444d = i16;
        this.f280445e = gVar;
        this.f280446f = aVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Object systemService = a3.f181960a.getSystemService("audio");
        kotlin.jvm.internal.o.e(systemService, "null cannot be cast to non-null type android.media.AudioManager");
        AudioManager audioManager = (AudioManager) systemService;
        Integer numValueOf = Integer.valueOf(audioManager.getMode());
        int i16 = this.f280444d;
        m2.j("MicroMsg.AudioRouteManager", "set mode from %d to %d", numValueOf, Integer.valueOf(i16));
        audioManager.setMode(i16);
        this.f280445e.f280458n = i16;
        di5.a aVar = this.f280446f;
        if (aVar != null) {
        }
    }
}
