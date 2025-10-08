package com.tencent.mm.ui.contact;

import android.content.Intent;
import android.view.View;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public class k0 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ BizContactEntranceView f194048d;

    public k0(BizContactEntranceView bizContactEntranceView) {
        this.f194048d = bizContactEntranceView;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/contact/BizContactEntranceView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        if (!com.tencent.mm.sdk.platformtools.i9.ContactOa.k(view.getContext(), null)) {
            ie0.a.h(this, "com/tencent/mm/ui/contact/BizContactEntranceView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            return;
        }
        boolean zJ = ((vj.w6) rg0.j1.s(vj.w6.class)).J();
        BizContactEntranceView bizContactEntranceView = this.f194048d;
        if (zJ) {
            ((l44.a0) bv4.n0.c(l44.a0.class)).b8(bizContactEntranceView.f193391d);
            ((vj.w6) rg0.j1.s(vj.w6.class)).W0(8, "");
            ie0.a.h(this, "com/tencent/mm/ui/contact/BizContactEntranceView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            return;
        }
        if (((rj1.f0) ((sj1.u) rg0.j1.s(sj1.u.class))).p()) {
            int i16 = BizContactEntranceView.f193390n;
            bizContactEntranceView.getClass();
            Intent intent = new Intent();
            intent.putExtra("intent_service_type", bizContactEntranceView.f193397m);
            oq4.l.j(view.getContext(), "brandservice", ".ui.BrandServiceIndexUI", intent, null);
        } else {
            ((rj1.f0) ((sj1.u) rg0.j1.s(sj1.u.class))).L(view.getContext(), new j0(this, view));
        }
        ie0.a.h(this, "com/tencent/mm/ui/contact/BizContactEntranceView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
