package com.tencent.mm.plugin.finder.convert;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes2.dex */
public final class t5 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ o9.i f98883d;

    public t5(o9.i iVar) {
        this.f98883d = iVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/convert/FinderFeedCommentHeaderConvert$showFeedRecordDialog$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        this.f98883d.dismiss();
        ie0.a.h(this, "com/tencent/mm/plugin/finder/convert/FinderFeedCommentHeaderConvert$showFeedRecordDialog$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
