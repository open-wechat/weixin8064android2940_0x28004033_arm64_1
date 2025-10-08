package com.tencent.mm.chatroom.ui;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public class wa implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ View f61606d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ bb f61607e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ ab f61608f;

    public wa(ab abVar, View view, bb bbVar) {
        this.f61608f = abVar;
        this.f61606d = view;
        this.f61607e = bbVar;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/chatroom/ui/SelectMemberUI$SelectMemberAdapter$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        int iIntValue = ((Integer) view.getTag()).intValue();
        ab abVar = this.f61608f;
        ra item = abVar.getItem(iIntValue);
        if (item == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SelectMemberAdapter", "item is null", null);
            ie0.a.h(this, "com/tencent/mm/chatroom/ui/SelectMemberUI$SelectMemberAdapter$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            return;
        }
        SelectMemberUI selectMemberUI = abVar.f61105o;
        View view2 = this.f61606d;
        bb bbVar = this.f61607e;
        selectMemberUI.S6(view2, bbVar.f61129g, bbVar.f61127e, iIntValue, item.f61503a.h1());
        ie0.a.h(this, "com/tencent/mm/chatroom/ui/SelectMemberUI$SelectMemberAdapter$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
