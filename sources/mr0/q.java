package mr0;

import android.content.Context;
import android.content.res.Resources;
import com.tencent.mm.ui.widget.dialog.b4;
import com.tencent.mm.ui.widget.dialog.c4;
import java.util.Arrays;

/* loaded from: classes6.dex */
public abstract class q {
    public static final void a(Context context, int i16, int... formatArgs) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(formatArgs, "formatArgs");
        int i17 = c4.f198366n;
        b4 b4Var = new b4(context);
        Resources resourcesA = js4.m.a(context);
        int length = formatArgs.length;
        Integer[] numArr = new Integer[length];
        int length2 = formatArgs.length;
        for (int i18 = 0; i18 < length2; i18++) {
            numArr[i18] = Integer.valueOf(formatArgs[i18]);
        }
        b4Var.f198353c = resourcesA.getString(i16, Arrays.copyOf(numArr, length));
        b4Var.c();
    }
}
