package ud2;

import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.ui.oj;

/* loaded from: classes3.dex */
public final class t implements d2 {

    /* renamed from: a, reason: collision with root package name */
    public final g2 f372351a;

    public t(g2 spanMode, i2 sizeMode, int i16, kotlin.jvm.internal.i iVar) {
        spanMode = (i16 & 1) != 0 ? g2.f372232g : spanMode;
        sizeMode = (i16 & 2) != 0 ? i2.f372284g : sizeMode;
        kotlin.jvm.internal.o.g(spanMode, "spanMode");
        kotlin.jvm.internal.o.g(sizeMode, "sizeMode");
        this.f372351a = spanMode;
    }

    @Override // ud2.d2
    public int a(Object obj) {
        ((Number) obj).intValue();
        int iOrdinal = this.f372351a.ordinal();
        if (iOrdinal == 1) {
            return a3.f181960a.getResources().getColor(R.color.UN_BW_0_Alpha_0_5);
        }
        if (iOrdinal == 2 && !oj.C()) {
            return a3.f181960a.getResources().getColor(R.color.UN_BW_0_Alpha_0_5);
        }
        return a3.f181960a.getResources().getColor(R.color.BW_100_Alpha_0_9);
    }

    @Override // ud2.d2
    public /* bridge */ /* synthetic */ int b(Object obj) {
        ((Number) obj).intValue();
        return 0;
    }

    @Override // ud2.d2
    public int c(Object obj) {
        ((Number) obj).intValue();
        int iOrdinal = this.f372351a.ordinal();
        if (iOrdinal != 0) {
            if (iOrdinal == 1) {
                return a3.f181960a.getResources().getColor(R.color.UN_BW_0_Alpha_0_0_5);
            }
            if (iOrdinal == 2) {
                return oj.C() ? a3.f181960a.getResources().getColor(R.color.BW_100_Alpha_0_3) : a3.f181960a.getResources().getColor(R.color.BW_0_Alpha_0_0_5);
            }
            if (iOrdinal != 3) {
                throw new oh5.j();
            }
        }
        return a3.f181960a.getResources().getColor(R.color.BW_100_Alpha_0_3);
    }

    @Override // ud2.d2
    public /* bridge */ /* synthetic */ int d(Object obj) {
        ((Number) obj).intValue();
        return 0;
    }

    @Override // ud2.d2
    public int[] e(Object obj) {
        ((Number) obj).intValue();
        return new int[2];
    }

    @Override // ud2.d2
    public /* bridge */ /* synthetic */ int f(Object obj) {
        ((Number) obj).intValue();
        return 0;
    }

    @Override // ud2.d2
    public y1 g(int i16) {
        return null;
    }

    @Override // ud2.d2
    public z1 h(int i16) {
        return null;
    }
}
