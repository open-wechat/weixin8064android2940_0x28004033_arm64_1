package hl5;

import com.tencent.mm.protobuf.g;
import il5.b;
import java.util.LinkedList;

/* loaded from: classes13.dex */
public class a {

    /* renamed from: a, reason: collision with root package name */
    public final b f263219a;

    /* renamed from: b, reason: collision with root package name */
    public final jl5.a f263220b;

    /* renamed from: c, reason: collision with root package name */
    public int f263221c = 0;

    public a(byte[] bArr, b bVar) {
        this.f263220b = new jl5.a(bArr, 0, bArr.length);
        this.f263219a = bVar;
    }

    public int a() throws jl5.b {
        int iF;
        jl5.a aVar = this.f263220b;
        if (aVar.f280927c == aVar.f280926b) {
            iF = 0;
            aVar.i(false);
        } else {
            iF = aVar.f();
            if (iF == 0) {
                throw new jl5.b("Protocol message contained an invalid tag (zero).");
            }
        }
        this.f263221c = iF;
        return iF >>> 3;
    }

    public void b() {
        int i16 = this.f263221c & 7;
        StringBuffer stringBuffer = new StringBuffer("FieldNumber: ");
        stringBuffer.append(this.f263221c >>> 3);
        stringBuffer.append(" - ");
        jl5.a aVar = this.f263220b;
        if (i16 == 0) {
            stringBuffer.append("varint (long, int or boolean) value: ");
            stringBuffer.append(aVar.g());
        } else if (i16 == 1) {
            stringBuffer.append("double value: ");
            stringBuffer.append(Double.toString(aVar.a()));
        } else if (i16 == 2) {
            stringBuffer.append("Length delimited (String or ByteString) value: ");
            stringBuffer.append(aVar.h());
        } else if (i16 == 5) {
            stringBuffer.append("float value: ");
            stringBuffer.append(Float.toString(aVar.b()));
        }
        this.f263219a.getClass();
    }

    public boolean c(int i16) {
        return this.f263220b.f() != 0;
    }

    public g d(int i16) throws jl5.b {
        jl5.a aVar = this.f263220b;
        int iF = aVar.f();
        int i17 = aVar.f280926b;
        int i18 = aVar.f280927c;
        if (iF >= i17 - i18 || iF <= 0) {
            return g.b(aVar.e(iF));
        }
        g gVar = new g(aVar.f280925a, i18, iF);
        aVar.f280927c += iF;
        return gVar;
    }

    public double e(int i16) {
        return this.f263220b.a();
    }

    public float f(int i16) {
        return this.f263220b.b();
    }

    public int g(int i16) {
        return this.f263220b.f();
    }

    public int h(int i16) {
        return g(i16);
    }

    public long i(int i16) {
        return this.f263220b.g();
    }

    public LinkedList j(int i16) {
        jl5.a aVar = this.f263220b;
        aVar.getClass();
        LinkedList linkedList = new LinkedList();
        int iF = aVar.f();
        try {
            byte[] bArr = new byte[iF];
            int i17 = aVar.f280927c;
            byte[] bArr2 = aVar.f280925a;
            System.arraycopy(bArr2, i17, bArr, 0, iF);
            linkedList.add(bArr);
            int i18 = aVar.f280927c + iF;
            aVar.f280927c = i18;
            if (i18 != aVar.f280926b) {
                int[] iArrC = aVar.c(i18);
                int i19 = iArrC[0];
                while ((i19 >>> 3) == i16) {
                    aVar.f280927c = iArrC[1];
                    int iF2 = aVar.f();
                    byte[] bArr3 = new byte[iF2];
                    System.arraycopy(bArr2, aVar.f280927c, bArr3, 0, iF2);
                    linkedList.add(bArr3);
                    int i26 = aVar.f280927c + iF2;
                    aVar.f280927c = i26;
                    if (i26 == aVar.f280926b) {
                        break;
                    }
                    iArrC = aVar.c(i26);
                    i19 = iArrC[0];
                }
            }
            return linkedList;
        } catch (OutOfMemoryError unused) {
            throw new OutOfMemoryError("alloc bytes:" + iF);
        }
    }

    public String k(int i16) {
        return this.f263220b.h();
    }
}
