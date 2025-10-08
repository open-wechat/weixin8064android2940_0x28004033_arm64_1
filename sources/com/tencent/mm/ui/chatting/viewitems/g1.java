package com.tencent.mm.ui.chatting.viewitems;

import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import com.tencent.mm.R;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public final class g1 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ h1 f191064d;

    public g1(h1 h1Var, u0 u0Var) {
        this.f191064d = h1Var;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) throws Resources.NotFoundException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/chatting/viewitems/ChattingItemAppBrandNotifyMsg$AppBrandNotifyMsgMoreViewClickListener", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        com.tencent.mm.storage.i8 i8Var = (com.tencent.mm.storage.i8) view.getTag();
        int adapterPosition = ((com.tencent.mm.ui.chatting.adapter.q) view.getTag(R.id.bhl)).getAdapterPosition();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingItemAppBrandNotifyMsg", "AppBrandNotityMsgMoreViewClickListener onclick", null);
        if (i8Var == null) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.ChattingItemAppBrandNotifyMsg", "AppBrandNotityMsgMoreViewClickListener, on more view click, but msg is null.", null);
            ie0.a.h(this, "com/tencent/mm/ui/chatting/viewitems/ChattingItemAppBrandNotifyMsg$AppBrandNotifyMsgMoreViewClickListener", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            return;
        }
        vn0.a aVarA = vn0.a.a(i8Var.j());
        String str = aVarA.f384985e;
        boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
        String str2 = str == null ? "" : str;
        String str3 = aVarA.f384989i;
        String str4 = str3 == null ? "" : str3;
        String str5 = aVarA.f384982b;
        String str6 = str5 == null ? "" : str5;
        String str7 = aVarA.f384983c;
        String str8 = str7 == null ? "" : str7;
        Context context = view.getContext();
        h1 h1Var = this.f191064d;
        qw4.i iVar = new qw4.i(context, h1Var.A ? 1 : 0, aVarA.f384984d);
        iVar.f340735u = new f1(this, iVar, str6, str2, str8, str4, adapterPosition, view, i8Var);
        iVar.e(view);
        this.f191064d.a0(7, str2, str8, str4, null, h1.Z(h1Var, adapterPosition));
        ie0.a.h(this, "com/tencent/mm/ui/chatting/viewitems/ChattingItemAppBrandNotifyMsg$AppBrandNotifyMsgMoreViewClickListener", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
