package com.tencent.mm.pluginsdk.ui.tools;

import android.content.Context;
import android.content.Intent;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes6.dex */
public final class p5 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ w5 f181384d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p5(w5 w5Var) {
        super(0);
        this.f181384d = w5Var;
    }

    @Override // di5.a
    public Object invoke() {
        Intent className = new Intent().setClassName(com.tencent.mm.sdk.platformtools.a3.f181960a, "com.tencent.mm.ui.chatting.ChattingSendDataToDeviceUI");
        kotlin.jvm.internal.o.f(className, "setClassName(...)");
        w5 w5Var = this.f181384d;
        className.putExtra("Retr_Msg_Id", w5Var.f181485b.f181361j);
        className.putExtra("Retr_MsgTalker", w5Var.f181485b.f181362k);
        className.addFlags(268435456);
        Context context = com.tencent.mm.sdk.platformtools.a3.f181960a;
        ArrayList arrayList = new ArrayList();
        arrayList.add(className);
        Collections.reverse(arrayList);
        ie0.a.d(context, arrayList.toArray(), "com/tencent/mm/pluginsdk/ui/tools/QBFileMenuBottomSheetHelper$dealMenuClick$5", "invoke", "()V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        context.startActivity((Intent) arrayList.get(0));
        ie0.a.f(context, "com/tencent/mm/pluginsdk/ui/tools/QBFileMenuBottomSheetHelper$dealMenuClick$5", "invoke", "()V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        return oh5.f0.f319900a;
    }
}
