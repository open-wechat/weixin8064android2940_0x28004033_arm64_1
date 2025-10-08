package fi;

import com.tencent.thumbplayer.api.TPOptionalID;
import java.io.ByteArrayOutputStream;

/* loaded from: classes14.dex */
public class k extends h {

    /* renamed from: b */
    public final int f229429b;

    /* renamed from: c */
    public final int f229430c;

    /* renamed from: d */
    public final /* synthetic */ l f229431d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(l lVar, int i16, int i17, long j16) {
        super(null);
        this.f229431d = lVar;
        this.f229429b = i16;
        this.f229430c = i17;
    }

    @Override // fi.h
    public void a() {
        l lVar = this.f229431d;
        try {
            lVar.f229432b.write(this.f229429b);
            hi.a.i(lVar.f229432b, this.f229430c);
            hi.a.i(lVar.f229432b, lVar.f229434d.size());
            lVar.f229432b.write(lVar.f229434d.toByteArray());
            lVar.f229434d.reset();
        } catch (Throwable th6) {
            throw new RuntimeException(th6);
        }
    }

    @Override // fi.h
    public void b(int i16, gi.b bVar) {
        l lVar = this.f229431d;
        try {
            lVar.f229434d.write(i16);
            lVar.f229434d.write(bVar.f247231a);
            if (i16 == 1) {
                hi.a.h(lVar.f229434d, lVar.f229433c);
            }
        } catch (Throwable th6) {
            throw new RuntimeException(th6);
        }
    }

    @Override // fi.h
    public void c(gi.b bVar, int i16, gi.b bVar2, gi.b bVar3, int i17, gi.a[] aVarArr, gi.a[] aVarArr2) {
        l lVar = this.f229431d;
        try {
            lVar.f229434d.write(32);
            ByteArrayOutputStream byteArrayOutputStream = lVar.f229434d;
            byteArrayOutputStream.write(bVar.f247231a);
            hi.a.i(byteArrayOutputStream, i16);
            byteArrayOutputStream.write(bVar2.f247231a);
            byteArrayOutputStream.write(bVar3.f247231a);
            hi.a.h(byteArrayOutputStream, lVar.f229433c << 2);
            hi.a.i(byteArrayOutputStream, i17);
            hi.a.k(byteArrayOutputStream, 0);
            hi.a.k(byteArrayOutputStream, aVarArr.length);
            for (gi.a aVar : aVarArr) {
                byteArrayOutputStream.write(aVar.f247229b.f247231a);
                byteArrayOutputStream.write(aVar.f247228a);
                hi.a.l(byteArrayOutputStream, aVar.f247230c);
            }
            hi.a.k(byteArrayOutputStream, aVarArr2.length);
            for (gi.a aVar2 : aVarArr2) {
                byteArrayOutputStream.write(aVar2.f247229b.f247231a);
                byteArrayOutputStream.write(aVar2.f247228a);
            }
        } catch (Throwable th6) {
            throw new RuntimeException(th6);
        }
    }

    @Override // fi.h
    public void d(int i16, gi.b bVar) {
        l lVar = this.f229431d;
        try {
            lVar.f229434d.write(254);
            hi.a.i(lVar.f229434d, i16);
            lVar.f229434d.write(bVar.f247231a);
        } catch (Throwable th6) {
            throw new RuntimeException(th6);
        }
    }

    @Override // fi.h
    public void e(gi.b bVar, int i16, gi.b bVar2, byte[] bArr) {
        l lVar = this.f229431d;
        try {
            lVar.f229434d.write(33);
            lVar.f229434d.write(bVar.f247231a);
            hi.a.i(lVar.f229434d, i16);
            lVar.f229434d.write(bVar2.f247231a);
            hi.a.i(lVar.f229434d, bArr.length);
            lVar.f229434d.write(bArr);
        } catch (Throwable th6) {
            throw new RuntimeException(th6);
        }
    }

    @Override // fi.h
    public void f(gi.b bVar, int i16, int i17) {
        l lVar = this.f229431d;
        try {
            lVar.f229434d.write(3);
            lVar.f229434d.write(bVar.f247231a);
            hi.a.i(lVar.f229434d, i16);
            hi.a.i(lVar.f229434d, i17);
        } catch (Throwable th6) {
            throw new RuntimeException(th6);
        }
    }

    @Override // fi.h
    public void g(gi.b bVar, int i16, int i17) {
        l lVar = this.f229431d;
        try {
            lVar.f229434d.write(2);
            lVar.f229434d.write(bVar.f247231a);
            hi.a.i(lVar.f229434d, i16);
            hi.a.i(lVar.f229434d, i17);
        } catch (Throwable th6) {
            throw new RuntimeException(th6);
        }
    }

    @Override // fi.h
    public void h(gi.b bVar, int i16, int i17) {
        l lVar = this.f229431d;
        try {
            lVar.f229434d.write(TPOptionalID.OPTION_ID_BEFORE_LONG_SEEK_AV_PTS_ALIGN_MAX_THRESHOLD_MS);
            lVar.f229434d.write(bVar.f247231a);
            hi.a.i(lVar.f229434d, i16);
            hi.a.i(lVar.f229434d, i17);
        } catch (Throwable th6) {
            throw new RuntimeException(th6);
        }
    }

    @Override // fi.h
    public void i(gi.b bVar, int i16) {
        l lVar = this.f229431d;
        try {
            lVar.f229434d.write(4);
            lVar.f229434d.write(bVar.f247231a);
            hi.a.i(lVar.f229434d, i16);
        } catch (Throwable th6) {
            throw new RuntimeException(th6);
        }
    }

    @Override // fi.h
    public void j(gi.b bVar, int i16, int i17, gi.b bVar2, byte[] bArr) {
        l lVar = this.f229431d;
        try {
            lVar.f229434d.write(34);
            lVar.f229434d.write(bVar.f247231a);
            hi.a.i(lVar.f229434d, i16);
            hi.a.i(lVar.f229434d, i17);
            lVar.f229434d.write(bVar2.f247231a);
            lVar.f229434d.write(bArr, 0, i17 * lVar.f229433c);
        } catch (Throwable th6) {
            throw new RuntimeException(th6);
        }
    }

    @Override // fi.h
    public void k(int i16, gi.b bVar, int i17, int i18, int i19, byte[] bArr) {
        l lVar = this.f229431d;
        try {
            lVar.f229434d.write(i16);
            lVar.f229434d.write(bVar.f247231a);
            hi.a.i(lVar.f229434d, i17);
            hi.a.i(lVar.f229434d, i18);
            lVar.f229434d.write(i19);
            gi.c cVarA = gi.c.a(i19);
            int i26 = lVar.f229433c;
            int i27 = cVarA.f247235e;
            if (i27 != 0) {
                i26 = i27;
            }
            lVar.f229434d.write(bArr, 0, i18 * i26);
        } catch (Throwable th6) {
            throw new RuntimeException(th6);
        }
    }

    @Override // fi.h
    public void l(gi.b bVar, int i16) {
        l lVar = this.f229431d;
        try {
            lVar.f229434d.write(6);
            lVar.f229434d.write(bVar.f247231a);
            hi.a.i(lVar.f229434d, i16);
        } catch (Throwable th6) {
            throw new RuntimeException(th6);
        }
    }

    @Override // fi.h
    public void m(gi.b bVar, int i16, int i17) {
        l lVar = this.f229431d;
        try {
            lVar.f229434d.write(8);
            lVar.f229434d.write(bVar.f247231a);
            hi.a.i(lVar.f229434d, i16);
            hi.a.i(lVar.f229434d, i17);
        } catch (Throwable th6) {
            throw new RuntimeException(th6);
        }
    }
}
