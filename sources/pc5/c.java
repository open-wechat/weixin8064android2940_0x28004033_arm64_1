package pc5;

import com.qq.taf.jce.JceInputStream;
import com.qq.taf.jce.JceOutputStream;
import com.qq.taf.jce.JceStruct;

/* loaded from: classes11.dex */
public final class c extends JceStruct {

    /* renamed from: s, reason: collision with root package name */
    public static final byte[] f326590s = {0};

    /* renamed from: t, reason: collision with root package name */
    public static final byte[] f326591t = {0};

    /* renamed from: d, reason: collision with root package name */
    public int f326592d = 0;

    /* renamed from: e, reason: collision with root package name */
    public int f326593e = 0;

    /* renamed from: f, reason: collision with root package name */
    public int f326594f = 0;

    /* renamed from: g, reason: collision with root package name */
    public int f326595g = 0;

    /* renamed from: h, reason: collision with root package name */
    public int f326596h = 0;

    /* renamed from: i, reason: collision with root package name */
    public byte[] f326597i = null;

    /* renamed from: m, reason: collision with root package name */
    public int f326598m = 0;

    /* renamed from: n, reason: collision with root package name */
    public int f326599n = 0;

    /* renamed from: o, reason: collision with root package name */
    public long f326600o = 0;

    /* renamed from: p, reason: collision with root package name */
    public byte[] f326601p = null;

    /* renamed from: q, reason: collision with root package name */
    public int f326602q = 0;

    /* renamed from: r, reason: collision with root package name */
    public int f326603r = 0;

    @Override // com.qq.taf.jce.JceStruct
    public JceStruct newInit() {
        return new c();
    }

    @Override // com.qq.taf.jce.JceStruct
    public void readFrom(JceInputStream jceInputStream) {
        this.f326592d = jceInputStream.read(this.f326592d, 0, false);
        this.f326593e = jceInputStream.read(this.f326593e, 1, false);
        this.f326594f = jceInputStream.read(this.f326594f, 2, false);
        this.f326595g = jceInputStream.read(this.f326595g, 3, false);
        this.f326596h = jceInputStream.read(this.f326596h, 4, false);
        this.f326597i = jceInputStream.read(f326590s, 5, false);
        this.f326598m = jceInputStream.read(this.f326598m, 6, false);
        this.f326599n = jceInputStream.read(this.f326599n, 7, false);
        this.f326600o = jceInputStream.read(this.f326600o, 8, false);
        this.f326601p = jceInputStream.read(f326591t, 9, false);
        this.f326602q = jceInputStream.read(this.f326602q, 10, false);
        this.f326603r = jceInputStream.read(this.f326603r, 11, false);
    }

    @Override // com.qq.taf.jce.JceStruct
    public void writeTo(JceOutputStream jceOutputStream) {
        int i16 = this.f326592d;
        if (i16 != 0) {
            jceOutputStream.write(i16, 0);
        }
        jceOutputStream.write(this.f326593e, 1);
        jceOutputStream.write(this.f326594f, 2);
        int i17 = this.f326595g;
        if (i17 != 0) {
            jceOutputStream.write(i17, 3);
        }
        int i18 = this.f326596h;
        if (i18 != 0) {
            jceOutputStream.write(i18, 4);
        }
        byte[] bArr = this.f326597i;
        if (bArr != null) {
            jceOutputStream.write(bArr, 5);
        }
        int i19 = this.f326598m;
        if (i19 != 0) {
            jceOutputStream.write(i19, 6);
        }
        int i26 = this.f326599n;
        if (i26 != 0) {
            jceOutputStream.write(i26, 7);
        }
        long j16 = this.f326600o;
        if (j16 != 0) {
            jceOutputStream.write(j16, 8);
        }
        byte[] bArr2 = this.f326601p;
        if (bArr2 != null) {
            jceOutputStream.write(bArr2, 9);
        }
        int i27 = this.f326602q;
        if (i27 != 0) {
            jceOutputStream.write(i27, 10);
        }
        int i28 = this.f326603r;
        if (i28 != 0) {
            jceOutputStream.write(i28, 11);
        }
    }
}
