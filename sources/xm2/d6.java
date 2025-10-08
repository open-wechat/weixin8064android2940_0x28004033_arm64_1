package xm2;

import android.graphics.SurfaceTexture;
import android.os.Handler;
import android.os.SystemClock;
import android.util.Size;
import android.view.SurfaceHolder;
import android.view.TextureView;
import com.tencent.mm.plugin.finder.storage.FeedData;
import com.tencent.mm.plugin.finder.video.FinderThumbPlayerProxy;
import com.tencent.mm.plugin.thumbplayer.render.MMSurfaceViewRender;
import com.tencent.mm.protocal.protobuf.FinderMediaReportObject;
import com.tencent.thumbplayer.api.ITPPlayer;
import com.tencent.thumbplayer.api.ITPPlayerListener;
import com.tencent.thumbplayer.api.TPPlayerMsg;
import java.util.Arrays;
import java.util.LinkedList;
import wq4.q04;

/* loaded from: classes14.dex */
public final class d6 implements TextureView.SurfaceTextureListener, a74.a, ITPPlayerListener.IOnPreparedListener, ITPPlayerListener.IOnVideoSizeChangedListener, ITPPlayerListener.IOnInfoListener, ITPPlayerListener.IOnStateChangeListener, ITPPlayerListener.IOnCompletionListener, ITPPlayerListener.IOnErrorListener, ITPPlayerListener.IOnSeekCompleteListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderThumbPlayerProxy f424864d;

    public d6(FinderThumbPlayerProxy finderThumbPlayerProxy) {
        this.f424864d = finderThumbPlayerProxy;
    }

    @Override // a74.a
    public boolean a(Object surface) {
        kotlin.jvm.internal.o.g(surface, "surface");
        if (surface instanceof SurfaceTexture) {
            return false;
        }
        boolean z16 = surface instanceof SurfaceHolder;
        FinderThumbPlayerProxy finderThumbPlayerProxy = this.f424864d;
        if (z16) {
            if (!(finderThumbPlayerProxy.getRenderView() instanceof MMSurfaceViewRender)) {
                return false;
            }
            a74.h hVar = finderThumbPlayerProxy.f122895x0;
            a74.b renderView = finderThumbPlayerProxy.getRenderView();
            kotlin.jvm.internal.o.e(renderView, "null cannot be cast to non-null type com.tencent.mm.plugin.thumbplayer.render.MMSurfaceViewRender");
            hVar.e((MMSurfaceViewRender) renderView);
            return false;
        }
        com.tencent.mm.sdk.platformtools.m2.s(finderThumbPlayerProxy.getFTPPTag(), "FTPP.onSurfaceDestroy() surface:" + surface + ' ' + FinderThumbPlayerProxy.i(finderThumbPlayerProxy), null);
        return false;
    }

    @Override // a74.a
    public void b(Object surface, int i16, int i17) {
        kotlin.jvm.internal.o.g(surface, "surface");
        FinderThumbPlayerProxy finderThumbPlayerProxy = this.f424864d;
        com.tencent.mm.sdk.platformtools.m2.j(finderThumbPlayerProxy.getFTPPTag(), "FTPP.onSurfaceChange  surface:" + surface.hashCode() + ' ' + i16 + ' ' + i17 + ' ' + FinderThumbPlayerProxy.i(finderThumbPlayerProxy), null);
    }

    @Override // a74.a
    public void c(Object surface) {
        kotlin.jvm.internal.o.g(surface, "surface");
        boolean z16 = surface instanceof SurfaceTexture;
        FinderThumbPlayerProxy finderThumbPlayerProxy = this.f424864d;
        if (z16) {
            FinderThumbPlayerProxy.f(finderThumbPlayerProxy, (SurfaceTexture) surface);
            return;
        }
        if (surface instanceof SurfaceHolder) {
            FinderThumbPlayerProxy.g(finderThumbPlayerProxy, (SurfaceHolder) surface);
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.s(finderThumbPlayerProxy.getFTPPTag(), "FTPP.onSurfaceAvailable() width:" + finderThumbPlayerProxy.getWidth() + " height:" + finderThumbPlayerProxy.getHeight() + " surface:" + surface + ' ' + FinderThumbPlayerProxy.i(finderThumbPlayerProxy), null);
    }

    @Override // a74.a
    public void d(Object surface) {
        kotlin.jvm.internal.o.g(surface, "surface");
    }

    @Override // com.tencent.thumbplayer.api.ITPPlayerListener.IOnCompletionListener
    public void onCompletion(ITPPlayer iTPPlayer) {
        FinderThumbPlayerProxy finderThumbPlayerProxy = this.f424864d;
        finderThumbPlayerProxy.l(7);
        com.tencent.mm.sdk.platformtools.m2.j(finderThumbPlayerProxy.getFTPPTag(), "FTPP.onCompletion() " + FinderThumbPlayerProxy.i(finderThumbPlayerProxy), null);
        ah0.v.V(new c6(finderThumbPlayerProxy));
        pp2.ma videoViewCallback = finderThumbPlayerProxy.getVideoViewCallback();
        if (videoViewCallback != null) {
            ha mediaSource = finderThumbPlayerProxy.getMediaSource();
            videoViewCallback.F("", mediaSource != null ? mediaSource.f424937c : null);
        }
    }

    @Override // com.tencent.thumbplayer.api.ITPPlayerListener.IOnErrorListener
    public void onError(ITPPlayer player, int i16, int i17, long j16, long j17) {
        pp2.ma videoViewCallback;
        ha mediaSource;
        kotlin.jvm.internal.o.g(player, "player");
        FinderThumbPlayerProxy finderThumbPlayerProxy = this.f424864d;
        com.tencent.mm.sdk.platformtools.m2.j(finderThumbPlayerProxy.getFTPPTag(), "FTPP.onError() " + i16 + ' ' + i17 + " bgPrepareStatus:" + finderThumbPlayerProxy.f122897y + ' ' + FinderThumbPlayerProxy.i(finderThumbPlayerProxy), null);
        finderThumbPlayerProxy.N(true);
        finderThumbPlayerProxy.l(10);
        if (i17 == 11030406 && (mediaSource = finderThumbPlayerProxy.getMediaSource()) != null) {
            dl2.w wVar = dl2.w.f214876a;
            long feedId = mediaSource.f424940f.getFeedId();
            String str = mediaSource.f424937c;
            oe2.s4 s4Var = mediaSource.f424939e;
            String string = s4Var.e().getString(9);
            if (string == null) {
                string = "";
            }
            String str2 = mediaSource.f424935a;
            dl2.w.h(wVar, feedId, str, string, str2 != null ? str2 : "", s4Var.b(), s4Var.g(), s4Var.c(), 0L, 0L, 1, s4Var.e().getInteger(3), "", "", false, s4Var.d(), 8192, null);
            b6 b6Var = finderThumbPlayerProxy.f122888u;
            if (b6Var != null) {
                b6Var.b();
            }
        }
        if (finderThumbPlayerProxy.f122897y != 0) {
            player.reset();
            finderThumbPlayerProxy.D();
            return;
        }
        ha mediaSource2 = finderThumbPlayerProxy.getMediaSource();
        if (mediaSource2 == null || (videoViewCallback = finderThumbPlayerProxy.getVideoViewCallback()) == null) {
            return;
        }
        videoViewCallback.M("", mediaSource2.f424937c, "", i17, i16);
    }

    @Override // com.tencent.thumbplayer.api.ITPPlayerListener.IOnInfoListener
    public void onInfo(ITPPlayer iTPPlayer, int i16, long j16, long j17, Object obj) {
        ha mediaSource;
        u8 lifecycle;
        q04 q04Var;
        q04 q04Var2;
        FeedData feedData;
        FeedData feedData2;
        finderMediaReportObject = null;
        FinderMediaReportObject finderMediaReportObject = null;
        com.tencent.mm.sdk.platformtools.m2.j(this.f424864d.getFTPPTag(), "FTPP.onInfo() what:" + i16 + " arg1:" + j16 + " arg2:" + j17 + " extraObject:" + obj + ' ' + FinderThumbPlayerProxy.i(this.f424864d), null);
        if (i16 == 105) {
            com.tencent.mm.sdk.platformtools.m2.j(this.f424864d.getFTPPTag(), "FTPP.onInfo#firstAudioFrameRendered " + FinderThumbPlayerProxy.i(this.f424864d), null);
            FinderThumbPlayerProxy finderThumbPlayerProxy = this.f424864d;
            if (!finderThumbPlayerProxy.isViewFocused || (mediaSource = finderThumbPlayerProxy.getMediaSource()) == null || (lifecycle = this.f424864d.getLifecycle()) == null) {
                return;
            }
            lifecycle.c(new b74.i(mediaSource.f424940f.getExpectId(), SystemClock.uptimeMillis()));
            return;
        }
        long feedId = 0;
        if (i16 == 106) {
            com.tencent.mm.sdk.platformtools.m2.j(this.f424864d.getFTPPTag(), "FTPP.onInfo#firstVideoFrameRendered " + FinderThumbPlayerProxy.i(this.f424864d), null);
            aq2.a aVar = this.f424864d.L;
            if (aVar != null) {
                aVar.b("onRendered");
            }
            this.f424864d.O("onFirstFrameRendered");
            FinderThumbPlayerProxy finderThumbPlayerProxy2 = this.f424864d;
            b74.a aVar2 = finderThumbPlayerProxy2.S;
            aq2.a aVar3 = finderThumbPlayerProxy2.L;
            aVar2.E = aVar3 != null ? aVar3.d() : null;
            u8 lifecycle2 = this.f424864d.getLifecycle();
            if (lifecycle2 != null) {
                ha mediaSource2 = this.f424864d.getMediaSource();
                lifecycle2.H(mediaSource2 != null ? mediaSource2.f424938d : null, 0L, this.f424864d.L);
                return;
            }
            return;
        }
        if (i16 == 108) {
            com.tencent.mm.sdk.platformtools.m2.j(this.f424864d.getFTPPTag(), "FTPP.onInfo#firstVideoFrameRenderedAfterSurfaceChange " + FinderThumbPlayerProxy.i(this.f424864d), null);
            this.f424864d.P();
            return;
        }
        if (i16 == 204) {
            String fTPPTag = this.f424864d.getFTPPTag();
            StringBuilder sb6 = new StringBuilder("FTPP.onInfo#videoDecodeType:");
            sb6.append(j16);
            sb6.append(' ');
            ha mediaSource3 = this.f424864d.getMediaSource();
            sb6.append(mediaSource3 != null ? mediaSource3.f424937c : null);
            com.tencent.mm.sdk.platformtools.m2.j(fTPPTag, sb6.toString(), null);
            ha mediaSource4 = this.f424864d.getMediaSource();
            if (((mediaSource4 == null || (q04Var2 = mediaSource4.f424938d) == null) ? null : (FinderMediaReportObject) q04Var2.getCustom(68)) == null) {
                ha mediaSource5 = this.f424864d.getMediaSource();
                q04 q04Var3 = mediaSource5 != null ? mediaSource5.f424938d : null;
                if (q04Var3 != null) {
                    q04Var3.set(68, new FinderMediaReportObject());
                }
            }
            int i17 = (int) j16;
            if (i17 == 102) {
                y5 y5Var = this.f424864d.M;
                y5Var.getClass();
                y5Var.f425291c = "MediaCodec";
            } else {
                y5 y5Var2 = this.f424864d.M;
                y5Var2.getClass();
                y5Var2.f425291c = "FFmpeg";
            }
            ha mediaSource6 = this.f424864d.getMediaSource();
            if (mediaSource6 != null && (q04Var = mediaSource6.f424938d) != null) {
                finderMediaReportObject = (FinderMediaReportObject) q04Var.getCustom(68);
            }
            if (finderMediaReportObject == null) {
                return;
            }
            finderMediaReportObject.setPlayDecoderType(i17);
            return;
        }
        int i18 = 1;
        if (i16 == 502) {
            String fTPPTag2 = this.f424864d.getFTPPTag();
            StringBuilder sb7 = new StringBuilder("FTPP.onInfo#mediaCodecInfo:");
            sb7.append(j16);
            sb7.append(' ');
            ha mediaSource7 = this.f424864d.getMediaSource();
            sb7.append(mediaSource7 != null ? mediaSource7.f424937c : null);
            com.tencent.mm.sdk.platformtools.m2.j(fTPPTag2, sb7.toString(), null);
            if (!(obj instanceof TPPlayerMsg.TPMediaCodecInfo)) {
                com.tencent.mm.sdk.platformtools.m2.s(this.f424864d.getFTPPTag(), "FTPP.onInfo#mediaCodecInfo return for not codecInfo", null);
                return;
            }
            TPPlayerMsg.TPMediaCodecInfo tPMediaCodecInfo = (TPPlayerMsg.TPMediaCodecInfo) obj;
            if (tPMediaCodecInfo.mediaType != TPPlayerMsg.TPMediaCodecInfo.TP_DEC_MEDIA_TYPE_VIDEO) {
                com.tencent.mm.sdk.platformtools.m2.s(this.f424864d.getFTPPTag(), "FTPP.onInfo#mediaCodecInfo return for not video type", null);
                return;
            }
            int i19 = tPMediaCodecInfo.infoType;
            try {
                if (i19 == TPPlayerMsg.TPMediaCodecInfo.TP_INFO_MEDIA_CODEC_READY) {
                    lf0.g gVar = new lf0.g(((TPPlayerMsg.TPMediaCodecInfo) obj).msg);
                    b74.s sVar = this.f424864d.f122900z;
                    if (sVar != null) {
                        sVar.f12998c = gVar.optBoolean("reuseEnable") ? 1 : -1;
                    }
                    b74.s sVar2 = this.f424864d.f122900z;
                    if (sVar2 != null) {
                        if (!gVar.optBoolean("isReuse")) {
                            i18 = -1;
                        }
                        sVar2.f12999d = i18;
                    }
                    b74.s sVar3 = this.f424864d.f122900z;
                    if (sVar3 != null) {
                        sVar3.f13000e = gVar.optInt("totalCodec");
                    }
                } else if (i19 == TPPlayerMsg.TPMediaCodecInfo.TP_INFO_MEDIA_CODEC_EXCEPTION) {
                    lf0.g gVar2 = new lf0.g(((TPPlayerMsg.TPMediaCodecInfo) obj).msg);
                    b74.s sVar4 = this.f424864d.f122900z;
                    if (sVar4 != null) {
                        sVar4.f13001f = gVar2.optString("errorCodec");
                    }
                }
            } catch (Throwable unused) {
            }
            u8 lifecycle3 = this.f424864d.getLifecycle();
            if (lifecycle3 != null) {
                ha mediaSource8 = this.f424864d.getMediaSource();
                lifecycle3.j(mediaSource8 != null ? mediaSource8.f424938d : null, this.f424864d.f122900z);
                return;
            }
            return;
        }
        if (i16 == 1006) {
            if (obj instanceof TPPlayerMsg.TPDownLoadProgressInfo) {
                com.tencent.mm.sdk.platformtools.m2.j(this.f424864d.getFTPPTag(), "FTPP.onInfo#downloadProgressUpdate: " + ((TPPlayerMsg.TPDownLoadProgressInfo) obj).playableDurationMS, null);
                return;
            }
            return;
        }
        if (i16 == 150) {
            com.tencent.mm.sdk.platformtools.m2.j(this.f424864d.getFTPPTag(), "FTPP.onInfo#onLoopStart() " + this.f424864d.f122898y0 + ' ' + FinderThumbPlayerProxy.i(this.f424864d), null);
            FinderThumbPlayerProxy finderThumbPlayerProxy3 = this.f424864d;
            if (finderThumbPlayerProxy3.f122898y0) {
                return;
            }
            u8 lifecycle4 = finderThumbPlayerProxy3.getLifecycle();
            if (lifecycle4 != null) {
                ha mediaSource9 = this.f424864d.getMediaSource();
                lifecycle4.E(mediaSource9 != null ? mediaSource9.f424938d : null);
            }
            ((dz0.w6) bv4.n0.c(dz0.w6.class)).Qd().f445028a.B();
            return;
        }
        if (i16 == 151) {
            com.tencent.mm.sdk.platformtools.m2.j(this.f424864d.getFTPPTag(), "FTPP.onInfo#onLoopEnd() " + this.f424864d.f122898y0 + ' ' + FinderThumbPlayerProxy.i(this.f424864d), null);
            FinderThumbPlayerProxy finderThumbPlayerProxy4 = this.f424864d;
            if (finderThumbPlayerProxy4.f122898y0) {
                u8 lifecycle5 = finderThumbPlayerProxy4.getLifecycle();
                if (lifecycle5 != null) {
                    ha mediaSource10 = this.f424864d.getMediaSource();
                    lifecycle5.E(mediaSource10 != null ? mediaSource10.f424938d : null);
                }
                ((dz0.w6) bv4.n0.c(dz0.w6.class)).Qd().f445028a.B();
                return;
            }
            return;
        }
        if (i16 == 200) {
            String fTPPTag3 = this.f424864d.getFTPPTag();
            StringBuilder sb8 = new StringBuilder("FTPP.onInfo#onBufferingStart() pos:");
            sb8.append(this.f424864d.getCurrentPlayMs());
            sb8.append(" feedId:");
            ha mediaSource11 = this.f424864d.getMediaSource();
            if (mediaSource11 != null && (feedData = mediaSource11.f424940f) != null) {
                feedId = feedData.getFeedId();
            }
            sb8.append(ah0.v.t(feedId));
            sb8.append(' ');
            sb8.append(FinderThumbPlayerProxy.i(this.f424864d));
            com.tencent.mm.sdk.platformtools.m2.j(fTPPTag3, sb8.toString(), null);
            FinderThumbPlayerProxy finderThumbPlayerProxy5 = this.f424864d;
            ha mediaSource12 = finderThumbPlayerProxy5.getMediaSource();
            String str = mediaSource12 != null ? mediaSource12.f424937c : null;
            Runnable runnable = finderThumbPlayerProxy5.G;
            if (runnable != null) {
                finderThumbPlayerProxy5.F.removeCallbacks(runnable);
                finderThumbPlayerProxy5.G = null;
            }
            j6 j6Var = new j6(finderThumbPlayerProxy5, str);
            finderThumbPlayerProxy5.G = j6Var;
            finderThumbPlayerProxy5.F.postDelayed(j6Var, (!finderThumbPlayerProxy5.f122880q || finderThumbPlayerProxy5.isSeeking) ? 1000L : 500L);
            return;
        }
        if (i16 == 201) {
            String fTPPTag4 = this.f424864d.getFTPPTag();
            StringBuilder sb9 = new StringBuilder("FTPP.onInfo#onBufferingEnd() pos:");
            sb9.append(this.f424864d.getCurrentPlayMs());
            sb9.append(" feedId:");
            ha mediaSource13 = this.f424864d.getMediaSource();
            if (mediaSource13 != null && (feedData2 = mediaSource13.f424940f) != null) {
                feedId = feedData2.getFeedId();
            }
            sb9.append(ah0.v.t(feedId));
            sb9.append(' ');
            sb9.append(FinderThumbPlayerProxy.i(this.f424864d));
            com.tencent.mm.sdk.platformtools.m2.j(fTPPTag4, sb9.toString(), null);
            this.f424864d.N(true);
            return;
        }
        if (i16 == 260) {
            String fTPPTag5 = this.f424864d.getFTPPTag();
            StringBuilder sb10 = new StringBuilder("FTPP.onInfo#mediaCodecOpenStuck:");
            sb10.append(j16);
            sb10.append(' ');
            ha mediaSource14 = this.f424864d.getMediaSource();
            sb10.append(mediaSource14 != null ? mediaSource14.f424937c : null);
            com.tencent.mm.sdk.platformtools.m2.s(fTPPTag5, sb10.toString(), null);
            this.f424864d.S.f12959z = (int) j16;
            return;
        }
        if (i16 != 261) {
            return;
        }
        String fTPPTag6 = this.f424864d.getFTPPTag();
        StringBuilder sb11 = new StringBuilder("FTPP.onInfo#mediaCodecCloseStuck:");
        sb11.append(j16);
        sb11.append(' ');
        ha mediaSource15 = this.f424864d.getMediaSource();
        sb11.append(mediaSource15 != null ? mediaSource15.f424937c : null);
        com.tencent.mm.sdk.platformtools.m2.s(fTPPTag6, sb11.toString(), null);
        this.f424864d.S.A = (int) j16;
    }

    @Override // com.tencent.thumbplayer.api.ITPPlayerListener.IOnPreparedListener
    public void onPrepared(ITPPlayer player) {
        u8 lifecycle;
        sf2.d3 d3Var;
        u8 lifecycle2;
        kotlin.jvm.internal.o.g(player, "player");
        FinderThumbPlayerProxy finderThumbPlayerProxy = this.f424864d;
        com.tencent.mm.sdk.platformtools.m2.j(finderThumbPlayerProxy.getFTPPTag(), "FTPP.OnPrepared() " + FinderThumbPlayerProxy.i(finderThumbPlayerProxy), null);
        aq2.a aVar = finderThumbPlayerProxy.L;
        if (aVar != null) {
            aVar.c("onPrepared");
        }
        finderThumbPlayerProxy.l(4);
        String fTPPTag = finderThumbPlayerProxy.getFTPPTag();
        StringBuilder sb6 = new StringBuilder("dFile:");
        sb6.append(finderThumbPlayerProxy.getRequestOffset());
        sb6.append('/');
        sb6.append(finderThumbPlayerProxy.O1);
        sb6.append(':');
        String str = String.format("%.2f", Arrays.copyOf(new Object[]{Float.valueOf((finderThumbPlayerProxy.getRequestOffset() * 100.0f) / finderThumbPlayerProxy.O1)}, 1));
        kotlin.jvm.internal.o.f(str, "format(...)");
        sb6.append(str);
        sb6.append("% ");
        com.tencent.mm.sdk.platformtools.m2.j(fTPPTag, sb6.toString(), null);
        pp2.ma videoViewCallback = finderThumbPlayerProxy.getVideoViewCallback();
        if (videoViewCallback != null) {
            ha mediaSource = finderThumbPlayerProxy.getMediaSource();
            videoViewCallback.n("", mediaSource != null ? mediaSource.f424937c : null);
        }
        ha mediaSource2 = finderThumbPlayerProxy.getMediaSource();
        if (mediaSource2 != null && (lifecycle2 = finderThumbPlayerProxy.getLifecycle()) != null) {
            lifecycle2.w(new b74.p(mediaSource2.f424940f.getExpectId(), ((y64.f0) finderThumbPlayerProxy.getPlayer()).f432413h, SystemClock.uptimeMillis()));
        }
        if (finderThumbPlayerProxy.isViewFocused) {
            finderThumbPlayerProxy.U(2);
        } else if (finderThumbPlayerProxy.T()) {
            finderThumbPlayerProxy.setBgPrepareStatus(1);
            player.pauseDownload();
        }
        b6 b6Var = finderThumbPlayerProxy.f122888u;
        if (b6Var != null && (d3Var = b6Var.f424834g) != null) {
            d3Var.field_audioBitrate = (int) player.getPropertyLong(101);
            d3Var.field_videoBitrate = (int) player.getPropertyLong(202);
            d3Var.field_frameRate = (int) player.getPropertyLong(206);
            d3Var.field_videoCodecId = (int) player.getPropertyLong(201);
            long j16 = d3Var.field_audioBitrate + d3Var.field_videoBitrate;
            finderThumbPlayerProxy.f122879p1 = j16;
            finderThumbPlayerProxy.M.f425297i = j16;
            finderThumbPlayerProxy.S.f12954u = d3Var.field_frameRate;
        }
        t playerBufferController = finderThumbPlayerProxy.getPlayerBufferController();
        if (playerBufferController != null) {
            long j17 = finderThumbPlayerProxy.f122879p1;
            long durationMs = player.getDurationMs();
            com.tencent.mm.sdk.platformtools.m2.j(playerBufferController.d(), "onPrepared durationMs:" + durationMs + " bitrate:" + j17, null);
        }
        pp2.ma videoViewCallback2 = finderThumbPlayerProxy.getVideoViewCallback();
        if (videoViewCallback2 != null) {
            ha mediaSource3 = finderThumbPlayerProxy.getMediaSource();
            videoViewCallback2.n("", mediaSource3 != null ? mediaSource3.f424937c : null);
        }
        ha mediaSource4 = finderThumbPlayerProxy.getMediaSource();
        if (mediaSource4 != null && (lifecycle = finderThumbPlayerProxy.getLifecycle()) != null) {
            lifecycle.w(new b74.p(mediaSource4.f424940f.getFeedId(), ((y64.f0) finderThumbPlayerProxy.getPlayer()).f432413h, SystemClock.uptimeMillis()));
        }
        if (finderThumbPlayerProxy.isViewFocused) {
            finderThumbPlayerProxy.U(2);
        } else if (finderThumbPlayerProxy.T()) {
            finderThumbPlayerProxy.setBgPrepareStatus(1);
            player.pauseDownload();
        }
    }

    @Override // com.tencent.thumbplayer.api.ITPPlayerListener.IOnSeekCompleteListener
    public void onSeekComplete(ITPPlayer iTPPlayer) {
        FinderThumbPlayerProxy finderThumbPlayerProxy = this.f424864d;
        ITPPlayerListener.IOnSeekCompleteListener onSeekCompleteListener = finderThumbPlayerProxy.getOnSeekCompleteListener();
        if (onSeekCompleteListener != null) {
            onSeekCompleteListener.onSeekComplete(iTPPlayer);
        }
        finderThumbPlayerProxy.setOnSeekCompleteListener(null);
        finderThumbPlayerProxy.setSeeking(false);
    }

    @Override // com.tencent.thumbplayer.api.ITPPlayerListener.IOnStateChangeListener
    public void onStateChange(int i16, int i17) {
        FinderThumbPlayerProxy finderThumbPlayerProxy = this.f424864d;
        com.tencent.mm.sdk.platformtools.m2.j(finderThumbPlayerProxy.getFTPPTag(), "FTPP.onStateChange() preState:" + i16 + " curState:" + i17 + ' ' + FinderThumbPlayerProxy.i(finderThumbPlayerProxy), null);
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i16, int i17) {
        kotlin.jvm.internal.o.g(surfaceTexture, "surfaceTexture");
        FinderThumbPlayerProxy.f(this.f424864d, surfaceTexture);
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
        kotlin.jvm.internal.o.g(surfaceTexture, "surfaceTexture");
        FinderThumbPlayerProxy finderThumbPlayerProxy = this.f424864d;
        com.tencent.mm.sdk.platformtools.m2.j(finderThumbPlayerProxy.getFTPPTag(), "FTPP.onSurfaceTextureDestroyed() surfaceTexture:" + surfaceTexture.hashCode() + ' ' + FinderThumbPlayerProxy.i(finderThumbPlayerProxy), null);
        return false;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i16, int i17) {
        kotlin.jvm.internal.o.g(surfaceTexture, "surfaceTexture");
        FinderThumbPlayerProxy finderThumbPlayerProxy = this.f424864d;
        com.tencent.mm.sdk.platformtools.m2.j(finderThumbPlayerProxy.getFTPPTag(), "FTPP.onSurfaceTextureSizeChanged  surfaceTexture:" + surfaceTexture.hashCode() + ' ' + i16 + ' ' + i17 + ' ' + FinderThumbPlayerProxy.i(finderThumbPlayerProxy), null);
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureUpdated(SurfaceTexture surface) {
        kotlin.jvm.internal.o.g(surface, "surface");
        FinderThumbPlayerProxy finderThumbPlayerProxy = this.f424864d;
        finderThumbPlayerProxy.getClass();
        finderThumbPlayerProxy.S.f12941e++;
    }

    @Override // com.tencent.thumbplayer.api.ITPPlayerListener.IOnVideoSizeChangedListener
    public void onVideoSizeChanged(ITPPlayer iTPPlayer, long j16, long j17) {
        u8 lifecycle;
        String strG;
        oe2.s4 s4Var;
        FeedData feedData;
        LinkedList<q04> mediaList;
        FeedData feedData2;
        FeedData feedData3;
        Handler handler;
        com.tencent.mm.sdk.platformtools.m2.j(this.f424864d.getFTPPTag(), "FTPP.OnVideoSizeChanged() width:" + j16 + " height:" + j17 + ' ' + FinderThumbPlayerProxy.i(this.f424864d), null);
        int i16 = (int) j16;
        int i17 = (int) j17;
        this.f424864d.getRenderView().a(i16, i17);
        this.f424864d.setVideoResolutionSize(new Size(i16, i17));
        this.f424864d.p();
        o5 o5Var = this.f424864d.f122881q1;
        if (o5Var != null) {
            com.tencent.mm.sdk.platformtools.m2.j("FinderThumbPlayerPostProcessor", "On input surface size changed. width=" + i16 + ", height=" + i17 + ", " + o5Var, null);
            synchronized (s5.f425165g) {
                s5 s5Var = s5.f425166h;
                if (s5Var != null && (handler = s5Var.f425169b) != null) {
                    handler.post(new l5(o5Var, i16, i17));
                }
            }
        }
        ha mediaSource = this.f424864d.getMediaSource();
        Long lValueOf = (mediaSource == null || (feedData3 = mediaSource.f424940f) == null) ? null : Long.valueOf(feedData3.getFeedId());
        ha mediaSource2 = this.f424864d.getMediaSource();
        Integer numValueOf = (mediaSource2 == null || (feedData2 = mediaSource2.f424940f) == null) ? null : Integer.valueOf(feedData2.getPosition());
        ha mediaSource3 = this.f424864d.getMediaSource();
        cl2.h0 h0VarD = (mediaSource3 == null || (feedData = mediaSource3.f424940f) == null || (mediaList = feedData.getMediaList()) == null) ? null : cl2.z.d(mediaList, "FTPP.FinderThumbPlayerProxy", false);
        Float fValueOf = h0VarD != null ? Float.valueOf(h0VarD.f24684a) : null;
        com.tencent.mm.sdk.platformtools.m2.j("FTPP.FinderThumbPlayerProxy", "onVideoSizeChanged: width: %s, height: %s, feedId: %s, position: %s, mediaHWRatio: %s", Long.valueOf(j16), Long.valueOf(j17), lValueOf, numValueOf, fValueOf);
        if (lValueOf == null || numValueOf == null || fValueOf == null || (lifecycle = this.f424864d.getLifecycle()) == null) {
            return;
        }
        int i18 = h0VarD.f24686c;
        int i19 = h0VarD.f24685b;
        long jLongValue = lValueOf.longValue();
        int iIntValue = numValueOf.intValue();
        float fFloatValue = fValueOf.floatValue();
        ha mediaSource4 = this.f424864d.getMediaSource();
        if (mediaSource4 == null || (s4Var = mediaSource4.f424939e) == null || (strG = s4Var.g()) == null) {
            strG = "";
        }
        lifecycle.u(j16, j17, i18, i19, jLongValue, iIntValue, fFloatValue, strG);
    }
}
