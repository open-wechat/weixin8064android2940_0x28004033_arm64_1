package ud2;

import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.ui.oj;

/* loaded from: classes3.dex */
public class e implements d2 {

    /* renamed from: a, reason: collision with root package name */
    public final g2 f372221a;

    /* renamed from: b, reason: collision with root package name */
    public final i2 f372222b;

    static {
        new d(null);
    }

    public e(g2 spanMode, i2 sizeMode) {
        kotlin.jvm.internal.o.g(spanMode, "spanMode");
        kotlin.jvm.internal.o.g(sizeMode, "sizeMode");
        this.f372221a = spanMode;
        this.f372222b = sizeMode;
    }

    @Override // ud2.d2
    public int a(Object obj) {
        ((Number) obj).intValue();
        return a3.f181960a.getResources().getColor(R.color.f36366ab0);
    }

    @Override // ud2.d2
    public /* bridge */ /* synthetic */ int b(Object obj) {
        ((Number) obj).intValue();
        return 0;
    }

    @Override // ud2.d2
    public /* bridge */ /* synthetic */ int c(Object obj) {
        return i(((Number) obj).intValue());
    }

    @Override // ud2.d2
    public /* bridge */ /* synthetic */ int d(Object obj) {
        return k(((Number) obj).intValue());
    }

    @Override // ud2.d2
    public /* bridge */ /* synthetic */ int[] e(Object obj) {
        return l(((Number) obj).intValue());
    }

    @Override // ud2.d2
    public /* bridge */ /* synthetic */ int f(Object obj) {
        return j(((Number) obj).intValue());
    }

    @Override // ud2.d2
    public y1 g(int i16) {
        return null;
    }

    @Override // ud2.d2
    public z1 h(int i16) {
        return null;
    }

    public int i(int i16) {
        g2 g2Var = g2.f372234i;
        g2 g2Var2 = this.f372221a;
        return g2Var2 == g2Var ? oj.C() ? a3.f181960a.getResources().getColor(R.color.BW_100_Alpha_0_3) : a3.f181960a.getResources().getColor(R.color.BW_0_Alpha_0_0_5) : (g2Var2 == g2.f372232g || g2Var2 == g2.f372235m) ? a3.f181960a.getResources().getColor(R.color.BW_100_Alpha_0_3) : a3.f181960a.getResources().getColor(R.color.BW_0_Alpha_0_0_5);
    }

    public int j(int i16) {
        return 0;
    }

    public int k(int i16) {
        if (1 <= i16 && i16 < 7) {
            return R.drawable.c4e;
        }
        if (7 <= i16 && i16 < 13) {
            return R.drawable.c4f;
        }
        if (!(13 <= i16 && i16 < 18)) {
            if (!(18 <= i16 && i16 <= Integer.MAX_VALUE)) {
                return 0;
            }
        }
        return R.drawable.c4g;
    }

    public int[] l(int i16) {
        c1 c1Var = c1.f372194a;
        int iG = c1Var.g();
        int iIntValue = ((Number) ((oh5.n) c1.f372216w).getValue()).intValue();
        int iE = c1Var.e();
        int iOrdinal = this.f372222b.ordinal();
        return iOrdinal != 0 ? iOrdinal != 2 ? new int[]{iIntValue, iIntValue} : new int[]{iE, iE} : new int[]{iG, iG};
    }
}
