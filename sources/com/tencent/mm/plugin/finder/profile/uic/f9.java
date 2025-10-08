package com.tencent.mm.plugin.finder.profile.uic;

import android.content.res.Resources;
import android.view.View;
import com.tencent.mm.view.TouchableLayout;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class f9 implements View.OnLongClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ lb f116759d;

    public f9(lb lbVar) {
        this.f116759d = lbVar;
    }

    @Override // android.view.View.OnLongClickListener
    public final boolean onLongClick(View view) throws Resources.NotFoundException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/profile/uic/FinderProfileHeaderUIC$handleUserDesc$5", "android/view/View$OnLongClickListener", "onLongClick", "(Landroid/view/View;)Z", this, array);
        lb lbVar = this.f116759d;
        o55.r rVar = new o55.r(lbVar.getContext(), view);
        rVar.f316747u = new d9(lbVar);
        rVar.f316750x = new e9(lbVar);
        int i16 = TouchableLayout.f200170d;
        boolean zN = rVar.n(TouchableLayout.f200170d, TouchableLayout.f200171e);
        ie0.a.i(zN, this, "com/tencent/mm/plugin/finder/profile/uic/FinderProfileHeaderUIC$handleUserDesc$5", "android/view/View$OnLongClickListener", "onLongClick", "(Landroid/view/View;)Z");
        return zN;
    }
}
