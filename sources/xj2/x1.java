package xj2;

import android.graphics.SurfaceTexture;
import android.os.Build;
import android.view.Surface;
import android.view.TextureView;
import com.tencent.mm.plugin.finder.replay.FinderLiveThumbPlayerProxy;
import com.tencent.mm.plugin.thumbplayer.view.MMThumbPlayerTextureView;
import com.tencent.mm.protocal.protobuf.FinderMediaReportObject;
import com.tencent.thumbplayer.api.ITPPlayer;
import com.tencent.thumbplayer.api.ITPPlayerListener;
import com.tencent.thumbplayer.api.TPPlayerMsg;
import java.util.HashSet;
import oe2.s4;
import wq4.q04;
import xm2.ha;
import xm2.pa;

/* loaded from: classes14.dex */
public final class x1 implements TextureView.SurfaceTextureListener, ITPPlayerListener.IOnPreparedListener, ITPPlayerListener.IOnVideoSizeChangedListener, ITPPlayerListener.IOnInfoListener, ITPPlayerListener.IOnStateChangeListener, ITPPlayerListener.IOnCompletionListener, ITPPlayerListener.IOnErrorListener, ITPPlayerListener.IOnSeekCompleteListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderLiveThumbPlayerProxy f424248d;

    public x1(FinderLiveThumbPlayerProxy finderLiveThumbPlayerProxy) {
        this.f424248d = finderLiveThumbPlayerProxy;
    }

    @Override // com.tencent.thumbplayer.api.ITPPlayerListener.IOnCompletionListener
    public void onCompletion(ITPPlayer iTPPlayer) {
        HashSet hashSet = FinderLiveThumbPlayerProxy.P;
        FinderLiveThumbPlayerProxy finderLiveThumbPlayerProxy = this.f424248d;
        finderLiveThumbPlayerProxy.f(7);
        com.tencent.mm.sdk.platformtools.m2.j(finderLiveThumbPlayerProxy.getFTPPTag(), "FTPP.onCompletion() " + FinderLiveThumbPlayerProxy.d(finderLiveThumbPlayerProxy), null);
        com.tencent.mm.pluginsdk.ui.h1 videoViewCallback = finderLiveThumbPlayerProxy.getVideoViewCallback();
        if (videoViewCallback != null) {
            ha haVar = finderLiveThumbPlayerProxy.f118002p;
            videoViewCallback.F("", haVar != null ? haVar.f424937c : null);
        }
    }

    @Override // com.tencent.thumbplayer.api.ITPPlayerListener.IOnErrorListener
    public void onError(ITPPlayer player, int i16, int i17, long j16, long j17) {
        com.tencent.mm.pluginsdk.ui.h1 videoViewCallback;
        kotlin.jvm.internal.o.g(player, "player");
        FinderLiveThumbPlayerProxy finderLiveThumbPlayerProxy = this.f424248d;
        com.tencent.mm.sdk.platformtools.m2.j(finderLiveThumbPlayerProxy.getFTPPTag(), "FTPP.onError() " + i16 + ' ' + i17 + " bgPrepareStatus:" + finderLiveThumbPlayerProxy.f118007u + ' ' + FinderLiveThumbPlayerProxy.d(finderLiveThumbPlayerProxy), null);
        if (finderLiveThumbPlayerProxy.f118007u != 0) {
            player.reset();
            finderLiveThumbPlayerProxy.D();
            return;
        }
        ha haVar = finderLiveThumbPlayerProxy.f118002p;
        if (haVar == null || (videoViewCallback = finderLiveThumbPlayerProxy.getVideoViewCallback()) == null) {
            return;
        }
        videoViewCallback.M("", haVar.f424937c, "", i17, i16);
    }

    @Override // com.tencent.thumbplayer.api.ITPPlayerListener.IOnInfoListener
    public void onInfo(ITPPlayer iTPPlayer, int i16, long j16, long j17, Object obj) {
        q04 q04Var;
        q04 q04Var2;
        di5.p seiInfoCallback;
        finderMediaReportObject = null;
        FinderMediaReportObject finderMediaReportObject = null;
        com.tencent.mm.sdk.platformtools.m2.j(this.f424248d.getFTPPTag(), "FTPP.onInfo() what:" + i16 + " arg1:" + j16 + " arg2:" + j17 + " extraObject:" + obj + ' ' + FinderLiveThumbPlayerProxy.d(this.f424248d), null);
        if (i16 == 105) {
            com.tencent.mm.sdk.platformtools.m2.j(this.f424248d.getFTPPTag(), "FTPP.onInfo#firstAudioFrameRendered " + FinderLiveThumbPlayerProxy.d(this.f424248d), null);
            return;
        }
        if (i16 == 106) {
            com.tencent.mm.sdk.platformtools.m2.j(this.f424248d.getFTPPTag(), "FTPP.onInfo#firstVideoFrameRendered " + FinderLiveThumbPlayerProxy.d(this.f424248d), null);
            this.f424248d.g("onFirstFrameRendered");
            aq2.a aVar = this.f424248d.B;
            if (aVar != null) {
                aVar.b("onRendered");
            }
            FinderLiveThumbPlayerProxy finderLiveThumbPlayerProxy = this.f424248d;
            b74.a aVar2 = finderLiveThumbPlayerProxy.F;
            aq2.a aVar3 = finderLiveThumbPlayerProxy.B;
            aVar2.E = aVar3 != null ? aVar3.d() : null;
            pa lifecycle = this.f424248d.getLifecycle();
            if (lifecycle != null) {
                FinderLiveThumbPlayerProxy finderLiveThumbPlayerProxy2 = this.f424248d;
                ha haVar = finderLiveThumbPlayerProxy2.f118002p;
                lifecycle.H(haVar != null ? haVar.f424938d : null, 0L, finderLiveThumbPlayerProxy2.B);
                return;
            }
            return;
        }
        if (i16 == 150) {
            com.tencent.mm.sdk.platformtools.m2.j(this.f424248d.getFTPPTag(), "FTPP.onInfo#onReplay() " + FinderLiveThumbPlayerProxy.d(this.f424248d), null);
            pa lifecycle2 = this.f424248d.getLifecycle();
            if (lifecycle2 != null) {
                ha haVar2 = this.f424248d.f118002p;
                lifecycle2.E(haVar2 != null ? haVar2.f424938d : null);
                return;
            }
            return;
        }
        if (i16 == 204) {
            String fTPPTag = this.f424248d.getFTPPTag();
            StringBuilder sb6 = new StringBuilder("FTPP.onInfo#videoDecodeType:");
            sb6.append(j16);
            sb6.append(' ');
            ha haVar3 = this.f424248d.f118002p;
            sb6.append(haVar3 != null ? haVar3.f424937c : null);
            com.tencent.mm.sdk.platformtools.m2.j(fTPPTag, sb6.toString(), null);
            ha haVar4 = this.f424248d.f118002p;
            if (((haVar4 == null || (q04Var2 = haVar4.f424938d) == null) ? null : (FinderMediaReportObject) q04Var2.getCustom(68)) == null) {
                ha haVar5 = this.f424248d.f118002p;
                q04 q04Var3 = haVar5 != null ? haVar5.f424938d : null;
                if (q04Var3 != null) {
                    q04Var3.set(68, new FinderMediaReportObject());
                }
            }
            ha haVar6 = this.f424248d.f118002p;
            if (haVar6 != null && (q04Var = haVar6.f424938d) != null) {
                finderMediaReportObject = (FinderMediaReportObject) q04Var.getCustom(68);
            }
            if (finderMediaReportObject == null) {
                return;
            }
            finderMediaReportObject.setPlayDecoderType((int) j16);
            return;
        }
        if (i16 == 1006) {
            if (obj instanceof TPPlayerMsg.TPDownLoadProgressInfo) {
                String fTPPTag2 = this.f424248d.getFTPPTag();
                StringBuilder sb7 = new StringBuilder("FTPP.onInfo#downloadProgressUpdate: ");
                TPPlayerMsg.TPDownLoadProgressInfo tPDownLoadProgressInfo = (TPPlayerMsg.TPDownLoadProgressInfo) obj;
                sb7.append(tPDownLoadProgressInfo.playableDurationMS);
                sb7.append(',');
                sb7.append(tPDownLoadProgressInfo.downloadSpeedKBps);
                sb7.append(',');
                sb7.append(tPDownLoadProgressInfo.currentDownloadSize);
                sb7.append(',');
                sb7.append(tPDownLoadProgressInfo.totalFileSize);
                com.tencent.mm.sdk.platformtools.m2.j(fTPPTag2, sb7.toString(), null);
                return;
            }
            return;
        }
        if (i16 == 200) {
            com.tencent.mm.sdk.platformtools.m2.j(this.f424248d.getFTPPTag(), "FTPP.onInfo#onBufferingStart() pos:" + this.f424248d.getCurrentPlayMs() + ' ' + FinderLiveThumbPlayerProxy.d(this.f424248d), null);
            FinderLiveThumbPlayerProxy finderLiveThumbPlayerProxy3 = this.f424248d;
            ha haVar7 = finderLiveThumbPlayerProxy3.f118002p;
            String str = haVar7 != null ? haVar7.f424937c : null;
            Runnable runnable = finderLiveThumbPlayerProxy3.f118011y;
            if (runnable != null) {
                finderLiveThumbPlayerProxy3.f118010x.removeCallbacks(runnable);
                finderLiveThumbPlayerProxy3.f118011y = null;
            }
            y1 y1Var = new y1(finderLiveThumbPlayerProxy3, str);
            finderLiveThumbPlayerProxy3.f118011y = y1Var;
            finderLiveThumbPlayerProxy3.f118010x.postDelayed(y1Var, finderLiveThumbPlayerProxy3.f118001o ? 500L : 1000L);
            return;
        }
        int i17 = 1;
        if (i16 == 201) {
            com.tencent.mm.sdk.platformtools.m2.j(this.f424248d.getFTPPTag(), "FTPP.onInfo#onBufferingEnd() pos:" + this.f424248d.getCurrentPlayMs() + ' ' + FinderLiveThumbPlayerProxy.d(this.f424248d), null);
            FinderLiveThumbPlayerProxy finderLiveThumbPlayerProxy4 = this.f424248d;
            Runnable runnable2 = finderLiveThumbPlayerProxy4.f118011y;
            if (runnable2 != null) {
                finderLiveThumbPlayerProxy4.f118010x.removeCallbacks(runnable2);
                finderLiveThumbPlayerProxy4.f118011y = null;
            }
            if (finderLiveThumbPlayerProxy4.f118005s) {
                finderLiveThumbPlayerProxy4.f118005s = false;
                com.tencent.mm.pluginsdk.ui.h1 h1Var = finderLiveThumbPlayerProxy4.videoViewCallback;
                if (h1Var != null) {
                    ha haVar8 = finderLiveThumbPlayerProxy4.f118002p;
                    h1Var.g2("", haVar8 != null ? haVar8.f424937c : null, true);
                    return;
                }
                return;
            }
            return;
        }
        if (i16 != 502) {
            if (i16 != 503) {
                return;
            }
            TPPlayerMsg.TPVideoSeiInfo tPVideoSeiInfo = obj instanceof TPPlayerMsg.TPVideoSeiInfo ? (TPPlayerMsg.TPVideoSeiInfo) obj : null;
            if (tPVideoSeiInfo == null || (seiInfoCallback = this.f424248d.getSeiInfoCallback()) == null) {
                return;
            }
            seiInfoCallback.invoke(Integer.valueOf(tPVideoSeiInfo.videoSeiType), obj);
            return;
        }
        String fTPPTag3 = this.f424248d.getFTPPTag();
        StringBuilder sb8 = new StringBuilder("FTPP.onInfo#mediaCodecInfo:");
        sb8.append(j16);
        sb8.append(' ');
        ha haVar9 = this.f424248d.f118002p;
        sb8.append(haVar9 != null ? haVar9.f424937c : null);
        com.tencent.mm.sdk.platformtools.m2.j(fTPPTag3, sb8.toString(), null);
        if (!(obj instanceof TPPlayerMsg.TPMediaCodecInfo)) {
            com.tencent.mm.sdk.platformtools.m2.s(this.f424248d.getFTPPTag(), "FTPP.onInfo#mediaCodecInfo return for not codecInfo", null);
            return;
        }
        TPPlayerMsg.TPMediaCodecInfo tPMediaCodecInfo = (TPPlayerMsg.TPMediaCodecInfo) obj;
        if (tPMediaCodecInfo.mediaType != TPPlayerMsg.TPMediaCodecInfo.TP_DEC_MEDIA_TYPE_VIDEO) {
            com.tencent.mm.sdk.platformtools.m2.s(this.f424248d.getFTPPTag(), "FTPP.onInfo#mediaCodecInfo return for not video type", null);
            return;
        }
        int i18 = tPMediaCodecInfo.infoType;
        try {
            if (i18 == TPPlayerMsg.TPMediaCodecInfo.TP_INFO_MEDIA_CODEC_READY) {
                lf0.g gVar = new lf0.g(((TPPlayerMsg.TPMediaCodecInfo) obj).msg);
                b74.s sVar = this.f424248d.f118008v;
                if (sVar != null) {
                    sVar.f12998c = gVar.optBoolean("reuseEnable") ? 1 : -1;
                }
                b74.s sVar2 = this.f424248d.f118008v;
                if (sVar2 != null) {
                    if (!gVar.optBoolean("isReuse")) {
                        i17 = -1;
                    }
                    sVar2.f12999d = i17;
                }
                b74.s sVar3 = this.f424248d.f118008v;
                if (sVar3 != null) {
                    sVar3.f13000e = gVar.optInt("totalCodec");
                }
            } else if (i18 == TPPlayerMsg.TPMediaCodecInfo.TP_INFO_MEDIA_CODEC_EXCEPTION) {
                lf0.g gVar2 = new lf0.g(((TPPlayerMsg.TPMediaCodecInfo) obj).msg);
                b74.s sVar4 = this.f424248d.f118008v;
                if (sVar4 != null) {
                    sVar4.f13001f = gVar2.optString("errorCodec");
                }
            }
        } catch (Throwable unused) {
        }
        pa lifecycle3 = this.f424248d.getLifecycle();
        if (lifecycle3 != null) {
            FinderLiveThumbPlayerProxy finderLiveThumbPlayerProxy5 = this.f424248d;
            ha haVar10 = finderLiveThumbPlayerProxy5.f118002p;
            lifecycle3.j(haVar10 != null ? haVar10.f424938d : null, finderLiveThumbPlayerProxy5.f118008v);
        }
    }

    @Override // com.tencent.thumbplayer.api.ITPPlayerListener.IOnPreparedListener
    public void onPrepared(ITPPlayer player) {
        kotlin.jvm.internal.o.g(player, "player");
        FinderLiveThumbPlayerProxy finderLiveThumbPlayerProxy = this.f424248d;
        com.tencent.mm.sdk.platformtools.m2.j(finderLiveThumbPlayerProxy.getFTPPTag(), "FTPP.OnPrepared() " + FinderLiveThumbPlayerProxy.d(finderLiveThumbPlayerProxy), null);
        aq2.a aVar = finderLiveThumbPlayerProxy.B;
        if (aVar != null) {
            aVar.c("onPrepared");
        }
        finderLiveThumbPlayerProxy.f(4);
        com.tencent.mm.pluginsdk.ui.h1 videoViewCallback = finderLiveThumbPlayerProxy.getVideoViewCallback();
        if (videoViewCallback != null) {
            ha haVar = finderLiveThumbPlayerProxy.f118002p;
            videoViewCallback.n("", haVar != null ? haVar.f424937c : null);
        }
        if (!finderLiveThumbPlayerProxy.isViewFocused || finderLiveThumbPlayerProxy.E) {
            finderLiveThumbPlayerProxy.setBgPrepareStatus(1);
            player.pauseDownload();
        } else {
            finderLiveThumbPlayerProxy.l(2);
        }
        finderLiveThumbPlayerProxy.E = false;
    }

    @Override // com.tencent.thumbplayer.api.ITPPlayerListener.IOnSeekCompleteListener
    public void onSeekComplete(ITPPlayer iTPPlayer) {
        com.tencent.mm.pluginsdk.ui.h1 videoViewCallback = this.f424248d.getVideoViewCallback();
        if (videoViewCallback != null) {
            videoViewCallback.onSeekComplete(iTPPlayer);
        }
    }

    @Override // com.tencent.thumbplayer.api.ITPPlayerListener.IOnStateChangeListener
    public void onStateChange(int i16, int i17) {
        FinderLiveThumbPlayerProxy finderLiveThumbPlayerProxy = this.f424248d;
        com.tencent.mm.sdk.platformtools.m2.j(finderLiveThumbPlayerProxy.getFTPPTag(), "FTPP.onStateChange() preState:" + i16 + " curState:" + i17 + ' ' + FinderLiveThumbPlayerProxy.d(finderLiveThumbPlayerProxy), null);
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i16, int i17) {
        Boolean boolValueOf;
        kotlin.jvm.internal.o.g(surfaceTexture, "surfaceTexture");
        FinderLiveThumbPlayerProxy finderLiveThumbPlayerProxy = this.f424248d;
        com.tencent.mm.sdk.platformtools.m2.j(finderLiveThumbPlayerProxy.getFTPPTag(), "FTPP.onSurfaceTextureAvailable() width:" + i16 + " height:" + i17 + " surfaceTexture:" + surfaceTexture.hashCode() + ' ' + FinderLiveThumbPlayerProxy.d(finderLiveThumbPlayerProxy), null);
        aq2.a aVar = finderLiveThumbPlayerProxy.B;
        if (aVar != null) {
            aVar.c("onSurfaceAva");
        }
        if (finderLiveThumbPlayerProxy.f117998i == null) {
            finderLiveThumbPlayerProxy.f117999m = surfaceTexture;
            finderLiveThumbPlayerProxy.f117998i = new Surface(surfaceTexture);
            y64.c cVar = finderLiveThumbPlayerProxy.f117995f;
            if (cVar == null) {
                kotlin.jvm.internal.o.o("player");
                throw null;
            }
            ((y64.f0) cVar).setSurface(finderLiveThumbPlayerProxy.f117998i);
            finderLiveThumbPlayerProxy.l(1);
            return;
        }
        if (Build.VERSION.SDK_INT < 26) {
            boolValueOf = Boolean.FALSE;
        } else {
            SurfaceTexture surfaceTexture2 = finderLiveThumbPlayerProxy.f117999m;
            boolValueOf = surfaceTexture2 != null ? Boolean.valueOf(surfaceTexture2.isReleased()) : null;
        }
        String fTPPTag = finderLiveThumbPlayerProxy.getFTPPTag();
        StringBuilder sb6 = new StringBuilder("FTPP.onSurfaceTextureAvailable() return for surface:");
        Surface surface = finderLiveThumbPlayerProxy.f117998i;
        sb6.append(surface != null ? Integer.valueOf(surface.hashCode()) : null);
        sb6.append(" valid:");
        Surface surface2 = finderLiveThumbPlayerProxy.f117998i;
        sb6.append(surface2 != null ? Boolean.valueOf(surface2.isValid()) : null);
        sb6.append(" released:");
        sb6.append(boolValueOf);
        sb6.append(" isReusing:");
        sb6.append(finderLiveThumbPlayerProxy.D);
        com.tencent.mm.sdk.platformtools.m2.j(fTPPTag, sb6.toString(), null);
        d74.b bVar = finderLiveThumbPlayerProxy.f117997h;
        if (bVar == null) {
            kotlin.jvm.internal.o.o("textureView");
            throw null;
        }
        SurfaceTexture surfaceTexture3 = finderLiveThumbPlayerProxy.f117999m;
        kotlin.jvm.internal.o.d(surfaceTexture3);
        bVar.setSurfaceTexture(surfaceTexture3);
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
        kotlin.jvm.internal.o.g(surfaceTexture, "surfaceTexture");
        FinderLiveThumbPlayerProxy finderLiveThumbPlayerProxy = this.f424248d;
        com.tencent.mm.sdk.platformtools.m2.j(finderLiveThumbPlayerProxy.getFTPPTag(), "FTPP.onSurfaceTextureDestroyed() surfaceTexture:" + surfaceTexture.hashCode() + ' ' + FinderLiveThumbPlayerProxy.d(finderLiveThumbPlayerProxy), null);
        return false;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i16, int i17) {
        kotlin.jvm.internal.o.g(surfaceTexture, "surfaceTexture");
        FinderLiveThumbPlayerProxy finderLiveThumbPlayerProxy = this.f424248d;
        com.tencent.mm.sdk.platformtools.m2.j(finderLiveThumbPlayerProxy.getFTPPTag(), "FTPP.onSurfaceTextureSizeChanged  surfaceTexture:" + surfaceTexture.hashCode() + ' ' + i16 + ' ' + i17 + ' ' + FinderLiveThumbPlayerProxy.d(finderLiveThumbPlayerProxy), null);
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureUpdated(SurfaceTexture surface) {
        kotlin.jvm.internal.o.g(surface, "surface");
        FinderLiveThumbPlayerProxy finderLiveThumbPlayerProxy = this.f424248d;
        finderLiveThumbPlayerProxy.getClass();
        finderLiveThumbPlayerProxy.F.f12941e++;
    }

    @Override // com.tencent.thumbplayer.api.ITPPlayerListener.IOnVideoSizeChangedListener
    public void onVideoSizeChanged(ITPPlayer iTPPlayer, long j16, long j17) {
        String str;
        ha haVar;
        s4 s4Var;
        q04 q04VarE;
        FinderLiveThumbPlayerProxy finderLiveThumbPlayerProxy = this.f424248d;
        com.tencent.mm.sdk.platformtools.m2.j(finderLiveThumbPlayerProxy.getFTPPTag(), "FTPP.OnVideoSizeChanged() width:" + j16 + " height:" + j17 + ' ' + FinderLiveThumbPlayerProxy.d(finderLiveThumbPlayerProxy), null);
        if (j16 > 0 && j17 > 0 && (haVar = finderLiveThumbPlayerProxy.f118002p) != null && (s4Var = haVar.f424939e) != null && (q04VarE = s4Var.e()) != null) {
            q04VarE.set(4, Float.valueOf(j16));
            q04VarE.set(5, Float.valueOf(j17));
        }
        com.tencent.mm.pluginsdk.ui.h1 videoViewCallback = finderLiveThumbPlayerProxy.getVideoViewCallback();
        if (videoViewCallback != null) {
            ha haVar2 = finderLiveThumbPlayerProxy.f118002p;
            if (haVar2 == null || (str = haVar2.f424937c) == null) {
                str = "";
            }
            videoViewCallback.J("", str, (int) j16, (int) j17);
        }
        d74.b bVar = finderLiveThumbPlayerProxy.f117997h;
        if (bVar != null) {
            ((MMThumbPlayerTextureView) bVar).m((int) j16, (int) j17);
        } else {
            kotlin.jvm.internal.o.o("textureView");
            throw null;
        }
    }
}
