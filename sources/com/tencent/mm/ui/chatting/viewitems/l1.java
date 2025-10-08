package com.tencent.mm.ui.chatting.viewitems;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public class l1 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ h3 f191692d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.ui.widget.dialog.i1 f191693e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ b45.n7 f191694f;

    public l1(h3 h3Var, com.tencent.mm.ui.widget.dialog.i1 i1Var, b45.n7 n7Var) {
        this.f191692d = h3Var;
        this.f191693e = i1Var;
        this.f191694f = n7Var;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/chatting/viewitems/ChattingItemAppMsg$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingItemAppMsg", "introduce View click confirm!", null);
        this.f191692d.f191347a = true;
        this.f191693e.t();
        b45.n7 n7Var = this.f191694f;
        if (n7Var != null) {
            n7Var.a();
        }
        ie0.a.h(this, "com/tencent/mm/ui/chatting/viewitems/ChattingItemAppMsg$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
