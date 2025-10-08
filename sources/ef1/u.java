package ef1;

import android.media.AudioManager;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.HashMap;

/* loaded from: classes13.dex */
public final class u extends de5.n {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ HashMap f220848d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ w f220849e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f220850f;

    public u(HashMap map, w wVar, int i16) {
        this.f220848d = map;
        this.f220849e = wVar;
        this.f220850f = i16;
    }

    @Override // java.lang.Runnable
    public void run() {
        w wVar = this.f220849e;
        HashMap map = wVar.f220855d;
        HashMap map2 = this.f220848d;
        boolean z16 = map2 == map;
        int i16 = this.f220850f;
        AudioManager audioManager = wVar.f220854c;
        int streamMaxVolume = z16 ? audioManager.getStreamMaxVolume(i16) : audioManager.getStreamVolume(i16);
        map2.put(Integer.valueOf(i16), Integer.valueOf(streamMaxVolume));
        m2.j(wVar.f220852a, "update volume value=" + streamMaxVolume + ", type=" + i16 + ", isMax=" + z16, null);
    }
}
