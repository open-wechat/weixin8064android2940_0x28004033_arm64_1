package com.tencent.mm.plugin.cloudvoip.cloudvoice.service;

import android.graphics.SurfaceTexture;
import kotlin.Result;
import kotlin.ResultKt;

/* loaded from: classes13.dex */
public final class s implements SurfaceTexture.OnFrameAvailableListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ u f90647d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.f0 f90648e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f90649f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ lm0.c f90650g;

    public s(u uVar, kotlin.jvm.internal.f0 f0Var, String str, lm0.c cVar) {
        this.f90647d = uVar;
        this.f90648e = f0Var;
        this.f90649f = str;
        this.f90650g = cVar;
    }

    @Override // android.graphics.SurfaceTexture.OnFrameAvailableListener
    public final void onFrameAvailable(SurfaceTexture surfaceTexture) {
        Object objM311constructorimpl;
        int i16;
        qo1.k kVar;
        u uVar = this.f90647d;
        if (uVar.F > 0 && uVar.G > 0) {
            if (uVar.getResources().getConfiguration().orientation == 2) {
                int i17 = uVar.E;
                kotlin.jvm.internal.f0 f0Var = this.f90648e;
                if (i17 != 2) {
                    if (i17 == 4) {
                        f0Var.f292775d = 4;
                    } else if (f0Var.f292775d == 2) {
                    }
                    i16 = 270;
                } else {
                    f0Var.f292775d = 2;
                }
                i16 = 90;
            } else {
                i16 = 0;
            }
            int i18 = uVar.B.f335686t + i16;
            int i19 = (i18 / 90) & 1;
            int i26 = (i19 == 1 || uVar.f90717u == 2) ? uVar.F : uVar.G;
            int i27 = (i19 == 1 || uVar.f90717u == 2) ? uVar.G : uVar.F;
            no1.g gVar = o2.INSTANCE.f90573p0;
            boolean z16 = uVar.D;
            gVar.getClass();
            String userName = this.f90649f;
            kotlin.jvm.internal.o.g(userName, "userName");
            lm0.c texture = this.f90650g;
            kotlin.jvm.internal.o.g(texture, "texture");
            ro1.h hVar = gVar.f312997a;
            if (hVar != null && (kVar = (qo1.k) ((oh5.n) hVar.f347631n).getValue()) != null) {
                so1.m mVar = new so1.m(texture, z16, false, userName, new xo1.g(i26, i27, i18, z16, 0, 16, null));
                zk5.o oVar = (zk5.o) kVar.f338374f;
                if (!oVar.k()) {
                    oVar.g(mVar);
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
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.OpenVoiceCameraVideoView", "updateTexImage error", thM314exceptionOrNullimpl);
        }
    }
}
