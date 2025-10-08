package j42;

import android.graphics.Color;
import com.tencent.mm.ui.oj;
import kotlin.Result;
import kotlin.ResultKt;
import wq4.xs0;

/* loaded from: classes2.dex */
public abstract class q {
    public static final int a(xs0 xs0Var) {
        Object objM311constructorimpl;
        String string = xs0Var != null ? oj.C() ? xs0Var.getString(1) : xs0Var.getString(0) : null;
        if (string != null) {
            try {
                Result.Companion companion = Result.INSTANCE;
                objM311constructorimpl = Result.m311constructorimpl(Integer.valueOf(Color.parseColor(string)));
            } catch (Throwable th6) {
                Result.Companion companion2 = Result.INSTANCE;
                objM311constructorimpl = Result.m311constructorimpl(ResultKt.createFailure(th6));
            }
            Integer num = (Integer) (Result.m317isFailureimpl(objM311constructorimpl) ? null : objM311constructorimpl);
            if (num != null) {
                return num.intValue();
            }
        }
        return -1;
    }
}
