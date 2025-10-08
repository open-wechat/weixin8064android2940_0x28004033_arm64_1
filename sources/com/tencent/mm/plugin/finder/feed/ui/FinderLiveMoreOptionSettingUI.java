package com.tencent.mm.plugin.finder.feed.ui;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.ui.MMLiveFinderUI;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Set;
import kotlin.Metadata;
import wq4.ay2;
import wq4.k91;
import wq4.zx2;

@tw4.a(32)
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\b\u0007\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\n\u0010\u000bR$\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\b\u00a8\u0006\f"}, d2 = {"Lcom/tencent/mm/plugin/finder/feed/ui/FinderLiveMoreOptionSettingUI;", "Lcom/tencent/mm/plugin/finder/ui/MMLiveFinderUI;", "Landroid/view/View;", "s", "Landroid/view/View;", "getIdGroup", "()Landroid/view/View;", "setIdGroup", "(Landroid/view/View;)V", "idGroup", "<init>", "()V", "plugin-finder-live_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes.dex */
public final class FinderLiveMoreOptionSettingUI extends MMLiveFinderUI {

    /* renamed from: s, reason: collision with root package name and from kotlin metadata */
    public View idGroup;

    @Override // com.tencent.mm.plugin.finder.ui.MMFinderUI
    /* renamed from: O6 */
    public String getF103558s() {
        return "FinderLiveMoreOptionSettingUI";
    }

    public final void U6() {
        Object next;
        LinkedList linkedListB = ld2.g2.f297647a.b();
        int integer = k12.b.f285577e.u1().getInteger(4);
        View view = this.idGroup;
        TextView textView = view != null ? (TextView) view.findViewById(R.id.ruj) : null;
        if (textView == null) {
            return;
        }
        Iterator it = linkedListB.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            } else {
                next = it.next();
                if (((k91) next).getInteger(2) == integer) {
                    break;
                }
            }
        }
        k91 k91Var = (k91) next;
        textView.setText(k91Var != null ? k91Var.getString(0) : null);
    }

    @Override // com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.avm;
    }

    @Override // com.tencent.mm.ui.component.glocom.GloUIComponentActivity, com.tencent.mm.ui.component.UIComponentActivity
    public Set importUIComponents() {
        return ph5.z.y0(new Class[]{j52.q4.class, j52.o.class, j52.d5.class, j52.b2.class, d05.a0.a(kotlin.jvm.internal.i0.a(pp2.s7.class)), d05.a0.a(kotlin.jvm.internal.i0.a(pp2.r7.class)), d05.a0.a(kotlin.jvm.internal.i0.a(pp2.t7.class))});
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i16, int i17, Intent intent) {
        super.onActivityResult(i16, i17, intent);
        if (i16 == 1001 && i17 == -1) {
            U6();
        }
    }

    @Override // com.tencent.mm.plugin.finder.ui.MMLiveFinderUI, com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        LinkedList<zx2> list;
        View view;
        super.onCreate(bundle);
        setMMTitle(R.string.dyl);
        setBackBtn(new sa(this));
        this.idGroup = findViewById(R.id.ruh);
        if (md2.j4.f304079a.g()) {
            View view2 = this.idGroup;
            if (view2 != null) {
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(0);
                Collections.reverse(arrayList);
                ie0.a.d(view2, arrayList.toArray(), "com/tencent/mm/plugin/finder/feed/ui/FinderLiveMoreOptionSettingUI", "onCreate", "(Landroid/os/Bundle;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view2.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(view2, "com/tencent/mm/plugin/finder/feed/ui/FinderLiveMoreOptionSettingUI", "onCreate", "(Landroid/os/Bundle;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
            U6();
            View view3 = this.idGroup;
            if (view3 != null) {
                view3.setOnClickListener(new ta(this));
            }
        } else {
            View view4 = this.idGroup;
            if (view4 != null) {
                ArrayList arrayList2 = new ArrayList();
                ThreadLocal threadLocal2 = je0.c.f279565a;
                arrayList2.add(8);
                Collections.reverse(arrayList2);
                ie0.a.d(view4, arrayList2.toArray(), "com/tencent/mm/plugin/finder/feed/ui/FinderLiveMoreOptionSettingUI", "onCreate", "(Landroid/os/Bundle;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view4.setVisibility(((Integer) arrayList2.get(0)).intValue());
                ie0.a.f(view4, "com/tencent/mm/plugin/finder/feed/ui/FinderLiveMoreOptionSettingUI", "onCreate", "(Landroid/os/Bundle;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
        }
        if (getIntent().getBooleanExtra("intent_status_from_privacy_to_video_setting", false) && (view = this.idGroup) != null) {
            ArrayList arrayList3 = new ArrayList();
            ThreadLocal threadLocal3 = je0.c.f279565a;
            arrayList3.add(8);
            Collections.reverse(arrayList3);
            ie0.a.d(view, arrayList3.toArray(), "com/tencent/mm/plugin/finder/feed/ui/FinderLiveMoreOptionSettingUI", "onCreate", "(Landroid/os/Bundle;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList3.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/finder/feed/ui/FinderLiveMoreOptionSettingUI", "onCreate", "(Landroid/os/Bundle;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        View viewFindViewById = findViewById(R.id.ru8);
        ay2 ay2Var = (ay2) k12.b.f285577e.u1().e().getCustom(11);
        ay2 ay2Var2 = null;
        String strL = com.tencent.mm.sdk.platformtools.x8.l(ay2Var != null ? ay2Var.toByteArray() : null);
        if (com.tencent.mm.sdk.platformtools.x8.K0(strL)) {
            ArrayList arrayList4 = new ArrayList();
            ThreadLocal threadLocal4 = je0.c.f279565a;
            arrayList4.add(8);
            Collections.reverse(arrayList4);
            ie0.a.d(viewFindViewById, arrayList4.toArray(), "com/tencent/mm/plugin/finder/feed/ui/FinderLiveMoreOptionSettingUI", "onCreate", "(Landroid/os/Bundle;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById.setVisibility(((Integer) arrayList4.get(0)).intValue());
            ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/finder/feed/ui/FinderLiveMoreOptionSettingUI", "onCreate", "(Landroid/os/Bundle;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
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
                if (viewFindViewById != null) {
                    ArrayList arrayList5 = new ArrayList();
                    ThreadLocal threadLocal5 = je0.c.f279565a;
                    arrayList5.add(0);
                    Collections.reverse(arrayList5);
                    ie0.a.d(viewFindViewById, arrayList5.toArray(), "com/tencent/mm/plugin/finder/feed/ui/FinderLiveMoreOptionSettingUI", "onCreate", "(Landroid/os/Bundle;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    viewFindViewById.setVisibility(((Integer) arrayList5.get(0)).intValue());
                    ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/finder/feed/ui/FinderLiveMoreOptionSettingUI", "onCreate", "(Landroid/os/Bundle;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                }
                if (viewFindViewById != null) {
                    viewFindViewById.setOnClickListener(new ua(this));
                    return;
                }
                return;
            }
        }
        if (viewFindViewById == null) {
            return;
        }
        ArrayList arrayList6 = new ArrayList();
        ThreadLocal threadLocal6 = je0.c.f279565a;
        arrayList6.add(8);
        Collections.reverse(arrayList6);
        ie0.a.d(viewFindViewById, arrayList6.toArray(), "com/tencent/mm/plugin/finder/feed/ui/FinderLiveMoreOptionSettingUI", "onCreate", "(Landroid/os/Bundle;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewFindViewById.setVisibility(((Integer) arrayList6.get(0)).intValue());
        ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/finder/feed/ui/FinderLiveMoreOptionSettingUI", "onCreate", "(Landroid/os/Bundle;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }

    public final void setIdGroup(View view) {
        this.idGroup = view;
    }
}
