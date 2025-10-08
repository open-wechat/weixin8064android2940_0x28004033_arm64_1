package y62;

import android.content.Context;
import android.view.View;
import java.io.IOException;
import java.util.ArrayList;
import wq4.la0;
import wq4.v12;

/* loaded from: classes3.dex */
public final class rx implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ sx f431660d;

    public rx(sx sxVar) {
        this.f431660d = sxVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws IOException {
        la0 la0Var;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/controller/ShopVIPController$setupClick$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        sx sxVar = this.f431660d;
        v12 v12Var = (v12) ((zd2.c6) sxVar.business(zd2.c6.class)).f443649l1.getValue();
        if (v12Var != null && (la0Var = (la0) v12Var.getCustom(1)) != null) {
            uk2.b2 b2Var = uk2.b2.f373613a;
            Context contextB3 = sxVar.B3();
            byte[] bArrR0 = com.tencent.mm.sdk.platformtools.x8.r0();
            kotlin.jvm.internal.o.f(bArrR0, "getUuidRandom(...)");
            ((com.tencent.mm.plugin.appbrand.launching.oc) ((com.tencent.mm.plugin.appbrand.service.b5) bv4.n0.c(com.tencent.mm.plugin.appbrand.service.b5.class))).Ia(sxVar.B3(), b2Var.d(contextB3, la0Var, 1177, bArrR0, "", sxVar.getStore().getLiveRoomData()));
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/controller/ShopVIPController$setupClick$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
