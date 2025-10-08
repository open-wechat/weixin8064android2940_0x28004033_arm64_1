package com.tencent.mm.plugin.appbrand.pip;

import com.tencent.mm.plugin.appbrand.jsapi.media.p1;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes8.dex */
public class c0 implements p1 {

    /* renamed from: a */
    public final /* synthetic */ o0 f82342a;

    public c0(o0 o0Var) {
        this.f82342a = o0Var;
    }

    public final boolean a() {
        if (this.f82342a.D) {
            m2.j(this.f82342a.f82422a, "interceptAudioFocusChange, runtime paused", null);
            return true;
        }
        o0 o0Var = this.f82342a;
        if (o0Var.f82437p == null) {
            String str = o0Var.f82422a;
            return true;
        }
        if (o0Var.f82434m != null && (!o0Var.f82442u || !o0Var.f82443v)) {
            return false;
        }
        String str2 = o0Var.f82422a;
        return true;
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.media.p1
    public void onPause() {
        o0 o0Var = this.f82342a;
        m2.j(o0Var.f82422a, "onPause", null);
        if (a()) {
            return;
        }
        o0Var.f82437p.f82340h.pause();
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.media.p1
    public void onResume() {
        o0 o0Var = this.f82342a;
        m2.j(o0Var.f82422a, "onResume", null);
        if (a()) {
            return;
        }
        o0Var.f82437p.f82340h.start();
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.media.p1
    public void onStop() {
        o0 o0Var = this.f82342a;
        m2.j(o0Var.f82422a, "onStop", null);
        if (a()) {
            return;
        }
        o0Var.f82437p.f82340h.pause();
    }
}
