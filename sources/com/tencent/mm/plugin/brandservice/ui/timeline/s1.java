package com.tencent.mm.plugin.brandservice.ui.timeline;

import android.view.View;
import com.tencent.mm.sdk.platformtools.r4;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class s1 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ r4 f89141d;

    public s1(r4 r4Var) {
        this.f89141d = r4Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/brandservice/ui/timeline/BizTestUI$testLive$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        this.f89141d.C("clear", true);
        ie0.a.h(this, "com/tencent/mm/plugin/brandservice/ui/timeline/BizTestUI$testLive$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
