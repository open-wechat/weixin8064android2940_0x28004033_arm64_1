package rw2;

import com.tencent.mm.sdk.platformtools.m2;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes8.dex */
public class s implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ v93.a f350351d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f350352e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f350353f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f350354g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ float[] f350355h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ u f350356i;

    public s(u uVar, v93.a aVar, int i16, int i17, int i18, float[] fArr) {
        this.f350356i = uVar;
        this.f350351d = aVar;
        this.f350352e = i16;
        this.f350353f = i17;
        this.f350354g = i18;
        this.f350355h = fArr;
    }

    @Override // java.lang.Runnable
    public void run() throws IOException {
        Map map = this.f350356i.f350359a.f350299i;
        v93.a aVar = this.f350351d;
        q31.b bVar = (q31.b) ((HashMap) map).get(Short.valueOf(aVar.f380350a));
        float[] fArr = this.f350355h;
        int i16 = this.f350354g;
        int i17 = this.f350353f;
        if (bVar != null) {
            bVar.e((short) i17, i16, fArr);
            return;
        }
        m2.e("MicroMsg.GameLiveAppbrandAudioMgrService", "[hilive] AbstractAudioOutputListener onOutput failed, sessionId: " + ((int) aVar.f380350a) + " audioType: " + aVar.f380351b + " audioId: " + aVar.f380352c + " format: " + this.f350352e + " channel: " + i17 + " samplerate: " + i16 + " size: " + fArr.length, null);
    }
}
