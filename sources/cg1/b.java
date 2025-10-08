package cg1;

import android.content.Context;
import com.tencent.mm.R;
import com.tencent.mm.plugin.messenger.foundation.u1;
import com.tencent.mm.storage.b4;
import com.tencent.mm.ui.widget.dialog.r1;
import nt0.g9;
import r53.i3;

/* loaded from: classes7.dex */
public abstract class b {
    public static final boolean a(Context context, di5.a callback) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(callback, "callback");
        if (!(qy1.d.g().i("clicfg_backup_clear_enable", 0, false, true) == 1) || !((b4) ((u1) ((i3) rg0.j1.s(i3.class))).ma()).q0()) {
            return true;
        }
        g9.a();
        r1 r1Var = new r1(context);
        r1Var.g(context.getString(R.string.a7f));
        r1Var.l(new a(callback));
        r1Var.o();
        return false;
    }
}
