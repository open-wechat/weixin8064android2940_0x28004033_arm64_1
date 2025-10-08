package fr0;

import com.github.henryye.nativeiv.bitmap.NativeBitmapStruct;

/* loaded from: classes13.dex */
public final class i {

    /* renamed from: a, reason: collision with root package name */
    public final int f232926a;

    /* renamed from: b, reason: collision with root package name */
    public final c[] f232927b;

    /* renamed from: c, reason: collision with root package name */
    public int f232928c;

    public i(int i16, am0.j frameSize) {
        kotlin.jvm.internal.o.g(frameSize, "frameSize");
        this.f232926a = i16;
        c[] cVarArr = new c[i16];
        for (int i17 = 0; i17 < i16; i17++) {
            lm0.c cVar = new lm0.c(true, 24L);
            cVar.a(frameSize.f4312a, frameSize.f4313b, NativeBitmapStruct.GLFormat.GL_RGBA, null, 9729, 33071);
            cVarArr[i17] = new c(cVar, Long.MIN_VALUE);
        }
        this.f232927b = cVarArr;
    }
}
