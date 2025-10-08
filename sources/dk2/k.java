package dk2;

import com.tencent.mm.plugin.finder.assist.j9;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.vfs.w6;
import com.tencent.thumbplayer.api.proxy.ITPPreloadProxy;
import com.tencent.thumbplayer.api.proxy.TPDownloadParamData;
import com.tencent.thumbplayer.api.proxy.TPP2PProxyFactory;
import wq4.ah1;

/* loaded from: classes14.dex */
public final class k implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ m f212138d;

    /* renamed from: e */
    public final /* synthetic */ String f212139e;

    /* renamed from: f */
    public final /* synthetic */ String f212140f;

    /* renamed from: g */
    public final /* synthetic */ ah1 f212141g;

    public k(m mVar, String str, String str2, ah1 ah1Var) {
        this.f212138d = mVar;
        this.f212139e = str;
        this.f212140f = str2;
        this.f212141g = ah1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        String preloadUrl = this.f212140f;
        kotlin.jvm.internal.o.f(preloadUrl, "$preloadUrl");
        long integer = this.f212141g.getInteger(2);
        m mVar = this.f212138d;
        mVar.getClass();
        ITPPreloadProxy iTPPreloadProxyCreatePreloadManager = TPP2PProxyFactory.createPreloadManager(a3.f181960a, 100);
        TPDownloadParamData tPDownloadParamData = new TPDownloadParamData(0);
        tPDownloadParamData.url = preloadUrl;
        String id6 = this.f212139e;
        tPDownloadParamData.setDownloadFileID(id6);
        tPDownloadParamData.setPreloadSize(integer);
        j9 j9Var = j9.f96800a;
        kotlin.jvm.internal.o.g(id6, "id");
        tPDownloadParamData.setSavePath(j9.f96804e + id6);
        w6.e(tPDownloadParamData.getSavePath());
        iTPPreloadProxyCreatePreloadManager.setPreloadListener(new l(mVar, id6));
        mVar.f212145e = iTPPreloadProxyCreatePreloadManager.startPreload(id6, tPDownloadParamData);
        m2.j("LiveReplayTransitionPreloadSlice", "preloadTTPlayer:" + preloadUrl + "  fileId(replayTransitionId):" + id6 + "  preloadSize bytes:" + integer + " savePath:" + tPDownloadParamData.getSavePath() + " videoType:-1,preloadId:" + mVar.f212145e, null);
    }
}
