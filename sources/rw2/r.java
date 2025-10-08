package rw2;

import com.tencent.mm.sdk.platformtools.m2;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes8.dex */
public class r implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ v93.a f350344d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f350345e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f350346f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f350347g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ byte[] f350348h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ long f350349i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ u f350350m;

    public r(u uVar, v93.a aVar, int i16, int i17, int i18, byte[] bArr, long j16) {
        this.f350350m = uVar;
        this.f350344d = aVar;
        this.f350345e = i16;
        this.f350346f = i17;
        this.f350347g = i18;
        this.f350348h = bArr;
        this.f350349i = j16;
    }

    @Override // java.lang.Runnable
    public void run() throws IOException {
        Map map = this.f350350m.f350359a.f350299i;
        v93.a aVar = this.f350344d;
        q31.b bVar = (q31.b) ((HashMap) map).get(Short.valueOf(aVar.f380350a));
        int i16 = this.f350346f;
        if (bVar != null) {
            bVar.d((short) i16, this.f350347g, this.f350348h, this.f350349i);
            return;
        }
        m2.e("MicroMsg.GameLiveAppbrandAudioMgrService", "[hilive] AbstractAudioOutputListener onOutput failed, sessionId: " + ((int) aVar.f380350a) + " audioType: " + aVar.f380351b + " audioId: " + aVar.f380352c + " format: " + this.f350345e + " channel: " + i16 + " samplerate: " + this.f350347g + " size: " + this.f350348h.length, null);
    }
}
