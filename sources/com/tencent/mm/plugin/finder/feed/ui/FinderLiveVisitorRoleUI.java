package com.tencent.mm.plugin.finder.feed.ui;

import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.ui.MMLiveFinderUI;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedList;
import java.util.Set;
import kotlin.Metadata;
import wq4.al2;
import wq4.ay2;
import wq4.jt1;
import wq4.z61;
import wq4.zx2;

@tw4.a(32)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/plugin/finder/feed/ui/FinderLiveVisitorRoleUI;", "Lcom/tencent/mm/plugin/finder/ui/MMLiveFinderUI;", "<init>", "()V", "plugin-finder-live_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes.dex */
public final class FinderLiveVisitorRoleUI extends MMLiveFinderUI {

    /* renamed from: t */
    public ProgressBar f103634t;

    /* renamed from: s */
    public final String f103633s = "FinderLiveVisitorRoleUI";

    /* renamed from: u */
    public final kotlinx.coroutines.x0 f103635u = kotlinx.coroutines.y0.a(((kotlinx.coroutines.b3) kotlinx.coroutines.r3.a(null, 1, null)).plus(kotlinx.coroutines.p1.f293216c));

    @Override // com.tencent.mm.plugin.finder.ui.MMFinderUI
    /* renamed from: O6, reason: from getter */
    public String getF103721u() {
        return this.f103633s;
    }

    @Override // com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.b1e;
    }

    @Override // com.tencent.mm.ui.component.glocom.GloUIComponentActivity, com.tencent.mm.ui.component.UIComponentActivity
    public Set importUIComponents() {
        return ph5.z.y0(new Class[]{com.tencent.mm.plugin.finder.live.viewmodel.o9.class, com.tencent.mm.plugin.finder.live.viewmodel.l8.class, com.tencent.mm.plugin.finder.live.viewmodel.z2.class});
    }

    @Override // com.tencent.mm.plugin.finder.ui.MMLiveFinderUI, com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        LinkedList<zx2> list;
        super.onCreate(bundle);
        setMMTitle(R.string.eip);
        setBackBtn(new oc(this), R.raw.icons_filled_close);
        this.f103634t = (ProgressBar) findViewById(R.id.imc);
        addTextOptionMenu(1, getString(R.string.ni7), new vc(this), null, com.tencent.mm.ui.xa.GREEN);
        ((com.tencent.mm.plugin.finder.live.viewmodel.o9) d05.z.f207384a.a(this).a(com.tencent.mm.plugin.finder.live.viewmodel.o9.class)).f110863x = false;
        com.tencent.mm.plugin.finder.live.viewmodel.o9 o9Var = (com.tencent.mm.plugin.finder.live.viewmodel.o9) d05.z.f207384a.a(this).a(com.tencent.mm.plugin.finder.live.viewmodel.o9.class);
        long jA = nt0.kc.a();
        o9Var.f110864y = 5;
        o9Var.f110865z = jA;
        View viewFindViewById = findViewById(R.id.ru8);
        ay2 ay2Var = (ay2) k12.b.f285577e.u1().e().getCustom(11);
        ay2 ay2Var2 = null;
        String strL = com.tencent.mm.sdk.platformtools.x8.l(ay2Var != null ? ay2Var.toByteArray() : null);
        if (com.tencent.mm.sdk.platformtools.x8.K0(strL)) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/plugin/finder/feed/ui/FinderLiveVisitorRoleUI", "onCreate", "(Landroid/os/Bundle;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/finder/feed/ui/FinderLiveVisitorRoleUI", "onCreate", "(Landroid/os/Bundle;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            return;
        }
        ay2 ay2Var3 = new ay2();
        try {
            ay2Var3.parseFrom(com.tencent.mm.sdk.platformtools.x8.h(strL));
            ay2Var2 = ay2Var3;
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.m("safeParser", "", e16);
        }
        if (ay2Var2 != null && (list = ay2Var2.getList(0)) != null) {
            for (zx2 zx2Var : list) {
                if (zx2Var != null) {
                    md2.m.f304115a.a(zx2Var, "SimpleUIComponent_get");
                }
            }
        }
        if (ay2Var2 != null) {
            LinkedList list2 = ay2Var2.getList(0);
            if ((list2 == null || list2.isEmpty()) ? false : true) {
                AppCompatActivity context = getContext();
                kotlin.jvm.internal.o.f(context, "getContext(...)");
                al2 al2VarJ3 = ((jz) ((pp2.k9) d05.z.f207384a.a(context).c(pp2.k9.class))).J3();
                if (viewFindViewById != null) {
                    ArrayList arrayList2 = new ArrayList();
                    ThreadLocal threadLocal2 = je0.c.f279565a;
                    arrayList2.add(0);
                    Collections.reverse(arrayList2);
                    ie0.a.d(viewFindViewById, arrayList2.toArray(), "com/tencent/mm/plugin/finder/feed/ui/FinderLiveVisitorRoleUI", "onCreate", "(Landroid/os/Bundle;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    viewFindViewById.setVisibility(((Integer) arrayList2.get(0)).intValue());
                    ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/finder/feed/ui/FinderLiveVisitorRoleUI", "onCreate", "(Landroid/os/Bundle;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                }
                if (viewFindViewById != null) {
                    viewFindViewById.setOnClickListener(new wc(this, al2VarJ3));
                }
                bv4.m mVarC = bv4.n0.c(pp2.qa.class);
                kotlin.jvm.internal.o.f(mVarC, "getService(...)");
                pp2.qa.w4((pp2.qa) mVarC, yc2.r1.L2, ph5.c1.h(new oh5.l(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, "4"), new oh5.l("type", "3"), new oh5.l("ref_scene", "5")), al2VarJ3.getString(1), Integer.valueOf(al2VarJ3.getInteger(5)).toString(), null, null, false, 112, null);
                return;
            }
        }
        if (viewFindViewById == null) {
            return;
        }
        ArrayList arrayList3 = new ArrayList();
        ThreadLocal threadLocal3 = je0.c.f279565a;
        arrayList3.add(8);
        Collections.reverse(arrayList3);
        ie0.a.d(viewFindViewById, arrayList3.toArray(), "com/tencent/mm/plugin/finder/feed/ui/FinderLiveVisitorRoleUI", "onCreate", "(Landroid/os/Bundle;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewFindViewById.setVisibility(((Integer) arrayList3.get(0)).intValue());
        ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/finder/feed/ui/FinderLiveVisitorRoleUI", "onCreate", "(Landroid/os/Bundle;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }

    @Override // com.tencent.mm.plugin.finder.ui.MMLiveFinderUI, com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        kotlinx.coroutines.y0.e(this.f103635u, null, 1, null);
    }

    @Override // com.tencent.mm.plugin.finder.ui.MMLiveFinderUI, com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        oh5.f0 f0Var;
        boolean z16;
        super.onResume();
        ViewGroup viewGroup = (ViewGroup) findViewById(R.id.qfz);
        androidx.lifecycle.c1 c1VarA = d05.z.f207384a.a(this).a(com.tencent.mm.plugin.finder.live.viewmodel.z2.class);
        kotlin.jvm.internal.o.f(c1VarA, "get(...)");
        viewGroup.removeAllViews();
        z61 z61VarA2 = k12.b.f285577e.A2();
        jt1 jt1Var = new jt1();
        jt1Var.set(3, 2);
        jt1Var.set(4, Long.valueOf(nt0.kc.a()));
        View viewD3 = ((com.tencent.mm.plugin.finder.live.viewmodel.z2) c1VarA).D3(z61VarA2, jt1Var, false, true, false);
        if (viewD3 != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(viewGroup, arrayList.toArray(), "com/tencent/mm/kt/CommonKt", "visible", "(Landroid/view/View;)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
            int iIntValue = ((Integer) arrayList.get(0)).intValue();
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(Integer.valueOf(iIntValue));
            Collections.reverse(arrayList2);
            ie0.a.d(viewGroup, arrayList2.toArray(), "com/tencent/mm/plugin/finder/feed/ui/FinderLiveVisitorRoleUI", "onResume", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewGroup.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(viewGroup, "com/tencent/mm/plugin/finder/feed/ui/FinderLiveVisitorRoleUI", "onResume", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            ie0.a.f(viewGroup, "com/tencent/mm/kt/CommonKt", "visible", "(Landroid/view/View;)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewGroup.addView(viewD3, new RelativeLayout.LayoutParams(-1, -2));
            f0Var = oh5.f0.f319900a;
        } else {
            f0Var = null;
        }
        if (f0Var == null) {
            viewGroup.setVisibility(8);
        }
        ViewGroup viewGroup2 = (ViewGroup) findViewById(R.id.tla);
        int childCount = viewGroup2.getChildCount();
        int i16 = 0;
        while (true) {
            if (i16 >= childCount) {
                z16 = false;
                break;
            }
            View childAt = viewGroup2.getChildAt(i16);
            z16 = true;
            if (childAt != null && childAt.getVisibility() == 0) {
                break;
            } else {
                i16++;
            }
        }
        if (z16) {
            View viewFindViewById = findViewById(R.id.tl8);
            ArrayList arrayList3 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList3.add(0);
            Collections.reverse(arrayList3);
            ie0.a.d(viewFindViewById, arrayList3.toArray(), "com/tencent/mm/kt/CommonKt", "visible", "(Landroid/view/View;)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
            int iIntValue2 = ((Integer) arrayList3.get(0)).intValue();
            ArrayList arrayList4 = new ArrayList();
            arrayList4.add(Integer.valueOf(iIntValue2));
            Collections.reverse(arrayList4);
            ie0.a.d(viewFindViewById, arrayList4.toArray(), "com/tencent/mm/plugin/finder/feed/ui/FinderLiveVisitorRoleUI", "checkOtherTitleShow", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById.setVisibility(((Integer) arrayList4.get(0)).intValue());
            ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/finder/feed/ui/FinderLiveVisitorRoleUI", "checkOtherTitleShow", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            ie0.a.f(viewFindViewById, "com/tencent/mm/kt/CommonKt", "visible", "(Landroid/view/View;)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
            return;
        }
        View viewFindViewById2 = findViewById(R.id.tl8);
        ArrayList arrayList5 = new ArrayList();
        ThreadLocal threadLocal3 = je0.c.f279565a;
        arrayList5.add(8);
        Collections.reverse(arrayList5);
        ie0.a.d(viewFindViewById2, arrayList5.toArray(), "com/tencent/mm/kt/CommonKt", "gone", "(Landroid/view/View;)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
        int iIntValue3 = ((Integer) arrayList5.get(0)).intValue();
        ArrayList arrayList6 = new ArrayList();
        arrayList6.add(Integer.valueOf(iIntValue3));
        Collections.reverse(arrayList6);
        ie0.a.d(viewFindViewById2, arrayList6.toArray(), "com/tencent/mm/plugin/finder/feed/ui/FinderLiveVisitorRoleUI", "checkOtherTitleShow", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewFindViewById2.setVisibility(((Integer) arrayList6.get(0)).intValue());
        ie0.a.f(viewFindViewById2, "com/tencent/mm/plugin/finder/feed/ui/FinderLiveVisitorRoleUI", "checkOtherTitleShow", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        ie0.a.f(viewFindViewById2, "com/tencent/mm/kt/CommonKt", "gone", "(Landroid/view/View;)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }
}
