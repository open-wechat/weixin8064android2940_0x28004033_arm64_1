package vd4;

import android.graphics.SurfaceTexture;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes13.dex */
public final class e0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SurfaceTexture f381009d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ n0 f381010e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ lm0.c f381011f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e0(SurfaceTexture surfaceTexture, n0 n0Var, lm0.c cVar) {
        super(0);
        this.f381009d = surfaceTexture;
        this.f381010e = n0Var;
        this.f381011f = cVar;
    }

    @Override // di5.a
    public Object invoke() {
        try {
            this.f381009d.updateTexImage();
        } catch (Exception unused) {
            m2.e("MicroMsg.RemoteWindowSurfaceRenderer", "error happened in update tex image", null);
        }
        n0 n0Var = this.f381010e;
        r1 r1Var = n0Var.f381071l;
        if (r1Var != null) {
            r1Var.E(1);
        }
        r1 r1Var2 = n0Var.f381071l;
        if (r1Var2 != null) {
            r1Var2.s(90);
        }
        r1 r1Var3 = n0Var.f381071l;
        if (r1Var3 != null) {
            r1Var3.j(false);
        }
        n0Var.i(this.f381011f);
        return oh5.f0.f319900a;
    }
}
