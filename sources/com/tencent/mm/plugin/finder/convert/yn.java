package com.tencent.mm.plugin.finder.convert;

import android.view.View;
import com.tencent.mm.autogen.events.FinderMentionListStatusUpdateEvent;
import java.util.ArrayList;

/* loaded from: classes2.dex */
public final class yn implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public static final yn f99332d = new yn();

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/convert/FinderMsgConvert$onBindViewHolder$3$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        FinderMentionListStatusUpdateEvent finderMentionListStatusUpdateEvent = new FinderMentionListStatusUpdateEvent();
        finderMentionListStatusUpdateEvent.f51650g.f213268a = 1;
        finderMentionListStatusUpdateEvent.e();
        ie0.a.h(this, "com/tencent/mm/plugin/finder/convert/FinderMsgConvert$onBindViewHolder$3$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
