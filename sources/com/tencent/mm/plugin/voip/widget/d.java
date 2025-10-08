package com.tencent.mm.plugin.voip.widget;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes.dex */
public class d implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ InviteRemindDialog f167093d;

    public d(InviteRemindDialog inviteRemindDialog) {
        this.f167093d = inviteRemindDialog;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/voip/widget/InviteRemindDialog$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        this.f167093d.finish();
        ie0.a.h(this, "com/tencent/mm/plugin/voip/widget/InviteRemindDialog$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
