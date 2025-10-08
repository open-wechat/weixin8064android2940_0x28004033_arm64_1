package kp;

import kotlin.jvm.internal.i;

/* loaded from: classes14.dex */
public final class c {
    public c(i iVar) {
    }

    public static final float[] a(c cVar, int i16, float f16) {
        cVar.getClass();
        return new float[]{((16711680 & i16) >> 16) / 255.0f, ((65280 & i16) >> 8) / 255.0f, ((i16 & 255) >> 0) / 255.0f, f16};
    }
}
