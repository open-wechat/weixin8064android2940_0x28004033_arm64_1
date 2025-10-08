package hr0;

import android.view.View;
import android.view.ViewGroup;
import com.tencent.mm.R;
import com.tencent.mm.mj_publisher.finder.shoot_composing.ShootComposingPluginLayout;
import com.tencent.mm.mj_publisher.finder.shoot_composing.sidebar.SelectorView;
import com.tencent.mm.mj_publisher.finder.shoot_composing.sidebar.SideBarItemView;
import java.util.ArrayList;
import java.util.Collections;
import jr0.z7;
import js0.m6;
import js0.m7;
import js0.n6;
import js0.o6;

/* loaded from: classes6.dex */
public final class s0 extends xq0.a {

    /* renamed from: g */
    public final View f264494g;

    /* renamed from: h */
    public final xq0.z f264495h;

    /* renamed from: i */
    public final z7 f264496i;

    /* renamed from: m */
    public m0 f264497m;

    /* renamed from: n */
    public SelectorView f264498n;

    /* renamed from: o */
    public final oh5.g f264499o;

    /* JADX WARN: Illegal instructions before constructor call */
    public s0(ViewGroup sideToolbar, ViewGroup rootView, View frontMask, xq0.z controller, z7 templateCorePlugin) {
        kotlin.jvm.internal.o.g(sideToolbar, "sideToolbar");
        kotlin.jvm.internal.o.g(rootView, "rootView");
        kotlin.jvm.internal.o.g(frontMask, "frontMask");
        kotlin.jvm.internal.o.g(controller, "controller");
        kotlin.jvm.internal.o.g(templateCorePlugin, "templateCorePlugin");
        View viewFindViewById = sideToolbar.findViewById(R.id.pue);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        super(viewFindViewById);
        this.f264494g = frontMask;
        this.f264495h = controller;
        this.f264496i = templateCorePlugin;
        this.f264497m = m0.f264469d;
        this.f264499o = oh5.h.a(q0.f264487d);
        this.f426200d.setOnClickListener(new l0(this, sideToolbar, rootView));
    }

    public final void b(boolean z16) {
        if (z16) {
            View view = this.f264494g;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/mj_publisher/finder/shoot_composing/sidebar/FlashControlPlugin", "refreshFrontFlashMask", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/mj_publisher/finder/shoot_composing/sidebar/FlashControlPlugin", "refreshFrontFlashMask", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            return;
        }
        View view2 = this.f264494g;
        ArrayList arrayList2 = new ArrayList();
        ThreadLocal threadLocal2 = je0.c.f279565a;
        arrayList2.add(8);
        Collections.reverse(arrayList2);
        ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/mj_publisher/finder/shoot_composing/sidebar/FlashControlPlugin", "refreshFrontFlashMask", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(view2, "com/tencent/mm/mj_publisher/finder/shoot_composing/sidebar/FlashControlPlugin", "refreshFrontFlashMask", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }

    public final void c(m0 flashMode) {
        kotlin.jvm.internal.o.g(flashMode, "flashMode");
        this.f264497m = flashMode;
        View view = this.f426200d;
        kotlin.jvm.internal.o.e(view, "null cannot be cast to non-null type com.tencent.mm.mj_publisher.finder.shoot_composing.sidebar.SideBarItemView");
        SideBarItemView sideBarItemView = (SideBarItemView) view;
        int iOrdinal = this.f264497m.ordinal();
        xq0.z zVar = this.f264495h;
        if (iOrdinal == 0) {
            sideBarItemView.setImageResource(R.drawable.cxt);
            ((ShootComposingPluginLayout) zVar).d1(false);
            m7 m7Var = (m7) ((zj0.l0) bv4.n0.c(zj0.l0.class));
            kotlinx.coroutines.l.d(m7Var.ga(), null, null, new m6(m7Var, null), 3, null);
            return;
        }
        if (iOrdinal == 1) {
            sideBarItemView.setImageResource(R.drawable.ckz);
            ((ShootComposingPluginLayout) zVar).d1(true);
            m7 m7Var2 = (m7) ((zj0.l0) bv4.n0.c(zj0.l0.class));
            kotlinx.coroutines.l.d(m7Var2.ga(), null, null, new o6(m7Var2, null), 3, null);
            return;
        }
        if (iOrdinal != 2) {
            return;
        }
        sideBarItemView.setImageResource(R.drawable.cky);
        ((ShootComposingPluginLayout) zVar).d1(false);
        m7 m7Var3 = (m7) ((zj0.l0) bv4.n0.c(zj0.l0.class));
        kotlinx.coroutines.l.d(m7Var3.ga(), null, null, new n6(m7Var3, null), 3, null);
    }

    @Override // ki3.r2
    public boolean onBackPress() {
        SelectorView selectorView = this.f264498n;
        if (selectorView != null) {
            return selectorView.a();
        }
        return false;
    }
}
