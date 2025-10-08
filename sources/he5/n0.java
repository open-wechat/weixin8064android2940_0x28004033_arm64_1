package he5;

/* loaded from: classes14.dex */
public class n0 implements Comparable {

    /* renamed from: d, reason: collision with root package name */
    public final short f261011d;

    /* renamed from: e, reason: collision with root package name */
    public final boolean f261012e;

    /* renamed from: f, reason: collision with root package name */
    public int f261013f;

    /* renamed from: g, reason: collision with root package name */
    public int f261014g;

    /* renamed from: h, reason: collision with root package name */
    public int f261015h;

    public n0(int i16, boolean z16) {
        this.f261013f = 0;
        this.f261014g = -1;
        this.f261015h = 0;
        this.f261011d = (short) i16;
        this.f261012e = z16;
        if (i16 == 0) {
            this.f261014g = 0;
            this.f261013f = 1;
            this.f261015h = 112;
        } else if (i16 == 4096) {
            this.f261013f = 1;
        }
    }

    @Override // java.lang.Comparable
    public int compareTo(Object obj) {
        n0 n0Var = (n0) obj;
        int i16 = this.f261014g;
        int i17 = n0Var.f261014g;
        if (i16 == i17) {
            int i18 = i(this.f261011d);
            int i19 = i(n0Var.f261011d);
            if (i18 == i19) {
                return 0;
            }
            if (i18 < i19) {
                return -1;
            }
        } else if (i16 < i17) {
            return -1;
        }
        return 1;
    }

    public boolean h() {
        return this.f261013f > 0;
    }

    public final int i(int i16) {
        switch (i16) {
            case 0:
                return 0;
            case 1:
                return 1;
            case 2:
                return 2;
            case 3:
                return 3;
            case 4:
                return 4;
            case 5:
                return 5;
            case 6:
                return 7;
            case 7:
                return 18;
            case 8:
                return 6;
            default:
                switch (i16) {
                    case 4096:
                        return 19;
                    case 4097:
                        return 9;
                    case 4098:
                        return 12;
                    case 4099:
                        return 11;
                    default:
                        switch (i16) {
                            case 8192:
                                return 16;
                            case 8193:
                                return 15;
                            case 8194:
                                return 8;
                            case 8195:
                                return 14;
                            case 8196:
                                return 10;
                            case 8197:
                                return 17;
                            case 8198:
                                return 13;
                            default:
                                throw new IllegalArgumentException("unknown section type: " + i16);
                        }
                }
        }
    }

    public String toString() {
        return String.format("Section[type=%#x,off=%#x,size=%#x,byteCount=%#x]", Short.valueOf(this.f261011d), Integer.valueOf(this.f261014g), Integer.valueOf(this.f261013f), Integer.valueOf(this.f261015h));
    }
}
