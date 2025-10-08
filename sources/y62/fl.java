package y62;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.widget.FrameLayout;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.live.controller.base.LiveRoomControllerStore;
import java.util.ArrayList;
import java.util.Collections;
import wq4.xs1;

/* loaded from: classes3.dex */
public final class fl extends d72.b implements h72.n, d72.e {

    /* renamed from: m, reason: collision with root package name */
    public final String f430646m;

    /* renamed from: n, reason: collision with root package name */
    public View f430647n;

    /* renamed from: o, reason: collision with root package name */
    public j72.o1 f430648o;

    /* renamed from: p, reason: collision with root package name */
    public j72.v0 f430649p;

    /* renamed from: q, reason: collision with root package name */
    public j72.c2 f430650q;

    /* renamed from: r, reason: collision with root package name */
    public kotlinx.coroutines.x0 f430651r;

    /* renamed from: s, reason: collision with root package name */
    public kotlinx.coroutines.x0 f430652s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fl(LiveRoomControllerStore store) {
        super(store);
        kotlin.jvm.internal.o.g(store, "store");
        this.f430646m = "Finder.LiveMilestoneLotteryMainController";
    }

    public final void N3() {
        com.tencent.mm.sdk.platformtools.m2.j(this.f430646m, "hideMainPage", null);
        ViewGroup viewGroup = (ViewGroup) F3(R.id.fb8);
        if (viewGroup != null) {
            viewGroup.setVisibility(8);
        }
        View view = this.f430647n;
        if (view != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/controller/LiveMilestoneLotteryMainController", "hideMainPage", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/finder/live/controller/LiveMilestoneLotteryMainController", "hideMainPage", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        this.f430647n = null;
        j72.v0 v0Var = this.f430649p;
        if (v0Var != null) {
            v0Var.f278369d = null;
        }
        j72.c2 c2Var = this.f430650q;
        if (c2Var != null) {
            c2Var.f278139i = null;
        }
        this.f430648o = null;
        this.f430649p = null;
        this.f430650q = null;
        kotlinx.coroutines.x0 x0Var = this.f430652s;
        if (x0Var != null) {
            kotlinx.coroutines.y0.c(x0Var, null);
        }
        this.f430652s = null;
        kotlinx.coroutines.x0 x0Var2 = this.f430651r;
        if (x0Var2 != null) {
            kotlinx.coroutines.y0.c(x0Var2, null);
        }
        this.f430651r = null;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object O3(java.lang.String r9, boolean r10, kotlin.coroutines.Continuation r11) {
        /*
            r8 = this;
            boolean r0 = r11 instanceof y62.yk
            if (r0 == 0) goto L13
            r0 = r11
            y62.yk r0 = (y62.yk) r0
            int r1 = r0.f432261f
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f432261f = r1
            goto L18
        L13:
            y62.yk r0 = new y62.yk
            r0.<init>(r8, r11)
        L18:
            java.lang.Object r11 = r0.f432259d
            uh5.a r1 = uh5.a.f373049d
            int r2 = r0.f432261f
            oh5.f0 r3 = oh5.f0.f319900a
            r4 = 2
            r5 = 1
            if (r2 == 0) goto L36
            if (r2 == r5) goto L31
            if (r2 != r4) goto L29
            goto L31
        L29:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r10)
            throw r9
        L31:
            kotlin.ResultKt.throwOnFailure(r11)
            goto Lb3
        L36:
            kotlin.ResultKt.throwOnFailure(r11)
            java.lang.StringBuilder r11 = new java.lang.StringBuilder
            java.lang.String r2 = "jumpLottery lottery id:"
            r11.<init>(r2)
            r11.append(r9)
            java.lang.String r11 = r11.toString()
            java.lang.String r2 = r8.f430646m
            r6 = 0
            com.tencent.mm.sdk.platformtools.m2.j(r2, r11, r6)
            r11 = 0
            if (r9 == 0) goto L59
            int r7 = r9.length()
            if (r7 != 0) goto L57
            goto L59
        L57:
            r7 = r11
            goto L5a
        L59:
            r7 = r5
        L5a:
            if (r7 == 0) goto L62
            java.lang.String r9 = "jumpLottery lottery_id empty"
            com.tencent.mm.sdk.platformtools.m2.e(r2, r9, r6)
            return r3
        L62:
            kotlinx.coroutines.x0 r2 = r8.f430651r
            if (r2 == 0) goto L69
            kotlinx.coroutines.y0.c(r2, r6)
        L69:
            kotlinx.coroutines.b0 r2 = kotlinx.coroutines.r3.a(r6, r5, r6)
            kotlinx.coroutines.o0 r6 = kotlinx.coroutines.p1.f293214a
            kotlinx.coroutines.f3 r6 = kotlinx.coroutines.internal.b0.f293133a
            kotlinx.coroutines.b3 r2 = (kotlinx.coroutines.b3) r2
            th5.l r2 = r2.plus(r6)
            kotlinx.coroutines.w0 r6 = new kotlinx.coroutines.w0
            java.lang.String r7 = "lotteryPageScope"
            r6.<init>(r7)
            th5.l r2 = r2.plus(r6)
            kotlinx.coroutines.x0 r2 = kotlinx.coroutines.y0.a(r2)
            r8.f430651r = r2
            android.view.View r2 = r8.f430647n
            if (r2 == 0) goto Lb3
            j72.v0 r6 = r8.f430649p
            if (r6 != 0) goto L97
            j72.v0 r6 = new j72.v0
            r6.<init>(r2, r8)
            r8.f430649p = r6
        L97:
            if (r10 == 0) goto La6
            j72.v0 r10 = r8.f430649p
            if (r10 == 0) goto Lb3
            r0.f432261f = r5
            java.lang.Object r9 = r10.i(r9, r5, r11, r0)
            if (r9 != r1) goto Lb3
            return r1
        La6:
            j72.v0 r10 = r8.f430649p
            if (r10 == 0) goto Lb3
            r0.f432261f = r4
            java.lang.Object r9 = r10.i(r9, r11, r11, r0)
            if (r9 != r1) goto Lb3
            return r1
        Lb3:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: y62.fl.O3(java.lang.String, boolean, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final void P3(String str) {
        com.tencent.mm.sdk.platformtools.m2.j(this.f430646m, "jumpVote " + str, null);
        View view = this.f430647n;
        if (view != null) {
            if (this.f430650q == null) {
                this.f430650q = new j72.c2(view, this);
            }
            kotlinx.coroutines.x0 x0Var = this.f430651r;
            if (x0Var != null) {
                kotlinx.coroutines.l.d(x0Var, null, null, new zk(this, str, null), 3, null);
            }
        }
    }

    public final void Q3(View beforePage, View afterPage, boolean z16) {
        kotlin.jvm.internal.o.g(beforePage, "beforePage");
        kotlin.jvm.internal.o.g(afterPage, "afterPage");
        com.tencent.mm.sdk.platformtools.m2.j(this.f430646m, "pageAnimate", null);
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(0);
        Collections.reverse(arrayList);
        ie0.a.d(beforePage, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/controller/LiveMilestoneLotteryMainController", "pageAnimate", "(Landroid/view/View;Landroid/view/View;Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        beforePage.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(beforePage, "com/tencent/mm/plugin/finder/live/controller/LiveMilestoneLotteryMainController", "pageAnimate", "(Landroid/view/View;Landroid/view/View;Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(0);
        Collections.reverse(arrayList2);
        ie0.a.d(afterPage, arrayList2.toArray(), "com/tencent/mm/plugin/finder/live/controller/LiveMilestoneLotteryMainController", "pageAnimate", "(Landroid/view/View;Landroid/view/View;Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        afterPage.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(afterPage, "com/tencent/mm/plugin/finder/live/controller/LiveMilestoneLotteryMainController", "pageAnimate", "(Landroid/view/View;Landroid/view/View;Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        float fB = is4.a.b(afterPage.getContext(), 334);
        beforePage.animate().cancel();
        afterPage.animate().cancel();
        if (z16) {
            beforePage.setTranslationX(0.0f);
            beforePage.animate().translationX(0.0f - fB).setDuration(300L).start();
            afterPage.setTranslationX(fB);
            afterPage.animate().translationX(0.0f).setDuration(300L).start();
            return;
        }
        beforePage.setTranslationX(0.0f);
        beforePage.animate().translationX(fB).setDuration(300L).start();
        afterPage.setTranslationX(0.0f - fB);
        afterPage.animate().translationX(0.0f).setDuration(300L).start();
    }

    public final void R3(String str) {
        oh5.f0 f0Var;
        ViewPropertyAnimator viewPropertyAnimatorAnimate;
        ViewPropertyAnimator viewPropertyAnimatorAnimate2;
        ViewPropertyAnimator viewPropertyAnimatorAnimate3;
        String str2 = this.f430646m;
        com.tencent.mm.sdk.platformtools.m2.j(str2, "showMainPage", null);
        xs1 xs1Var = (xs1) ((kotlinx.coroutines.flow.g3) ((zd2.r4) business(zd2.r4.class)).f444052g).getValue();
        if (xs1Var == null) {
            com.tencent.mm.sdk.platformtools.m2.j(str2, "showMainPage but metaInfo null", null);
            return;
        }
        kotlinx.coroutines.x0 x0Var = this.f430652s;
        if (x0Var != null) {
            kotlinx.coroutines.y0.c(x0Var, null);
        }
        Object objA = kotlinx.coroutines.r3.a(null, 1, null);
        kotlinx.coroutines.o0 o0Var = kotlinx.coroutines.p1.f293214a;
        this.f430652s = kotlinx.coroutines.y0.a(((kotlinx.coroutines.b3) objA).plus(kotlinx.coroutines.internal.b0.f293133a).plus(new kotlinx.coroutines.w0("lotteryPageScope")));
        ViewGroup viewGroup = (ViewGroup) F3(R.id.fb8);
        if (viewGroup != null) {
            viewGroup.removeAllViews();
            viewGroup.setVisibility(0);
            View viewInflate = LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.brb, viewGroup, false);
            this.f430647n = viewInflate;
            viewGroup.addView(viewInflate, new FrameLayout.LayoutParams(-1, -1));
            f0Var = oh5.f0.f319900a;
        } else {
            f0Var = null;
        }
        if (f0Var == null) {
            com.tencent.mm.sdk.platformtools.m2.e(str2, "cannot find finder_live_milestone_main_container", null);
            this.f430647n = null;
        }
        View view = this.f430647n;
        if (view != null) {
            view.setOnClickListener(new al(this));
            view.findViewById(R.id.by_).setOnClickListener(bl.f430315d);
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/controller/LiveMilestoneLotteryMainController", "showMainPage", "(Ljava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/finder/live/controller/LiveMilestoneLotteryMainController", "showMainPage", "(Ljava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            this.f430648o = new j72.o1(view, this);
            com.tencent.mm.sdk.platformtools.m2.j(str2, "resetPage", null);
            View view2 = this.f430647n;
            View viewFindViewById = view2 != null ? view2.findViewById(R.id.j8w) : null;
            View view3 = this.f430647n;
            View viewFindViewById2 = view3 != null ? view3.findViewById(R.id.r3i) : null;
            View view4 = this.f430647n;
            View viewFindViewById3 = view4 != null ? view4.findViewById(R.id.p_0) : null;
            if (viewFindViewById != null) {
                viewFindViewById.setTranslationX(0.0f);
            }
            if (viewFindViewById != null && (viewPropertyAnimatorAnimate3 = viewFindViewById.animate()) != null) {
                viewPropertyAnimatorAnimate3.cancel();
            }
            if (viewFindViewById2 != null) {
                viewFindViewById2.setTranslationX(0.0f);
            }
            if (viewFindViewById2 != null && (viewPropertyAnimatorAnimate2 = viewFindViewById2.animate()) != null) {
                viewPropertyAnimatorAnimate2.cancel();
            }
            if (viewFindViewById3 != null) {
                viewFindViewById3.setTranslationX(0.0f);
            }
            if (viewFindViewById3 != null && (viewPropertyAnimatorAnimate = viewFindViewById3.animate()) != null) {
                viewPropertyAnimatorAnimate.cancel();
            }
            j72.o1 o1Var = this.f430648o;
            boolean z16 = true;
            if (o1Var != null) {
                o1Var.b(xs1Var, true, false);
            }
            kotlinx.coroutines.x0 x0Var2 = this.f430652s;
            if (x0Var2 != null) {
                kotlinx.coroutines.l.d(x0Var2, null, null, new dl(this, null), 3, null);
            }
            if (str != null && str.length() != 0) {
                z16 = false;
            }
            if (z16) {
                return;
            }
            View view5 = this.f430647n;
            View viewFindViewById4 = view5 != null ? view5.findViewById(R.id.j8w) : null;
            if (viewFindViewById4 != null) {
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add(8);
                Collections.reverse(arrayList2);
                ie0.a.d(viewFindViewById4, arrayList2.toArray(), "com/tencent/mm/plugin/finder/live/controller/LiveMilestoneLotteryMainController", "showMainPage", "(Ljava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewFindViewById4.setVisibility(((Integer) arrayList2.get(0)).intValue());
                ie0.a.f(viewFindViewById4, "com/tencent/mm/plugin/finder/live/controller/LiveMilestoneLotteryMainController", "showMainPage", "(Ljava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
            kotlinx.coroutines.x0 x0Var3 = this.f430652s;
            if (x0Var3 != null) {
                kotlinx.coroutines.l.d(x0Var3, null, null, new el(this, str, null), 3, null);
            }
        }
    }

    @Override // h72.n
    public void j0(zd2.n4 data, boolean z16, boolean z17, boolean z18) {
        di5.q qVar;
        di5.q qVar2;
        kotlin.jvm.internal.o.g(data, "data");
        j72.v0 v0Var = this.f430649p;
        if (v0Var != null && (qVar2 = v0Var.f278369d) != null) {
            qVar2.invoke(data, Boolean.valueOf(z16), Boolean.valueOf(z17));
        }
        j72.c2 c2Var = this.f430650q;
        if (c2Var == null || (qVar = c2Var.f278139i) == null) {
            return;
        }
        qVar.invoke(data, Boolean.valueOf(z16), Boolean.valueOf(z17));
    }

    @Override // d72.e
    public boolean onBackPress() {
        com.tencent.mm.sdk.platformtools.m2.j(this.f430646m, "onBackPress", null);
        View view = this.f430647n;
        if (!(view != null && view.getVisibility() == 0)) {
            return false;
        }
        N3();
        return true;
    }

    @Override // com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController
    public void onLiveActivate() {
    }

    @Override // d72.b, com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController
    public void onViewUnmount(ViewGroup pluginLayout) {
        kotlin.jvm.internal.o.g(pluginLayout, "pluginLayout");
        com.tencent.mm.sdk.platformtools.m2.j(this.f430646m, "onViewUnmount", null);
        this.f208505i = null;
        N3();
    }
}
