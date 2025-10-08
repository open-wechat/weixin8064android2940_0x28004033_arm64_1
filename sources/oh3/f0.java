package oh3;

import android.content.Context;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.i8;
import com.tencent.tav.coremedia.TimeUtil;
import java.text.SimpleDateFormat;
import wq4.b4;
import wq4.oh5;

/* loaded from: classes7.dex */
public abstract class f0 {

    /* renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int f319679a = 0;

    static {
        new SimpleDateFormat(TimeUtil.YYYY2MM2DD_HH1MM1SS);
    }

    /* JADX WARN: Removed duplicated region for block: B:129:0x0285  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x02ab  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x02af  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x02b3 A[FALL_THROUGH] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static boolean a(android.content.Context r9, com.tencent.mm.storage.i8 r10, boolean r11, wq4.b4 r12) {
        /*
            Method dump skipped, instructions count: 908
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: oh3.f0.a(android.content.Context, com.tencent.mm.storage.i8, boolean, wq4.b4):boolean");
    }

    public static boolean b(i8 i8Var, b4 b4Var) {
        oh5 oh5Var = new oh5();
        String strJ = i8Var.j();
        boolean z16 = x8.f182599a;
        if (strJ == null) {
            strJ = "";
        }
        oh5Var.f406577d = strJ;
        oh5Var.f406578e = true;
        b4Var.f395287h = oh5Var;
        return true;
    }

    public static boolean c(Context context, b4 b4Var, int i16) {
        String string = i16 == 1 ? context.getString(R.string.f46353tf) : i16 == 2 ? context.getString(R.string.f46483x6) : i16 == 3 ? context.getString(R.string.f46536ym) : null;
        b4Var.f395286g = 1;
        oh5 oh5Var = new oh5();
        oh5Var.f406577d = string;
        oh5Var.f406578e = true;
        b4Var.f395287h = oh5Var;
        return true;
    }

    public static void d(String str, b4 b4Var) {
        b4Var.f395286g = 1;
        oh5 oh5Var = new oh5();
        oh5Var.f406577d = str;
        oh5Var.f406578e = true;
        b4Var.f395287h = oh5Var;
    }
}
