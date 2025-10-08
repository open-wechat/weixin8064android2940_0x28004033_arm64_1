package com.tencent.mm.feature.openmsg.uic;

import android.app.Activity;
import android.content.Intent;
import android.view.View;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.i8;
import java.util.ArrayList;
import java.util.Collections;
import rd5.t0;
import rd5.u0;

/* loaded from: classes3.dex */
public final class h0 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ n0 f63392d;

    public h0(n0 n0Var) {
        this.f63392d = n0Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/feature/openmsg/uic/OpenMsgDeviceUIC$MoreConverter$onBindViewHolder$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        n0 n0Var = this.f63392d;
        n0Var.getClass();
        m2.j("MicroMsg.OpenMsgDeviceUIC", "onMoreClick", null);
        Intent intent = new Intent();
        intent.setClassName(n0Var.getContext(), "com.tencent.mm.ui.chatting.ChattingSendDataToDeviceUI");
        i8 i8Var = n0Var.f63415e;
        kotlin.jvm.internal.o.d(i8Var);
        intent.putExtra("Retr_Msg_Id", i8Var.getMsgId());
        intent.putExtra("Retr_MsgTalker", n0Var.f63416f);
        Activity context = n0Var.getContext();
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(intent);
        Collections.reverse(arrayList2);
        ie0.a.d(context, arrayList2.toArray(), "com/tencent/mm/feature/openmsg/uic/OpenMsgDeviceUIC", "onMoreClick", "()V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        context.startActivity((Intent) arrayList2.get(0));
        ie0.a.f(context, "com/tencent/mm/feature/openmsg/uic/OpenMsgDeviceUIC", "onMoreClick", "()V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        u0 u0Var = t0.f344539d;
        k0 k0Var = new k0(n0Var);
        t0 t0Var = (t0) u0Var;
        t0Var.getClass();
        t0Var.z(k0Var, 200L, false);
        ie0.a.h(this, "com/tencent/mm/feature/openmsg/uic/OpenMsgDeviceUIC$MoreConverter$onBindViewHolder$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
