package rw2;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.HashMap;

/* loaded from: classes8.dex */
public class t implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ v93.a f350357d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ u f350358e;

    public t(u uVar, v93.a aVar) {
        this.f350358e = uVar;
        this.f350357d = aVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        StringBuilder sb6 = new StringBuilder("[hilive] AbstractAudioOutputListener onStop sessionId: ");
        v93.a aVar = this.f350357d;
        sb6.append((int) aVar.f380350a);
        sb6.append(" audioType: ");
        sb6.append(aVar.f380351b);
        sb6.append(" audioId: ");
        sb6.append(aVar.f380352c);
        sb6.append(" streams: ");
        u uVar = this.f350358e;
        sb6.append(((HashMap) uVar.f350359a.f350299i).size());
        m2.j("MicroMsg.GameLiveAppbrandAudioMgrService", sb6.toString(), null);
        q31.b bVar = (q31.b) ((HashMap) uVar.f350359a.f350299i).remove(Short.valueOf(aVar.f380350a));
        if (bVar != null) {
            bVar.c();
            return;
        }
        m2.e("MicroMsg.GameLiveAppbrandAudioMgrService", "[hilive] AbstractAudioOutputListener onStop, not found sessionId: " + ((int) aVar.f380350a) + " audioType: " + aVar.f380351b + " audioId: " + aVar.f380352c + " streams: " + ((HashMap) uVar.f350359a.f350299i).size(), null);
    }
}
