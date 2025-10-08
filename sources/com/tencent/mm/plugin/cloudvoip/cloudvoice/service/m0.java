package com.tencent.mm.plugin.cloudvoip.cloudvoice.service;

import android.graphics.SurfaceTexture;
import com.tencent.mm.plugin.voip.model.v2protocal;
import com.tencent.mm.plugin.voip.video.OpenGlRender;

/* loaded from: classes13.dex */
public class m0 implements td4.d {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ n0 f90504a;

    public m0(n0 n0Var) {
        this.f90504a = n0Var;
    }

    public void a() {
        OpenGlRender openGlRender;
        n0 n0Var = this.f90504a;
        SurfaceTexture surfaceTexture = v2protocal.f166781r2;
        lm0.c cVar = v2protocal.f166780q2;
        n0Var.getClass();
        if (surfaceTexture == null || cVar == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.OpenVoice.OpenVoiceOpenGlView", "setSurfaceTexture error, videoTexture:%s, videoTexture:%s", surfaceTexture, cVar);
            return;
        }
        if (!n0Var.f90516o || (openGlRender = n0Var.f90514m) == null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.OpenVoice.OpenVoiceOpenGlView", "setSurfaceTexture failed , texId:%d,mInitDone:%b", Integer.valueOf(cVar.f298746e), Boolean.valueOf(n0Var.f90516o));
            return;
        }
        td4.g gVar = openGlRender.f167023m;
        if (gVar != null && gVar.f363759b != null) {
            td4.b bVar = gVar.f363759b;
            bVar.f363727e = surfaceTexture;
            bVar.f363726d = cVar;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.OpenVoice.OpenVoiceOpenGlView", "setSurfaceTexture OK , videoTexture:%d", Integer.valueOf(cVar.f298746e));
    }
}
