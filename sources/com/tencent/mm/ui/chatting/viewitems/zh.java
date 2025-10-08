package com.tencent.mm.ui.chatting.viewitems;

import android.view.View;
import com.tencent.mm.protocal.protobuf.FinderObject;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public class zh implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ int f193195d;

    /* renamed from: e */
    public final /* synthetic */ rn0.o0 f193196e;

    /* renamed from: f */
    public final /* synthetic */ rn0.p0 f193197f;

    /* renamed from: g */
    public final /* synthetic */ yh f193198g;

    public zh(yh yhVar, int i16, rn0.o0 o0Var, rn0.p0 p0Var) {
        this.f193198g = yhVar;
        this.f193195d = i16;
        this.f193196e = o0Var;
        this.f193197f = p0Var;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) throws IllegalAccessException, InstantiationException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/chatting/viewitems/ChattingItemBiz$ChattingItemBizFrom$10", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        int i16 = this.f193195d == 1 ? 11 : 12;
        xi1.h hVar = xi1.h.f423997a;
        rn0.o0 o0Var = this.f193196e;
        FinderObject finderObjectD = hVar.d(o0Var.f347380g, o0Var.f347379f);
        String str = o0Var.f347380g;
        String str2 = o0Var.f347378e;
        rn0.p0 p0Var = this.f193197f;
        hVar.g(i16, str, finderObjectD, str2, p0Var.f347346f);
        int i17 = ((rj1.f0) ((sj1.u) rg0.j1.s(sj1.u.class))).i(p0Var.f347346f);
        sj1.u uVar = (sj1.u) rg0.j1.s(sj1.u.class);
        ((rj1.f0) uVar).r(this.f193198g.f193126s.g(), p0Var.f347346f, o0Var.f347380g, i16, i17, finderObjectD == null ? null : finderObjectD.getLiveInfo());
        ie0.a.h(this, "com/tencent/mm/ui/chatting/viewitems/ChattingItemBiz$ChattingItemBizFrom$10", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
