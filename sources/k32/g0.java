package k32;

import android.content.Context;
import android.content.res.Resources;
import com.tencent.mm.R;
import com.tencent.mm.ui.widget.dialog.b4;
import com.tencent.mm.ui.widget.dialog.c4;
import pp2.xa;
import wq4.ha2;
import wq4.ns0;

/* loaded from: classes.dex */
public final class g0 implements xa {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ di5.l f286008d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f286009e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Context f286010f;

    public g0(di5.l lVar, int i16, Context context) {
        this.f286008d = lVar;
        this.f286009e = i16;
        this.f286010f = context;
    }

    @Override // pp2.xa
    public void i5(Object obj, ns0 ret) throws Resources.NotFoundException {
        ha2 req = (ha2) obj;
        kotlin.jvm.internal.o.g(req, "req");
        kotlin.jvm.internal.o.g(ret, "ret");
        if (ret.getInteger(1) == 0) {
            this.f286008d.invoke(Integer.valueOf(this.f286009e));
            return;
        }
        Context context = this.f286010f;
        String string = context.getResources().getString(R.string.f47280mh5);
        kotlin.jvm.internal.o.f(string, "getString(...)");
        int i16 = c4.f198366n;
        b4 b4Var = new b4(context);
        b4Var.f198353c = string;
        b4Var.b(R.raw.icons_filled_info);
        b4Var.c();
    }
}
