package mf2;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes2.dex */
public final class f implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ g f304774d;

    /* renamed from: e */
    public final /* synthetic */ View f304775e;

    /* renamed from: f */
    public final /* synthetic */ int f304776f;

    public f(g gVar, View view, int i16) {
        this.f304774d = gVar;
        this.f304775e = view;
        this.f304776f = i16;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/member/ui/FinderMemberFanListUI$MemberFansListAdapter$getView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        di5.p pVar = this.f304774d.f304780f;
        if (pVar != null) {
            View clickArea = this.f304775e;
            kotlin.jvm.internal.o.f(clickArea, "$clickArea");
            pVar.invoke(clickArea, Integer.valueOf(this.f304776f));
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/member/ui/FinderMemberFanListUI$MemberFansListAdapter$getView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
