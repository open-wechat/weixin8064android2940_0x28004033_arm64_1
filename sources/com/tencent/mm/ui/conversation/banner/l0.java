package com.tencent.mm.ui.conversation.banner;

import android.content.Context;
import android.content.Intent;
import android.view.View;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlinx.coroutines.y0;

/* loaded from: classes7.dex */
public class l0 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ Intent f194642d;

    /* renamed from: e */
    public final /* synthetic */ m0 f194643e;

    public l0(m0 m0Var, Intent intent) {
        this.f194643e = m0Var;
        this.f194642d = intent;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/conversation/banner/OtherOnlineBanner$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        boolean zAa = wk4.o.aa();
        m0 m0Var = this.f194643e;
        if (zAa) {
            wk4.o oVar = (wk4.o) bv4.n0.c(wk4.o.class);
            Context context = (Context) m0Var.f438412g.get();
            oVar.getClass();
            kotlin.jvm.internal.o.g(context, "context");
            try {
                ArrayList arrayListN = q53.i.N();
                kotlin.jvm.internal.o.f(arrayListN, "getOnlineInfoList(...)");
                List listQ0 = ph5.n0.Q0(arrayListN);
                ArrayList arrayList2 = new ArrayList(ph5.d0.q(listQ0, 10));
                Iterator it = listQ0.iterator();
                while (it.hasNext()) {
                    arrayList2.add(((q53.k) it.next()).toByteArray());
                }
                kotlinx.coroutines.l.d(y0.b(), null, null, new wk4.k(arrayList2, context, null), 3, null);
            } catch (Exception e16) {
                vc5.g.a("MicroMsg.ExtDeviceService", "enter logged device page failed, error: " + e16.getMessage());
            }
        } else {
            oq4.l.j((Context) m0Var.f438412g.get(), "webwx", ".ui.WebWXLogoutUI", this.f194642d, null);
        }
        ie0.a.h(this, "com/tencent/mm/ui/conversation/banner/OtherOnlineBanner$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
