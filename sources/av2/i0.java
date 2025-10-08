package av2;

import android.content.Context;
import android.content.Intent;
import com.tencent.mm.ui.o7;

/* loaded from: classes.dex */
public class i0 implements oq4.k {
    @Override // oq4.i
    public boolean b(Context context, String str, Intent intent, int i16, o7 o7Var) {
        if ((!str.startsWith("game") && !str.startsWith("gamelife")) || !((l44.a0) bv4.n0.c(l44.a0.class)).isTeenMode()) {
            return false;
        }
        ((l44.a0) bv4.n0.c(l44.a0.class)).b8(context);
        return true;
    }
}
