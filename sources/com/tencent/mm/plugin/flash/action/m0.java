package com.tencent.mm.plugin.flash.action;

import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;
import org.json.JSONException;

/* loaded from: classes13.dex */
public class m0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ n0 f128964d;

    public m0(n0 n0Var) {
        this.f128964d = n0Var;
    }

    @Override // java.lang.Runnable
    public void run() throws JSONException {
        m2.e("MicroMsg.FaceFlashActionReflectManager", "GetFaceCheckAction use http timeout!", null);
        s0 s0Var = this.f128964d.f128967f;
        s0Var.r(90036, is4.a.r(s0Var.f282123o, R.string.net_fetch_failed), "cgi failed");
    }
}
