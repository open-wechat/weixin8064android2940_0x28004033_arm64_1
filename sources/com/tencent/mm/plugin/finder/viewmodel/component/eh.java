package com.tencent.mm.plugin.finder.viewmodel.component;

import android.os.Bundle;
import android.view.View;
import android.view.ViewStub;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import com.tencent.mm.R;
import com.tencent.mm.ui.component.UIComponent;
import java.util.ArrayList;
import java.util.Collections;
import wq4.ko2;

/* loaded from: classes2.dex */
public final class eh extends UIComponent {

    /* renamed from: m, reason: collision with root package name */
    public static ko2 f126237m;

    /* renamed from: n, reason: collision with root package name */
    public static long f126238n;

    /* renamed from: d, reason: collision with root package name */
    public final oh5.g f126239d;

    /* renamed from: e, reason: collision with root package name */
    public final oh5.g f126240e;

    /* renamed from: f, reason: collision with root package name */
    public final int f126241f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f126242g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f126243h;

    /* renamed from: i, reason: collision with root package name */
    public boolean f126244i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public eh(Fragment fragment) {
        super(fragment);
        kotlin.jvm.internal.o.g(fragment, "fragment");
        this.f126239d = oh5.h.a(new dh(this));
        this.f126240e = oh5.h.a(bh.f125863d);
        this.f126241f = 4;
    }

    public final View B3() {
        return (View) this.f126239d.getValue();
    }

    public final void C3() {
        com.tencent.mm.storage.r2 r2VarD = rg0.j1.u().d();
        com.tencent.mm.storage.y2 y2Var = com.tencent.mm.storage.y2.USREINFO_FINDER_SLIDE_LEFT_TIPS_COUNT_INT_SYNC;
        rg0.j1.u().d().x(y2Var, Integer.valueOf(r2VarD.r(y2Var, 0) + 1));
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onCreate(Bundle bundle) {
        AppCompatActivity activity = getActivity();
        kotlin.jvm.internal.o.g(activity, "activity");
        ((FinderHomeUIC) d05.z.f207384a.a(activity).a(FinderHomeUIC.class)).f125541n.add(new ah(this));
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onCreateAfter(Bundle bundle) {
        super.onCreateAfter(bundle);
        ViewStub viewStub = (ViewStub) findViewById(R.id.f41468g35);
        if (viewStub != null) {
            viewStub.inflate();
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onDestroy() {
        f126237m = null;
        View viewB3 = B3();
        if (viewB3 != null && viewB3.getVisibility() == 0 && this.f126242g) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(viewB3, arrayList.toArray(), "com/tencent/mm/plugin/finder/viewmodel/component/FinderFriendsLeftSlideGuideUIC", "onDestroy", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewB3.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(viewB3, "com/tencent/mm/plugin/finder/viewmodel/component/FinderFriendsLeftSlideGuideUIC", "onDestroy", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            C3();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public eh(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f126239d = oh5.h.a(new dh(this));
        this.f126240e = oh5.h.a(bh.f125863d);
        this.f126241f = 4;
    }
}
