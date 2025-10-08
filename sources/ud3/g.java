package ud3;

import android.content.Context;
import com.tencent.mm.R;
import com.tencent.mm.plugin.messenger.foundation.u1;
import com.tencent.mm.plugin.order.model.MallTransactionObject;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.d3;
import com.tencent.mm.wallet_core.ui.r1;
import r53.i3;
import rg0.j1;

/* loaded from: classes10.dex */
public abstract class g {
    public static xd3.q a(Context context, MallTransactionObject mallTransactionObject) {
        xd3.q qVar = new xd3.q(context);
        if (x8.K0(mallTransactionObject.N)) {
            qVar.M = context.getString(R.string.kt5);
        } else {
            qVar.M = context.getString(R.string.kt2);
        }
        qVar.L = new e(mallTransactionObject, context);
        return qVar;
    }

    public static void b(int i16, Context context, MallTransactionObject mallTransactionObject) {
        if (i16 != 0) {
            if (i16 == 1) {
                r1.g(context, mallTransactionObject.D);
                return;
            } else {
                if (i16 != 2) {
                    return;
                }
                r1.Y(context, mallTransactionObject.N, false);
                return;
            }
        }
        j1.i();
        d3 d3VarN = ((u1) ((i3) j1.s(i3.class))).fa().n(mallTransactionObject.C, true);
        if (d3VarN == null || !d3VarN.u2()) {
            r1.c0(context, mallTransactionObject.C);
        } else {
            r1.V(context, mallTransactionObject.C);
        }
    }
}
