package com.tencent.mm.chatroom.ui;

import android.content.Context;
import android.view.View;
import com.tencent.mm.R;
import java.util.ArrayList;
import wq4.wg5;

/* loaded from: classes.dex */
public class t3 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ wg5 f61536d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ManageChatroomUI f61537e;

    public t3(ManageChatroomUI manageChatroomUI, wg5 wg5Var) {
        this.f61537e = manageChatroomUI;
        this.f61536d = wg5Var;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/chatroom/ui/ManageChatroomUI$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        ManageChatroomUI manageChatroomUI = this.f61537e;
        manageChatroomUI.f60862s.z();
        manageChatroomUI.getClass();
        com.tencent.mm.ui.widget.dialog.i1 i1Var = new com.tencent.mm.ui.widget.dialog.i1((Context) manageChatroomUI.getContext(), 1, true);
        wg5 wg5Var = this.f61536d;
        i1Var.q(com.tencent.mm.sdk.platformtools.x8.z1(manageChatroomUI.getString(R.string.ayd, wg5Var.f413380e), new Object[0]), 17, is4.a.b(manageChatroomUI, 14));
        i1Var.f198461i = new u3(manageChatroomUI);
        i1Var.f198469q = new w3(manageChatroomUI, wg5Var, i1Var);
        i1Var.u();
        ie0.a.h(this, "com/tencent/mm/chatroom/ui/ManageChatroomUI$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
