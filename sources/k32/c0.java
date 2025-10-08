package k32;

import android.content.Context;
import android.content.res.Resources;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.ui.widget.dialog.b4;
import com.tencent.mm.ui.widget.dialog.c4;
import pp2.xa;
import sf2.j5;
import wq4.ca2;
import wq4.ns0;

/* loaded from: classes2.dex */
public final class c0 implements xa {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ j5 f285989d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f285990e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Context f285991f;

    public c0(j5 j5Var, boolean z16, Context context) {
        this.f285989d = j5Var;
        this.f285990e = z16;
        this.f285991f = context;
    }

    @Override // pp2.xa
    public void i5(Object obj, ns0 ret) throws Resources.NotFoundException {
        ca2 req = (ca2) obj;
        kotlin.jvm.internal.o.g(req, "req");
        kotlin.jvm.internal.o.g(ret, "ret");
        int integer = ret.getInteger(1);
        Context context = this.f285991f;
        if (integer != 0) {
            String string = context.getResources().getString(R.string.f47280mh5);
            kotlin.jvm.internal.o.f(string, "getString(...)");
            int i16 = c4.f198366n;
            b4 b4Var = new b4(context);
            b4Var.f198353c = string;
            b4Var.b(R.raw.icons_filled_info);
            b4Var.c();
            return;
        }
        FinderItem feedObject = ((BaseFinderFeed) this.f285989d).getFeedObject();
        boolean z16 = this.f285990e;
        feedObject.setDisableHelpPromotion(z16);
        String string2 = z16 ? context.getResources().getString(R.string.f49065jo0) : context.getResources().getString(R.string.jnq);
        kotlin.jvm.internal.o.d(string2);
        int i17 = c4.f198366n;
        b4 b4Var2 = new b4(context);
        b4Var2.f198353c = string2;
        b4Var2.b(R.raw.check_mark_regular);
        b4Var2.c();
    }
}
