package qe5;

import ie5.b;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.Arrays;
import je5.c;
import je5.d;

/* loaded from: classes15.dex */
public final class a {
    public static final byte[] A = {68, 88, 68, 73, 70, 70};

    /* renamed from: a, reason: collision with root package name */
    public final b f336360a;

    /* renamed from: b, reason: collision with root package name */
    public short f336361b;

    /* renamed from: c, reason: collision with root package name */
    public int f336362c;

    /* renamed from: d, reason: collision with root package name */
    public int f336363d;

    /* renamed from: e, reason: collision with root package name */
    public int f336364e;

    /* renamed from: f, reason: collision with root package name */
    public int f336365f;

    /* renamed from: g, reason: collision with root package name */
    public int f336366g;

    /* renamed from: h, reason: collision with root package name */
    public int f336367h;

    /* renamed from: i, reason: collision with root package name */
    public int f336368i;

    /* renamed from: j, reason: collision with root package name */
    public int f336369j;

    /* renamed from: k, reason: collision with root package name */
    public int f336370k;

    /* renamed from: l, reason: collision with root package name */
    public int f336371l;

    /* renamed from: m, reason: collision with root package name */
    public int f336372m;

    /* renamed from: n, reason: collision with root package name */
    public int f336373n;

    /* renamed from: o, reason: collision with root package name */
    public int f336374o;

    /* renamed from: p, reason: collision with root package name */
    public int f336375p;

    /* renamed from: q, reason: collision with root package name */
    public int f336376q;

    /* renamed from: r, reason: collision with root package name */
    public int f336377r;

    /* renamed from: s, reason: collision with root package name */
    public int f336378s;

    /* renamed from: t, reason: collision with root package name */
    public int f336379t;

    /* renamed from: u, reason: collision with root package name */
    public int f336380u;

    /* renamed from: v, reason: collision with root package name */
    public int f336381v;

    /* renamed from: w, reason: collision with root package name */
    public int f336382w;

    /* renamed from: x, reason: collision with root package name */
    public int f336383x;

    /* renamed from: y, reason: collision with root package name */
    public int f336384y;

    /* renamed from: z, reason: collision with root package name */
    public byte[] f336385z;

    public a(InputStream inputStream) {
        b bVar = new b(ByteBuffer.wrap(d.a(inputStream, 32768)));
        this.f336360a = bVar;
        byte[] bArr = new byte[6];
        bVar.f269619a.get(bArr);
        if (c.d(bArr, A) != 0) {
            throw new IllegalStateException("bad dex patch file magic: " + Arrays.toString(bArr));
        }
        short s16 = bVar.f269619a.getShort();
        this.f336361b = s16;
        if (s16 != 2 && s16 != 3) {
            throw new IllegalStateException("bad dex patch file version: " + ((int) this.f336361b));
        }
        if (s16 > 2) {
            this.f336362c = bVar.m();
            this.f336363d = bVar.m();
        }
        this.f336364e = bVar.m();
        this.f336365f = bVar.m();
        this.f336366g = bVar.m();
        this.f336367h = bVar.m();
        this.f336368i = bVar.m();
        this.f336369j = bVar.m();
        this.f336370k = bVar.m();
        if (this.f336361b > 2) {
            this.f336371l = bVar.m();
            this.f336372m = bVar.m();
        }
        this.f336373n = bVar.m();
        this.f336374o = bVar.m();
        this.f336375p = bVar.m();
        this.f336376q = bVar.m();
        this.f336377r = bVar.m();
        this.f336378s = bVar.m();
        this.f336379t = bVar.m();
        this.f336380u = bVar.m();
        this.f336381v = bVar.m();
        this.f336382w = bVar.m();
        this.f336383x = bVar.m();
        this.f336384y = bVar.m();
        byte[] bArr2 = new byte[20];
        bVar.f269619a.get(bArr2);
        this.f336385z = bArr2;
        bVar.f269619a.position(this.f336365f);
    }
}
