package com.tencent.mm.feature.openmsg.uic;

import android.app.Activity;
import android.content.Intent;
import android.view.View;
import com.tencent.mm.feature.exdevice.NetworkDeviceInfo;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.i8;
import java.util.ArrayList;
import java.util.Collections;
import ra1.w0;

/* loaded from: classes6.dex */
public final class c0 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ n0 f63380d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ e0 f63381e;

    public c0(n0 n0Var, e0 e0Var) {
        this.f63380d = n0Var;
        this.f63381e = e0Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        w0 w0Var;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/feature/openmsg/uic/OpenMsgDeviceUIC$DeviceConverter$onBindViewHolder$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        n0 n0Var = this.f63380d;
        n0Var.getClass();
        e0 item = this.f63381e;
        kotlin.jvm.internal.o.g(item, "item");
        m2.j("MicroMsg.OpenMsgDeviceUIC", "onDeviceClick item:" + item, null);
        r60.j jVar = n0Var.f63417g;
        NetworkDeviceInfo networkDeviceInfo = item.f63385d;
        if (jVar != null && (w0Var = jVar.f342741a) != null) {
            ((va1.f) w0Var).h(1L, networkDeviceInfo.f62743d, networkDeviceInfo.f62745f, networkDeviceInfo.f62751o ? networkDeviceInfo.f62752p : 3L);
        }
        Intent intent = new Intent();
        intent.setClassName(n0Var.getContext(), "com.tencent.mm.ui.chatting.ChattingSendDataToDeviceForOpenMsgUI");
        i8 i8Var = n0Var.f63415e;
        kotlin.jvm.internal.o.d(i8Var);
        intent.putExtra("Retr_Msg_Id", i8Var.getMsgId());
        intent.putExtra("Retr_MsgTalker", n0Var.f63416f);
        intent.putExtra("NetworkDeviceInfo", networkDeviceInfo);
        Activity context = n0Var.getContext();
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(intent);
        Collections.reverse(arrayList2);
        ie0.a.d(context, arrayList2.toArray(), "com/tencent/mm/feature/openmsg/uic/OpenMsgDeviceUIC", "onDeviceClick", "(Lcom/tencent/mm/feature/openmsg/uic/OpenMsgDeviceUIC$DeviceItem;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        context.startActivity((Intent) arrayList2.get(0));
        ie0.a.f(context, "com/tencent/mm/feature/openmsg/uic/OpenMsgDeviceUIC", "onDeviceClick", "(Lcom/tencent/mm/feature/openmsg/uic/OpenMsgDeviceUIC$DeviceItem;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        ie0.a.h(this, "com/tencent/mm/feature/openmsg/uic/OpenMsgDeviceUIC$DeviceConverter$onBindViewHolder$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
