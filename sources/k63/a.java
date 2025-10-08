package k63;

import android.view.Surface;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.thumbplayer.api.ITPPlayer;
import com.tencent.thumbplayer.api.ITPPlayerListener;
import com.tencent.thumbplayer.api.TPPlayerMsg;
import com.tencent.thumbplayer.api.TPVideoInfo;
import com.tencent.thumbplayer.api.proxy.TPDownloadParamData;
import j63.c;
import j63.p;
import j63.s;
import java.io.IOException;
import java.util.Objects;
import kotlin.jvm.internal.i;
import kotlin.jvm.internal.o;
import o63.b;
import o63.d;

/* loaded from: classes14.dex */
public final class a extends c implements ITPPlayerListener.IOnCompletionListener, ITPPlayerListener.IOnInfoListener, ITPPlayerListener.IOnErrorListener, ITPPlayerListener.IOnSeekCompleteListener, ITPPlayerListener.IOnPreparedListener, ITPPlayerListener.IOnStateChangeListener, ITPPlayerListener.IOnVideoSizeChangedListener {

    /* renamed from: v */
    public final ITPPlayer f286609v;

    /* renamed from: w */
    public r63.a f286610w;

    public a(ITPPlayer iTPPlayer, i iVar) {
        Objects.requireNonNull(iTPPlayer);
        this.f286609v = iTPPlayer;
        iTPPlayer.setLoopback(true);
        iTPPlayer.setOnPreparedListener(this);
        iTPPlayer.setOnCompletionListener(this);
        iTPPlayer.setOnErrorListener(this);
        iTPPlayer.setOnInfoListener(this);
        iTPPlayer.setOnSeekCompleteListener(this);
        iTPPlayer.setOnPlayerStateChangeListener(this);
        iTPPlayer.setOnVideoSizeChangedListener(this);
    }

    @Override // j63.o
    public void a(boolean z16) {
        this.f286609v.setLoopback(z16);
    }

    @Override // j63.o
    public void c(float f16, float f17) {
        this.f286609v.setOutputMute(f16 == 0.0f);
    }

    @Override // j63.o
    public long getCurrentPositionMs() {
        return this.f286609v.getCurrentPositionMs();
    }

    @Override // j63.o
    public long getDurationMs() {
        return this.f286609v.getDurationMs();
    }

    @Override // j63.o
    public int getVideoHeight() {
        return this.f286609v.getVideoHeight();
    }

    @Override // j63.o
    public int getVideoWidth() {
        return this.f286609v.getVideoWidth();
    }

    @Override // j63.o
    public boolean isPlaying() {
        boolean z16 = this.f277645u == 5;
        m2.j(getTag(), "isPlaying:" + z16 + " state:" + this.f277645u, null);
        return z16;
    }

    @Override // j63.o
    public Object m() {
        return this.f286609v;
    }

    @Override // com.tencent.thumbplayer.api.ITPPlayerListener.IOnCompletionListener
    public void onCompletion(ITPPlayer player) {
        o.g(player, "player");
        m2.j(getTag(), "onCompletion", null);
        u();
    }

    @Override // com.tencent.thumbplayer.api.ITPPlayerListener.IOnErrorListener
    public void onError(ITPPlayer player, int i16, int i17, long j16, long j17) {
        o.g(player, "player");
        v(i16, i17);
    }

    @Override // com.tencent.thumbplayer.api.ITPPlayerListener.IOnInfoListener
    public void onInfo(ITPPlayer player, int i16, long j16, long j17, Object obj) {
        o.g(player, "player");
        if (i16 == 106) {
            w();
            return;
        }
        if (i16 == 204) {
            m2.j(getTag(), "video decoder tyep: ", Long.valueOf(j16));
            x(this, i16, j16, j17, obj);
            return;
        }
        if (i16 == 1001) {
            m2.j(getTag(), "play video download finish", null);
            return;
        }
        if (i16 == 1003) {
            if (obj == null || !(obj instanceof TPPlayerMsg.TPCDNURLInfo)) {
                m2.j(getTag(), "play cdn info:" + obj, null);
                return;
            }
            String tag = getTag();
            StringBuilder sb6 = new StringBuilder("onPlayCdnInfoUpdateInternal play cdn info, uip:");
            TPPlayerMsg.TPCDNURLInfo tPCDNURLInfo = (TPPlayerMsg.TPCDNURLInfo) obj;
            sb6.append(tPCDNURLInfo.uIp);
            sb6.append(",cdnIp:");
            sb6.append(tPCDNURLInfo.cdnIp);
            sb6.append(",err:");
            sb6.append(tPCDNURLInfo.errorStr);
            sb6.append(",url:");
            sb6.append(tPCDNURLInfo.url);
            m2.j(tag, sb6.toString(), null);
            return;
        }
        if (i16 == 1006) {
            if (obj == null || !(obj instanceof TPPlayerMsg.TPDownLoadProgressInfo)) {
                m2.j(getTag(), "play download process:" + obj, null);
                return;
            }
            String tag2 = getTag();
            StringBuilder sb7 = new StringBuilder("play download process:");
            TPPlayerMsg.TPDownLoadProgressInfo tPDownLoadProgressInfo = (TPPlayerMsg.TPDownLoadProgressInfo) obj;
            sb7.append(tPDownLoadProgressInfo.playableDurationMS);
            sb7.append("ms,");
            sb7.append(tPDownLoadProgressInfo.downloadSpeedKBps);
            sb7.append("KB/s,");
            sb7.append(tPDownLoadProgressInfo.currentDownloadSize);
            sb7.append(',');
            sb7.append(tPDownLoadProgressInfo.totalFileSize);
            m2.j(tag2, sb7.toString(), null);
            return;
        }
        if (i16 == 200) {
            t();
            return;
        }
        if (i16 == 201) {
            s();
            return;
        }
        if (i16 == 1008) {
            m2.j(getTag(), "play no more data", null);
            return;
        }
        if (i16 == 1009) {
            m2.j(getTag(), "play use proxy:" + j16, null);
            return;
        }
        x(this, i16, j16, j17, obj);
        m2.j(getTag(), "onInfo what :" + i16, null);
    }

    @Override // com.tencent.thumbplayer.api.ITPPlayerListener.IOnPreparedListener
    public void onPrepared(ITPPlayer player) {
        o.g(player, "player");
        s sVar = new s();
        player.getPropertyLong(101);
        player.getPropertyLong(202);
        player.getPropertyLong(206);
        y(sVar);
    }

    @Override // com.tencent.thumbplayer.api.ITPPlayerListener.IOnSeekCompleteListener
    public void onSeekComplete(ITPPlayer player) {
        o.g(player, "player");
        z();
    }

    @Override // com.tencent.thumbplayer.api.ITPPlayerListener.IOnStateChangeListener
    public void onStateChange(int i16, int i17) {
        m2.j(getTag(), "onStateChange from:" + i16 + " to:" + i17, null);
        A(this, i16, i17);
    }

    @Override // com.tencent.thumbplayer.api.ITPPlayerListener.IOnVideoSizeChangedListener
    public void onVideoSizeChanged(ITPPlayer player, long j16, long j17) {
        o.g(player, "player");
        B((int) j16, (int) j17);
    }

    @Override // j63.o
    public void p(b mediaSource) {
        o.g(mediaSource, "mediaSource");
        boolean z16 = mediaSource instanceof o63.a;
        ITPPlayer iTPPlayer = this.f286609v;
        String str = mediaSource.f316883b;
        if (z16) {
            iTPPlayer.setDataSource(str);
            return;
        }
        if (!(mediaSource instanceof d)) {
            m2.s("MMPlayerTPProxy", "setMediaSource unSupport mediaSource:" + mediaSource, null);
            return;
        }
        r63.a aVar = this.f286610w;
        if (aVar != null) {
            aVar.b();
        }
        p pVar = this.f277631d;
        if (pVar == null) {
            o.o("onePlayContext");
            throw null;
        }
        r63.a aVar2 = new r63.a(pVar, (d) mediaSource, this.f277642r);
        this.f286610w = aVar2;
        iTPPlayer.enableTPAssetResourceLoader(aVar2);
        TPVideoInfo.Builder builder = new TPVideoInfo.Builder();
        builder.fileId(mediaSource.f316882a);
        builder.downloadParam(new TPDownloadParamData(11));
        iTPPlayer.setVideoInfo(builder.build());
        iTPPlayer.setDataSource(str);
    }

    @Override // j63.c, j63.o
    public void pause() {
        super.pause();
        ITPPlayer iTPPlayer = this.f286609v;
        iTPPlayer.pauseDownload();
        iTPPlayer.pause();
    }

    @Override // j63.c, j63.o
    public void prepareAsync() {
        super.prepareAsync();
        try {
            r63.a aVar = this.f286610w;
            if (aVar != null) {
                aVar.f342861h.c();
            }
            this.f286609v.prepareAsync();
        } catch (IOException e16) {
            m2.e(getTag(), "prepareAsync", e16);
        }
    }

    @Override // j63.c, j63.o
    public void release() {
        super.release();
        ITPPlayer iTPPlayer = this.f286609v;
        iTPPlayer.pauseDownload();
        r63.a aVar = this.f286610w;
        if (aVar != null) {
            aVar.b();
        }
        iTPPlayer.release();
    }

    @Override // j63.c, j63.o
    public void reset() {
        super.reset();
        this.f286609v.reset();
    }

    @Override // j63.c, j63.o
    public void seekTo(long j16) {
        try {
            super.seekTo(j16);
            this.f286609v.seekTo((int) j16, 3);
        } catch (Exception e16) {
            m2.j(getTag(), "seekTo error" + e16, null);
        }
    }

    @Override // j63.o
    public void setOutputMute(boolean z16) {
        this.f286609v.setOutputMute(z16);
    }

    @Override // j63.o
    public void setPlaySpeedRatio(float f16) {
        this.f286609v.setPlaySpeedRatio(f16);
    }

    @Override // j63.c, j63.o
    public void setSurface(Surface surface) {
        super.setSurface(surface);
        this.f286609v.setSurface(surface);
    }

    @Override // j63.c, j63.o
    public void start() {
        super.start();
        this.f286609v.start();
    }

    @Override // j63.c, j63.o
    public void stop() {
        super.stop();
        ITPPlayer iTPPlayer = this.f286609v;
        iTPPlayer.pauseDownload();
        r63.a aVar = this.f286610w;
        if (aVar != null) {
            aVar.b();
        }
        iTPPlayer.stop();
        b(9, this + "#stop");
    }
}
