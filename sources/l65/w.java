package l65;

import android.graphics.Bitmap;
import android.graphics.Rect;
import android.os.SystemClock;
import android.util.Size;
import com.tencent.mm.xeffect.effect.EffectManager;
import com.tencent.tav.codec.IMediaFactory;
import com.tencent.tav.core.AssetExportSession;
import com.tencent.tav.core.AssetParallelExportSession;
import com.tencent.tav.core.ExportConfig;
import com.tencent.tav.core.composition.MutableVideoComposition;
import com.tencent.tav.core.composition.VideoComposition;
import com.tencent.tav.coremedia.CMTime;
import com.tencent.tav.coremedia.CMTimeRange;
import com.tencent.tav.decoder.logger.Logger;
import com.tencent.tavkit.composition.TAVClip;
import com.tencent.tavkit.composition.TAVComposition;
import com.tencent.tavkit.composition.TAVSource;
import com.tencent.tavkit.composition.builder.TAVCompositionBuilder;
import com.tencent.tavkit.composition.model.TAVTransitionableAudio;
import com.tencent.tavkit.composition.model.TAVVideoConfiguration;
import com.tencent.tavkit.composition.resource.TAVEmptyResource;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import ph5.b0;
import ph5.c0;
import ph5.d0;
import ra5.y;

/* loaded from: classes13.dex */
public class w {

    /* renamed from: a */
    public long f296254a;

    /* renamed from: b */
    public long f296255b;

    /* renamed from: c */
    public final Rect f296256c;

    /* renamed from: d */
    public int f296257d;

    /* renamed from: e */
    public int f296258e;

    /* renamed from: f */
    public float f296259f;

    /* renamed from: g */
    public final Rect f296260g;

    /* renamed from: h */
    public EffectManager f296261h;

    /* renamed from: i */
    public final q65.g f296262i;

    /* renamed from: j */
    public q65.h f296263j;

    /* renamed from: k */
    public m65.c f296264k;

    /* renamed from: l */
    public final ArrayList f296265l;

    /* renamed from: m */
    public boolean f296266m;

    /* renamed from: n */
    public Bitmap f296267n;

    /* renamed from: o */
    public boolean f296268o;

    /* renamed from: p */
    public final boolean f296269p;

    /* renamed from: q */
    public boolean f296270q;

    /* renamed from: r */
    public IMediaFactory f296271r;

    /* renamed from: s */
    public TAVVideoConfiguration.TAVVideoConfigurationContentMode f296272s;

    /* renamed from: t */
    public AssetExportSession f296273t;

    /* renamed from: u */
    public di5.a f296274u;

    static {
        Logger.setLogProxy(new l());
        Logger.setLevel(2);
    }

    public w() {
        this.f296254a = -1L;
        this.f296255b = -1L;
        this.f296256c = new Rect();
        this.f296259f = 30.0f;
        this.f296260g = new Rect();
        this.f296262i = new q65.g();
        this.f296265l = new ArrayList();
        this.f296269p = true;
        this.f296272s = TAVVideoConfiguration.TAVVideoConfigurationContentMode.aspectFill;
        r65.b.c("VideoComposition", "create VLogComposition", new Object[0]);
    }

    public static /* synthetic */ TAVSource c(w wVar, boolean z16, int i16, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: buildSource");
        }
        if ((i16 & 1) != 0) {
            z16 = true;
        }
        return wVar.b(z16);
    }

    public static AssetExportSession f(w wVar, String path, r config, boolean z16, di5.p pVar, di5.l lVar, int i16, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: export");
        }
        di5.p pVar2 = (i16 & 8) != 0 ? null : pVar;
        di5.l lVar2 = (i16 & 16) != 0 ? null : lVar;
        wVar.getClass();
        kotlin.jvm.internal.o.g(path, "path");
        kotlin.jvm.internal.o.g(config, "config");
        return wVar.g(path, config, z16, pVar2, lVar2);
    }

    public final void a(q65.f fVar) {
        if (fVar != null) {
            q65.g gVar = this.f296262i;
            gVar.getClass();
            synchronized (gVar.f333512a) {
                if (!gVar.f333512a.contains(fVar)) {
                    gVar.f333512a.add(fVar);
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r9v12 */
    /* JADX WARN: Type inference failed for: r9v13, types: [ra5.y] */
    /* JADX WARN: Type inference failed for: r9v15 */
    public final TAVSource b(boolean z16) {
        MutableVideoComposition mutableVideoComposition;
        TAVComposition tAVComposition;
        String str;
        ArrayList arrayList;
        Iterator it;
        TAVClip tAVClip;
        String str2;
        List listC;
        boolean z17;
        ArrayList arrayList2 = this.f296265l;
        int i16 = 0;
        String str3 = "VideoComposition";
        r65.b.c("VideoComposition", "createComposition: track size " + arrayList2.size(), new Object[0]);
        if (arrayList2.isEmpty()) {
            tAVComposition = new TAVComposition();
            mutableVideoComposition = null;
        } else {
            TAVComposition tAVComposition2 = new TAVComposition();
            ArrayList arrayList3 = new ArrayList(d0.q(arrayList2, 10));
            Iterator it5 = arrayList2.iterator();
            while (it5.hasNext()) {
                j jVar = (j) it5.next();
                r65.b.c(str3, "add track type:" + jVar.f296187b + " startTime:" + jVar.f296189d + ", endTime:" + jVar.f296190e + ", trackStartTime:" + jVar.f296191f + ", trackEndTime:" + jVar.f296192g, new Object[i16]);
                boolean z18 = this.f296266m;
                int i17 = jVar.f296187b;
                if (i17 != 0) {
                    tAVClip = new TAVClip(m.f296207a.c(jVar));
                    arrayList = arrayList3;
                    tAVClip.setStartTime(new CMTime(jVar.f296189d, 1000));
                    str = str3;
                    it = it5;
                    tAVClip.setDuration(new CMTime(jVar.f296190e - jVar.f296189d, 1000));
                    tAVClip.getResource().setSourceTimeRange(new CMTimeRange(new CMTime(jVar.f296191f, 1000), new CMTime(jVar.f296192g - jVar.f296191f, 1000)));
                    if (i17 != 2 || z18) {
                        tAVClip.getAudioConfiguration().setVolume(jVar.f296194i);
                    } else {
                        tAVClip.getAudioConfiguration().setVolume(0.0f);
                    }
                    jVar.f296206u = tAVClip;
                    r65.b.c("CompositionTrack", jVar.f296188c + " buildClip buildVideoClip, path:" + jVar.f296186a + ", video startEnd:[" + jVar.f296191f + ", " + jVar.f296192g + "], material startEnd:[" + jVar.f296189d + ", " + jVar.f296190e + "], volume: " + jVar.f296194i, new Object[0]);
                } else {
                    str = str3;
                    arrayList = arrayList3;
                    it = it5;
                    tAVClip = new TAVClip(new TAVEmptyResource(CMTime.CMTimeZero));
                }
                m65.c cVar = this.f296264k;
                if (cVar != null) {
                    tAVClip.getAudioConfiguration().addAudioProcessorNode(new m65.a(jVar, (m65.b) cVar));
                }
                tAVClip.putExtraTrackInfo("key_extra_track", jVar);
                if (jVar.f296189d > 0) {
                    TAVClip tAVClip2 = new TAVClip(new TAVEmptyResource(new CMTime(jVar.f296189d, 1000)));
                    tAVClip2.setStartTime(CMTime.CMTimeZero);
                    tAVClip2.setDuration(new CMTime(jVar.f296189d, 1000));
                    str2 = str;
                    r65.b.c(str2, "add front empty clip duration:" + jVar.f296189d, new Object[0]);
                    listC = c0.i(tAVClip2, tAVClip);
                } else {
                    str2 = str;
                    listC = b0.c(tAVClip);
                }
                ArrayList arrayList4 = arrayList;
                arrayList4.add(listC);
                str3 = str2;
                it5 = it;
                i16 = 0;
                arrayList3 = arrayList4;
            }
            ArrayList arrayList5 = arrayList3;
            String str4 = str3;
            Iterator it6 = arrayList5.iterator();
            int i18 = 0;
            while (it6.hasNext()) {
                Object next = it6.next();
                int i19 = i18 + 1;
                if (i18 < 0) {
                    c0.p();
                    throw null;
                }
                List<? extends TAVTransitionableAudio> list = (List) next;
                int i26 = ((j) arrayList2.get(i18)).f296187b;
                if (i26 == 1 || i26 == 2) {
                    tAVComposition2.addVideoChannel(list);
                }
                if (((j) arrayList2.get(i18)).f296187b == 2 || ((j) arrayList2.get(i18)).f296187b == 3 || ((j) arrayList2.get(i18)).f296187b == 1) {
                    tAVComposition2.addAudioChannel(list);
                }
                i18 = i19;
            }
            mutableVideoComposition = null;
            r65.b.c(str4, "finish build composition, duration:" + (tAVComposition2.getDuration().getTimeUs() / 1000), new Object[0]);
            tAVComposition = tAVComposition2;
        }
        System.currentTimeMillis();
        EffectManager effectManager = this.f296261h;
        ra5.k kVar = ra5.k.PAGTransitionEffect;
        if (effectManager != null) {
            effectManager.p(kVar);
        }
        int size = this.f296265l.size();
        for (int i27 = 1; i27 < size; i27++) {
            Object obj = this.f296265l.get(i27 - 1);
            kotlin.jvm.internal.o.f(obj, "get(...)");
            j jVar2 = (j) obj;
            Object obj2 = this.f296265l.get(i27);
            kotlin.jvm.internal.o.f(obj2, "get(...)");
            j jVar3 = (j) obj2;
            o oVar = jVar3.f296202q;
            if (oVar.a()) {
                if (oVar.f296217b == null) {
                    EffectManager effectManager2 = this.f296261h;
                    oVar.f296217b = effectManager2 != null ? effectManager2.i(kVar, oVar.f296216a) : mutableVideoComposition;
                }
                y yVar = oVar.f296217b;
                if (yVar != null) {
                    yVar.b(jVar3.f296189d, jVar2.f296190e);
                }
                EffectManager effectManager3 = this.f296261h;
                if (effectManager3 != null) {
                    effectManager3.c(oVar.f296217b);
                }
            }
        }
        System.currentTimeMillis();
        if (z16) {
            q65.h hVar = new q65.h();
            this.f296263j = hVar;
            hVar.b(this.f296257d, this.f296258e);
            EffectManager effectManager4 = this.f296261h;
            if (!kotlin.jvm.internal.o.b(effectManager4, hVar.f333515f)) {
                hVar.f333515f = effectManager4;
                hVar.f333517h = true;
            }
            Rect rect = this.f296260g;
            kotlin.jvm.internal.o.g(rect, "rect");
            Rect rect2 = hVar.f333519j;
            rect2.set(rect);
            if (!rect2.isEmpty()) {
                hVar.f333520k = rect2.width();
                hVar.f333521l = rect2.height();
            }
            hVar.a(this.f296272s);
            z17 = false;
            hVar.f333524o = false;
            hVar.f333516g = this.f296262i;
            tAVComposition.setVideoMixEffect(new q65.b(hVar));
        } else {
            z17 = false;
        }
        TAVCompositionBuilder tAVCompositionBuilder = new TAVCompositionBuilder(tAVComposition);
        tAVCompositionBuilder.setReloadChannels(z17);
        tAVCompositionBuilder.setVideoTracksMerge(this.f296269p);
        tAVCompositionBuilder.setAudioTracksMerge(z17);
        TAVSource tAVSourceBuildSource = tAVCompositionBuilder.buildSource();
        if (!z16) {
            VideoComposition videoComposition = tAVSourceBuildSource.getVideoComposition();
            kotlin.jvm.internal.o.e(videoComposition, "null cannot be cast to non-null type com.tencent.tav.core.composition.MutableVideoComposition");
            ((MutableVideoComposition) videoComposition).setCustomVideoCompositorClass(n65.a.class);
        }
        VideoComposition videoComposition2 = tAVSourceBuildSource.getVideoComposition();
        kotlin.jvm.internal.o.e(videoComposition2, "null cannot be cast to non-null type com.tencent.tav.core.composition.MutableVideoComposition");
        ((MutableVideoComposition) videoComposition2).setFrameDuration(new CMTime(1000L, (int) (this.f296259f * 1000)));
        if (this.f296267n != null) {
            VideoComposition videoComposition3 = tAVSourceBuildSource.getVideoComposition();
            MutableVideoComposition mutableVideoComposition2 = videoComposition3 instanceof MutableVideoComposition ? (MutableVideoComposition) videoComposition3 : mutableVideoComposition;
            if (mutableVideoComposition2 != null) {
                mutableVideoComposition2.enableLut(this.f296267n);
            }
        }
        return tAVSourceBuildSource;
    }

    public final boolean d() {
        this.f296270q = true;
        AssetExportSession assetExportSession = this.f296273t;
        if (assetExportSession != null) {
            assetExportSession.cancelExport();
        }
        return true;
    }

    public final void e(boolean z16) {
        r65.b.c("VideoComposition", "enableVideoSound:" + z16, new Object[0]);
        this.f296266m = z16;
    }

    public final AssetExportSession g(String str, r rVar, boolean z16, di5.p pVar, di5.l lVar) {
        boolean z17;
        Size size = rVar.f296235m;
        Size size2 = rVar.f296223a;
        if (size == null) {
            size = size2;
        }
        boolean z18 = (size.getWidth() == size2.getWidth() && size.getHeight() == size2.getHeight()) ? false : true;
        TAVSource tAVSourceB = b(z16);
        ExportConfig exportConfig = new ExportConfig(size2.getWidth(), size2.getHeight(), size.getWidth(), size.getHeight());
        exportConfig.setOutputFilePath(str);
        exportConfig.setNeedCorrectSizeByCodecCapabilities(rVar.f296239q);
        exportConfig.setVideoBitRate(rVar.f296224b);
        exportConfig.setVideoFrameRate(rVar.f296225c);
        int i16 = rVar.f296226d;
        exportConfig.setVideoIFrameInterval(i16);
        exportConfig.setLimitProfileLevel(rVar.f296231i);
        boolean z19 = rVar.f296230h;
        exportConfig.setHighProfile(z19);
        int i17 = rVar.f296227e;
        exportConfig.setAudioBitRate(i17);
        int i18 = rVar.f296228f;
        exportConfig.setAudioSampleRateHz(i18);
        int i19 = rVar.f296229g;
        exportConfig.setAudioChannelCount(i19);
        boolean z26 = rVar.f296232j;
        exportConfig.setAudioEncodeNeedCodecSpecificData(z26);
        exportConfig.setEncodeHevc(rVar.f296233k);
        exportConfig.setColorSpace(rVar.f296236n, rVar.f296237o, rVar.f296238p);
        r65.b.c("VideoComposition", "export: config: " + exportConfig.getOutputWidth() + ", " + exportConfig.getOutputHeight() + "; video: " + exportConfig.getVideoBitRate() + ", " + exportConfig.getVideoFrameRate() + ", " + i16 + ", " + z19 + "; audio: " + i17 + ", " + i18 + ", " + i19 + ", aacEncodeNeedCodecSpecificData:" + z26 + ", outputHevc:" + rVar.f296233k + ", correctSizeByCodecCapabilities:" + rVar.f296239q, new Object[0]);
        AssetExportSession assetExportSession = new AssetExportSession(tAVSourceB.getAsset(), exportConfig);
        if (z16) {
            z17 = true;
        } else {
            z17 = true;
            assetExportSession.setAppliesPreferredTrackTransform(true);
        }
        if (z18) {
            assetExportSession.setCalculateBfsTransform(z17);
        }
        assetExportSession.setOutputFilePath(str);
        assetExportSession.setOutputFileType("mp4");
        assetExportSession.setVideoComposition(tAVSourceB.getVideoComposition());
        assetExportSession.setAudioMix(tAVSourceB.getAudioMix());
        assetExportSession.setTimeRange(i());
        assetExportSession.setRevertMode(false);
        assetExportSession.setMediaFactory(this.f296271r);
        assetExportSession.setTimeoutParameter(rVar.f296240r, false);
        assetExportSession.setEnableOptimizedVideoFrameSampling(rVar.f296241s);
        assetExportSession.setEnableNewTextureBlitting(rVar.f296242t);
        if (assetExportSession.getVideoComposition() != null) {
            assetExportSession.getVideoComposition().enableLut(this.f296267n);
            assetExportSession.getVideoComposition().setUseSystemHdrTranscode(this.f296268o);
        }
        r65.b.c("VideoComposition", "export duration:" + (k() - 0) + " playRange:" + i(), new Object[0]);
        assetExportSession.exportAsynchronouslyWithCompletionHandler(new s(lVar, new kotlin.jvm.internal.c0(), SystemClock.elapsedRealtime(), this, pVar));
        this.f296273t = assetExportSession;
        return assetExportSession;
    }

    public final long h() {
        long j16 = this.f296255b;
        return j16 >= 0 ? j16 : k();
    }

    public final CMTimeRange i() {
        return new CMTimeRange(new CMTime(j(), 1000), new CMTime(h() - j(), 1000));
    }

    public final long j() {
        long j16 = this.f296254a;
        if (j16 >= 0) {
            return j16;
        }
        return 0L;
    }

    public final long k() {
        Object obj;
        ArrayList arrayList = this.f296265l;
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            Object next = it.next();
            int i16 = ((j) next).f296187b;
            boolean z16 = true;
            if (i16 != 1 && i16 != 2) {
                z16 = false;
            }
            if (z16) {
                arrayList2.add(next);
            }
        }
        Iterator it5 = arrayList2.iterator();
        if (it5.hasNext()) {
            Object next2 = it5.next();
            if (it5.hasNext()) {
                long j16 = ((j) next2).f296190e;
                do {
                    Object next3 = it5.next();
                    long j17 = ((j) next3).f296190e;
                    if (j16 < j17) {
                        next2 = next3;
                        j16 = j17;
                    }
                } while (it5.hasNext());
            }
            obj = next2;
        } else {
            obj = null;
        }
        j jVar = (j) obj;
        if (jVar != null) {
            return jVar.f296190e;
        }
        return 0L;
    }

    public final AssetParallelExportSession l(String path, r config, di5.q qVar, di5.l lVar) {
        kotlin.jvm.internal.o.g(path, "path");
        kotlin.jvm.internal.o.g(config, "config");
        TAVSource tAVSourceB = b(false);
        Size size = config.f296223a;
        ExportConfig exportConfig = new ExportConfig(size.getWidth(), size.getHeight());
        exportConfig.setOutputFilePath(path);
        exportConfig.setVideoBitRate(config.f296224b);
        exportConfig.setVideoFrameRate(config.f296225c);
        int i16 = config.f296226d;
        exportConfig.setVideoIFrameInterval(i16);
        exportConfig.setLimitProfileLevel(config.f296231i);
        boolean z16 = config.f296230h;
        exportConfig.setHighProfile(z16);
        int i17 = config.f296227e;
        exportConfig.setAudioBitRate(i17);
        int i18 = config.f296228f;
        exportConfig.setAudioSampleRateHz(i18);
        int i19 = config.f296229g;
        exportConfig.setAudioChannelCount(i19);
        boolean z17 = config.f296232j;
        exportConfig.setAudioEncodeNeedCodecSpecificData(z17);
        exportConfig.setEncodeHevc(config.f296233k);
        exportConfig.setSuggestParallelCount(config.f296234l);
        r65.b.c("VideoComposition", "export: config: " + exportConfig.getOutputWidth() + ", " + exportConfig.getOutputHeight() + "; video: " + exportConfig.getVideoBitRate() + ", " + exportConfig.getVideoFrameRate() + ", " + i16 + ", " + z16 + "; audio: " + i17 + ", " + i18 + ", " + i19 + ", aacEncodeNeedCodecSpecificData:" + z17 + ",outputHevc:" + config.f296233k, new Object[0]);
        AssetParallelExportSession assetParallelExportSession = new AssetParallelExportSession(tAVSourceB.getAsset(), exportConfig);
        assetParallelExportSession.setAppliesPreferredTrackTransform(true);
        assetParallelExportSession.outputFilePath = path;
        assetParallelExportSession.outputFileType = "mp4";
        assetParallelExportSession.videoComposition = tAVSourceB.getVideoComposition();
        assetParallelExportSession.setAudioMix(tAVSourceB.getAudioMix());
        assetParallelExportSession.timeRange = i();
        assetParallelExportSession.setRevertMode(false);
        assetParallelExportSession.setMediaFactory(this.f296271r);
        assetParallelExportSession.setTimeoutParameter(config.f296240r, false);
        assetParallelExportSession.setEnableOptimizedVideoFrameSampling(config.f296241s);
        assetParallelExportSession.setEnableNewTextureBlitting(config.f296242t);
        VideoComposition videoComposition = assetParallelExportSession.videoComposition;
        if (videoComposition != null) {
            kotlin.jvm.internal.o.d(videoComposition);
            videoComposition.enableLut(this.f296267n);
            VideoComposition videoComposition2 = assetParallelExportSession.videoComposition;
            kotlin.jvm.internal.o.d(videoComposition2);
            videoComposition2.setUseSystemHdrTranscode(this.f296268o);
        }
        r65.b.c("VideoComposition", "export duration:" + (k() - 0) + " playRange:" + i(), new Object[0]);
        assetParallelExportSession.exportAsynchronouslyWithCompletionHandler(new v(lVar, SystemClock.elapsedRealtime(), qVar, this));
        return assetParallelExportSession;
    }

    public final void m(int i16, int i17) {
        r65.b.c("VideoComposition", "setAssetSize: " + i16 + ", " + i17, new Object[0]);
        this.f296257d = i16;
        this.f296258e = i17;
        q65.h hVar = this.f296263j;
        if (hVar != null) {
            hVar.b(i16, i17);
        }
        this.f296256c.set(0, 0, i16, i17);
    }

    public final void n(Rect rect) {
        kotlin.jvm.internal.o.g(rect, "rect");
        this.f296260g.set(rect);
    }

    public final void o(long j16, long j17) {
        r65.b.c("VideoComposition", "setPlayRange:[" + j16 + ", " + j17 + ']', new Object[0]);
        this.f296254a = j16;
        this.f296255b = j17;
    }

    public final void p(TAVVideoConfiguration.TAVVideoConfigurationContentMode newMode) {
        kotlin.jvm.internal.o.g(newMode, "newMode");
        this.f296272s = newMode;
        q65.h hVar = this.f296263j;
        if (hVar != null) {
            hVar.a(newMode);
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public w(List trackList) {
        this();
        kotlin.jvm.internal.o.g(trackList, "trackList");
        this.f296265l.addAll(trackList);
    }
}
