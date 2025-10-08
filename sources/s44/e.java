package s44;

import android.content.Context;
import android.view.View;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.pg;
import com.tencent.mm.ui.qg;

/* loaded from: classes9.dex */
public abstract class e {

    /* renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int f351816a = 0;

    static {
        new a();
    }

    public static int[] a(Context context) {
        pg pgVarA = qg.a(context);
        int i16 = pgVarA.f196354a;
        int i17 = (int) (i16 * 1.7777778f);
        int[] iArr = new int[2];
        int i18 = pgVarA.f196355b;
        if (i17 <= i18) {
            iArr[0] = i16;
            iArr[1] = i17;
        } else {
            iArr[0] = i16;
            iArr[1] = i18;
        }
        return iArr;
    }

    public static int b(Context context, View view) {
        int i16 = a(context)[1];
        int height = (int) (r4[1] / 1.7777778f);
        a(context)[1] = height;
        if (view != null) {
            height = view.getHeight();
            view.getMeasuredHeight();
        }
        return i16 - height;
    }

    public static boolean c(Context context) {
        pg pgVarA = qg.a(context);
        return ((float) pgVarA.f196355b) / ((float) pgVarA.f196354a) > 0.8f;
    }

    public static boolean d(String str) {
        if (x8.K0(str)) {
            return false;
        }
        return str.equals("5") || str.equals("14");
    }
}
