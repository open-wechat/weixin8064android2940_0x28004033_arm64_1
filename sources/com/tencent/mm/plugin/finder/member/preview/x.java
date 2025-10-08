package com.tencent.mm.plugin.finder.member.preview;

import android.view.View;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import java.util.ArrayList;
import wq4.jn0;

/* loaded from: classes2.dex */
public final class x implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ b0 f114373d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ FinderItem f114374e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f114375f;

    public x(b0 b0Var, FinderItem finderItem, int i16) {
        this.f114373d = b0Var;
        this.f114374e = finderItem;
        this.f114375f = i16;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/member/preview/FinderMemberPreviewHeaderUIC$updateCurLive$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        b0 b0Var = this.f114373d;
        if (((jn0) b0Var.f228684d) == null) {
            ie0.a.h(this, "com/tencent/mm/plugin/finder/member/preview/FinderMemberPreviewHeaderUIC$updateCurLive$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            return;
        }
        ((com.tencent.mm.plugin.finder.assist.j0) bv4.n0.c(com.tencent.mm.plugin.finder.assist.j0.class)).xf(b0Var.getContext(), this.f114374e, this.f114375f, "206");
        ie0.a.h(this, "com/tencent/mm/plugin/finder/member/preview/FinderMemberPreviewHeaderUIC$updateCurLive$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
