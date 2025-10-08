package com.tencent.mm.plugin.finder.view;

import android.view.View;
import com.tencent.mm.ui.MMActivity;
import java.util.ArrayList;

/* loaded from: classes2.dex */
public final class jf implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MMActivity f124438d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f124439e;

    public jf(MMActivity mMActivity, int i16) {
        this.f124438d = mMActivity;
        this.f124439e = i16;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/view/FinderPostFooter$initView$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        ((dz0.w6) ((pp2.f5) bv4.n0.c(pp2.f5.class))).gf(this.f124438d, this.f124439e, null, 1);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/view/FinderPostFooter$initView$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
