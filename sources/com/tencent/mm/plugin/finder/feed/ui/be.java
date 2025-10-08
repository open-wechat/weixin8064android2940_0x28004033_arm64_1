package com.tencent.mm.plugin.finder.feed.ui;

import android.view.View;
import com.tencent.mm.R;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes2.dex */
public final class be extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ge f103969d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public be(ge geVar) {
        super(0);
        this.f103969d = geVar;
    }

    @Override // di5.a
    public Object invoke() {
        View viewFindViewById;
        com.tencent.mm.plugin.finder.feed.r0 r0Var = this.f103969d.f101373g;
        oe oeVar = r0Var instanceof oe ? (oe) r0Var : null;
        if (oeVar != null && (viewFindViewById = oeVar.f103030d.findViewById(R.id.imn)) != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/plugin/finder/feed/ui/FinderLocalTimelineContract$ViewCallback", "onBeginInit", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/finder/feed/ui/FinderLocalTimelineContract$ViewCallback", "onBeginInit", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        return oh5.f0.f319900a;
    }
}
