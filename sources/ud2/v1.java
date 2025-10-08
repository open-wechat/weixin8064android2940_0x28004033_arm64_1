package ud2;

import android.graphics.Bitmap;
import com.tencent.mm.R;
import md2.j4;

/* loaded from: classes3.dex */
public final class v1 {
    public v1(kotlin.jvm.internal.i iVar) {
    }

    public final Bitmap a() {
        Object value = ((oh5.n) x1.f372390i).getValue();
        kotlin.jvm.internal.o.f(value, "getValue(...)");
        return (Bitmap) value;
    }

    public final int b(int i16) {
        int iB = j4.f304079a.B(i16);
        boolean z16 = false;
        if (1 <= iB && iB < 10) {
            return R.raw.live_user_level_1_9;
        }
        if (10 <= iB && iB < 20) {
            return R.raw.live_user_level_10_19;
        }
        if (20 <= iB && iB < 30) {
            return R.raw.live_user_level_20_29;
        }
        if (30 <= iB && iB < 40) {
            return R.raw.live_user_level_30_39;
        }
        if (40 <= iB && iB < 50) {
            return R.raw.live_user_level_40_49;
        }
        if (50 <= iB && iB < 60) {
            return R.raw.live_user_level_50_59;
        }
        if (60 <= iB && iB < 70) {
            return R.raw.live_user_level_60_69;
        }
        if (70 <= iB && iB < 80) {
            return R.raw.live_user_level_70_79;
        }
        if (80 <= iB && iB < 90) {
            return R.raw.live_user_level_80_89;
        }
        if (90 <= iB && iB < 100) {
            return R.raw.live_user_level_90_99;
        }
        if (100 <= iB && iB <= Integer.MAX_VALUE) {
            z16 = true;
        }
        return z16 ? R.raw.live_user_level_100_109 : R.raw.live_user_level_1_9;
    }

    public final w1 c() {
        return (w1) ((oh5.n) x1.f372388g).getValue();
    }

    public final w1 d() {
        return (w1) ((oh5.n) x1.f372385d).getValue();
    }

    public final w1 e() {
        return (w1) ((oh5.n) x1.f372386e).getValue();
    }

    public final w1 f() {
        return (w1) ((oh5.n) x1.f372387f).getValue();
    }

    public final Bitmap g() {
        Object value = ((oh5.n) x1.f372389h).getValue();
        kotlin.jvm.internal.o.f(value, "getValue(...)");
        return (Bitmap) value;
    }
}
