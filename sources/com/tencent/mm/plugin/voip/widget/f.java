package com.tencent.mm.plugin.voip.widget;

import com.tencent.mm.plugin.voip.video.render.VoIPRenderTextureView;

/* loaded from: classes13.dex */
public class f implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ e f167112d;

    public f(e eVar) {
        this.f167112d = eVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        e eVar = this.f167112d;
        if (eVar.f167100q || !eVar.f167107x) {
            return;
        }
        eVar.f167100q = true;
        eVar.f167107x = false;
        VoIPRenderTextureView voIPRenderTextureView = eVar.f167094h;
        voIPRenderTextureView.setVisibility(0);
        voIPRenderTextureView.a(true);
        VoIPRenderTextureView voIPRenderTextureView2 = eVar.f167095i;
        voIPRenderTextureView2.a(false);
        voIPRenderTextureView2.animate().alpha(0.0f).setDuration(500L).setListener(new j(eVar)).start();
    }
}
