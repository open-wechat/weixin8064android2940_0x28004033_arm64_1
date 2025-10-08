package tb3;

import android.content.Context;
import android.content.Intent;
import bv4.n0;
import com.tencent.mm.ui.o7;
import l44.a0;

/* loaded from: classes.dex */
public class k implements oq4.k {
    @Override // oq4.i
    public boolean b(Context context, String str, Intent intent, int i16, o7 o7Var) {
        if (!str.startsWith("nearby") || !((a0) n0.c(a0.class)).isTeenMode()) {
            return false;
        }
        ((a0) n0.c(a0.class)).b8(context);
        return true;
    }
}
