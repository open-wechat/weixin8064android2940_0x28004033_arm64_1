package com.tencent.mm.ui.chatting.component;

import android.content.Context;
import android.content.Intent;
import android.view.View;
import com.tencent.mm.plugin.appbrand.ui.AppBrandProfileUI;
import com.tencent.mm.plugin.profile.ui.ContactInfoUI;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes7.dex */
public class o6 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f187885d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Context f187886e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ l6 f187887f;

    public o6(l6 l6Var, boolean z16, Context context) {
        this.f187887f = l6Var;
        this.f187885d = z16;
        this.f187886e = context;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/chatting/component/ChattingServiceNotifyComponent$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        boolean z16 = this.f187885d;
        l6 l6Var = this.f187887f;
        if (z16) {
            Context context = this.f187886e;
            l6Var.getClass();
            com.tencent.mm.plugin.appbrand.service.e5 e5Var = (com.tencent.mm.plugin.appbrand.service.e5) bv4.n0.c(com.tencent.mm.plugin.appbrand.service.e5.class);
            String str = l6Var.f187714e;
            ((com.tencent.mm.plugin.appbrand.app.n2) e5Var).getClass();
            AppBrandProfileUI.M6(context, str, 5, null, true, null, null, null);
        } else {
            Context context2 = this.f187886e;
            l6Var.getClass();
            Intent intent = new Intent();
            intent.setClass(context2, ContactInfoUI.class);
            intent.putExtra("Contact_User", l6Var.f187714e);
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(intent);
            Collections.reverse(arrayList2);
            ie0.a.d(context2, arrayList2.toArray(), "com/tencent/mm/ui/chatting/component/ChattingServiceNotifyComponent", "startContactUIActivity", "(Landroid/content/Context;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            context2.startActivity((Intent) arrayList2.get(0));
            ie0.a.f(context2, "com/tencent/mm/ui/chatting/component/ChattingServiceNotifyComponent", "startContactUIActivity", "(Landroid/content/Context;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        }
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(21825, 6, l6Var.f187714e, Long.valueOf(com.tencent.mm.sdk.platformtools.x8.i1()), null, null, 0, 0, 0, Integer.valueOf(com.tencent.mm.ui.chatting.viewitems.pi.c(l6Var.f187714e)), pz4.o0.f332003b);
        ie0.a.h(this, "com/tencent/mm/ui/chatting/component/ChattingServiceNotifyComponent$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
