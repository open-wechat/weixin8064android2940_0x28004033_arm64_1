package r7;

import java.io.IOException;
import java.io.Writer;

/* loaded from: classes14.dex */
public class m {

    /* renamed from: b, reason: collision with root package name */
    public static final char[] f342917b = {'\\', '\"'};

    /* renamed from: c, reason: collision with root package name */
    public static final char[] f342918c = {'\\', '\\'};

    /* renamed from: d, reason: collision with root package name */
    public static final char[] f342919d = {'\\', 'n'};

    /* renamed from: e, reason: collision with root package name */
    public static final char[] f342920e = {'\\', 'r'};

    /* renamed from: f, reason: collision with root package name */
    public static final char[] f342921f = {'\\', 't'};

    /* renamed from: g, reason: collision with root package name */
    public static final char[] f342922g = {'\\', 'u', '2', '0', '2', '8'};

    /* renamed from: h, reason: collision with root package name */
    public static final char[] f342923h = {'\\', 'u', '2', '0', '2', '9'};

    /* renamed from: i, reason: collision with root package name */
    public static final char[] f342924i = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};

    /* renamed from: a, reason: collision with root package name */
    public final Writer f342925a;

    public m(Writer writer) {
        this.f342925a = writer;
    }

    public void a() throws IOException {
        this.f342925a.write(93);
    }

    public void b() throws IOException {
        this.f342925a.write(91);
    }

    public void c() throws IOException {
        this.f342925a.write(44);
    }

    public void d(String str) throws IOException {
        int length = str.length();
        int i16 = 0;
        int i17 = 0;
        while (true) {
            Writer writer = this.f342925a;
            if (i16 >= length) {
                writer.write(str, i17, length - i17);
                return;
            }
            char cCharAt = str.charAt(i16);
            char[] cArr = null;
            if (cCharAt > '\\') {
                if (cCharAt >= '\u2028' && cCharAt <= '\u2029') {
                    cArr = cCharAt == '\u2028' ? f342922g : f342923h;
                }
            } else if (cCharAt == '\\') {
                cArr = f342918c;
            } else if (cCharAt <= '\"') {
                if (cCharAt == '\"') {
                    cArr = f342917b;
                } else if (cCharAt <= 31) {
                    if (cCharAt == '\n') {
                        cArr = f342919d;
                    } else if (cCharAt == '\r') {
                        cArr = f342920e;
                    } else if (cCharAt == '\t') {
                        cArr = f342921f;
                    } else {
                        char[] cArr2 = f342924i;
                        cArr = new char[]{'\\', 'u', '0', '0', cArr2[(cCharAt >> 4) & 15], cArr2[cCharAt & 15]};
                    }
                }
            }
            if (cArr != null) {
                writer.write(str, i17, i16 - i17);
                writer.write(cArr);
                i17 = i16 + 1;
            }
            i16++;
        }
    }

    public void e() throws IOException {
        this.f342925a.write(58);
    }

    public void f() throws IOException {
        this.f342925a.write(125);
    }

    public void g() throws IOException {
        this.f342925a.write(123);
    }

    public void h() throws IOException {
        this.f342925a.write(44);
    }
}
