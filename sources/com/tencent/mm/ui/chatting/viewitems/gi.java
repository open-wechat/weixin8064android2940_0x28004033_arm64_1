package com.tencent.mm.ui.chatting.viewitems;

import android.view.View;
import com.tencent.mm.protocal.protobuf.FinderObject;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public class gi implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ rn0.o0 f191102d;

    /* renamed from: e */
    public final /* synthetic */ rn0.p0 f191103e;

    /* renamed from: f */
    public final /* synthetic */ nx4.c f191104f;

    public gi(yh yhVar, rn0.o0 o0Var, rn0.p0 p0Var, nx4.c cVar) {
        this.f191102d = o0Var;
        this.f191103e = p0Var;
        this.f191104f = cVar;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) throws IllegalAccessException, InstantiationException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/chatting/viewitems/ChattingItemBiz$ChattingItemBizFrom$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        xi1.h hVar = xi1.h.f423997a;
        rn0.o0 o0Var = this.f191102d;
        FinderObject finderObjectD = hVar.d(o0Var.f347380g, o0Var.f347379f);
        String str = o0Var.f347380g;
        String str2 = o0Var.f347378e;
        rn0.p0 p0Var = this.f191103e;
        hVar.g(13, str, finderObjectD, str2, p0Var.f347346f);
        ((rj1.f0) ((sj1.u) rg0.j1.s(sj1.u.class))).r(this.f191104f.g(), p0Var.f347346f, o0Var.f347380g, 13, ((rj1.f0) ((sj1.u) rg0.j1.s(sj1.u.class))).i(p0Var.f347346f), finderObjectD == null ? null : finderObjectD.getLiveInfo());
        ie0.a.h(this, "com/tencent/mm/ui/chatting/viewitems/ChattingItemBiz$ChattingItemBizFrom$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
