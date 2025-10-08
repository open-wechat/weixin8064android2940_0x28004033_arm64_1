package com.tencent.mm.plugin.finder.feed.ui;

import android.os.Bundle;
import android.view.View;
import android.widget.FrameLayout;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.ui.MMLiveFinderUI;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Set;
import kotlin.Metadata;
import wq4.jt1;
import wq4.z61;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/plugin/finder/feed/ui/FinderLiveNormalOccupyUI3;", "Lcom/tencent/mm/plugin/finder/ui/MMLiveFinderUI;", "<init>", "()V", "plugin-finder-live_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes.dex */
public final class FinderLiveNormalOccupyUI3 extends MMLiveFinderUI {
    @Override // com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.e5h;
    }

    @Override // com.tencent.mm.ui.component.glocom.GloUIComponentActivity, com.tencent.mm.ui.component.UIComponentActivity
    public Set importUIComponents() {
        return ph5.o1.a(d05.a0.a(kotlin.jvm.internal.i0.a(pp2.v6.class)));
    }

    @Override // com.tencent.mm.plugin.finder.ui.MMLiveFinderUI, com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setMMTitle(R.string.nmc);
        setBackBtn(new va(this));
    }

    @Override // com.tencent.mm.plugin.finder.ui.MMLiveFinderUI, com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        oh5.f0 f0Var;
        super.onResume();
        FrameLayout frameLayout = (FrameLayout) findViewById(R.id.t1x);
        androidx.lifecycle.c1 c1VarA = d05.z.f207384a.a(this).a(com.tencent.mm.plugin.finder.live.viewmodel.z2.class);
        kotlin.jvm.internal.o.f(c1VarA, "get(...)");
        frameLayout.removeAllViews();
        z61 z61VarA2 = k12.b.f285577e.A2();
        jt1 jt1Var = new jt1();
        jt1Var.set(3, 2);
        jt1Var.set(4, Long.valueOf(nt0.kc.a()));
        View viewD3 = ((com.tencent.mm.plugin.finder.live.viewmodel.z2) c1VarA).D3(z61VarA2, jt1Var, true, false, false);
        if (viewD3 != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(frameLayout, arrayList.toArray(), "com/tencent/mm/kt/CommonKt", "visible", "(Landroid/view/View;)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
            int iIntValue = ((Integer) arrayList.get(0)).intValue();
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(Integer.valueOf(iIntValue));
            Collections.reverse(arrayList2);
            ie0.a.d(frameLayout, arrayList2.toArray(), "com/tencent/mm/plugin/finder/feed/ui/FinderLiveNormalOccupyUI3", "onResume", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            frameLayout.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(frameLayout, "com/tencent/mm/plugin/finder/feed/ui/FinderLiveNormalOccupyUI3", "onResume", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            ie0.a.f(frameLayout, "com/tencent/mm/kt/CommonKt", "visible", "(Landroid/view/View;)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
            frameLayout.addView(viewD3);
            f0Var = oh5.f0.f319900a;
        } else {
            f0Var = null;
        }
        if (f0Var == null) {
            frameLayout.setVisibility(8);
        }
    }
}
