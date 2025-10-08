package w8;

import android.text.TextUtils;
import c8.x;
import com.google.android.exoplayer2.Format;
import j9.a0;
import java.io.EOFException;
import java.util.Arrays;
import java.util.Collections;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* loaded from: classes15.dex */
public final class q implements g8.e {

    /* renamed from: g, reason: collision with root package name */
    public static final Pattern f389705g = Pattern.compile("LOCAL:([^,]+)");

    /* renamed from: h, reason: collision with root package name */
    public static final Pattern f389706h = Pattern.compile("MPEGTS:(\\d+)");

    /* renamed from: a, reason: collision with root package name */
    public final String f389707a;

    /* renamed from: b, reason: collision with root package name */
    public final a0 f389708b;

    /* renamed from: d, reason: collision with root package name */
    public g8.g f389710d;

    /* renamed from: f, reason: collision with root package name */
    public int f389712f;

    /* renamed from: c, reason: collision with root package name */
    public final j9.p f389709c = new j9.p();

    /* renamed from: e, reason: collision with root package name */
    public byte[] f389711e = new byte[1024];

    public q(String str, a0 a0Var) {
        this.f389707a = str;
        this.f389708b = a0Var;
    }

    @Override // g8.e
    public int a(g8.f fVar, g8.k kVar) throws x, InterruptedException, EOFException {
        Matcher matcher;
        String strD;
        g8.b bVar = (g8.b) fVar;
        int i16 = (int) bVar.f236652b;
        int i17 = this.f389712f;
        byte[] bArr = this.f389711e;
        if (i17 == bArr.length) {
            this.f389711e = Arrays.copyOf(bArr, ((i16 != -1 ? i16 : bArr.length) * 3) / 2);
        }
        byte[] bArr2 = this.f389711e;
        int i18 = this.f389712f;
        int iC = bVar.c(bArr2, i18, bArr2.length - i18);
        if (iC != -1) {
            int i19 = this.f389712f + iC;
            this.f389712f = i19;
            if (i16 == -1 || i19 != i16) {
                return 0;
            }
        }
        j9.p pVar = new j9.p(this.f389711e);
        try {
            f9.l.c(pVar);
            long j16 = 0;
            long jB = 0;
            while (true) {
                String strD2 = pVar.d();
                if (TextUtils.isEmpty(strD2)) {
                    while (true) {
                        String strD3 = pVar.d();
                        if (strD3 == null) {
                            matcher = null;
                            break;
                        }
                        if (f9.l.f227442a.matcher(strD3).matches()) {
                            do {
                                strD = pVar.d();
                                if (strD != null) {
                                }
                            } while (!strD.isEmpty());
                        } else {
                            matcher = f9.j.f227434b.matcher(strD3);
                            if (matcher.matches()) {
                                break;
                            }
                        }
                    }
                    if (matcher == null) {
                        b(0L);
                    } else {
                        long jB2 = f9.l.b(matcher.group(1));
                        long jB3 = this.f389708b.b((((j16 + jB2) - jB) * 90000) / 1000000);
                        g8.o oVarB = b(jB3 - jB2);
                        byte[] bArr3 = this.f389711e;
                        int i26 = this.f389712f;
                        j9.p pVar2 = this.f389709c;
                        pVar2.u(bArr3, i26);
                        oVarB.d(pVar2, this.f389712f);
                        oVarB.c(jB3, 1, this.f389712f, 0, null);
                    }
                    return -1;
                }
                if (strD2.startsWith("X-TIMESTAMP-MAP")) {
                    Matcher matcher2 = f389705g.matcher(strD2);
                    if (!matcher2.find()) {
                        throw new x("X-TIMESTAMP-MAP doesn't contain local timestamp: ".concat(strD2));
                    }
                    Matcher matcher3 = f389706h.matcher(strD2);
                    if (!matcher3.find()) {
                        throw new x("X-TIMESTAMP-MAP doesn't contain media timestamp: ".concat(strD2));
                    }
                    jB = f9.l.b(matcher2.group(1));
                    j16 = (Long.parseLong(matcher3.group(1)) * 1000000) / 90000;
                }
            }
        } catch (y8.f e16) {
            throw new x(e16);
        }
    }

    public final g8.o b(long j16) {
        g8.o oVarK = this.f389710d.k(0, 3);
        oVarK.a(Format.i(null, "text/vtt", null, -1, 0, this.f389707a, -1, null, j16, Collections.emptyList()));
        this.f389710d.i();
        return oVarK;
    }

    @Override // g8.e
    public void d(g8.g gVar) {
        this.f389710d = gVar;
        gVar.n(new g8.l(-9223372036854775807L));
    }

    @Override // g8.e
    public boolean e(g8.f fVar) {
        throw new IllegalStateException();
    }

    @Override // g8.e
    public void release() {
    }

    @Override // g8.e
    public void seek(long j16, long j17) {
        throw new IllegalStateException();
    }
}
