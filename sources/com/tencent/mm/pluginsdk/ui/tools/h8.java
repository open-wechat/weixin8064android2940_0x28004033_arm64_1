package com.tencent.mm.pluginsdk.ui.tools;

import android.graphics.SurfaceTexture;
import android.media.MediaPlayer;
import android.view.Surface;
import android.view.TextureView;
import java.io.IOException;

/* loaded from: classes13.dex */
public class h8 implements TextureView.SurfaceTextureListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ VideoTextureView f181226d;

    public h8(VideoTextureView videoTextureView) {
        this.f181226d = videoTextureView;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i16, int i17) throws IllegalStateException, IOException, SecurityException, IllegalArgumentException {
        int i18 = VideoTextureView.R;
        VideoTextureView videoTextureView = this.f181226d;
        videoTextureView.getClass();
        videoTextureView.C();
        Surface surface = videoTextureView.f181043m;
        ((rd5.t0) rd5.t0.f344539d).g(new y7(videoTextureView, surface));
        videoTextureView.f181043m = new Surface(surfaceTexture);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.VideoTextureView", "%d on texture available %d*%d mIsPrepared[%b] mSurface[%d] ", Integer.valueOf(videoTextureView.hashCode()), Integer.valueOf(i16), Integer.valueOf(i17), Boolean.valueOf(videoTextureView.f181045o), Integer.valueOf(videoTextureView.f181043m.hashCode()));
        MediaPlayer mediaPlayer = videoTextureView.f181044n;
        if (mediaPlayer == null || !videoTextureView.f181045o) {
            videoTextureView.G();
        } else {
            mediaPlayer.setSurface(videoTextureView.f181043m);
            if (videoTextureView.f181040J) {
                videoTextureView.f181044n.start();
            } else {
                videoTextureView.K = true;
                videoTextureView.f181044n.setVolume(0.0f, 0.0f);
                videoTextureView.f181044n.start();
            }
            videoTextureView.f181040J = false;
        }
        u3 u3Var = videoTextureView.f181053w;
        if (u3Var != null) {
            u3Var.l();
        }
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) throws IllegalStateException {
        VideoTextureView videoTextureView = this.f181226d;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.VideoTextureView", "%d on texture destroyed mIsPrepared[%b]", Integer.valueOf(videoTextureView.hashCode()), Boolean.valueOf(videoTextureView.f181045o));
        Surface surface = videoTextureView.f181043m;
        ((rd5.t0) rd5.t0.f344539d).g(new y7(videoTextureView, surface));
        videoTextureView.f181043m = null;
        if (videoTextureView.f181044n == null || !videoTextureView.f181045o) {
            videoTextureView.H();
            videoTextureView.f181040J = false;
        } else if (videoTextureView.isPlaying()) {
            videoTextureView.f181040J = true;
            videoTextureView.f181044n.pause();
        }
        return false;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i16, int i17) throws IllegalStateException {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.VideoTextureView", "on texture size changed width : " + i16 + " height : " + i17, null);
        VideoTextureView videoTextureView = this.f181226d;
        MediaPlayer mediaPlayer = videoTextureView.f181044n;
        if (mediaPlayer != null && videoTextureView.f181045o && videoTextureView.f181046p == i16 && videoTextureView.f181047q == i17) {
            mediaPlayer.start();
        }
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) throws IllegalStateException {
        v3 v3Var;
        VideoTextureView videoTextureView = this.f181226d;
        if (videoTextureView.K) {
            MediaPlayer mediaPlayer = videoTextureView.f181044n;
            if (mediaPlayer != null) {
                mediaPlayer.pause();
                if (videoTextureView.N) {
                    videoTextureView.f181044n.setVolume(0.0f, 0.0f);
                } else {
                    videoTextureView.f181044n.setVolume(1.0f, 1.0f);
                }
            }
            videoTextureView.K = false;
        }
        if (videoTextureView.I > 0 && (v3Var = videoTextureView.f181050t) != null) {
            v3Var.q();
            videoTextureView.f181050t = null;
        }
        videoTextureView.I = System.currentTimeMillis();
        if (videoTextureView.L) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.VideoTextureView", "%d flush surface pause now time[%d]", Integer.valueOf(videoTextureView.hashCode()), Integer.valueOf(videoTextureView.getCurrentPosition()));
            MediaPlayer mediaPlayer2 = videoTextureView.f181044n;
            if (mediaPlayer2 != null) {
                mediaPlayer2.pause();
                videoTextureView.setMute(videoTextureView.N);
            }
            videoTextureView.L = false;
        }
    }
}
