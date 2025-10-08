package com.tencent.mm.plugin.appbrand.jsapi.audio;

import android.content.Context;
import com.tencent.mm.plugin.appbrand.AppBrandRuntime;

/* loaded from: classes8.dex */
public class JsApiSetBackgroundAudioStateWC$SetBackgroundAudioListenerTaskWC extends JsApiSetBackgroundAudioState$SetBackgroundAudioListenerTask {

    /* renamed from: u */
    public nt0.i2 f74624u;

    /* renamed from: v */
    public final Context f74625v;

    public JsApiSetBackgroundAudioStateWC$SetBackgroundAudioListenerTaskWC(com.tencent.mm.plugin.appbrand.jsapi.f fVar, com.tencent.mm.plugin.appbrand.jsapi.l lVar, int i16) {
        super(fVar, lVar, i16);
        AppBrandRuntime runtime = lVar instanceof com.tencent.mm.plugin.appbrand.y ? ((com.tencent.mm.plugin.appbrand.y) lVar).getRuntime() : null;
        if (runtime != null) {
            this.f74625v = runtime.f70463d;
        } else {
            this.f74625v = lVar.getF139119d();
        }
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.audio.JsApiSetBackgroundAudioState$SetBackgroundAudioListenerTask
    public void A(int i16) {
        if (i16 == 0 || i16 == 1) {
            this.f74624u.i("setBackgroundAudioState#isPlaying", Boolean.TRUE);
            ((vt.k0) ((wt.i0) bv4.n0.c(wt.i0.class))).getClass();
            if (ji1.q.b()) {
                return;
            }
            com.tencent.mm.plugin.appbrand.floatball.t.a(this.f74625v, 6, null);
            return;
        }
        if (i16 == 2 || i16 == 3 || i16 == 4 || i16 == 7) {
            this.f74624u.i("setBackgroundAudioState#isPlaying", Boolean.FALSE);
        }
    }
}
