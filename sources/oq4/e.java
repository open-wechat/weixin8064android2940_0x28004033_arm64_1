package oq4;

import android.content.Context;
import android.content.Intent;
import com.tencent.mm.ui.o7;
import java.util.Iterator;
import zq.q;

/* loaded from: classes8.dex */
public class e implements i {
    @Override // oq4.i
    public boolean b(Context context, String str, Intent intent, int i16, o7 o7Var) {
        Iterator it = ((zq.c) zq.g.f(k.class)).all().iterator();
        while (it.hasNext()) {
            if (((k) ((q) it.next()).get()).b(context, str, intent, i16, o7Var)) {
                return true;
            }
        }
        return false;
    }
}
