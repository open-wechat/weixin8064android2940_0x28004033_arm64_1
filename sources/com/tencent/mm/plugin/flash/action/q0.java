package com.tencent.mm.plugin.flash.action;

import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;
import org.json.JSONException;

/* loaded from: classes13.dex */
public class q0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ r0 f128976d;

    public q0(r0 r0Var) {
        this.f128976d = r0Var;
    }

    @Override // java.lang.Runnable
    public void run() throws JSONException {
        m2.e("MicroMsg.FaceFlashActionReflectManager", "GetFaceCheckResult use http timeout!", null);
        s0 s0Var = this.f128976d.f128980f;
        s0Var.r(90007, is4.a.r(s0Var.f282123o, R.string.c7q), "cgi failed");
    }
}
