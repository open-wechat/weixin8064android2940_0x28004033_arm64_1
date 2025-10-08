package ud2;

import android.graphics.Bitmap;
import android.graphics.Color;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.a3;
import md2.j4;

/* loaded from: classes3.dex */
public final class x1 implements d2 {

    /* renamed from: c, reason: collision with root package name */
    public static final v1 f372384c = new v1(null);

    /* renamed from: d, reason: collision with root package name */
    public static final oh5.g f372385d = oh5.h.a(q1.f372343d);

    /* renamed from: e, reason: collision with root package name */
    public static final oh5.g f372386e = oh5.h.a(r1.f372348d);

    /* renamed from: f, reason: collision with root package name */
    public static final oh5.g f372387f = oh5.h.a(s1.f372350d);

    /* renamed from: g, reason: collision with root package name */
    public static final oh5.g f372388g = oh5.h.a(p1.f372338d);

    /* renamed from: h, reason: collision with root package name */
    public static final oh5.g f372389h = oh5.h.a(u1.f372355d);

    /* renamed from: i, reason: collision with root package name */
    public static final oh5.g f372390i = oh5.h.a(o1.f372336d);

    /* renamed from: j, reason: collision with root package name */
    public static final oh5.g f372391j = oh5.h.a(t1.f372353d);

    /* renamed from: a, reason: collision with root package name */
    public final g2 f372392a;

    /* renamed from: b, reason: collision with root package name */
    public final i2 f372393b;

    public x1(g2 spanMode, i2 sizeMode) {
        kotlin.jvm.internal.o.g(spanMode, "spanMode");
        kotlin.jvm.internal.o.g(sizeMode, "sizeMode");
        this.f372392a = spanMode;
        this.f372393b = sizeMode;
    }

    @Override // ud2.d2
    public int a(Object obj) {
        ((Number) obj).intValue();
        return Color.parseColor("#FFFFFF");
    }

    @Override // ud2.d2
    public /* bridge */ /* synthetic */ int b(Object obj) {
        ((Number) obj).intValue();
        return 1;
    }

    @Override // ud2.d2
    public /* bridge */ /* synthetic */ int c(Object obj) {
        ((Number) obj).intValue();
        return 0;
    }

    @Override // ud2.d2
    public int d(Object obj) {
        return f372384c.b(((Number) obj).intValue());
    }

    @Override // ud2.d2
    public int[] e(Object obj) {
        int[] iArr;
        int iIntValue = ((Number) obj).intValue();
        int iA = s65.x.a(a3.f181960a, 16.0f);
        int iA2 = s65.x.a(a3.f181960a, 20.0f);
        int iA3 = s65.x.a(a3.f181960a, 11.0f);
        boolean z16 = 1 <= iIntValue && iIntValue < 10;
        i2 i2Var = this.f372393b;
        if (z16) {
            iArr = new int[2];
            int iOrdinal = i2Var.ordinal();
            if (iOrdinal == 1) {
                iArr[0] = (int) ((iA2 * 20.0f) / 30.0f);
                iArr[1] = iA2;
            } else if (iOrdinal != 2) {
                iArr[0] = (int) ((iA * 20.0f) / 30.0f);
                iArr[1] = iA;
            } else {
                iArr[0] = (int) ((iA3 * 20.0f) / 30.0f);
                iArr[1] = iA3;
            }
        } else {
            if (10 <= iIntValue && iIntValue < 20) {
                iArr = new int[2];
                int iOrdinal2 = i2Var.ordinal();
                if (iOrdinal2 == 1) {
                    iArr[0] = (int) ((iA2 * 25.0f) / 30.0f);
                    iArr[1] = iA2;
                } else if (iOrdinal2 != 2) {
                    iArr[0] = (int) ((iA * 25.0f) / 30.0f);
                    iArr[1] = iA;
                } else {
                    iArr[0] = (int) ((iA3 * 25.0f) / 30.0f);
                    iArr[1] = iA3;
                }
            } else {
                if ((((((20 <= iIntValue && iIntValue < 30) || (30 <= iIntValue && iIntValue < 40)) || (40 <= iIntValue && iIntValue < 50)) || (50 <= iIntValue && iIntValue < 60)) || (60 <= iIntValue && iIntValue < 70)) || (70 <= iIntValue && iIntValue <= Integer.MAX_VALUE)) {
                    iArr = new int[2];
                    int iOrdinal3 = i2Var.ordinal();
                    if (iOrdinal3 == 1) {
                        iArr[0] = iA2;
                        iArr[1] = iA2;
                    } else if (iOrdinal3 != 2) {
                        iArr[0] = iA;
                        iArr[1] = iA;
                    } else {
                        iArr[0] = iA3;
                        iArr[1] = iA3;
                    }
                } else {
                    iArr = new int[2];
                    int iOrdinal4 = i2Var.ordinal();
                    if (iOrdinal4 == 1) {
                        iArr[0] = iA2;
                        iArr[1] = iA2;
                    } else if (iOrdinal4 != 2) {
                        iArr[0] = iA;
                        iArr[1] = iA;
                    } else {
                        iArr[0] = iA3;
                        iArr[1] = iA3;
                    }
                }
            }
        }
        return iArr;
    }

    @Override // ud2.d2
    public /* bridge */ /* synthetic */ int f(Object obj) {
        return i(((Number) obj).intValue());
    }

    @Override // ud2.d2
    public y1 g(int i16) {
        int iB = j4.f304079a.B(i16);
        boolean z16 = 70 <= iB && iB < 80;
        g2 g2Var = this.f372392a;
        v1 v1Var = f372384c;
        if (z16) {
            float fH = c1.f372194a.h();
            g2 g2Var2 = g2.f372233h;
            w1 w1VarD = v1Var.d();
            return new y1(fH, g2Var == g2Var2 ? w1VarD.f372374b : w1VarD.f372376d, g2Var == g2Var2 ? v1Var.d().f372375c : v1Var.d().f372377e, g2Var == g2.f372235m ? v1Var.d().f372380h : v1Var.d().f372381i, v1Var.d().f372378f, v1Var.d().f372379g);
        }
        if (80 <= iB && iB < 90) {
            float fH2 = c1.f372194a.h();
            g2 g2Var3 = g2.f372233h;
            w1 w1VarE = v1Var.e();
            return new y1(fH2, g2Var == g2Var3 ? w1VarE.f372374b : w1VarE.f372376d, g2Var == g2Var3 ? v1Var.e().f372375c : v1Var.e().f372377e, g2Var == g2.f372235m ? v1Var.e().f372380h : v1Var.e().f372381i, v1Var.e().f372378f, v1Var.e().f372379g);
        }
        if (90 <= iB && iB < 100) {
            float fH3 = c1.f372194a.h();
            g2 g2Var4 = g2.f372233h;
            w1 w1VarF = v1Var.f();
            return new y1(fH3, g2Var == g2Var4 ? w1VarF.f372374b : w1VarF.f372376d, g2Var == g2Var4 ? v1Var.f().f372375c : v1Var.f().f372377e, g2Var == g2.f372235m ? v1Var.f().f372380h : v1Var.f().f372381i, v1Var.f().f372378f, v1Var.f().f372379g);
        }
        if (!(100 <= iB && iB <= Integer.MAX_VALUE)) {
            return null;
        }
        float fH4 = c1.f372194a.h();
        g2 g2Var5 = g2.f372233h;
        w1 w1VarC = v1Var.c();
        return new y1(fH4, g2Var == g2Var5 ? w1VarC.f372374b : w1VarC.f372376d, g2Var == g2Var5 ? v1Var.c().f372375c : v1Var.c().f372377e, g2Var == g2.f372235m ? v1Var.c().f372380h : v1Var.c().f372381i, v1Var.c().f372378f, v1Var.c().f372379g);
    }

    @Override // ud2.d2
    public z1 h(int i16) {
        int iB = j4.f304079a.B(i16);
        boolean z16 = 70 <= iB && iB < 80;
        v1 v1Var = f372384c;
        if (z16) {
            return new z1(1000, 3000, v1Var.d().f372373a, v1Var.g(), v1Var.a(), null, 0);
        }
        boolean z17 = 80 <= iB && iB < 90;
        oh5.g gVar = f372391j;
        if (z17) {
            Bitmap bitmap = v1Var.e().f372373a;
            Bitmap bitmapG = v1Var.g();
            Bitmap bitmapA = v1Var.a();
            Object value = ((oh5.n) gVar).getValue();
            kotlin.jvm.internal.o.f(value, "getValue(...)");
            return new z1(1000, 3000, bitmap, bitmapG, bitmapA, (Bitmap) value, 80);
        }
        if (90 <= iB && iB < 100) {
            Bitmap bitmap2 = v1Var.f().f372373a;
            Bitmap bitmapG2 = v1Var.g();
            Bitmap bitmapA2 = v1Var.a();
            Object value2 = ((oh5.n) gVar).getValue();
            kotlin.jvm.internal.o.f(value2, "getValue(...)");
            return new z1(1000, 3000, bitmap2, bitmapG2, bitmapA2, (Bitmap) value2, 90);
        }
        if (!(100 <= iB && iB <= Integer.MAX_VALUE)) {
            return null;
        }
        Bitmap bitmap3 = v1Var.c().f372373a;
        Bitmap bitmapG3 = v1Var.g();
        Bitmap bitmapA3 = v1Var.a();
        Object value3 = ((oh5.n) gVar).getValue();
        kotlin.jvm.internal.o.f(value3, "getValue(...)");
        return new z1(1000, 3000, bitmap3, bitmapG3, bitmapA3, (Bitmap) value3, 100);
    }

    public int i(int i16) {
        int iOrdinal = this.f372392a.ordinal();
        if (iOrdinal == 1) {
            if (1 <= i16 && i16 < 10) {
                return R.drawable.a9e;
            }
            if (10 <= i16 && i16 < 20) {
                return R.drawable.a9c;
            }
            if (20 <= i16 && i16 < 30) {
                return R.drawable.a9g;
            }
            if (30 <= i16 && i16 < 40) {
                return R.drawable.a9i;
            }
            if (40 <= i16 && i16 < 50) {
                return R.drawable.a9k;
            }
            if (50 <= i16 && i16 < 60) {
                return R.drawable.a9m;
            }
            if (60 <= i16 && i16 < 70) {
                return R.drawable.a9o;
            }
            if (70 <= i16 && i16 < 80) {
                return R.drawable.a9q;
            }
            if (80 <= i16 && i16 < 90) {
                return R.drawable.a9r;
            }
            if (90 <= i16 && i16 < 100) {
                return R.drawable.a9s;
            }
            return 100 <= i16 && i16 <= Integer.MAX_VALUE ? R.drawable.a9a : R.drawable.a9e;
        }
        if (iOrdinal != 3) {
            if (1 <= i16 && i16 < 10) {
                return R.drawable.a9d;
            }
            if (10 <= i16 && i16 < 20) {
                return R.drawable.a9b;
            }
            if (20 <= i16 && i16 < 30) {
                return R.drawable.a9f;
            }
            if (30 <= i16 && i16 < 40) {
                return R.drawable.a9h;
            }
            if (40 <= i16 && i16 < 50) {
                return R.drawable.a9j;
            }
            if (50 <= i16 && i16 < 60) {
                return R.drawable.a9l;
            }
            if (60 <= i16 && i16 < 70) {
                return R.drawable.a9n;
            }
            if (70 <= i16 && i16 < 80) {
                return R.drawable.a9p;
            }
            if (80 <= i16 && i16 < 90) {
                return R.drawable.a99;
            }
            if (90 <= i16 && i16 < 100) {
                return R.drawable.a9_;
            }
            return 100 <= i16 && i16 <= Integer.MAX_VALUE ? R.drawable.a98 : R.drawable.a9d;
        }
        if (1 <= i16 && i16 < 10) {
            return R.drawable.a9d;
        }
        if (10 <= i16 && i16 < 20) {
            return R.drawable.a9u;
        }
        if (20 <= i16 && i16 < 30) {
            return R.drawable.a9v;
        }
        if (30 <= i16 && i16 < 40) {
            return R.drawable.a9w;
        }
        if (40 <= i16 && i16 < 50) {
            return R.drawable.a9x;
        }
        if (50 <= i16 && i16 < 60) {
            return R.drawable.a9y;
        }
        if (60 <= i16 && i16 < 70) {
            return R.drawable.a9z;
        }
        if (70 <= i16 && i16 < 80) {
            return R.drawable.a_0;
        }
        if (80 <= i16 && i16 < 90) {
            return R.drawable.a_1;
        }
        if (90 <= i16 && i16 < 100) {
            return R.drawable.a_2;
        }
        return 100 <= i16 && i16 <= Integer.MAX_VALUE ? R.drawable.a9t : R.drawable.a9d;
    }

    public /* synthetic */ x1(g2 g2Var, i2 i2Var, int i16, kotlin.jvm.internal.i iVar) {
        this((i16 & 1) != 0 ? g2.f372232g : g2Var, (i16 & 2) != 0 ? i2.f372284g : i2Var);
    }
}
