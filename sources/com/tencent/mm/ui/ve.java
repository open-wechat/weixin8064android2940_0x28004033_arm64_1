package com.tencent.mm.ui;

import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import com.tencent.mm.R;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public class ve implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MultiTalkRoomPopupNav f197770d;

    public ve(MultiTalkRoomPopupNav multiTalkRoomPopupNav) {
        this.f197770d = multiTalkRoomPopupNav;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) throws Resources.NotFoundException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/MultiTalkRoomPopupNav$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        xv0.a aVarA = xv0.d.a();
        MultiTalkRoomPopupNav multiTalkRoomPopupNav = this.f197770d;
        if (aVarA != null) {
            com.tencent.mm.plugin.multitalk.model.y yVar = (com.tencent.mm.plugin.multitalk.model.y) bv4.n0.c(com.tencent.mm.plugin.multitalk.model.y.class);
            Context context = multiTalkRoomPopupNav.getContext();
            ((com.tencent.mm.plugin.multitalk.model.d2) yVar).getClass();
            if (gp.b.C(context)) {
                ie0.a.h(this, "com/tencent/mm/ui/MultiTalkRoomPopupNav$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
                return;
            }
        }
        if (xv0.d.a() == null || !((x03.x0) xv0.d.a()).e()) {
            multiTalkRoomPopupNav.a();
            ie0.a.h(this, "com/tencent/mm/ui/MultiTalkRoomPopupNav$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
        } else {
            Context context2 = com.tencent.mm.sdk.platformtools.a3.f181960a;
            co.a.makeText(context2, context2.getString(R.string.f48158g13), 0).show();
            ie0.a.h(this, "com/tencent/mm/ui/MultiTalkRoomPopupNav$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
        }
    }
}
