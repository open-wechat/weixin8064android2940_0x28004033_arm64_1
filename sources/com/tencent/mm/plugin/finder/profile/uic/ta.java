package com.tencent.mm.plugin.finder.profile.uic;

import android.view.View;
import com.tencent.mm.protocal.protobuf.FinderJumpInfo;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class ta implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ lb f117352d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ FinderJumpInfo f117353e;

    public ta(lb lbVar, FinderJumpInfo finderJumpInfo) {
        this.f117352d = lbVar;
        this.f117353e = finderJumpInfo;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/profile/uic/FinderProfileHeaderUIC$refreshBanner$2$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        y42.t2.g(y42.t2.f429717a, this.f117352d.getActivity(), new y42.l0(this.f117353e), 0, null, 12, null);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/profile/uic/FinderProfileHeaderUIC$refreshBanner$2$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
