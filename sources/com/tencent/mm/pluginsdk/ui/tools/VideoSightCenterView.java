package com.tencent.mm.pluginsdk.ui.tools;

import android.content.Context;
import android.media.MediaMetadataRetriever;
import android.util.AttributeSet;
import android.widget.RelativeLayout;

/* loaded from: classes4.dex */
public class VideoSightCenterView extends VideoSightView {
    public volatile boolean W;

    /* renamed from: p0, reason: collision with root package name */
    public MediaMetadataRetriever f181022p0;

    /* renamed from: x0, reason: collision with root package name */
    public int f181023x0;

    /* renamed from: y0, reason: collision with root package name */
    public boolean f181024y0;

    public VideoSightCenterView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        this.W = false;
        this.f181023x0 = 0;
        this.f181024y0 = false;
    }

    @Override // com.tencent.mm.plugin.sight.decode.ui.SightPlayImageView, com.tencent.mm.plugin.sight.decode.model.a
    public void d(int i16, int i17) {
        super.d(i16, i17);
        if (getLayoutParams() instanceof RelativeLayout.LayoutParams) {
            RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) getLayoutParams();
            layoutParams.addRule(13);
            setLayoutParams(layoutParams);
        }
    }

    @Override // com.tencent.mm.pluginsdk.ui.tools.VideoSightView, com.tencent.mm.pluginsdk.ui.tools.w3
    public void f(double d16) {
        getLastProgresstime();
        if (!this.f181024y0 || getLastProgresstime() <= 0.0d) {
            return;
        }
        super.f(d16 / 1000.0d);
    }

    @Override // com.tencent.mm.pluginsdk.ui.tools.VideoSightView, com.tencent.mm.pluginsdk.ui.tools.w3
    public int getCurrentPosition() {
        return this.f181023x0;
    }

    @Override // com.tencent.mm.pluginsdk.ui.tools.VideoSightView, com.tencent.mm.plugin.sight.decode.ui.SightPlayImageView, com.tencent.mm.pluginsdk.ui.tools.w3
    public int getDuration() throws IllegalArgumentException {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.VideoSightCenterView", "getDuration", null);
        if (!com.tencent.mm.sdk.platformtools.x8.K0(this.S)) {
            try {
                if (this.f181022p0 == null) {
                    fo.d dVar = new fo.d();
                    this.f181022p0 = dVar;
                    dVar.setDataSource(this.S);
                }
                int iIntValue = Integer.valueOf(this.f181022p0.extractMetadata(9)).intValue();
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.VideoSightCenterView", "getDuration: %s", Integer.valueOf(iIntValue));
                return iIntValue;
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.VideoSightCenterView", "getDuration error: %s", e16.getMessage());
            }
        }
        return super.getDuration();
    }

    @Override // com.tencent.mm.pluginsdk.ui.tools.VideoSightView, com.tencent.mm.pluginsdk.ui.tools.w3
    public double getLastProgresstime() {
        return super.getLastProgresstime();
    }

    @Override // com.tencent.mm.pluginsdk.ui.tools.VideoSightView, com.tencent.mm.pluginsdk.ui.tools.w3
    public boolean isPlaying() {
        return this.f181024y0;
    }

    @Override // com.tencent.mm.pluginsdk.ui.tools.VideoSightView, com.tencent.mm.pluginsdk.ui.tools.w3
    public void pause() {
        super.pause();
    }

    @Override // com.tencent.mm.pluginsdk.ui.tools.VideoSightView
    public void s() {
        String str = vn.v1.f384945m.D;
        boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
        if (str == null) {
            str = "";
        }
        if (str.equals("other")) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.VideoSightCenterView", "init::use other player", null);
        } else {
            p(true);
        }
        setOnCompletionListener(new m7(this));
    }

    @Override // com.tencent.mm.plugin.sight.decode.ui.SightPlayImageView, com.tencent.mm.plugin.sight.decode.model.a
    public void setDrawableWidth(int i16) {
        super.setDrawableWidth(i16);
        if (getLayoutParams() instanceof RelativeLayout.LayoutParams) {
            RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) getLayoutParams();
            layoutParams.addRule(13);
            setLayoutParams(layoutParams);
        }
    }

    @Override // com.tencent.mm.pluginsdk.ui.tools.VideoSightView, com.tencent.mm.pluginsdk.ui.tools.w3
    public void setPlayProgressCallback(boolean z16) {
        if (z16) {
            setOnDecodeDurationListener(new n7(this));
        } else {
            setOnDecodeDurationListener(null);
        }
    }

    @Override // com.tencent.mm.pluginsdk.ui.tools.VideoSightView, com.tencent.mm.pluginsdk.ui.tools.w3
    public boolean start() {
        this.f181024y0 = true;
        return super.start();
    }

    @Override // com.tencent.mm.plugin.sight.decode.ui.SightPlayImageView, com.tencent.mm.pluginsdk.ui.tools.w3
    public void stop() {
        o();
        this.f181023x0 = 0;
        this.f181024y0 = false;
    }

    public VideoSightCenterView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.W = false;
        this.f181023x0 = 0;
        this.f181024y0 = false;
    }
}
