package com.tencent.mm.plugin.appbrand.video.player.thumb;

import android.content.Context;
import android.os.Looper;
import android.view.Surface;
import com.tencent.mm.hardcoder.HardCoderJNI;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.thumbplayer.api.ITPPlayer;
import com.tencent.thumbplayer.api.ITPPlayerListener;
import com.tencent.thumbplayer.api.TPOptionalParam;
import com.tencent.thumbplayer.api.TPPlayerFactory;
import com.tencent.thumbplayer.api.TPTrackInfo;
import com.tencent.thumbplayer.api.TPVideoInfo;
import com.tencent.thumbplayer.api.composition.ITPMediaDRMAsset;
import com.tencent.thumbplayer.api.composition.TPMediaCompositionFactory;
import com.tencent.thumbplayer.api.proxy.TPDownloadParamData;
import java.util.HashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import ph5.b0;
import ph5.b1;
import wk5.i0;
import wk5.n0;

/* loaded from: classes14.dex */
public class k extends m71.a {
    public volatile boolean A;
    public String B;
    public boolean C;
    public boolean D;
    public final ITPPlayerListener.IOnPreparedListener E;
    public final ITPPlayerListener.IOnSeekCompleteListener F;
    public final ITPPlayerListener.IOnCompletionListener G;
    public final ITPPlayerListener.IOnVideoSizeChangedListener H;
    public final ITPPlayerListener.IOnErrorListener I;

    /* renamed from: J */
    public final ITPPlayerListener.IOnStateChangeListener f85630J;
    public final ITPPlayerListener.IOnInfoListener K;

    /* renamed from: q */
    public final boolean f85631q;

    /* renamed from: r */
    public final String f85632r;

    /* renamed from: s */
    public final ITPPlayer f85633s;

    /* renamed from: t */
    public long f85634t;

    /* renamed from: u */
    public final boolean f85635u;

    /* renamed from: v */
    public volatile boolean f85636v;

    /* renamed from: w */
    public Integer f85637w;

    /* renamed from: x */
    public volatile boolean f85638x;

    /* renamed from: y */
    public boolean f85639y;

    /* renamed from: z */
    public final AtomicBoolean f85640z;

    public /* synthetic */ k(Context context, Looper looper, boolean z16, boolean z17, boolean z18, int i16, kotlin.jvm.internal.i iVar) {
        this(context, (i16 & 2) != 0 ? null : looper, (i16 & 4) != 0 ? false : z16, (i16 & 8) != 0 ? true : z17, (i16 & 16) != 0 ? false : z18);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void S(k kVar, String str, String str2, boolean z16, int i16, int i17, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: setDataSource");
        }
        int i18 = i16;
        if ((i17 & 8) != 0) {
            i18 = kVar.f85631q;
        }
        kVar.R(str, str2, z16, i18);
    }

    @Override // m71.a
    public void A(int i16) {
        Integer num = this.f85637w;
        if (num != null && i16 == num.intValue()) {
            return;
        }
        super.A(i16);
        this.f85637w = Integer.valueOf(i16);
    }

    @Override // m71.a
    public void H() {
        this.f85638x = false;
        super.H();
        if (this.A) {
            m2.j(this.f85632r, "notifyOnSeekComplete, isPassiveDownloading, pausePlayerDownload", null);
            P();
        }
    }

    public final boolean J() {
        switch (this.f85633s.getCurrentState()) {
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
                return true;
            default:
                return false;
        }
    }

    public final void K() {
        if (x8.K0(this.B) || !this.C) {
            return;
        }
        m2.j(this.f85632r, "checkSubtitleDone showSubtitleDone:%b", Boolean.valueOf(this.D));
        f(true);
    }

    public final void L(Exception e16) {
        kotlin.jvm.internal.o.g(e16, "e");
        if (e16 instanceof IllegalStateException) {
            D(-10001, -1);
        } else if ((e16 instanceof IllegalArgumentException) && kotlin.jvm.internal.o.b("drm asset url is null or drm property is null", e16.getMessage())) {
            D(HardCoderJNI.CLIENT_CONNECT, 10000);
        } else {
            D(-10999, -1);
        }
    }

    public final String M() {
        String strN = N();
        String str = a3.f181961b;
        kotlin.jvm.internal.o.f(str, "getApplicationId(...)");
        if (n0.A(strN, str, false, 2, null)) {
            return strN;
        }
        return strN + ' ' + a3.f181961b;
    }

    public String N() {
        String str = a3.f181961b;
        kotlin.jvm.internal.o.f(str, "getApplicationId(...)");
        return str;
    }

    public void O(ITPPlayer player, int i16, long j16, long j17, Object obj) {
        kotlin.jvm.internal.o.g(player, "player");
    }

    public final void P() {
        if (this.f85640z.getAndSet(false)) {
            this.f85633s.pauseDownload();
        } else {
            m2.j(this.f85632r, "pausePlayerDownload, not downloading", null);
        }
    }

    public final void Q(boolean z16) {
        if (!this.f85640z.getAndSet(true)) {
            this.f85633s.resumeDownload();
            this.A = z16;
        } else {
            if (this.f85638x && !z16) {
                this.A = false;
            }
            m2.j(this.f85632r, "resumePlayerDownload, already downloading", null);
        }
    }

    public final void R(String path, String str, boolean z16, int i16) {
        kotlin.jvm.internal.o.g(path, "path");
        ITPPlayer iTPPlayer = this.f85633s;
        if (!(!this.f85636v)) {
            m2.s(this.f85632r, "setDataSource, player is not available", null);
            return;
        }
        try {
            if (i0.w(path, "file://", false)) {
                path = path.substring(7);
                kotlin.jvm.internal.o.f(path, "substring(...)");
            }
            HashMap map = new HashMap();
            map.put("User-Agent", M());
            if (!(str == null || str.length() == 0)) {
                map.put("Referrer", str);
            }
            if (this.f85635u) {
                m2.j(this.f85632r, "play mMinBufferDuration:" + this.f85634t, null);
                iTPPlayer.setPlayerOptionalParam(new TPOptionalParam().buildLong(102, this.f85634t));
                iTPPlayer.setPlayerOptionalParam(new TPOptionalParam().buildLong(304, 131072L));
            } else {
                iTPPlayer.setPlayerOptionalParam(new TPOptionalParam().buildLong(102, 1000L));
            }
            iTPPlayer.setPlayerOptionalParam(new TPOptionalParam().buildLong(504, 1L));
            iTPPlayer.setPlayerOptionalParam(new TPOptionalParam().buildBoolean(206, z16));
            byte[] bytes = path.getBytes(wk5.c.f393260a);
            kotlin.jvm.internal.o.f(bytes, "getBytes(...)");
            String strG = rj.k.g(bytes);
            m2.j(this.f85632r, "setDataSource, fileId: " + strG, null);
            TPVideoInfo.Builder builderFileId = new TPVideoInfo.Builder().fileId(strG);
            TPDownloadParamData tPDownloadParamData = new TPDownloadParamData(i16);
            try {
                tPDownloadParamData.setHeadersList(b0.c(map));
            } catch (Throwable th6) {
                m2.j(this.f85632r, "setDataSource, use custom api fail since " + th6, null);
            }
            builderFileId.downloadParam(tPDownloadParamData);
            iTPPlayer.setVideoInfo(builderFileId.build());
            l.c(iTPPlayer, path, map);
            this.f302952a = 1;
        } catch (Exception e16) {
            m2.e(this.f85632r, "setDataSource, fail since " + e16, null);
            L(e16);
        }
    }

    @Override // m71.e
    public void a(boolean z16) {
        ITPPlayer iTPPlayer = this.f85633s;
        if (!(!this.f85636v)) {
            m2.s(this.f85632r, "setLooping, player is not available", null);
            return;
        }
        try {
            iTPPlayer.setLoopback(z16);
        } catch (Exception e16) {
            m2.e(this.f85632r, "setLooping, fail since " + e16, null);
            L(e16);
        }
    }

    @Override // m71.e
    public void c(float f16, float f17) {
        ITPPlayer iTPPlayer = this.f85633s;
        if (!(!this.f85636v)) {
            m2.s(this.f85632r, "setVolume, player is not available", null);
            return;
        }
        try {
            iTPPlayer.setAudioGainRatio(f16);
        } catch (Exception e16) {
            m2.e(this.f85632r, "setVolume, fail since " + e16, null);
            L(e16);
        }
    }

    @Override // m71.e
    public boolean e(float f16) {
        ITPPlayer iTPPlayer = this.f85633s;
        boolean z16 = true;
        if (!(!this.f85636v)) {
            m2.s(this.f85632r, "setSpeed, player is not available", null);
            return false;
        }
        try {
            iTPPlayer.setPlaySpeedRatio(f16);
        } catch (Exception e16) {
            m2.e(this.f85632r, "setSpeed, fail since " + e16, null);
            L(e16);
            z16 = false;
        }
        return z16;
    }

    @Override // m71.a, m71.e
    public void f(boolean z16) {
        String str = this.f85632r;
        m2.j(str, "showSubtitle, show: " + z16, null);
        this.C = z16;
        ITPPlayer iTPPlayer = this.f85633s;
        TPTrackInfo[] trackInfo = iTPPlayer.getTrackInfo();
        if (trackInfo != null) {
            if (trackInfo.length == 0) {
                return;
            }
            int length = trackInfo.length;
            for (int i16 = 0; i16 < length; i16++) {
                if (!x8.K0(trackInfo[i16].name) && trackInfo[i16].name.equals("thumb_media_player_subtitle")) {
                    if (z16) {
                        m2.j(str, "selectTrack, i: " + i16, null);
                        iTPPlayer.selectTrack(i16, 0L);
                        this.D = true;
                    } else {
                        m2.j(str, "deselectTrack, i: " + i16, null);
                        iTPPlayer.deselectTrack(i16, 0L);
                    }
                }
            }
        }
    }

    @Override // m71.e
    public int getCurrentPosition() {
        ITPPlayer iTPPlayer = this.f85633s;
        if (!(!this.f85636v)) {
            m2.s(this.f85632r, "getCurrentPosition, player is not available", null);
            return 0;
        }
        try {
            return (int) iTPPlayer.getCurrentPositionMs();
        } catch (Exception e16) {
            m2.e(this.f85632r, "getCurrentPosition, fail since " + e16, null);
            L(e16);
            return 0;
        }
    }

    @Override // m71.e
    public int getDuration() {
        ITPPlayer iTPPlayer = this.f85633s;
        if (!(!this.f85636v)) {
            m2.s(this.f85632r, "getDuration, player is not available", null);
            return 0;
        }
        try {
            return (int) iTPPlayer.getDurationMs();
        } catch (Exception e16) {
            m2.e(this.f85632r, "getDuration, fail since " + e16, null);
            L(e16);
            return 0;
        }
    }

    @Override // m71.e
    public int getPlayerType() {
        return 3;
    }

    @Override // m71.e
    public int getVideoHeight() {
        ITPPlayer iTPPlayer = this.f85633s;
        if (!(!this.f85636v)) {
            m2.s(this.f85632r, "getVideoHeight, player is not available", null);
            return 0;
        }
        try {
            return iTPPlayer.getVideoHeight();
        } catch (Exception e16) {
            m2.e(this.f85632r, "getVideoHeight, fail since " + e16, null);
            L(e16);
            return 0;
        }
    }

    @Override // m71.e
    public int getVideoWidth() {
        ITPPlayer iTPPlayer = this.f85633s;
        if (!(!this.f85636v)) {
            m2.s(this.f85632r, "getVideoWidth, player is not available", null);
            return 0;
        }
        try {
            return iTPPlayer.getVideoWidth();
        } catch (Exception e16) {
            m2.e(this.f85632r, "getVideoWidth, fail since " + e16, null);
            L(e16);
            return 0;
        }
    }

    @Override // m71.e
    public boolean isPlaying() {
        ITPPlayer iTPPlayer = this.f85633s;
        if (!(!this.f85636v)) {
            m2.s(this.f85632r, "isPlaying, player is not available", null);
            return false;
        }
        try {
            return 5 == iTPPlayer.getCurrentState();
        } catch (Exception e16) {
            m2.e(this.f85632r, "isPlaying, fail since " + e16, null);
            L(e16);
            return false;
        }
    }

    @Override // m71.e
    public m71.e k(Class playerClass) {
        kotlin.jvm.internal.o.g(playerClass, "playerClass");
        k kVar = k.class.isAssignableFrom(playerClass) ? this : null;
        m2.j(this.f85632r, "castTo, playerClass: " + playerClass + ", playerImpl: " + kVar, null);
        return kVar;
    }

    @Override // m71.e
    public void m(String path, String str) {
        kotlin.jvm.internal.o.g(path, "path");
        S(this, path, str, true, 0, 8, null);
    }

    @Override // m71.a, m71.e
    public void n(double d16) {
    }

    @Override // m71.e
    public void pause() {
        ITPPlayer iTPPlayer = this.f85633s;
        boolean z16 = true;
        if (!(!this.f85636v)) {
            m2.s(this.f85632r, "pause, player is not available", null);
            return;
        }
        try {
            if (3 != this.f85633s.getCurrentState()) {
                z16 = false;
            }
            if (z16 || isPlaying()) {
                iTPPlayer.pause();
                P();
                this.f302952a = 4;
            } else {
                m2.s(this.f85632r, "pause, is not preparing and not playing", null);
            }
        } catch (Exception e16) {
            m2.e(this.f85632r, "pause, fail since " + e16, null);
            L(e16);
        }
    }

    @Override // m71.e
    public void prepareAsync() {
        ITPPlayer iTPPlayer = this.f85633s;
        boolean z16 = true;
        if (!(!this.f85636v)) {
            m2.s(this.f85632r, "prepareAsync, player is not available", null);
            return;
        }
        try {
            String str = this.f85632r;
            if (this.f302952a == 0) {
                m2.s(str, "prepareAsync, idle", null);
            } else {
                if (3 == this.f85633s.getCurrentState()) {
                    m2.s(this.f85632r, "prepareAsync, isPreparing", null);
                } else {
                    int currentState = this.f85633s.getCurrentState();
                    if (currentState != 4 && currentState != 5 && currentState != 6 && currentState != 7) {
                        z16 = false;
                    }
                    if (z16) {
                        m2.s(this.f85632r, "prepareAsync, isPrepared", null);
                    } else {
                        iTPPlayer.prepareAsync();
                    }
                }
            }
        } catch (Exception e16) {
            m2.e(this.f85632r, "prepareAsync, fail since " + e16, null);
            L(e16);
        }
    }

    @Override // m71.e
    public void release() {
        if (!this.f85636v) {
            try {
                this.f85633s.setOnPreparedListener(null);
                this.f85633s.setOnSeekCompleteListener(null);
                this.f85633s.setOnCompletionListener(null);
                this.f85633s.setOnVideoSizeChangedListener(null);
                this.f85633s.setOnErrorListener(null);
                this.f85633s.setOnPlayerStateChangeListener(null);
                this.f85633s.setOnInfoListener(null);
                this.f85633s.release();
                this.f302952a = -2;
            } catch (Exception e16) {
                m2.e(this.f85632r, "release, fail since " + e16, null);
                L(e16);
            }
        } else {
            m2.s(this.f85632r, "release, player is not available", null);
        }
        this.f302953b = true;
        this.f85636v = true;
    }

    @Override // m71.e
    public void reset() {
        ITPPlayer iTPPlayer = this.f85633s;
        if (!(!this.f85636v)) {
            m2.s(this.f85632r, "reset, player is not available", null);
            return;
        }
        try {
            iTPPlayer.reset();
            this.f302952a = 0;
        } catch (Exception e16) {
            m2.e(this.f85632r, "reset, fail since " + e16, null);
            L(e16);
        }
    }

    @Override // m71.a, m71.e
    public void s(String str, String str2, String str3, boolean z16) {
        boolean z17;
        boolean z18;
        String sourceUrl = str;
        kotlin.jvm.internal.o.g(sourceUrl, "sourceUrl");
        if (str2 == null || str2.length() == 0) {
            if (str3 == null || str3.length() == 0) {
                D(HardCoderJNI.CLIENT_CONNECT, 10000);
                return;
            }
        }
        ITPPlayer iTPPlayer = this.f85633s;
        if (!(!this.f85636v)) {
            m2.s(this.f85632r, "setDataSource, player is not available", null);
            return;
        }
        try {
            m2.j(this.f85632r, "setDrmDataSource, sourceUrl: " + sourceUrl + ", provisionUrl: " + str2 + ", licenseUrl: " + str3 + ", isLive: " + z16, null);
            if (i0.w(sourceUrl, "file://", false)) {
                sourceUrl = sourceUrl.substring(7);
                kotlin.jvm.internal.o.f(sourceUrl, "substring(...)");
                z17 = true;
            } else {
                z17 = false;
            }
            if (this.f85635u) {
                m2.j(this.f85632r, "play mMinBufferDuration:" + this.f85634t, null);
                z18 = z17;
                iTPPlayer.setPlayerOptionalParam(new TPOptionalParam().buildLong(102, this.f85634t));
                iTPPlayer.setPlayerOptionalParam(new TPOptionalParam().buildLong(304, 131072L));
            } else {
                z18 = z17;
                iTPPlayer.setPlayerOptionalParam(new TPOptionalParam().buildLong(102, 1000L));
            }
            iTPPlayer.setPlayerOptionalParam(new TPOptionalParam().buildLong(504, 1L));
            iTPPlayer.setPlayerOptionalParam(new TPOptionalParam().buildBoolean(206, true));
            byte[] bytes = sourceUrl.getBytes(wk5.c.f393260a);
            kotlin.jvm.internal.o.f(bytes, "getBytes(...)");
            String strG = rj.k.g(bytes);
            m2.j(this.f85632r, "setDrmDataSource, fileId: " + strG, null);
            TPVideoInfo.Builder builderFileId = new TPVideoInfo.Builder().fileId(strG);
            builderFileId.downloadParam(new TPDownloadParamData(z16 ? 5 : 3));
            iTPPlayer.setVideoInfo(builderFileId.build());
            ITPMediaDRMAsset iTPMediaDRMAssetCreateMediaDRMAsset = TPMediaCompositionFactory.createMediaDRMAsset(0, sourceUrl);
            if (!(str2 == null || str2.length() == 0)) {
                iTPMediaDRMAssetCreateMediaDRMAsset.setDrmProperty(ITPMediaDRMAsset.TP_PLAYER_DRM_PROPERTY_PROVISION_URL, str2);
            }
            if (!(str3 == null || str3.length() == 0)) {
                iTPMediaDRMAssetCreateMediaDRMAsset.setDrmProperty(ITPMediaDRMAsset.TP_PLAYER_DRM_PROPERTY_LICENSE_URL, str3);
            }
            if (z18) {
                String url = iTPMediaDRMAssetCreateMediaDRMAsset.getUrl();
                kotlin.jvm.internal.o.f(url, "getUrl(...)");
                l.c(iTPPlayer, url, b1.d(new oh5.l("protocol_whitelist", "file,crypto,http,https,tls,tcp")));
            } else {
                String strM = M();
                m2.j(this.f85632r, "userAgent:%s", strM);
                HashMap map = new HashMap();
                map.put("User-Agent", strM);
                iTPMediaDRMAssetCreateMediaDRMAsset.setLicenseHttpHeaders(map);
                iTPMediaDRMAssetCreateMediaDRMAsset.setHttpHeader(map);
                iTPPlayer.setDataSource(iTPMediaDRMAssetCreateMediaDRMAsset);
            }
            this.f302952a = 1;
        } catch (Exception e16) {
            m2.e(this.f85632r, "setDataSource, fail since " + e16, null);
            L(e16);
        }
    }

    @Override // m71.e
    public void seekTo(long j16) {
        ITPPlayer iTPPlayer = this.f85633s;
        if (!(!this.f85636v)) {
            m2.s(this.f85632r, "seekTo, player is not available", null);
            return;
        }
        try {
            Q(true);
            iTPPlayer.seekTo((int) j16, 3);
            this.f85638x = true;
        } catch (Exception e16) {
            m2.e(this.f85632r, "seekTo, fail since " + e16, null);
            L(e16);
        }
    }

    @Override // m71.e
    public void setDataSource(String path) {
        kotlin.jvm.internal.o.g(path, "path");
        m(path, null);
    }

    @Override // m71.e
    public void setMinBufferDuration(long j16) {
        this.f85634t = j16;
    }

    @Override // m71.e
    public void setMute(boolean z16) {
        ITPPlayer iTPPlayer = this.f85633s;
        if (!(!this.f85636v)) {
            m2.s(this.f85632r, "setMute, player is not available", null);
            return;
        }
        try {
            iTPPlayer.setOutputMute(z16);
        } catch (Exception e16) {
            m2.e(this.f85632r, "setMute, fail since " + e16, null);
            L(e16);
        }
    }

    @Override // m71.e
    public void setSurface(Surface surface) {
        ITPPlayer iTPPlayer = this.f85633s;
        if (!(!this.f85636v)) {
            m2.s(this.f85632r, "setSurface, player is not available", null);
            return;
        }
        try {
            iTPPlayer.setSurface(surface);
        } catch (Exception e16) {
            m2.e(this.f85632r, "setSurface, fail since " + e16, null);
            L(e16);
        }
    }

    @Override // m71.e
    public void start() {
        ITPPlayer iTPPlayer = this.f85633s;
        boolean z16 = true;
        if (!(!this.f85636v)) {
            m2.s(this.f85632r, "start, player is not available", null);
            return;
        }
        try {
            if (!J()) {
                m2.s(this.f85632r, "start, can not start", null);
                return;
            }
            if (isPlaying()) {
                m2.s(this.f85632r, "start, isPlaying", null);
                return;
            }
            int currentState = this.f85633s.getCurrentState();
            if (currentState != 4 && currentState != 5 && currentState != 6 && currentState != 7) {
                z16 = false;
            }
            if (!z16) {
                m2.s(this.f85632r, "start, is not prepared", null);
                return;
            }
            if (7 == iTPPlayer.getCurrentState()) {
                seekTo(0L);
            }
            iTPPlayer.start();
            Q(false);
            K();
            this.f302952a = 3;
        } catch (Exception e16) {
            m2.e(this.f85632r, "start, fail since " + e16, null);
            L(e16);
        }
    }

    @Override // m71.e
    public void stop() {
        ITPPlayer iTPPlayer = this.f85633s;
        if (!(!this.f85636v)) {
            m2.s(this.f85632r, "stop, player is not available", null);
            return;
        }
        try {
            if (J()) {
                iTPPlayer.stop();
                P();
                this.f302952a = 5;
            } else {
                m2.s(this.f85632r, "stop, can not start", null);
            }
        } catch (Exception e16) {
            m2.e(this.f85632r, "stop, fail since " + e16, null);
            L(e16);
        }
    }

    @Override // m71.a, m71.e
    public void t(String str) {
        m2.j(this.f85632r, "setSubtitleDataSource, src: " + str, null);
        if (x8.K0(str)) {
            return;
        }
        this.B = str;
        ITPPlayer iTPPlayer = this.f85633s;
        if (!(!this.f85636v)) {
            m2.s(this.f85632r, "addSubtitleSource, player is not available", null);
            return;
        }
        try {
            kotlin.jvm.internal.o.d(str);
            iTPPlayer.addSubtitleSource(str, "text/vtt", "thumb_media_player_subtitle");
        } catch (Exception e16) {
            m2.e(this.f85632r, "addSubtitleSource, fail since " + e16, null);
            L(e16);
        }
    }

    @Override // m71.e
    public void v(String str, int i16) {
        if (str == null) {
            return;
        }
        setDataSource(str);
    }

    public k(Context context, Looper looper, boolean z16, boolean z17, boolean z18) {
        kotlin.jvm.internal.o.g(context, "context");
        this.f85631q = z16;
        this.f85632r = "MicroMsg.AppBrand.ThumbMediaPlayer#" + hashCode();
        this.f85634t = 10000L;
        this.f85640z = new AtomicBoolean(true);
        this.A = true;
        h hVar = new h(this);
        this.E = hVar;
        i iVar = new i(this);
        this.F = iVar;
        e eVar = new e(this);
        this.G = eVar;
        j jVar = new j(this);
        this.H = jVar;
        f fVar = new f(this);
        this.I = fVar;
        g gVar = new g(this);
        this.f85630J = gVar;
        this.f85635u = z18;
        o.f85643a.d(context, z17, z18);
        ITPPlayer iTPPlayerCreateTPPlayer = TPPlayerFactory.createTPPlayer(context, looper);
        kotlin.jvm.internal.o.f(iTPPlayerCreateTPPlayer, "createTPPlayer(...)");
        this.f85633s = iTPPlayerCreateTPPlayer;
        iTPPlayerCreateTPPlayer.setOnPreparedListener(hVar);
        iTPPlayerCreateTPPlayer.setOnSeekCompleteListener(iVar);
        iTPPlayerCreateTPPlayer.setOnCompletionListener(eVar);
        iTPPlayerCreateTPPlayer.setOnVideoSizeChangedListener(jVar);
        iTPPlayerCreateTPPlayer.setOnErrorListener(fVar);
        iTPPlayerCreateTPPlayer.setOnPlayerStateChangeListener(gVar);
        c cVar = new c(this);
        this.K = cVar;
        iTPPlayerCreateTPPlayer.setOnInfoListener(cVar);
        a(false);
        iTPPlayerCreateTPPlayer.setOnSubtitleDataListener(new d(this));
    }
}
