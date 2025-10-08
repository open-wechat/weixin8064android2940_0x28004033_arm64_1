package com.tencent.mm.plugin.finder.uniComments;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class x3 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ di5.l f122675d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f122676e;

    public x3(di5.l lVar, int i16) {
        this.f122675d = lVar;
        this.f122676e = i16;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/uniComments/UniCommentFooter$initSelectItem$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        this.f122675d.invoke(Integer.valueOf(this.f122676e));
        ie0.a.h(this, "com/tencent/mm/plugin/finder/uniComments/UniCommentFooter$initSelectItem$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
