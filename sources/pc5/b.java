package pc5;

import com.qq.taf.jce.JceInputStream;
import com.qq.taf.jce.JceOutputStream;
import com.qq.taf.jce.JceStruct;
import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import java.util.Collection;

/* loaded from: classes11.dex */
public final class b extends JceStruct {
    public static final ArrayList B;
    public static final ArrayList C;

    /* renamed from: d, reason: collision with root package name */
    public int f326571d = 0;

    /* renamed from: e, reason: collision with root package name */
    public byte[] f326572e = null;

    /* renamed from: f, reason: collision with root package name */
    public String f326573f = "";

    /* renamed from: g, reason: collision with root package name */
    public byte[] f326574g = null;

    /* renamed from: h, reason: collision with root package name */
    public long f326575h = 0;

    /* renamed from: i, reason: collision with root package name */
    public String f326576i = "";

    /* renamed from: m, reason: collision with root package name */
    public int f326577m = 0;

    /* renamed from: n, reason: collision with root package name */
    public String f326578n = "";

    /* renamed from: o, reason: collision with root package name */
    public int f326579o = 0;

    /* renamed from: p, reason: collision with root package name */
    public String f326580p = "";

    /* renamed from: q, reason: collision with root package name */
    public int f326581q = 0;

    /* renamed from: r, reason: collision with root package name */
    public int f326582r = 0;

    /* renamed from: s, reason: collision with root package name */
    public int f326583s = 0;

    /* renamed from: t, reason: collision with root package name */
    public ArrayList f326584t = null;

    /* renamed from: u, reason: collision with root package name */
    public int f326585u = 0;

    /* renamed from: v, reason: collision with root package name */
    public boolean f326586v = false;

    /* renamed from: w, reason: collision with root package name */
    public int f326587w = 0;

    /* renamed from: x, reason: collision with root package name */
    public int f326588x = 0;

    /* renamed from: y, reason: collision with root package name */
    public ArrayList f326589y = null;

    /* renamed from: z, reason: collision with root package name */
    public static final byte[] f326570z = {0};
    public static final byte[] A = {0};

    static {
        ArrayList arrayList = new ArrayList();
        B = arrayList;
        arrayList.add(0);
        ArrayList arrayList2 = new ArrayList();
        C = arrayList2;
        arrayList2.add(new byte[]{0});
    }

    @Override // com.qq.taf.jce.JceStruct
    public JceStruct newInit() {
        return new b();
    }

    @Override // com.qq.taf.jce.JceStruct
    public void readFrom(JceInputStream jceInputStream) {
        this.f326571d = jceInputStream.read(this.f326571d, 0, true);
        this.f326572e = jceInputStream.read(f326570z, 1, false);
        this.f326573f = jceInputStream.readString(2, false);
        this.f326574g = jceInputStream.read(A, 3, false);
        this.f326575h = jceInputStream.read(this.f326575h, 4, false);
        this.f326576i = jceInputStream.readString(5, false);
        this.f326577m = jceInputStream.read(this.f326577m, 6, false);
        this.f326578n = jceInputStream.readString(7, false);
        this.f326579o = jceInputStream.read(this.f326579o, 8, false);
        this.f326580p = jceInputStream.readString(9, false);
        this.f326581q = jceInputStream.read(this.f326581q, 10, false);
        this.f326582r = jceInputStream.read(this.f326582r, 11, false);
        this.f326583s = jceInputStream.read(this.f326583s, 12, false);
        this.f326584t = (ArrayList) jceInputStream.read((JceInputStream) B, 13, false);
        this.f326585u = jceInputStream.read(this.f326585u, 14, false);
        this.f326586v = jceInputStream.read(this.f326586v, 15, false);
        this.f326587w = jceInputStream.read(this.f326587w, 16, false);
        this.f326588x = jceInputStream.read(this.f326588x, 17, false);
        this.f326589y = (ArrayList) jceInputStream.read((JceInputStream) C, 18, false);
    }

    @Override // com.qq.taf.jce.JceStruct
    public void writeTo(JceOutputStream jceOutputStream) throws UnsupportedEncodingException {
        jceOutputStream.write(this.f326571d, 0);
        byte[] bArr = this.f326572e;
        if (bArr != null) {
            jceOutputStream.write(bArr, 1);
        }
        String str = this.f326573f;
        if (str != null) {
            jceOutputStream.write(str, 2);
        }
        byte[] bArr2 = this.f326574g;
        if (bArr2 != null) {
            jceOutputStream.write(bArr2, 3);
        }
        long j16 = this.f326575h;
        if (j16 != 0) {
            jceOutputStream.write(j16, 4);
        }
        String str2 = this.f326576i;
        if (str2 != null) {
            jceOutputStream.write(str2, 5);
        }
        int i16 = this.f326577m;
        if (i16 != 0) {
            jceOutputStream.write(i16, 6);
        }
        String str3 = this.f326578n;
        if (str3 != null) {
            jceOutputStream.write(str3, 7);
        }
        int i17 = this.f326579o;
        if (i17 != 0) {
            jceOutputStream.write(i17, 8);
        }
        String str4 = this.f326580p;
        if (str4 != null) {
            jceOutputStream.write(str4, 9);
        }
        jceOutputStream.write(this.f326581q, 10);
        int i18 = this.f326582r;
        if (i18 != 0) {
            jceOutputStream.write(i18, 11);
        }
        int i19 = this.f326583s;
        if (i19 != 0) {
            jceOutputStream.write(i19, 12);
        }
        ArrayList arrayList = this.f326584t;
        if (arrayList != null) {
            jceOutputStream.write((Collection) arrayList, 13);
        }
        int i26 = this.f326585u;
        if (i26 != 0) {
            jceOutputStream.write(i26, 14);
        }
        jceOutputStream.write(this.f326586v, 15);
        int i27 = this.f326587w;
        if (i27 != 0) {
            jceOutputStream.write(i27, 16);
        }
        jceOutputStream.write(this.f326588x, 17);
        ArrayList arrayList2 = this.f326589y;
        if (arrayList2 != null) {
            jceOutputStream.write((Collection) arrayList2, 18);
        }
    }
}
