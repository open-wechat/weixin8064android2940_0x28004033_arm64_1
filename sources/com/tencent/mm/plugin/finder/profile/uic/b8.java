package com.tencent.mm.plugin.finder.profile.uic;

import android.view.View;
import java.util.ArrayList;
import org.json.JSONException;
import wq4.kr2;

/* loaded from: classes2.dex */
public final class b8 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ lb f116621d;

    public b8(lb lbVar) {
        this.f116621d = lbVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws JSONException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/profile/uic/FinderProfileHeaderUIC$handleFansLayout$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        k12.b bVar = k12.b.f285577e;
        lb lbVar = this.f116621d;
        q12.b bVarT = k12.a.T(bVar, lbVar.getUsername(), false, 2, null);
        int i16 = bVarT != null ? bVarT.field_fansAddCount : 0;
        if (i16 > 0) {
            bv4.m mVarC = bv4.n0.c(fk2.f3.class);
            kotlin.jvm.internal.o.f(mVarC, "getService(...)");
            fk2.f3.ob((fk2.f3) mVarC, "3", 1, 2, 5, 3, i16, null, null, 0L, lbVar.getContextObj(), 0, 0, 3520, null);
        }
        q12.c cVar = new q12.c(np2.c.e(lbVar.getContext()));
        cVar.field_fansAddCount = 0;
        bVar.P2(cVar, q12.j.f332228g);
        kr2 kr2VarG0 = ((dz0.w6) bv4.n0.c(dz0.w6.class)).ke().G0("AuthorProfileFans");
        com.tencent.mm.plugin.finder.extension.reddot.ra raVarI0 = ((dz0.w6) bv4.n0.c(dz0.w6.class)).ke().I0("AuthorProfileFans");
        if (raVarI0 != null && kr2VarG0 != null) {
            fk2.q2.i(fk2.q2.f230565a, "3", raVarI0, kr2VarG0, 2, lbVar.getContextObj(), 0, null, 0, 0, 480, null);
            ((dz0.w6) bv4.n0.c(dz0.w6.class)).ke().Q("AuthorProfileFans");
        }
        ((com.tencent.mm.plugin.finder.assist.j0) bv4.n0.c(com.tencent.mm.plugin.finder.assist.j0.class)).Hb(lbVar.getActivity(), null);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/profile/uic/FinderProfileHeaderUIC$handleFansLayout$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
