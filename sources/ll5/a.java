package ll5;

import com.tencent.mapsdk.internal.rv;
import com.tencent.mm.protobuf.f;
import com.tencent.mm.protobuf.g;
import java.util.LinkedList;

/* loaded from: classes4.dex */
public class a {

    /* renamed from: a */
    public final kl5.a f298714a;

    public a(byte[] bArr) {
        this.f298714a = new kl5.a(bArr, 0, bArr.length);
    }

    public void a(int i16, boolean z16) {
        kl5.a aVar = this.f298714a;
        aVar.h(i16, 0);
        if (z16) {
            aVar.d(1);
        } else {
            aVar.d(0);
        }
    }

    public void b(int i16, g gVar) {
        kl5.a aVar = this.f298714a;
        if (gVar == null) {
            aVar.getClass();
            return;
        }
        aVar.h(i16, 2);
        byte[] bArrG = gVar.g();
        aVar.f(bArrG.length);
        aVar.e(bArrG);
    }

    public void c(int i16, double d16) {
        kl5.a aVar = this.f298714a;
        aVar.h(i16, 1);
        long jDoubleToLongBits = Double.doubleToLongBits(d16);
        aVar.d(((int) jDoubleToLongBits) & 255);
        aVar.d(((int) (jDoubleToLongBits >> 8)) & 255);
        aVar.d(((int) (jDoubleToLongBits >> 16)) & 255);
        aVar.d(((int) (jDoubleToLongBits >> 24)) & 255);
        aVar.d(((int) (jDoubleToLongBits >> 32)) & 255);
        aVar.d(((int) (jDoubleToLongBits >> 40)) & 255);
        aVar.d(((int) (jDoubleToLongBits >> 48)) & 255);
        aVar.d(((int) (jDoubleToLongBits >> 56)) & 255);
    }

    public void d(int i16, float f16) {
        kl5.a aVar = this.f298714a;
        aVar.h(i16, 5);
        int iFloatToIntBits = Float.floatToIntBits(f16);
        aVar.d(iFloatToIntBits & 255);
        aVar.d((iFloatToIntBits >> 8) & 255);
        aVar.d((iFloatToIntBits >> 16) & 255);
        aVar.d((iFloatToIntBits >> 24) & 255);
    }

    public void e(int i16, int i17) {
        kl5.a aVar = this.f298714a;
        aVar.h(i16, 0);
        if (i17 >= 0) {
            aVar.f(i17);
        } else {
            aVar.g(i17);
        }
    }

    public void f(int i16, int i17) {
        e(i16, i17);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public void g(int i16, int i17, LinkedList linkedList) {
        if (linkedList != null) {
            int i18 = 0;
            switch (i17) {
                case 1:
                    while (i18 < linkedList.size()) {
                        j(i16, (String) linkedList.get(i18));
                        i18++;
                    }
                    return;
                case 2:
                    while (i18 < linkedList.size()) {
                        e(i16, ((Integer) linkedList.get(i18)).intValue());
                        i18++;
                    }
                    return;
                case 3:
                    while (i18 < linkedList.size()) {
                        h(i16, ((Long) linkedList.get(i18)).longValue());
                        i18++;
                    }
                    return;
                case 4:
                    while (i18 < linkedList.size()) {
                        c(i16, ((Double) linkedList.get(i18)).doubleValue());
                        i18++;
                    }
                    return;
                case 5:
                    while (i18 < linkedList.size()) {
                        d(i16, ((Float) linkedList.get(i18)).floatValue());
                        i18++;
                    }
                    return;
                case 6:
                    while (i18 < linkedList.size()) {
                        b(i16, (g) linkedList.get(i18));
                        i18++;
                    }
                    return;
                case 7:
                    while (i18 < linkedList.size()) {
                        a(i16, ((Boolean) linkedList.get(i18)).booleanValue());
                        i18++;
                    }
                    return;
                case 8:
                    while (i18 < linkedList.size()) {
                        f fVar = (f) linkedList.get(i18);
                        i(i16, fVar.computeSize());
                        fVar.writeFields(this);
                        i18++;
                    }
                    return;
                default:
                    throw new IllegalArgumentException("The data type was not found, the id used was " + i17);
            }
        }
    }

    public void h(int i16, long j16) {
        kl5.a aVar = this.f298714a;
        aVar.h(i16, 0);
        aVar.g(j16);
    }

    public void i(int i16, int i17) {
        kl5.a aVar = this.f298714a;
        aVar.h(i16, 2);
        aVar.f(i17);
    }

    public void j(int i16, String str) {
        kl5.a aVar = this.f298714a;
        if (str == null) {
            aVar.getClass();
            return;
        }
        aVar.h(i16, 2);
        byte[] bytes = str.getBytes(rv.f32703b);
        aVar.f(bytes.length);
        aVar.e(bytes);
    }

    public void k(int i16, int i17, LinkedList linkedList) {
        if (linkedList != null) {
            int i18 = 0;
            kl5.a aVar = this.f298714a;
            if (i17 == 2) {
                if (linkedList.size() > 0) {
                    aVar.h(i16, 2);
                    aVar.f(gl5.a.l(i17, linkedList));
                    while (i18 < linkedList.size()) {
                        aVar.f(((Integer) linkedList.get(i18)).intValue());
                        i18++;
                    }
                    return;
                }
                return;
            }
            if (i17 != 3) {
                throw new IllegalArgumentException("The data type was not found, the id used was " + i17);
            }
            if (linkedList.size() > 0) {
                aVar.h(i16, 2);
                aVar.f(gl5.a.l(i17, linkedList));
                while (i18 < linkedList.size()) {
                    aVar.g(((Long) linkedList.get(i18)).longValue());
                    i18++;
                }
            }
        }
    }
}
