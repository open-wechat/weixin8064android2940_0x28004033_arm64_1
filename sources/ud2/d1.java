package ud2;

import android.graphics.drawable.Drawable;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.ui.oj;

/* loaded from: classes3.dex */
public final class d1 extends e {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d1(g2 spanMode, i2 sizeMode) {
        super(spanMode, sizeMode);
        kotlin.jvm.internal.o.g(spanMode, "spanMode");
        kotlin.jvm.internal.o.g(sizeMode, "sizeMode");
    }

    @Override // ud2.e, ud2.d2
    public /* bridge */ /* synthetic */ int c(Object obj) {
        ((Number) obj).intValue();
        return 0;
    }

    @Override // ud2.e, ud2.d2
    public /* bridge */ /* synthetic */ int d(Object obj) {
        return k(((Number) obj).intValue());
    }

    @Override // ud2.e, ud2.d2
    public /* bridge */ /* synthetic */ int[] e(Object obj) {
        return l(((Number) obj).intValue());
    }

    @Override // ud2.e, ud2.d2
    public /* bridge */ /* synthetic */ int f(Object obj) {
        return j(((Number) obj).intValue());
    }

    @Override // ud2.e
    public int i(int i16) {
        return 0;
    }

    @Override // ud2.e
    public int j(int i16) {
        if (this.f372221a == g2.f372234i && !oj.C()) {
            if (1 <= i16 && i16 < 7) {
                return R.drawable.cou;
            }
            if (7 <= i16 && i16 < 13) {
                return R.drawable.cow;
            }
            if (!(13 <= i16 && i16 < 18)) {
                if (!(18 <= i16 && i16 <= Integer.MAX_VALUE)) {
                    return 0;
                }
            }
            return R.drawable.cos;
        }
        return m(i16);
    }

    @Override // ud2.e
    public int k(int i16) {
        if (1 <= i16 && i16 < 7) {
            return R.drawable.cpt;
        }
        if (7 <= i16 && i16 < 13) {
            return R.drawable.cpu;
        }
        if (!(13 <= i16 && i16 < 18)) {
            if (!(18 <= i16 && i16 <= Integer.MAX_VALUE)) {
                return 0;
            }
        }
        return R.drawable.cpq;
    }

    @Override // ud2.e
    public int[] l(int i16) {
        int[] iArrL = super.l(i16);
        Drawable drawable = a3.f181960a.getDrawable(k(i16));
        if (drawable != null && drawable.getIntrinsicWidth() > 0 && drawable.getIntrinsicHeight() > 0) {
            iArrL[0] = (int) (iArrL[0] * (drawable.getIntrinsicWidth() / drawable.getIntrinsicHeight()));
        }
        return iArrL;
    }

    public final int m(int i16) {
        if (1 <= i16 && i16 < 7) {
            return R.drawable.cot;
        }
        if (7 <= i16 && i16 < 13) {
            return R.drawable.cov;
        }
        if (!(13 <= i16 && i16 < 18)) {
            if (!(18 <= i16 && i16 <= Integer.MAX_VALUE)) {
                return 0;
            }
        }
        return R.drawable.cor;
    }
}
