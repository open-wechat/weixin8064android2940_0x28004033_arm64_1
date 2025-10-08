package he5;

/* loaded from: classes15.dex */
public final class d0 {

    /* renamed from: a, reason: collision with root package name */
    public final je5.a f260955a;

    /* renamed from: b, reason: collision with root package name */
    public int f260956b;

    /* renamed from: c, reason: collision with root package name */
    public int f260957c;

    /* renamed from: d, reason: collision with root package name */
    public int f260958d;

    public d0(je5.a aVar, int i16) {
        this.f260955a = aVar;
        this.f260956b = i16;
    }

    public final void a(int i16) {
        if (b() != i16) {
            throw new IllegalStateException(String.format("Expected %x but was %x", Integer.valueOf(i16), Integer.valueOf(b())));
        }
    }

    public int b() {
        if (this.f260956b == -1) {
            int i16 = this.f260955a.readByte() & 255;
            this.f260956b = i16 & 31;
            this.f260958d = (i16 & 224) >> 5;
        }
        return this.f260956b;
    }

    public int c() {
        a(28);
        this.f260956b = -1;
        return f0.b(this.f260955a);
    }

    public double d() {
        a(17);
        this.f260956b = -1;
        long j16 = 0;
        for (int i16 = this.f260958d; i16 >= 0; i16--) {
            j16 = (j16 >>> 8) | ((this.f260955a.readByte() & 255) << 56);
        }
        return Double.longBitsToDouble(j16);
    }

    public long e() {
        a(6);
        this.f260956b = -1;
        int i16 = this.f260958d;
        long j16 = 0;
        for (int i17 = i16; i17 >= 0; i17--) {
            j16 = (j16 >>> 8) | ((this.f260955a.readByte() & 255) << 56);
        }
        return j16 >> ((7 - i16) * 8);
    }

    public void f() {
        int iB = b();
        int i16 = 0;
        je5.a aVar = this.f260955a;
        if (iB == 0) {
            a(0);
            this.f260956b = -1;
            c0.a(aVar, this.f260958d);
            return;
        }
        if (iB == 6) {
            e();
            return;
        }
        if (iB == 2) {
            a(2);
            this.f260956b = -1;
            c0.a(aVar, this.f260958d);
            return;
        }
        if (iB == 3) {
            a(3);
            this.f260956b = -1;
            c0.b(aVar, this.f260958d, false);
            return;
        }
        if (iB == 4) {
            a(4);
            this.f260956b = -1;
            c0.a(aVar, this.f260958d);
            return;
        }
        if (iB == 16) {
            a(16);
            this.f260956b = -1;
            Float.intBitsToFloat(c0.b(aVar, this.f260958d, true));
            return;
        }
        if (iB == 17) {
            d();
            return;
        }
        switch (iB) {
            case 21:
                a(21);
                this.f260956b = -1;
                c0.b(aVar, this.f260958d, false);
                return;
            case 22:
                a(22);
                this.f260956b = -1;
                c0.b(aVar, this.f260958d, false);
                return;
            case 23:
                a(23);
                this.f260956b = -1;
                c0.b(aVar, this.f260958d, false);
                return;
            case 24:
                a(24);
                this.f260956b = -1;
                c0.b(aVar, this.f260958d, false);
                return;
            case 25:
                a(25);
                this.f260956b = -1;
                c0.b(aVar, this.f260958d, false);
                return;
            case 26:
                a(26);
                this.f260956b = -1;
                c0.b(aVar, this.f260958d, false);
                return;
            case 27:
                a(27);
                this.f260956b = -1;
                c0.b(aVar, this.f260958d, false);
                return;
            case 28:
                a(28);
                this.f260956b = -1;
                int iB2 = f0.b(aVar);
                while (i16 < iB2) {
                    f();
                    i16++;
                }
                return;
            case 29:
                a(29);
                this.f260956b = -1;
                this.f260957c = f0.b(aVar);
                int iB3 = f0.b(aVar);
                while (i16 < iB3) {
                    f0.b(aVar);
                    f();
                    i16++;
                }
                return;
            case 30:
                a(30);
                this.f260956b = -1;
                return;
            case 31:
                a(31);
                this.f260956b = -1;
                return;
            default:
                throw new z("Unexpected type: " + Integer.toHexString(this.f260956b));
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public d0(b0 b0Var, int i16) {
        this(new a0(b0Var), i16);
        b0Var.getClass();
    }
}
