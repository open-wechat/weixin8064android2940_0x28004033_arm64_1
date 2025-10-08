package com.tencent.tav.player;

import android.graphics.Rect;
import android.graphics.SurfaceTexture;
import android.view.Surface;

/* loaded from: classes13.dex */
public class PlayerLayer {
    private boolean needReleaseSurface;
    private Player player;
    private boolean readyForDisplay;
    private PlayerLayerReadyListener readyListener;
    Surface surface;
    int surfaceHeight;
    int surfaceWidth;
    private int videoGravity;
    private Rect videoRect;

    public interface PlayerLayerReadyListener {
        void finish(PlayerLayer playerLayer);
    }

    public PlayerLayer(Surface surface, int i16, int i17) {
        this.needReleaseSurface = false;
        this.readyListener = null;
        this.surface = surface;
        this.surfaceWidth = i16;
        this.surfaceHeight = i17;
    }

    public Player getPlayer() {
        return this.player;
    }

    public Surface getSurface() {
        return this.surface;
    }

    public int getSurfaceHeight() {
        return this.surfaceHeight;
    }

    public int getSurfaceWidth() {
        return this.surfaceWidth;
    }

    public int getVideoGravity() {
        return this.videoGravity;
    }

    public Rect getVideoRect() {
        return this.videoRect;
    }

    public boolean isReadyForDisplay() {
        return this.readyForDisplay;
    }

    public void release() {
        if (this.needReleaseSurface) {
            this.surface.release();
        }
    }

    public void setPlayer(Player player) {
        this.player = player;
        if (player != null) {
            player.bindLayer(this);
        }
    }

    public void setReadyForDisplay(PlayerLayerReadyListener playerLayerReadyListener) {
        this.readyListener = playerLayerReadyListener;
    }

    public void setVideoGravity(int i16) {
        this.videoGravity = i16;
    }

    public PlayerLayer(SurfaceTexture surfaceTexture, int i16, int i17) {
        this.needReleaseSurface = false;
        this.readyListener = null;
        this.surface = new Surface(surfaceTexture);
        this.needReleaseSurface = true;
        this.surfaceWidth = i16;
        this.surfaceHeight = i17;
    }
}
