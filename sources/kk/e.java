package kk;

import java.util.Arrays;

/* loaded from: classes13.dex */
public class e {

    /* renamed from: a, reason: collision with root package name */
    public String f290820a;

    /* renamed from: f, reason: collision with root package name */
    public byte[] f290825f;

    /* renamed from: b, reason: collision with root package name */
    public int f290821b = 44100;

    /* renamed from: c, reason: collision with root package name */
    public int f290822c = 2;

    /* renamed from: d, reason: collision with root package name */
    public int f290823d = 2;

    /* renamed from: e, reason: collision with root package name */
    public long f290824e = 0;

    /* renamed from: g, reason: collision with root package name */
    public boolean f290826g = false;

    public void a() {
        this.f290821b = 44100;
        this.f290822c = 44100;
        this.f290823d = 2;
        this.f290820a = "";
        this.f290824e = 0L;
        byte[] bArr = this.f290825f;
        if (bArr != null) {
            Arrays.fill(bArr, 0, bArr.length, (byte) 0);
        }
    }
}
