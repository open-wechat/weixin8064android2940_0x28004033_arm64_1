package com.tencent.mm.plugin.lite.jsapi.comms;

import android.content.Intent;

/* loaded from: classes.dex */
public final class v0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ w0 f135183d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f135184e;

    public v0(w0 w0Var, int i16) {
        this.f135183d = w0Var;
        this.f135184e = i16;
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean zAa = ((sb0.a2) ((tb0.v0) bv4.n0.c(tb0.v0.class))).aa(24, 384);
        ((sb0.e3) ((tb0.u0) bv4.n0.c(tb0.u0.class))).getClass();
        Intent intentA = mh4.l2.a();
        ((sb0.e3) ((tb0.u0) bv4.n0.c(tb0.u0.class))).aa(intentA, 24, false, 384);
        intentA.putExtra("ftsneedkeyboard", !zAa);
        intentA.putExtra("key_load_js_without_delay", true);
        intentA.putExtra("ftsInitToSearch", true);
        intentA.putExtra("ftsNeedShowCamera", false);
        oq4.l.y(this.f135183d.c(), intentA);
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(13054, Integer.valueOf(this.f135184e), 0, "");
    }
}
