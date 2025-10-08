package h8;

import c8.x;
import com.google.android.exoplayer2.Format;
import g8.o;
import j9.n;
import j9.p;

/* loaded from: classes15.dex */
public final class f extends e {

    /* renamed from: b, reason: collision with root package name */
    public final p f259746b;

    /* renamed from: c, reason: collision with root package name */
    public final p f259747c;

    /* renamed from: d, reason: collision with root package name */
    public int f259748d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f259749e;

    /* renamed from: f, reason: collision with root package name */
    public int f259750f;

    public f(o oVar) {
        super(oVar);
        this.f259746b = new p(n.f278613a);
        this.f259747c = new p(4);
    }

    public boolean a(p pVar) throws d {
        int iM = pVar.m();
        int i16 = (iM >> 4) & 15;
        int i17 = iM & 15;
        if (i17 == 7) {
            this.f259750f = i16;
            return i16 != 5;
        }
        throw new d("Video format not supported: " + i17);
    }

    public void b(p pVar, long j16) throws x {
        int iM = pVar.m();
        long jO = j16 + (pVar.o() * 1000);
        o oVar = this.f259745a;
        if (iM == 0 && !this.f259749e) {
            p pVar2 = new p(new byte[pVar.f278623c - pVar.f278622b]);
            pVar.b(pVar2.f278621a, 0, pVar.f278623c - pVar.f278622b);
            k9.a aVarA = k9.a.a(pVar2);
            this.f259748d = aVarA.f287721b;
            oVar.a(Format.l(null, "video/avc", null, -1, -1, aVarA.f287722c, aVarA.f287723d, -1.0f, aVarA.f287720a, -1, aVarA.f287724e, null));
            this.f259749e = true;
            return;
        }
        if (iM == 1 && this.f259749e) {
            p pVar3 = this.f259747c;
            byte[] bArr = pVar3.f278621a;
            bArr[0] = 0;
            bArr[1] = 0;
            bArr[2] = 0;
            int i16 = 4 - this.f259748d;
            int i17 = 0;
            while (pVar.f278623c - pVar.f278622b > 0) {
                pVar.b(pVar3.f278621a, i16, this.f259748d);
                pVar3.w(0);
                int iP = pVar3.p();
                p pVar4 = this.f259746b;
                pVar4.w(0);
                oVar.d(pVar4, 4);
                oVar.d(pVar, iP);
                i17 = i17 + 4 + iP;
            }
            this.f259745a.c(jO, this.f259750f == 1 ? 1 : 0, i17, 0, null);
        }
    }
}
