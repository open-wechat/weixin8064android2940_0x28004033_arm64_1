package com.tencent.mm.plugin.finder.ui;

import android.view.View;
import com.tencent.mm.protocal.protobuf.FinderContact;
import java.util.ArrayList;

/* loaded from: classes2.dex */
public final class w implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ FinderActivityDescUI f122202d;

    /* renamed from: e */
    public final /* synthetic */ FinderContact f122203e;

    public w(FinderActivityDescUI finderActivityDescUI, FinderContact finderContact) {
        this.f122202d = finderActivityDescUI;
        this.f122203e = finderContact;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/ui/FinderActivityDescUI$showBottomSheet$3$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        String username = this.f122203e.getUsername();
        if (username == null) {
            username = "";
        }
        FinderActivityDescUI.U6(this.f122202d, username);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/ui/FinderActivityDescUI$showBottomSheet$3$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
