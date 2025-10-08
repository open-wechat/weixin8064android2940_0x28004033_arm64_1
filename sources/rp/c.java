package rp;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes10.dex */
public final class c {

    /* renamed from: a, reason: collision with root package name */
    public final int f347649a;

    /* renamed from: b, reason: collision with root package name */
    public final int[] f347650b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f347651c;

    /* renamed from: d, reason: collision with root package name */
    public int f347652d;

    public c(int i16) {
        this.f347649a = i16;
        this.f347650b = new int[i16];
    }

    public final int a(int i16) {
        if (this.f347649a <= 0) {
            return -1;
        }
        boolean z16 = this.f347651c;
        if (!z16 && i16 > this.f347652d) {
            return -1;
        }
        if (z16) {
            i16 %= this.f347652d;
        }
        int[] iArr = this.f347650b;
        int i17 = 0;
        int i18 = iArr[0];
        while (i18 < i16) {
            i17++;
            i18 += iArr[i17];
        }
        return i17;
    }

    public final void b(int i16, int i17) {
        boolean z16 = true;
        if (!(i16 >= 0 && i16 < this.f347649a)) {
            m2.j("MicroMsg.FramePicker", "setFrameTime: invalid index " + i16, null);
        }
        int i18 = this.f347652d;
        int[] iArr = this.f347650b;
        int i19 = i18 - iArr[i16];
        iArr[i16] = i17;
        this.f347652d = i19 + i17;
        int length = iArr.length;
        int i26 = 0;
        while (true) {
            if (i26 >= length) {
                break;
            }
            if (!(iArr[i26] > 0)) {
                z16 = false;
                break;
            }
            i26++;
        }
        this.f347651c = z16;
    }
}
