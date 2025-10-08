package ta5;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.Reader;

/* loaded from: classes11.dex */
public class h {

    /* renamed from: a */
    public long f362875a;

    /* renamed from: b */
    public boolean f362876b;

    /* renamed from: c */
    public long f362877c;

    /* renamed from: d */
    public long f362878d;

    /* renamed from: e */
    public char f362879e;

    /* renamed from: f */
    public final Reader f362880f;

    /* renamed from: g */
    public boolean f362881g;

    /* renamed from: h */
    public long f362882h;

    public h(Reader reader) {
        this.f362880f = reader.markSupported() ? reader : new BufferedReader(reader);
        this.f362876b = false;
        this.f362881g = false;
        this.f362879e = (char) 0;
        this.f362877c = 0L;
        this.f362875a = 1L;
        this.f362882h = 0L;
        this.f362878d = 1L;
    }

    public void a() {
        if (!this.f362881g) {
            long j16 = this.f362877c;
            if (j16 > 0) {
                this.f362877c = j16 - 1;
                char c16 = this.f362879e;
                if (c16 == '\r' || c16 == '\n') {
                    this.f362878d--;
                    this.f362875a = this.f362882h;
                } else {
                    long j17 = this.f362875a;
                    if (j17 > 0) {
                        this.f362875a = j17 - 1;
                    }
                }
                this.f362881g = true;
                this.f362876b = false;
                return;
            }
        }
        throw new b("Stepping back two steps is not supported");
    }

    public boolean b() throws IOException {
        Reader reader = this.f362880f;
        if (this.f362881g) {
            return true;
        }
        try {
            reader.mark(1);
            try {
                if (reader.read() <= 0) {
                    this.f362876b = true;
                    return false;
                }
                reader.reset();
                return true;
            } catch (IOException e16) {
                throw new b("Unable to read the next character from the stream", e16);
            }
        } catch (IOException e17) {
            throw new b("Unable to preserve stream position", e17);
        }
    }

    public char c() throws IOException {
        int i16;
        if (this.f362881g) {
            this.f362881g = false;
            i16 = this.f362879e;
        } else {
            try {
                i16 = this.f362880f.read();
            } catch (IOException e16) {
                throw new b(e16);
            }
        }
        if (i16 <= 0) {
            this.f362876b = true;
            return (char) 0;
        }
        if (i16 > 0) {
            this.f362877c++;
            if (i16 == 13) {
                this.f362878d++;
                this.f362882h = this.f362875a;
                this.f362875a = 0L;
            } else if (i16 == 10) {
                if (this.f362879e != '\r') {
                    this.f362878d++;
                    this.f362882h = this.f362875a;
                }
                this.f362875a = 0L;
            } else {
                this.f362875a++;
            }
        }
        char c16 = (char) i16;
        this.f362879e = c16;
        return c16;
    }

    public char d() throws IOException {
        char c16;
        do {
            c16 = c();
            if (c16 == 0) {
                break;
            }
        } while (c16 <= ' ');
        return c16;
    }

    /* JADX WARN: Code restructure failed: missing block: B:304:0x016c, code lost:
    
        throw f("Substring bounds error");
     */
    /* JADX WARN: Code restructure failed: missing block: B:319:0x01c3, code lost:
    
        throw f("Unterminated string");
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object e() throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 452
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: ta5.h.e():java.lang.Object");
    }

    public b f(String str) {
        return new b(str + toString());
    }

    public String toString() {
        return " at " + this.f362877c + " [character " + this.f362875a + " line " + this.f362878d + "]";
    }
}
