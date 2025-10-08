package com.tencent.mm.plugin.finder.viewmodel.component;

import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import com.tencent.mm.R;
import com.tencent.mm.ui.component.UIComponent;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes.dex */
public final class h00 extends UIComponent implements pp2.o9 {

    /* renamed from: d, reason: collision with root package name */
    public final String f126506d;

    /* renamed from: e, reason: collision with root package name */
    public Long f126507e;

    /* renamed from: f, reason: collision with root package name */
    public c75.s0 f126508f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h00(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f126506d = "Finder.FinderSelfReadClickGuideUIC";
        this.f126507e = -1L;
    }

    /* JADX WARN: Removed duplicated region for block: B:51:0x00fb  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void B3(c75.s0 r26, com.tencent.mm.plugin.finder.model.BaseFinderFeed r27, boolean r28) {
        /*
            Method dump skipped, instructions count: 653
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.viewmodel.component.h00.B3(c75.s0, com.tencent.mm.plugin.finder.model.BaseFinderFeed, boolean):void");
    }

    public final void C3() {
        View viewN;
        com.tencent.mm.sdk.platformtools.m2.j(this.f126506d, "unFocus", null);
        c75.s0 s0Var = this.f126508f;
        if (s0Var != null && (viewN = s0Var.n(R.id.rp5)) != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(viewN, arrayList.toArray(), "com/tencent/mm/plugin/finder/viewmodel/component/FinderSelfReadClickGuideUIC", "dismissReadClickGuideTips", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewN.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(viewN, "com/tencent/mm/plugin/finder/viewmodel/component/FinderSelfReadClickGuideUIC", "dismissReadClickGuideTips", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        this.f126508f = null;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h00(Fragment fragment) {
        super(fragment);
        kotlin.jvm.internal.o.g(fragment, "fragment");
        this.f126506d = "Finder.FinderSelfReadClickGuideUIC";
        this.f126507e = -1L;
    }
}
