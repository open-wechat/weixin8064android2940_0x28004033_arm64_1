package com.tencent.mm.sdk.platformtools;

import android.opengl.GLES10;

/* loaded from: classes4.dex */
public abstract class l1 {

    /* renamed from: a */
    public static boolean f182313a = true;

    static {
        a(true);
    }

    public static void a(boolean z16) {
        m2.j("MicroMsg.ForceGpuUtil", "setMaxTextureGet: %s, canGetTextureSize %s.", Boolean.valueOf(z16), Boolean.valueOf(f182313a));
        if (z16 && f182313a) {
            v1 v1Var = u1.f182526a;
            m2.j("MicroMsg.GPU_TAG", "pennqin, updateTextureMaxSize, before: %s.", Integer.valueOf(v1Var.f182551a));
            try {
                v1Var.a();
                int[] iArr = new int[1];
                GLES10.glGetIntegerv(3379, iArr, 0);
                int i16 = iArr[0];
                v1Var.f182551a = i16 > 2048 ? i16 : 2048;
                m2.j("MicroMsg.GPU_TAG", "pennqin, get max texture size: %s %s.", Integer.valueOf(i16), Integer.valueOf(v1Var.f182551a));
                f182313a = false;
                try {
                    v1Var.b();
                } catch (Throwable th6) {
                    m2.n("MicroMsg.GPU_TAG", th6, "release err: %s", th6.getMessage());
                }
            } catch (Throwable th7) {
                try {
                    m2.n("MicroMsg.GPU_TAG", th7, "err: %s", th7.getMessage());
                    f182313a = false;
                    try {
                        v1Var.b();
                    } catch (Throwable th8) {
                        m2.n("MicroMsg.GPU_TAG", th8, "release err: %s", th8.getMessage());
                    }
                } catch (Throwable th9) {
                    f182313a = false;
                    try {
                        v1Var.b();
                    } catch (Throwable th10) {
                        m2.n("MicroMsg.GPU_TAG", th10, "release err: %s", th10.getMessage());
                    }
                    throw th9;
                }
            }
        }
    }
}
