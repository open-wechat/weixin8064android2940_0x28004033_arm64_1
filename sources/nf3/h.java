package nf3;

import android.content.Context;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.x8;
import wq4.gi0;

/* loaded from: classes13.dex */
public abstract class h {
    public static String a(Context context, gi0 gi0Var) {
        if (gi0Var.f399943e <= 0) {
            return context.getString(R.string.gsf);
        }
        return gi0Var.f399942d + " " + b(gi0Var.f399943e, gi0Var.f399944f);
    }

    public static String b(double d16, String str) {
        return ("CNY".equals(str) || "1".equals(str) || x8.K0(str)) ? String.format("\u00a5%.2f", Double.valueOf(d16 / 100.0d)) : String.format("%s%.2f", str, Double.valueOf(d16 / 100.0d));
    }

    public static String c(int i16, int i17, String str) {
        return i16 == i17 ? b(i16, str) : String.format("%s~%s", b(i17, str), b(i16, str));
    }
}
