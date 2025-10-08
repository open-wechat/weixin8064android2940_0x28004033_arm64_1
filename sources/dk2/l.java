package dk2;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.thumbplayer.api.proxy.ITPPreloadProxy;

/* loaded from: classes11.dex */
public final class l implements ITPPreloadProxy.IPreloadListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ m f212142a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f212143b;

    public l(m mVar, String str) {
        this.f212142a = mVar;
        this.f212143b = str;
    }

    @Override // com.tencent.thumbplayer.api.proxy.ITPPreloadProxy.IPreloadListener
    public void onPrepareDownloadProgressUpdate(int i16, int i17, long j16, long j17) {
        m2.j("LiveReplayTransitionPreloadSlice", "preloadTTPlayer  onPrepareDownloadProgressUpdate   fileId(replayTransitionId):" + this.f212143b + "   playableDurationMS:" + i16 + "  currentDownloadSizeByte\uff1a" + j16 + "   totalFileSizeByte:" + j17, null);
    }

    @Override // com.tencent.thumbplayer.api.proxy.ITPPreloadProxy.IPreloadListener
    public void onPrepareError() {
        this.f212142a.f212145e = 0;
        m2.e("LiveReplayTransitionPreloadSlice", "preloadTTPlayer  onPrepareError  fileId(replayTransitionId):" + this.f212143b, null);
    }

    @Override // com.tencent.thumbplayer.api.proxy.ITPPreloadProxy.IPreloadListener
    public void onPrepareSuccess() {
        this.f212142a.f212145e = 0;
        m2.j("LiveReplayTransitionPreloadSlice", "preloadTTPlayer  onPrepareSuccess  fileId(replayTransitionId):" + this.f212143b, null);
    }
}
