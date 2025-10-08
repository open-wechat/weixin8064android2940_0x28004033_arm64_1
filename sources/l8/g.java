package l8;

import java.io.EOFException;
import java.util.Arrays;

/* loaded from: classes15.dex */
public final class g {

    /* renamed from: a, reason: collision with root package name */
    public final h f296500a = new h();

    /* renamed from: b, reason: collision with root package name */
    public final j9.p f296501b = new j9.p(new byte[65025], 0);

    /* renamed from: c, reason: collision with root package name */
    public int f296502c = -1;

    /* renamed from: d, reason: collision with root package name */
    public int f296503d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f296504e;

    public boolean a(g8.f fVar) throws InterruptedException, EOFException {
        int i16;
        int i17;
        int i18;
        j9.a.d(fVar != null);
        boolean z16 = this.f296504e;
        j9.p pVar = this.f296501b;
        if (z16) {
            this.f296504e = false;
            pVar.s();
        }
        while (!this.f296504e) {
            int i19 = this.f296502c;
            h hVar = this.f296500a;
            if (i19 < 0) {
                if (!hVar.a(fVar, true)) {
                    return false;
                }
                int i26 = hVar.f296509d;
                if ((hVar.f296506a & 1) == 1 && pVar.f278623c == 0) {
                    this.f296503d = 0;
                    int i27 = 0;
                    do {
                        int i28 = this.f296503d;
                        int i29 = 0 + i28;
                        if (i29 >= hVar.f296508c) {
                            break;
                        }
                        this.f296503d = i28 + 1;
                        i18 = hVar.f296511f[i29];
                        i27 += i18;
                    } while (i18 == 255);
                    i26 += i27;
                    i17 = this.f296503d + 0;
                } else {
                    i17 = 0;
                }
                ((g8.b) fVar).f(i26);
                this.f296502c = i17;
            }
            int i36 = this.f296502c;
            this.f296503d = 0;
            int i37 = 0;
            do {
                int i38 = this.f296503d;
                int i39 = i36 + i38;
                if (i39 >= hVar.f296508c) {
                    break;
                }
                this.f296503d = i38 + 1;
                i16 = hVar.f296511f[i39];
                i37 += i16;
            } while (i16 == 255);
            int i46 = this.f296502c + this.f296503d;
            if (i37 > 0) {
                int iA = pVar.a();
                int i47 = pVar.f278623c + i37;
                if (iA < i47) {
                    pVar.f278621a = Arrays.copyOf(pVar.f278621a, i47);
                }
                ((g8.b) fVar).e(pVar.f278621a, pVar.f278623c, i37, false);
                pVar.v(pVar.f278623c + i37);
                this.f296504e = hVar.f296511f[i46 + (-1)] != 255;
            }
            if (i46 == hVar.f296508c) {
                i46 = -1;
            }
            this.f296502c = i46;
        }
        return true;
    }
}
