package com.tencent.mm.plugin.finder.feed.ui;

import android.view.View;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.feed.model.internal.IResponse;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes2.dex */
public final class e3 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ IResponse f104197d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ FinderFollowTimelineUI f104198e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e3(IResponse iResponse, FinderFollowTimelineUI finderFollowTimelineUI) {
        super(0);
        this.f104197d = iResponse;
        this.f104198e = finderFollowTimelineUI;
    }

    @Override // di5.a
    public Object invoke() {
        TextView textView;
        TextView textView2;
        if (!this.f104197d.getHasMore()) {
            FinderFollowTimelineUI finderFollowTimelineUI = this.f104198e;
            com.tencent.mm.plugin.finder.feed.za zaVar = finderFollowTimelineUI.f103419v;
            if (zaVar == null) {
                kotlin.jvm.internal.o.o("viewCallback");
                throw null;
            }
            View f200111x = zaVar.l().getF200111x();
            if (f200111x != null && (textView2 = (TextView) f200111x.findViewById(R.id.ili)) != null) {
                textView2.setText(R.string.f47781el3);
            }
            com.tencent.mm.plugin.finder.feed.za zaVar2 = finderFollowTimelineUI.f103419v;
            if (zaVar2 == null) {
                kotlin.jvm.internal.o.o("viewCallback");
                throw null;
            }
            View f200111x2 = zaVar2.l().getF200111x();
            if (f200111x2 != null && (textView = (TextView) f200111x2.findViewById(R.id.ili)) != null) {
                textView.setTextColor(finderFollowTimelineUI.getResources().getColor(R.color.FG_2));
            }
            com.tencent.mm.plugin.finder.feed.za zaVar3 = finderFollowTimelineUI.f103419v;
            if (zaVar3 == null) {
                kotlin.jvm.internal.o.o("viewCallback");
                throw null;
            }
            View f200111x3 = zaVar3.l().getF200111x();
            TextView textView3 = f200111x3 != null ? (TextView) f200111x3.findViewById(R.id.ili) : null;
            if (textView3 != null) {
                textView3.setVisibility(8);
            }
            com.tencent.mm.plugin.finder.feed.za zaVar4 = finderFollowTimelineUI.f103419v;
            if (zaVar4 == null) {
                kotlin.jvm.internal.o.o("viewCallback");
                throw null;
            }
            View f200111x4 = zaVar4.l().getF200111x();
            View viewFindViewById = f200111x4 != null ? f200111x4.findViewById(R.id.ilg) : null;
            if (viewFindViewById != null) {
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(0);
                Collections.reverse(arrayList);
                View view = viewFindViewById;
                ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/feed/ui/FinderFollowTimelineUI$initOnCreate$1$2$1", "invoke", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(view, "com/tencent/mm/plugin/finder/feed/ui/FinderFollowTimelineUI$initOnCreate$1$2$1", "invoke", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
        }
        return oh5.f0.f319900a;
    }
}
