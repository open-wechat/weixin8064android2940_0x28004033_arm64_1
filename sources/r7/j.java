package r7;

import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import com.tencent.mm.plugin.appbrand.jsapi.pay.s1;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import java.io.Reader;
import java.io.StringReader;

/* loaded from: classes14.dex */
public class j {

    /* renamed from: a, reason: collision with root package name */
    public final Reader f342906a;

    /* renamed from: b, reason: collision with root package name */
    public final char[] f342907b;

    /* renamed from: c, reason: collision with root package name */
    public int f342908c;

    /* renamed from: d, reason: collision with root package name */
    public int f342909d;

    /* renamed from: e, reason: collision with root package name */
    public int f342910e;

    /* renamed from: f, reason: collision with root package name */
    public int f342911f;

    /* renamed from: g, reason: collision with root package name */
    public int f342912g;

    /* renamed from: h, reason: collision with root package name */
    public int f342913h;

    /* renamed from: i, reason: collision with root package name */
    public StringBuilder f342914i;

    /* renamed from: j, reason: collision with root package name */
    public int f342915j;

    public j(String str) {
        StringReader stringReader = new StringReader(str);
        int iMax = Math.max(10, Math.min(1024, str.length()));
        this.f342906a = stringReader;
        this.f342907b = new char[iMax];
        this.f342911f = 1;
        this.f342915j = -1;
    }

    public final String a() {
        String str;
        int i16 = this.f342913h == -1 ? this.f342909d : this.f342909d - 1;
        int length = this.f342914i.length();
        char[] cArr = this.f342907b;
        if (length > 0) {
            StringBuilder sb6 = this.f342914i;
            int i17 = this.f342915j;
            sb6.append(cArr, i17, i16 - i17);
            str = this.f342914i.toString();
            this.f342914i.setLength(0);
        } else {
            int i18 = this.f342915j;
            str = new String(cArr, i18, i16 - i18);
        }
        this.f342915j = -1;
        return str;
    }

    public final n b(String str) {
        int i16 = this.f342908c + this.f342909d;
        int i17 = i16 - this.f342912g;
        if (!(this.f342913h == -1)) {
            i16--;
        }
        return new n(str, i16, this.f342911f, i17 - 1);
    }

    public final n c(String str) {
        if (this.f342913h == -1) {
            return b("Unexpected end of input");
        }
        return b("Expected " + str);
    }

    public final void d() {
        int i16 = this.f342909d;
        int i17 = this.f342910e;
        char[] cArr = this.f342907b;
        if (i16 == i17) {
            int i18 = this.f342915j;
            if (i18 != -1) {
                this.f342914i.append(cArr, i18, i17 - i18);
                this.f342915j = 0;
            }
            this.f342908c += this.f342910e;
            int i19 = this.f342906a.read(cArr, 0, cArr.length);
            this.f342910e = i19;
            this.f342909d = 0;
            if (i19 == -1) {
                this.f342913h = -1;
                return;
            }
        }
        if (this.f342913h == 10) {
            this.f342911f++;
            this.f342912g = this.f342908c + this.f342909d;
        }
        int i26 = this.f342909d;
        this.f342909d = i26 + 1;
        this.f342913h = cArr[i26];
    }

    public final boolean e(char c16) {
        if (this.f342913h != c16) {
            return false;
        }
        d();
        return true;
    }

    public final boolean f() {
        int i16 = this.f342913h;
        if (!(i16 >= 48 && i16 <= 57)) {
            return false;
        }
        d();
        return true;
    }

    public final void g(char c16) {
        if (e(c16)) {
            return;
        }
        throw c("'" + c16 + "'");
    }

    public final String h() {
        d();
        k();
        while (true) {
            int i16 = this.f342913h;
            if (i16 == 34) {
                String strA = a();
                d();
                return strA;
            }
            if (i16 == 92) {
                int i17 = i16 == -1 ? this.f342909d : this.f342909d - 1;
                StringBuilder sb6 = this.f342914i;
                int i18 = this.f342915j;
                sb6.append(this.f342907b, i18, i17 - i18);
                this.f342915j = -1;
                d();
                int i19 = this.f342913h;
                if (i19 == 34 || i19 == 47 || i19 == 92) {
                    this.f342914i.append((char) i19);
                } else if (i19 == 98) {
                    this.f342914i.append('\b');
                } else if (i19 == 102) {
                    this.f342914i.append('\f');
                } else if (i19 == 110) {
                    this.f342914i.append('\n');
                } else if (i19 == 114) {
                    this.f342914i.append('\r');
                } else if (i19 == 116) {
                    this.f342914i.append('\t');
                } else {
                    if (i19 != 117) {
                        throw c("valid escape sequence");
                    }
                    char[] cArr = new char[4];
                    for (int i26 = 0; i26 < 4; i26++) {
                        d();
                        int i27 = this.f342913h;
                        if (!((i27 >= 48 && i27 <= 57) || (i27 >= 97 && i27 <= 102) || (i27 >= 65 && i27 <= 70))) {
                            throw c("hexadecimal digit");
                        }
                        cArr[i26] = (char) i27;
                    }
                    this.f342914i.append((char) Integer.parseInt(new String(cArr), 16));
                }
                d();
                k();
            } else {
                if (i16 < 32) {
                    throw c("valid string character");
                }
                d();
            }
        }
    }

    public final l i() {
        int i16 = this.f342913h;
        if (i16 == 34) {
            return new k(h());
        }
        if (i16 != 45) {
            if (i16 == 91) {
                d();
                c cVar = new c();
                j();
                if (!e(']')) {
                    do {
                        j();
                        cVar.h(i());
                        j();
                    } while (e(','));
                    if (!e(']')) {
                        throw c("',' or ']'");
                    }
                }
                return cVar;
            }
            if (i16 == 102) {
                d();
                g('a');
                g('l');
                g('s');
                g('e');
                return a.f342893c;
            }
            if (i16 == 110) {
                d();
                g('u');
                g('l');
                g('l');
                return a.f342891a;
            }
            if (i16 == 116) {
                d();
                g('r');
                g('u');
                g('e');
                return a.f342892b;
            }
            if (i16 == 123) {
                d();
                i iVar = new i();
                j();
                if (!e('}')) {
                    do {
                        j();
                        if (this.f342913h != 34) {
                            throw c(TPReportKeys.PlayerStep.PLAYER_TRACK_NAME);
                        }
                        String strH = h();
                        j();
                        if (!e(':')) {
                            throw c("':'");
                        }
                        j();
                        iVar.h(strH, i());
                        j();
                    } while (e(','));
                    if (!e('}')) {
                        throw c("',' or '}'");
                    }
                }
                return iVar;
            }
            switch (i16) {
                case 48:
                case WXMediaMessage.IMediaObject.TYPE_OPENSDK_WEWORK_OBJECT /* 49 */:
                case 50:
                case 51:
                case 52:
                case 53:
                case 54:
                case 55:
                case 56:
                case s1.CTRL_INDEX /* 57 */:
                    break;
                default:
                    throw c("value");
            }
        }
        k();
        e('-');
        int i17 = this.f342913h;
        if (!f()) {
            throw c("digit");
        }
        if (i17 != 48) {
            while (f()) {
            }
        }
        if (e('.')) {
            if (!f()) {
                throw c("digit");
            }
            while (f()) {
            }
        }
        if (e('e') || e('E')) {
            if (!e('+')) {
                e('-');
            }
            if (!f()) {
                throw c("digit");
            }
            while (f()) {
            }
        }
        return new e(a());
    }

    public final void j() {
        while (true) {
            int i16 = this.f342913h;
            if (!(i16 == 32 || i16 == 9 || i16 == 10 || i16 == 13)) {
                return;
            } else {
                d();
            }
        }
    }

    public final void k() {
        if (this.f342914i == null) {
            this.f342914i = new StringBuilder();
        }
        this.f342915j = this.f342909d - 1;
    }
}
