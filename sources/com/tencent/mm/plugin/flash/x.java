package com.tencent.mm.plugin.flash;

import android.graphics.SurfaceTexture;
import com.tencent.mm.sdk.platformtools.m2;
import java.io.IOException;

/* loaded from: classes13.dex */
public class x implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SurfaceTexture f129091d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ b0 f129092e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ d0 f129093f;

    public x(d0 d0Var, SurfaceTexture surfaceTexture, b0 b0Var) {
        this.f129093f = d0Var;
        this.f129091d = surfaceTexture;
        this.f129092e = b0Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        b0 b0Var = this.f129092e;
        d0 d0Var = this.f129093f;
        try {
            d0Var.f129004d.i(this.f129091d);
            com.tencent.mm.plugin.facedetect.model.s.o(d0Var.f129005e, d0Var.f129006f, 5);
            try {
                d0Var.f129004d.k();
            } catch (Exception e16) {
                m2.j("MicroMsg.FaceFlashManagerCamera", "startPreview failed:" + e16.getMessage(), null);
                d0Var.f129011k = false;
                if (b0Var != null) {
                    b0Var.a(Boolean.FALSE, null);
                }
            }
        } catch (IOException e17) {
            m2.j("MicroMsg.FaceFlashManagerCamera", "setPreviewTexture failed:" + e17.getMessage(), null);
            d0Var.f129011k = false;
            if (b0Var != null) {
                b0Var.a(Boolean.FALSE, null);
            }
        }
    }
}
