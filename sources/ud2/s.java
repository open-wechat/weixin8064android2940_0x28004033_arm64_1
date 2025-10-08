package ud2;

import android.graphics.Color;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.a3;

/* loaded from: classes3.dex */
public final class s implements d2 {
    public s(g2 spanMode, i2 sizeMode, int i16, kotlin.jvm.internal.i iVar) {
        spanMode = (i16 & 1) != 0 ? g2.f372232g : spanMode;
        sizeMode = (i16 & 2) != 0 ? i2.f372284g : sizeMode;
        kotlin.jvm.internal.o.g(spanMode, "spanMode");
        kotlin.jvm.internal.o.g(sizeMode, "sizeMode");
    }

    @Override // ud2.d2
    public int a(Object obj) {
        ((Number) obj).intValue();
        return a3.f181960a.getResources().getColor(R.color.BW_100_Alpha_0_9);
    }

    @Override // ud2.d2
    public /* bridge */ /* synthetic */ int b(Object obj) {
        ((Number) obj).intValue();
        return 1;
    }

    @Override // ud2.d2
    public int c(Object obj) {
        ((Number) obj).intValue();
        return Color.parseColor("#99FA6146");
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
