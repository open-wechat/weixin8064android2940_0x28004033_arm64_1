package b32;

import android.content.Context;
import com.tencent.mm.R;
import com.tencent.mm.ui.widget.dialog.b4;
import com.tencent.mm.ui.widget.dialog.c4;
import pp2.xa;
import wq4.m92;
import wq4.ns0;

/* loaded from: classes.dex */
public final class m implements xa {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Context f11574d;

    public m(Context context) {
        this.f11574d = context;
    }

    @Override // pp2.xa
    public void i5(Object obj, ns0 ret) {
        m92 req = (m92) obj;
        kotlin.jvm.internal.o.g(req, "req");
        kotlin.jvm.internal.o.g(ret, "ret");
        if (ret.getInteger(1) == 0) {
            int integer = req.getInteger(0);
            Context context = this.f11574d;
            if (integer == 2) {
                int i16 = c4.f198366n;
                b4 b4Var = new b4(context);
                b4Var.f198353c = context.getString(R.string.mao);
                b4Var.b(R.raw.toast_ok);
                b4Var.c();
                return;
            }
            int i17 = c4.f198366n;
            b4 b4Var2 = new b4(context);
            b4Var2.f198353c = context.getString(R.string.ikb);
            b4Var2.b(R.raw.toast_ok);
            b4Var2.c();
        }
    }
}
