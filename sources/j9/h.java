package j9;

import io.flutter.embedding.android.KeyboardMap;

/* loaded from: classes15.dex */
public final class h {

    /* renamed from: a, reason: collision with root package name */
    public final int f278594a;

    /* renamed from: b, reason: collision with root package name */
    public final int f278595b;

    /* renamed from: c, reason: collision with root package name */
    public final int f278596c;

    /* renamed from: d, reason: collision with root package name */
    public final long f278597d;

    public h(byte[] bArr, int i16) {
        o oVar = new o(bArr, bArr.length);
        oVar.e(i16 * 8);
        oVar.d(16);
        oVar.d(16);
        oVar.d(24);
        oVar.d(24);
        this.f278594a = oVar.d(20);
        this.f278595b = oVar.d(3) + 1;
        this.f278596c = oVar.d(5) + 1;
        this.f278597d = ((oVar.d(4) & 15) << 32) | (oVar.d(32) & KeyboardMap.kValueMask);
    }
}
