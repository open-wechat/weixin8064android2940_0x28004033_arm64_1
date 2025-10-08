package w8;

import android.net.Uri;
import com.google.android.exoplayer2.Format;
import j9.d0;
import java.io.IOException;
import java.math.BigInteger;
import java.util.List;
import t8.p0;

/* loaded from: classes15.dex */
public class f {

    /* renamed from: a, reason: collision with root package name */
    public final h9.k f389626a;

    /* renamed from: b, reason: collision with root package name */
    public final h9.k f389627b;

    /* renamed from: c, reason: collision with root package name */
    public final p f389628c;

    /* renamed from: d, reason: collision with root package name */
    public final x8.a[] f389629d;

    /* renamed from: e, reason: collision with root package name */
    public final x8.n f389630e;

    /* renamed from: f, reason: collision with root package name */
    public final p0 f389631f;

    /* renamed from: g, reason: collision with root package name */
    public final List f389632g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f389633h;

    /* renamed from: i, reason: collision with root package name */
    public byte[] f389634i;

    /* renamed from: j, reason: collision with root package name */
    public IOException f389635j;

    /* renamed from: k, reason: collision with root package name */
    public x8.a f389636k;

    /* renamed from: l, reason: collision with root package name */
    public boolean f389637l;

    /* renamed from: m, reason: collision with root package name */
    public Uri f389638m;

    /* renamed from: n, reason: collision with root package name */
    public byte[] f389639n;

    /* renamed from: o, reason: collision with root package name */
    public String f389640o;

    /* renamed from: p, reason: collision with root package name */
    public byte[] f389641p;

    /* renamed from: q, reason: collision with root package name */
    public g9.m f389642q;

    public f(x8.n nVar, x8.a[] aVarArr, g gVar, p pVar, List list) {
        this.f389630e = nVar;
        this.f389629d = aVarArr;
        this.f389628c = pVar;
        this.f389632g = list;
        Format[] formatArr = new Format[aVarArr.length];
        int[] iArr = new int[aVarArr.length];
        for (int i16 = 0; i16 < aVarArr.length; i16++) {
            formatArr[i16] = aVarArr[i16].f421361b;
            iArr[i16] = i16;
        }
        b bVar = (b) gVar;
        this.f389626a = bVar.f389619a.createDataSource();
        this.f389627b = bVar.f389619a.createDataSource();
        p0 p0Var = new p0(formatArr);
        this.f389631f = p0Var;
        this.f389642q = new e(p0Var, iArr);
    }

    public final void a(Uri uri, String str, byte[] bArr) {
        byte[] byteArray = new BigInteger(d0.k(str).startsWith("0x") ? str.substring(2) : str, 16).toByteArray();
        byte[] bArr2 = new byte[16];
        int length = byteArray.length > 16 ? byteArray.length - 16 : 0;
        System.arraycopy(byteArray, length, bArr2, (16 - byteArray.length) + length, byteArray.length - length);
        this.f389638m = uri;
        this.f389639n = bArr;
        this.f389640o = str;
        this.f389641p = bArr2;
    }
}
