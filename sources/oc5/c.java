package oc5;

import com.qq.taf.jce.JceInputStream;
import com.qq.taf.jce.JceOutputStream;
import com.qq.taf.jce.JceStruct;
import java.io.UnsupportedEncodingException;

/* loaded from: classes11.dex */
public final class c extends JceStruct {
    public static final b H = new b();

    /* renamed from: d, reason: collision with root package name */
    public String f317932d = "";

    /* renamed from: e, reason: collision with root package name */
    public String f317933e = "";

    /* renamed from: f, reason: collision with root package name */
    public String f317934f = "";

    /* renamed from: g, reason: collision with root package name */
    public String f317935g = "";

    /* renamed from: h, reason: collision with root package name */
    public String f317936h = "";

    /* renamed from: i, reason: collision with root package name */
    public String f317937i = "";

    /* renamed from: m, reason: collision with root package name */
    public String f317938m = "";

    /* renamed from: n, reason: collision with root package name */
    public int f317939n = 0;

    /* renamed from: o, reason: collision with root package name */
    public int f317940o = 0;

    /* renamed from: p, reason: collision with root package name */
    public b f317941p = null;

    /* renamed from: q, reason: collision with root package name */
    public String f317942q = "";

    /* renamed from: r, reason: collision with root package name */
    public String f317943r = "";

    /* renamed from: s, reason: collision with root package name */
    public int f317944s = 0;

    /* renamed from: t, reason: collision with root package name */
    public int f317945t = 0;

    /* renamed from: u, reason: collision with root package name */
    public int f317946u = 0;

    /* renamed from: v, reason: collision with root package name */
    public int f317947v = 0;

    /* renamed from: w, reason: collision with root package name */
    public String f317948w = "";

    /* renamed from: x, reason: collision with root package name */
    public short f317949x = 0;

    /* renamed from: y, reason: collision with root package name */
    public double f317950y = 0.0d;

    /* renamed from: z, reason: collision with root package name */
    public double f317951z = 0.0d;
    public String A = "";
    public int B = 0;
    public String C = "";
    public String D = "";
    public String E = "";
    public String F = "";
    public String G = "";

    @Override // com.qq.taf.jce.JceStruct
    public JceStruct newInit() {
        return new c();
    }

    @Override // com.qq.taf.jce.JceStruct
    public void readFrom(JceInputStream jceInputStream) {
        this.f317932d = jceInputStream.readString(0, true);
        this.f317933e = jceInputStream.readString(1, false);
        this.f317934f = jceInputStream.readString(2, false);
        this.f317935g = jceInputStream.readString(3, false);
        this.f317936h = jceInputStream.readString(4, false);
        this.f317937i = jceInputStream.readString(5, false);
        this.f317938m = jceInputStream.readString(6, false);
        this.f317939n = jceInputStream.read(this.f317939n, 7, false);
        this.f317940o = jceInputStream.read(this.f317940o, 8, false);
        this.f317941p = (b) jceInputStream.read((JceStruct) H, 9, false);
        this.f317942q = jceInputStream.readString(10, false);
        this.f317943r = jceInputStream.readString(11, false);
        this.f317944s = jceInputStream.read(this.f317944s, 12, false);
        this.f317945t = jceInputStream.read(this.f317945t, 13, false);
        this.f317946u = jceInputStream.read(this.f317946u, 14, false);
        this.f317947v = jceInputStream.read(this.f317947v, 15, false);
        this.f317948w = jceInputStream.readString(16, false);
        this.f317949x = jceInputStream.read(this.f317949x, 17, false);
        this.f317950y = jceInputStream.read(this.f317950y, 18, false);
        this.f317951z = jceInputStream.read(this.f317951z, 19, false);
        this.A = jceInputStream.readString(20, false);
        this.B = jceInputStream.read(this.B, 21, false);
        this.C = jceInputStream.readString(22, false);
        this.D = jceInputStream.readString(23, false);
        this.E = jceInputStream.readString(24, false);
        this.F = jceInputStream.readString(25, false);
        this.G = jceInputStream.readString(26, false);
    }

    @Override // com.qq.taf.jce.JceStruct
    public void writeTo(JceOutputStream jceOutputStream) throws UnsupportedEncodingException {
        jceOutputStream.write(this.f317932d, 0);
        String str = this.f317933e;
        if (str != null) {
            jceOutputStream.write(str, 1);
        }
        String str2 = this.f317934f;
        if (str2 != null) {
            jceOutputStream.write(str2, 2);
        }
        String str3 = this.f317935g;
        if (str3 != null) {
            jceOutputStream.write(str3, 3);
        }
        String str4 = this.f317936h;
        if (str4 != null) {
            jceOutputStream.write(str4, 4);
        }
        String str5 = this.f317937i;
        if (str5 != null) {
            jceOutputStream.write(str5, 5);
        }
        String str6 = this.f317938m;
        if (str6 != null) {
            jceOutputStream.write(str6, 6);
        }
        int i16 = this.f317939n;
        if (i16 != 0) {
            jceOutputStream.write(i16, 7);
        }
        int i17 = this.f317940o;
        if (i17 != 0) {
            jceOutputStream.write(i17, 8);
        }
        b bVar = this.f317941p;
        if (bVar != null) {
            jceOutputStream.write((JceStruct) bVar, 9);
        }
        String str7 = this.f317942q;
        if (str7 != null) {
            jceOutputStream.write(str7, 10);
        }
        String str8 = this.f317943r;
        if (str8 != null) {
            jceOutputStream.write(str8, 11);
        }
        int i18 = this.f317944s;
        if (i18 != 0) {
            jceOutputStream.write(i18, 12);
        }
        int i19 = this.f317945t;
        if (i19 != 0) {
            jceOutputStream.write(i19, 13);
        }
        int i26 = this.f317946u;
        if (i26 != 0) {
            jceOutputStream.write(i26, 14);
        }
        int i27 = this.f317947v;
        if (i27 != 0) {
            jceOutputStream.write(i27, 15);
        }
        String str9 = this.f317948w;
        if (str9 != null) {
            jceOutputStream.write(str9, 16);
        }
        short s16 = this.f317949x;
        if (s16 != 0) {
            jceOutputStream.write(s16, 17);
        }
        double d16 = this.f317950y;
        if (d16 != 0.0d) {
            jceOutputStream.write(d16, 18);
        }
        double d17 = this.f317951z;
        if (d17 != 0.0d) {
            jceOutputStream.write(d17, 19);
        }
        String str10 = this.A;
        if (str10 != null) {
            jceOutputStream.write(str10, 20);
        }
        int i28 = this.B;
        if (i28 != 0) {
            jceOutputStream.write(i28, 21);
        }
        String str11 = this.C;
        if (str11 != null) {
            jceOutputStream.write(str11, 22);
        }
        String str12 = this.D;
        if (str12 != null) {
            jceOutputStream.write(str12, 23);
        }
        String str13 = this.E;
        if (str13 != null) {
            jceOutputStream.write(str13, 24);
        }
        String str14 = this.F;
        if (str14 != null) {
            jceOutputStream.write(str14, 25);
        }
        String str15 = this.G;
        if (str15 != null) {
            jceOutputStream.write(str15, 26);
        }
    }
}
