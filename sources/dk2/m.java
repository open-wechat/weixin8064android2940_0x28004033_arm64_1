package dk2;

import com.tencent.mm.sdk.platformtools.m2;
import d05.k0;
import rd5.t0;
import wq4.ah1;
import wq4.ps;

/* loaded from: classes3.dex */
public final class m extends k0 {

    /* renamed from: d, reason: collision with root package name */
    public String f212144d = "";

    /* renamed from: e, reason: collision with root package name */
    public int f212145e;

    /* renamed from: f, reason: collision with root package name */
    public de5.c f212146f;

    /* renamed from: g, reason: collision with root package name */
    public long f212147g;

    public final void A3(int i16) {
        m2.j("LiveReplayTransitionPreloadSlice", "cancelPreloadTask source:" + i16 + ",preloadId:" + this.f212145e + '!', null);
        de5.c cVar = this.f212146f;
        if (cVar != null) {
            cVar.cancel(true);
        }
        this.f212145e = 0;
        this.f212146f = null;
    }

    public final void B3(String str, ps psVar, ah1 ah1Var) {
        String str2 = psVar.f407593e;
        long j16 = ah1Var.getLong(7);
        this.f212147g = j16;
        long jCurrentTimeMillis = (j16 * 1000) - System.currentTimeMillis();
        if (jCurrentTimeMillis < 0) {
            jCurrentTimeMillis = 0;
        }
        this.f212144d = str;
        this.f212146f = ((t0) t0.f344539d).j(new k(this, str, str2, ah1Var), jCurrentTimeMillis);
        m2.j("LiveReplayTransitionPreloadSlice", "execPreloadTask taskId(replayTransitionId):" + this.f212144d + ", preloadUrl:" + str2 + " ,lastWorkExcuteTime:" + this.f212147g + ",delayTime:" + jCurrentTimeMillis + '!', null);
    }

    public final String C3() {
        return "taskId:" + this.f212144d + ",preloadId:" + this.f212145e + ",preloadWork is null:true";
    }

    @Override // d05.e, androidx.lifecycle.c1
    public void onCleared() {
        m2.j("LiveReplayTransitionPreloadSlice", "onCleared " + C3(), null);
        A3(5);
        super.onCleared();
    }
}
