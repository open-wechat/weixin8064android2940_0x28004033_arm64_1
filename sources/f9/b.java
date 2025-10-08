package f9;

import j9.d0;
import j9.p;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes15.dex */
public final class b extends y8.b {

    /* renamed from: o */
    public static final int f227394o = d0.f("payl");

    /* renamed from: p */
    public static final int f227395p = d0.f("sttg");

    /* renamed from: q */
    public static final int f227396q = d0.f("vttc");

    /* renamed from: m */
    public final p f227397m;

    /* renamed from: n */
    public final f f227398n;

    public b() {
        super("Mp4WebvttDecoder");
        this.f227397m = new p();
        this.f227398n = new f();
    }

    @Override // y8.b
    public y8.d f(byte[] bArr, int i16, boolean z16) throws y8.f, NumberFormatException {
        p pVar = this.f227397m;
        pVar.u(bArr, i16);
        ArrayList arrayList = new ArrayList();
        while (true) {
            int i17 = pVar.f278623c - pVar.f278622b;
            if (i17 <= 0) {
                return new c(arrayList);
            }
            if (i17 < 8) {
                throw new y8.f("Incomplete Mp4Webvtt Top Level box header found.");
            }
            int iC = pVar.c();
            if (pVar.c() == f227396q) {
                int i18 = iC - 8;
                f fVar = this.f227398n;
                fVar.b();
                while (i18 > 0) {
                    if (i18 < 8) {
                        throw new y8.f("Incomplete vtt cue box header found.");
                    }
                    int iC2 = pVar.c();
                    int iC3 = pVar.c();
                    int i19 = iC2 - 8;
                    String str = new String(pVar.f278621a, pVar.f278622b, i19);
                    pVar.x(i19);
                    i18 = (i18 - 8) - i19;
                    if (iC3 == f227395p) {
                        j.c(str, fVar);
                    } else if (iC3 == f227394o) {
                        j.d(null, str.trim(), fVar, Collections.emptyList());
                    }
                }
                arrayList.add(fVar.a());
            } else {
                pVar.x(iC - 8);
            }
        }
    }
}
