package com.tencent.mm.plugin.finder.video;

import android.content.Context;
import android.graphics.Bitmap;
import android.util.AttributeSet;
import aw0.g0;
import aw0.l0;
import bn2.a;
import com.tencent.mm.R;
import com.tencent.mm.modelvideo.MMVideoView;
import com.tencent.mm.plugin.finder.storage.FeedData;
import com.tencent.mm.plugin.finder.storage.a20;
import com.tencent.mm.pluginsdk.ui.h1;
import com.tencent.mm.pluginsdk.ui.tools.SynchronizedVideoPlayTextureView;
import com.tencent.mm.pluginsdk.ui.tools.w3;
import com.tencent.mm.pointers.PInt;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import ez0.f;
import ez0.j;
import ez0.k;
import fi5.d;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import nt0.i;
import oe2.s4;
import oh5.g;
import oh5.h;
import oh5.n;
import wq4.h24;
import wq4.q04;
import wq4.xt2;
import xm2.a9;
import xm2.b9;
import xm2.c9;
import xm2.d9;
import xm2.ha;
import xm2.ia;
import xm2.j7;
import xm2.pa;
import zi2.l;

@Metadata(d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0016\u0018\u00002\u00020\u0001B\u001d\b\u0016\u0012\b\u0010R\u001a\u0004\u0018\u00010Q\u0012\b\u0010T\u001a\u0004\u0018\u00010S\u00a2\u0006\u0004\bU\u0010VJ\b\u0010\u0003\u001a\u00020\u0002H\u0002J\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004J\u000e\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006J\b\u0010\n\u001a\u00020\u0002H\u0014J\u0010\u0010\r\u001a\u00020\b2\b\u0010\f\u001a\u0004\u0018\u00010\u000bJ\u0010\u0010\u0010\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\u000eH\u0014J\u0010\u0010\u0012\u001a\u00020\b2\u0006\u0010\u0011\u001a\u00020\u0006H\u0016J\b\u0010\u0013\u001a\u0004\u0018\u00010\u0002J\b\u0010\u0014\u001a\u00020\u000eH\u0016J\b\u0010\u0015\u001a\u00020\u000eH\u0016J\u0010\u0010\u0018\u001a\u00020\b2\u0006\u0010\u0017\u001a\u00020\u0016H\u0016J\u0010\u0010\u001a\u001a\u00020\b2\u0006\u0010\u0019\u001a\u00020\u0006H\u0016R\u001b\u0010 \u001a\u00020\u001b8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR$\u0010(\u001a\u0004\u0018\u00010!8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'R$\u00100\u001a\u0004\u0018\u00010)8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-\"\u0004\b.\u0010/R\"\u00103\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b1\u00102\u001a\u0004\b3\u00104\"\u0004\b5\u00106R\"\u00108\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b7\u00102\u001a\u0004\b8\u00104\"\u0004\b9\u00106R\"\u0010=\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b:\u00102\u001a\u0004\b;\u00104\"\u0004\b<\u00106R\"\u0010?\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b>\u00102\u001a\u0004\b?\u00104\"\u0004\b@\u00106R$\u0010H\u001a\u0004\u0018\u00010A8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\bB\u0010C\u001a\u0004\bD\u0010E\"\u0004\bF\u0010GR$\u0010P\u001a\u0004\u0018\u00010I8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\bJ\u0010K\u001a\u0004\bL\u0010M\"\u0004\bN\u0010O\u00a8\u0006W"}, d2 = {"Lcom/tencent/mm/plugin/finder/video/FinderVideoView;", "Lcom/tencent/mm/modelvideo/MMVideoView;", "", "getDefaultLog", "Landroid/graphics/Bitmap;", "getBitmap", "", "isInterceptDetach", "Loh5/f0;", "setInterceptDetach", "getMediaId", "Lxm2/j7;", "videoCore", "setVideoCore", "", "seconds", "setVideoTotalTime", "mute", "setMute", "getVideoMediaId", "getCurrPosSec", "getVideoDurationSec", "Lcom/tencent/mm/pluginsdk/ui/h1;", "_callback", "setIMMVideoViewCallback", "loop", "setLoop", "Lzi2/l;", "H1", "Loh5/g;", "getPreloadModel", "()Lzi2/l;", "preloadModel", "Lxm2/ha;", "I1", "Lxm2/ha;", "getMediaInfo", "()Lxm2/ha;", "setMediaInfo", "(Lxm2/ha;)V", "mediaInfo", "Lwq4/xt2;", "J1", "Lwq4/xt2;", "getVideoMatrix", "()Lwq4/xt2;", "setVideoMatrix", "(Lwq4/xt2;)V", "videoMatrix", "K1", "Z", "isViewFocused", "()Z", "setViewFocused", "(Z)V", "L1", "isShouldPlayResume", "setShouldPlayResume", "M1", "get_isPreviewing", "set_isPreviewing", "_isPreviewing", "N1", "isNeverStart", "setNeverStart", "Lxm2/ia;", "O1", "Lxm2/ia;", "getMuteListener", "()Lxm2/ia;", "setMuteListener", "(Lxm2/ia;)V", "muteListener", "Lxm2/pa;", "P1", "Lxm2/pa;", "getLifecycle", "()Lxm2/pa;", "setLifecycle", "(Lxm2/pa;)V", "lifecycle", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "plugin-finder_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes4.dex */
public class FinderVideoView extends MMVideoView {

    /* renamed from: H1, reason: from kotlin metadata */
    public final g preloadModel;

    /* renamed from: I1, reason: from kotlin metadata */
    public ha mediaInfo;

    /* renamed from: J1, reason: from kotlin metadata */
    public xt2 videoMatrix;

    /* renamed from: K1, reason: from kotlin metadata */
    public boolean isViewFocused;

    /* renamed from: L1, reason: from kotlin metadata */
    public boolean isShouldPlayResume;

    /* renamed from: M1, reason: from kotlin metadata */
    public boolean _isPreviewing;

    /* renamed from: N1, reason: from kotlin metadata */
    public volatile boolean isNeverStart;

    /* renamed from: O1, reason: from kotlin metadata */
    public ia muteListener;

    /* renamed from: P1, reason: from kotlin metadata */
    public pa lifecycle;
    public final i Q1;
    public SynchronizedVideoPlayTextureView R1;
    public int S1;
    public j7 T1;
    public int U1;
    public int V1;
    public int W1;

    public FinderVideoView(Context context) {
        super(context);
        setReporter(new a9(this));
        this.preloadModel = h.a(c9.f424855d);
        this.isViewFocused = true;
        this.isNeverStart = true;
        this.Q1 = new i();
        a20.f118939a.S0();
        this.U1 = -1;
        this.W1 = 3;
    }

    public final String getDefaultLog() {
        StringBuilder sb6 = new StringBuilder("videoView=");
        sb6.append(hashCode());
        sb6.append("->textureView=");
        sb6.append(this.f179449q.hashCode());
        sb6.append(" mediaId=");
        ha haVar = this.mediaInfo;
        sb6.append(haVar != null ? haVar.f424937c : null);
        return sb6.toString();
    }

    private final l getPreloadModel() {
        return (l) this.preloadModel.getValue();
    }

    @Override // com.tencent.mm.pluginsdk.ui.AbstractVideoView
    public int M() {
        return R.layout.aat;
    }

    @Override // com.tencent.mm.pluginsdk.ui.AbstractVideoView
    public String N() {
        return "mediaId:" + getMediaId() + hashCode();
    }

    @Override // com.tencent.mm.pluginsdk.ui.AbstractVideoView
    public boolean S(double d16) {
        return super.S(d16);
    }

    @Override // com.tencent.mm.pluginsdk.ui.AbstractVideoView
    public void W(int i16) {
        super.W(i16);
        if (this.U1 != i16) {
            pa paVar = this.lifecycle;
            if (paVar != null) {
                ha haVar = this.mediaInfo;
                pa.e(paVar, haVar != null ? haVar.f424938d : null, i16, this.V1, null, 8, null);
            }
            this.U1 = i16;
        }
    }

    @Override // com.tencent.mm.modelvideo.MMVideoView
    public boolean Z(int i16, PInt start, PInt end) {
        o.g(start, "start");
        o.g(end, "end");
        start.value = Math.max(i16, this.f67532x1);
        int i17 = this.f67525r1;
        if (i17 == 1) {
            start.value = i16;
            end.value = this.W1 + i16 + 1;
        }
        int i18 = this.W1;
        l0 l0Var = this.C1;
        this.W1 = i18 + l0Var.f9807a;
        int iMin = 0;
        if (i17 == 2) {
            int i19 = i16 - 8;
            start.value = i19;
            if (i19 < 0) {
                start.value = 0;
            }
            end.value = start.value + this.f67534y1 + 8;
        }
        if (i17 == 3 || i17 == 4) {
            start.value = this.f67532x1;
            end.value = this.f67534y1 + i16 + 1 + l0Var.f9808b;
            iMin = Math.min(d.b((getPreloadModel().f445031d / 100.0f) * this.f67527t1), getPreloadModel().f445037j);
            if (iMin <= 0) {
                float f16 = end.value;
                int i26 = this.f67527t1;
                if (f16 < i26 / 2.0f) {
                    end.value = (int) ((i26 / 2.0f) + 1);
                }
            } else if (end.value < iMin) {
                end.value = iMin + 1;
            }
        }
        int i27 = end.value;
        int i28 = this.f67527t1;
        if (i27 >= i28 + 1) {
            end.value = i28 + 1;
        }
        int i29 = end.value;
        int i36 = start.value;
        if (i29 >= i36) {
            m2.j("Finder.VideoView", N() + " [start:end]=[" + start.value + ':' + end.value + "],playStatus=" + this.f67525r1 + ",playTime=" + i16 + ",cachePlayTime=" + this.f67532x1 + ",cacheTimeStep=" + this.f67534y1 + ",timeDuration=" + this.f67527t1 + ",targetSecond=" + iMin + ",cdnMediaId=" + this.f67533y0, null);
            return true;
        }
        end.value = i36 + this.C1.f9808b;
        m2.j("Finder.VideoView", N() + " [start:end]=[" + start.value + ':' + end.value + "],playStatus=" + this.f67525r1 + ",playTime=" + i16 + ",cachePlayTime=" + this.f67532x1 + ",cacheTimeStep=" + this.f67534y1 + ",timeDuration=" + this.f67527t1 + ",targetSecond=" + iMin + ",cdnMediaId=" + this.f67533y0, null);
        return true;
    }

    @Override // com.tencent.mm.modelvideo.MMVideoView, com.tencent.mm.pluginsdk.ui.CommonVideoView, com.tencent.mm.pluginsdk.ui.AbstractVideoView, com.tencent.mm.pluginsdk.ui.l1
    public boolean a(double d16, boolean z16) {
        return j0((int) d16, z16);
    }

    @Override // com.tencent.mm.modelvideo.MMVideoView
    public boolean a0(int i16) {
        boolean zE;
        f fVar;
        dj2.h hVar;
        f fVar2;
        if (this.f67524q1 == 3) {
            return true;
        }
        PInt pInt = new PInt();
        PInt pInt2 = new PInt();
        boolean z16 = false;
        try {
            PInt pInt3 = new PInt();
            PInt pInt4 = new PInt();
            if (i16 != 0 || (fVar2 = this.f67526s1) == null) {
                zE = false;
            } else {
                pInt4.value = 0;
                pInt3.value = 0;
                zE = fVar2.e(i16 + 1, pInt3, pInt4);
            }
            int i17 = i16 + 1;
            if (zE) {
                i17 = pInt4.value + 1;
            }
            if (this.f67531x0 == null || (fVar = this.f67526s1) == null || !fVar.b(i16, i17, pInt, pInt2)) {
                return false;
            }
            boolean zG = this.f67531x0.g(this.f67533y0, pInt.value, pInt2.value);
            try {
                if (zG) {
                    this.f67532x1 = Math.max(i17, this.f67532x1);
                } else {
                    this.f67532x1 = i16;
                }
                j7 j7Var = this.T1;
                if (j7Var != null && (hVar = j7Var.f424995i) != null && hVar.f211922d != null) {
                    String mediaId = getMediaId();
                    o.g(mediaId, "mediaId");
                }
                m2.j("Finder.VideoView", "ret=%s %s checkCanPlay range[%d, %d] playTime[%d] playStatus[%d] cache[%d, %d] [%s]", Boolean.valueOf(zG), N(), Integer.valueOf(pInt3.value), Integer.valueOf(pInt4.value), Integer.valueOf(i16), Integer.valueOf(this.f67525r1), Integer.valueOf(this.f67532x1), Integer.valueOf(this.f67534y1), this.f67533y0);
                return zG;
            } catch (Exception e16) {
                e = e16;
                z16 = zG;
                m2.e(this.f179440e, "%s check video data error %s ", N(), e.toString());
                return z16;
            }
        } catch (Exception e17) {
            e = e17;
        }
    }

    @Override // com.tencent.mm.pluginsdk.ui.AbstractVideoView, com.tencent.mm.pluginsdk.ui.l1
    public void c() {
        super.c();
        this.isViewFocused = false;
        this.mediaInfo = null;
        this.videoMatrix = null;
        m2.j("Finder.VideoView", "[onUIDestroy] " + getDefaultLog() + "  ", null);
    }

    @Override // com.tencent.mm.modelvideo.MMVideoView
    public f c0() {
        a20 a20Var = a20.f118939a;
        g gVar = a20.S;
        return ((Number) ((n) gVar).getValue()).intValue() == 1 ? new k() : ((Number) ((n) gVar).getValue()).intValue() == 2 ? new j() : new a();
    }

    @Override // com.tencent.mm.modelvideo.MMVideoView
    public void d0() {
    }

    @Override // com.tencent.mm.modelvideo.MMVideoView, com.tencent.mm.pluginsdk.ui.CommonVideoView, com.tencent.mm.pluginsdk.ui.AbstractVideoView, com.tencent.mm.pluginsdk.ui.l1
    public void e() {
        super.e();
    }

    @Override // com.tencent.mm.modelvideo.MMVideoView, aw0.f0
    public void f(String str, long j16, long j17) {
        if (x8.D0(this.f67533y0, str)) {
            m2.j("Finder.VideoView", "%s download  onPlayProgress [%d, %d] pauseByLoadData=%s playStatus=%s", N(), Long.valueOf(j16), Long.valueOf(j17), Boolean.valueOf(this.f67530w1), Integer.valueOf(this.f67525r1));
            if (this.f67530w1 && this.f67525r1 == 3) {
                b0(getCurrPosSec());
            }
        }
    }

    @Override // com.tencent.mm.modelvideo.MMVideoView, com.tencent.mm.pluginsdk.ui.CommonVideoView, com.tencent.mm.pluginsdk.ui.AbstractVideoView, com.tencent.mm.pluginsdk.ui.l1
    public void g() throws IllegalStateException {
        super.g();
    }

    public final Bitmap getBitmap() {
        SynchronizedVideoPlayTextureView synchronizedVideoPlayTextureView = this.R1;
        if (synchronizedVideoPlayTextureView != null) {
            return synchronizedVideoPlayTextureView.getBitmap();
        }
        return null;
    }

    @Override // com.tencent.mm.pluginsdk.ui.AbstractVideoView, com.tencent.mm.pluginsdk.ui.l1
    public int getCurrPosSec() {
        return super.getCurrPosSec();
    }

    public final pa getLifecycle() {
        return this.lifecycle;
    }

    @Override // com.tencent.mm.modelvideo.MMVideoView, com.tencent.mm.pluginsdk.ui.AbstractVideoView
    public String getMediaId() {
        String str;
        ha haVar = this.mediaInfo;
        return (haVar == null || (str = haVar.f424937c) == null) ? "" : str;
    }

    public final ha getMediaInfo() {
        return this.mediaInfo;
    }

    public final ia getMuteListener() {
        return this.muteListener;
    }

    @Override // com.tencent.mm.pluginsdk.ui.CommonVideoView, com.tencent.mm.pluginsdk.ui.AbstractVideoView, com.tencent.mm.pluginsdk.ui.l1
    public int getVideoDurationSec() {
        return super.getVideoDurationSec();
    }

    public final xt2 getVideoMatrix() {
        return this.videoMatrix;
    }

    public final String getVideoMediaId() {
        ha haVar = this.mediaInfo;
        if (haVar != null) {
            return haVar.f424937c;
        }
        return null;
    }

    public final boolean get_isPreviewing() {
        return this._isPreviewing;
    }

    @Override // com.tencent.mm.modelvideo.MMVideoView
    public void i0() {
        super.i0();
        this.W1 = 3;
    }

    @Override // com.tencent.mm.pluginsdk.ui.AbstractVideoView, com.tencent.mm.pluginsdk.ui.l1
    public boolean isPlaying() {
        return super.isPlaying();
    }

    @Override // com.tencent.mm.modelvideo.MMVideoView
    public boolean j0(int i16, boolean z16) {
        m2.j("Finder.VideoView", "[seekTo] time=" + i16 + " afterSeekPlay=" + z16 + ' ' + getDefaultLog(), null);
        if (!getF122735a2()) {
            this.Q1.c(new d9());
        }
        return super.j0(i16, z16);
    }

    /* renamed from: l0 */
    public boolean getF122735a2() {
        return false;
    }

    public boolean m() {
        return get_isPreviewing();
    }

    public void m0() {
    }

    public final void n0(String str, String str2, String str3, q04 q04Var, s4 s4Var, FeedData feedData) {
        ha haVar = new ha(str, str2, str3, q04Var, s4Var, feedData);
        this.mediaInfo = haVar;
        if (q04Var != null && q04Var.getBoolean(13)) {
            h24 h24Var = (h24) q04Var.getCustom(14);
            this.videoMatrix = h24Var != null ? (xt2) h24Var.getCustom(1) : null;
            m2.j("Finder.VideoView", "[setVideoMedia] needCrop, " + this.videoMatrix, null);
        }
        m0();
        i(false, str, 0);
        this.f67521l1 = haVar.f424936b;
        this.f67533y0 = haVar.f424937c;
        m2.j("Finder.VideoView", "[setVideoMedia] " + getDefaultLog(), null);
    }

    public final void o0(s4 video, boolean z16, FeedData feedData) {
        o.g(video, "video");
        o.g(feedData, "feedData");
        if (!z16) {
            n0(video.getUrl(), video.getPath(), video.m(), video.e(), video, feedData);
            return;
        }
        String string = video.e().getString(0);
        if (string == null) {
            string = "";
        }
        String str = string;
        String strM = video.m();
        h24 h24Var = (h24) video.e().getCustom(14);
        this.videoMatrix = h24Var != null ? (xt2) h24Var.getCustom(1) : null;
        n0("", str, strM, null, video, feedData);
    }

    @Override // com.tencent.mm.modelvideo.MMVideoView, com.tencent.mm.pluginsdk.ui.CommonVideoView, com.tencent.mm.pluginsdk.ui.AbstractVideoView, com.tencent.mm.pluginsdk.ui.tools.r3
    public void onCompletion() {
        pa paVar;
        ha haVar = this.mediaInfo;
        if (haVar != null) {
            pa paVar2 = this.lifecycle;
            if (paVar2 != null) {
                pa.e(paVar2, haVar.f424938d, getVideoDurationSec(), getVideoDurationSec(), null, 8, null);
            }
            if (this.E1 && (paVar = this.lifecycle) != null) {
                paVar.E(haVar.f424938d);
            }
        }
        super.onCompletion();
    }

    public final boolean p0() {
        boolean z16 = this.isNeverStart;
        start();
        return z16;
    }

    @Override // com.tencent.mm.modelvideo.MMVideoView, com.tencent.mm.pluginsdk.ui.AbstractVideoView, com.tencent.mm.pluginsdk.ui.l1
    public boolean pause() {
        if (!getF122735a2()) {
            this.Q1.a();
        }
        m2.j("Finder.VideoView", "[pause] " + getDefaultLog() + "  ", null);
        pa paVar = this.lifecycle;
        if (paVar != null) {
            ha haVar = this.mediaInfo;
            pa.f(paVar, haVar != null ? haVar.f424938d : null, null, 2, null);
        }
        return super.pause();
    }

    @Override // com.tencent.mm.modelvideo.MMVideoView, com.tencent.mm.pluginsdk.ui.AbstractVideoView, com.tencent.mm.pluginsdk.ui.l1
    public boolean play() {
        if (!this.isViewFocused) {
            StringBuilder sb6 = new StringBuilder("[play] unFocused. ");
            sb6.append(getDefaultLog());
            sb6.append(" mediaId=");
            ha haVar = this.mediaInfo;
            sb6.append(haVar != null ? haVar.f424937c : null);
            m2.j("Finder.VideoView", sb6.toString(), null);
            return false;
        }
        if (this.S1 == 1) {
            this.f67524q1 = 1;
            this.S1 = 0;
            g0 g0Var = this.f67531x0;
            if (g0Var != null) {
                g0Var.c(getVideoMediaId(), this.f67521l1, this.T);
            }
            int currentPosition = this.f179449q.getCurrentPosition() / 1000;
            b0(currentPosition);
            m2.j("Finder.VideoView", "continue to download... mediaId=" + getVideoMediaId() + " playSec=" + currentPosition, null);
        }
        if (!this.isViewFocused || !super.play()) {
            return false;
        }
        if (!getF122735a2()) {
            this.Q1.c(new d9());
        }
        SynchronizedVideoPlayTextureView synchronizedVideoPlayTextureView = this.R1;
        if (synchronizedVideoPlayTextureView != null) {
            synchronizedVideoPlayTextureView.setOneTimeVideoTextureUpdateCallback(this);
        }
        pa paVar = this.lifecycle;
        if (paVar != null) {
            ha haVar2 = this.mediaInfo;
            paVar.x(haVar2 != null ? haVar2.f424938d : null);
        }
        return true;
    }

    @Override // com.tencent.mm.pluginsdk.ui.AbstractVideoView, com.tencent.mm.pluginsdk.ui.tools.v3
    public void q() {
        super.q();
        this.f179456x = true;
        pa paVar = this.lifecycle;
        if (paVar != null) {
            ha haVar = this.mediaInfo;
            paVar.C(haVar != null ? haVar.f424938d : null, 0L);
        }
    }

    @Override // com.tencent.mm.pluginsdk.ui.AbstractVideoView
    public void setIMMVideoViewCallback(h1 _callback) {
        o.g(_callback, "_callback");
        super.setIMMVideoViewCallback(_callback);
    }

    public final void setInterceptDetach(boolean z16) {
        SynchronizedVideoPlayTextureView synchronizedVideoPlayTextureView = this.R1;
        if (synchronizedVideoPlayTextureView != null) {
            synchronizedVideoPlayTextureView.setInterceptDetach(z16);
        }
    }

    public final void setLifecycle(pa paVar) {
        this.lifecycle = paVar;
    }

    @Override // com.tencent.mm.modelvideo.MMVideoView, com.tencent.mm.pluginsdk.ui.CommonVideoView, com.tencent.mm.pluginsdk.ui.AbstractVideoView, com.tencent.mm.pluginsdk.ui.l1
    public void setLoop(boolean z16) {
        super.setLoop(z16);
    }

    public final void setMediaInfo(ha haVar) {
        this.mediaInfo = haVar;
    }

    @Override // com.tencent.mm.pluginsdk.ui.AbstractVideoView, com.tencent.mm.pluginsdk.ui.l1
    public void setMute(boolean z16) {
        super.setMute(z16);
        ia iaVar = this.muteListener;
        if (iaVar != null) {
            iaVar.g(z16);
        }
    }

    public final void setMuteListener(ia iaVar) {
        this.muteListener = iaVar;
    }

    public final void setNeverStart(boolean z16) {
        this.isNeverStart = z16;
    }

    public final void setShouldPlayResume(boolean z16) {
        this.isShouldPlayResume = z16;
    }

    public final void setVideoCore(j7 j7Var) {
        this.T1 = j7Var;
    }

    public final void setVideoMatrix(xt2 xt2Var) {
        this.videoMatrix = xt2Var;
    }

    @Override // com.tencent.mm.pluginsdk.ui.AbstractVideoView
    public void setVideoTotalTime(int i16) {
        super.setVideoTotalTime(i16);
        this.V1 = i16;
    }

    public final void setViewFocused(boolean z16) {
        this.isViewFocused = z16;
    }

    public final void set_isPreviewing(boolean z16) {
        this._isPreviewing = z16;
    }

    /* JADX WARN: Removed duplicated region for block: B:159:0x015c  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x01e6  */
    @Override // com.tencent.mm.modelvideo.MMVideoView, com.tencent.mm.pluginsdk.ui.CommonVideoView, com.tencent.mm.pluginsdk.ui.l1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void start() {
        /*
            Method dump skipped, instructions count: 619
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.video.FinderVideoView.start():void");
    }

    @Override // com.tencent.mm.modelvideo.MMVideoView, com.tencent.mm.pluginsdk.ui.AbstractVideoView, com.tencent.mm.pluginsdk.ui.l1
    public void stop() {
        super.stop();
        pa paVar = this.lifecycle;
        if (paVar != null) {
            pa.v(paVar, this.mediaInfo, null, 2, null);
        }
        this.isNeverStart = true;
        this.mediaInfo = null;
        this.videoMatrix = null;
        this.isViewFocused = false;
        this.S1 = 0;
        m2.j("Finder.VideoView", "[stop] " + getDefaultLog() + "  ", null);
    }

    @Override // com.tencent.mm.modelvideo.MMVideoView, com.tencent.mm.pluginsdk.ui.CommonVideoView, com.tencent.mm.pluginsdk.ui.AbstractVideoView
    public w3 y(Context context) {
        this.f179458z = 1;
        b9 b9Var = new b9(context, this);
        b9Var.setIsOnlineVideoType(true);
        b9Var.setNeedResetExtractor(true);
        this.R1 = b9Var;
        return b9Var;
    }

    public final int z() {
        m2.j("Finder.VideoView", "[pauseWithCancel] " + getDefaultLog() + " downloadStatus=" + this.f67524q1 + ", isPrepared=" + this.E, null);
        this.S1 = this.f67524q1;
        g0 g0Var = this.f67531x0;
        if (g0Var != null) {
            g0Var.d(getVideoMediaId());
        }
        pause();
        return 0;
    }

    public FinderVideoView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        setReporter(new a9(this));
        this.preloadModel = h.a(c9.f424855d);
        this.isViewFocused = true;
        this.isNeverStart = true;
        this.Q1 = new i();
        a20.f118939a.S0();
        this.U1 = -1;
        this.W1 = 3;
    }
}
