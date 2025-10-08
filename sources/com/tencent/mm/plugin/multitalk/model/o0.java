package com.tencent.mm.plugin.multitalk.model;

import android.graphics.SurfaceTexture;
import android.os.SystemClock;
import com.tencent.mm.sdk.platformtools.x8;
import kotlin.Result;
import kotlin.ResultKt;

/* loaded from: classes13.dex */
public final class o0 implements SurfaceTexture.OnFrameAvailableListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ s0 f141255d;

    public o0(s0 s0Var) {
        this.f141255d = s0Var;
    }

    @Override // android.graphics.SurfaceTexture.OnFrameAvailableListener
    public final void onFrameAvailable(SurfaceTexture surfaceTexture) {
        Object objM311constructorimpl;
        r2 r2Var;
        a2 a2VarN;
        String strS;
        boolean z16;
        int width;
        int height;
        int i16;
        y73.h hVar;
        x73.k kVarA;
        s0 s0Var = this.f141255d;
        boolean z17 = x8.f182599a;
        s0Var.f141315i = SystemClock.elapsedRealtime();
        if (this.f141255d.f141320q.getWidth() == 0 || this.f141255d.f141320q.getHeight() == 0) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.MultiTalkCameraManager", "size is zero, drop frame", null);
        } else {
            s0 s0Var2 = this.f141255d;
            lm0.c cVar = s0Var2.f141319p;
            if (cVar != null && (r2Var = s0Var2.f141316m) != null) {
                boolean z18 = true;
                if (e3.sa().y()) {
                    if (s0Var2.f141321r) {
                        if (!e3.sa().B()) {
                            ((rd5.t0) rd5.t0.f344539d).B(new l0());
                        }
                    }
                    if (z18 && (a2VarN = e3.sa().n()) != null) {
                        strS = nt0.w1.s();
                        kotlin.jvm.internal.o.f(strS, "getUsernameFromUserInfo(...)");
                        z16 = r2Var.f141285a;
                        width = s0Var2.f141320q.getWidth();
                        height = s0Var2.f141320q.getHeight();
                        i16 = r2Var.f141303s;
                        hVar = a2VarN.f141074a;
                        if (hVar != null && (kVarA = hVar.a()) != null) {
                            kVarA.a(new z73.p(cVar, z16, a2VarN.f141076c, strS, new e83.g(width, height, i16, z16, false, 16, null)));
                        }
                    }
                } else {
                    s0Var2.i(true);
                }
                z18 = false;
                if (z18) {
                    strS = nt0.w1.s();
                    kotlin.jvm.internal.o.f(strS, "getUsernameFromUserInfo(...)");
                    z16 = r2Var.f141285a;
                    width = s0Var2.f141320q.getWidth();
                    height = s0Var2.f141320q.getHeight();
                    i16 = r2Var.f141303s;
                    hVar = a2VarN.f141074a;
                    if (hVar != null) {
                        kVarA.a(new z73.p(cVar, z16, a2VarN.f141076c, strS, new e83.g(width, height, i16, z16, false, 16, null)));
                    }
                }
            }
        }
        try {
            Result.Companion companion = Result.INSTANCE;
            surfaceTexture.updateTexImage();
            objM311constructorimpl = Result.m311constructorimpl(oh5.f0.f319900a);
        } catch (Throwable th6) {
            Result.Companion companion2 = Result.INSTANCE;
            objM311constructorimpl = Result.m311constructorimpl(ResultKt.createFailure(th6));
        }
        Throwable thM314exceptionOrNullimpl = Result.m314exceptionOrNullimpl(objM311constructorimpl);
        if (thM314exceptionOrNullimpl != null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MultiTalkCameraManager", "updateTexImage error", thM314exceptionOrNullimpl);
        }
    }
}
