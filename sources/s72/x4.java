package s72;

import android.view.View;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import java.util.ArrayList;
import java.util.Collections;
import wq4.g36;
import wq4.jp1;

/* loaded from: classes2.dex */
public final class x4 extends u42.c {

    /* renamed from: e, reason: collision with root package name */
    public final String f353467e;

    /* renamed from: f, reason: collision with root package name */
    public int f353468f;

    /* renamed from: g, reason: collision with root package name */
    public int f353469g;

    /* renamed from: h, reason: collision with root package name */
    public final int f353470h;

    /* renamed from: i, reason: collision with root package name */
    public int f353471i;

    /* renamed from: m, reason: collision with root package name */
    public r4 f353472m;

    /* renamed from: n, reason: collision with root package name */
    public g36 f353473n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x4(u42.g store) {
        super(store);
        kotlin.jvm.internal.o.g(store, "store");
        this.f353467e = "Finder.LiveEntryController";
        this.f353468f = 2;
        this.f353470h = 3;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0016  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object M3(s72.x4 r5, android.view.View r6, long r7, kotlin.coroutines.Continuation r9) {
        /*
            r5.getClass()
            boolean r0 = r9 instanceof s72.s4
            if (r0 == 0) goto L16
            r0 = r9
            s72.s4 r0 = (s72.s4) r0
            int r1 = r0.f353313g
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L16
            int r1 = r1 - r2
            r0.f353313g = r1
            goto L1b
        L16:
            s72.s4 r0 = new s72.s4
            r0.<init>(r5, r9)
        L1b:
            java.lang.Object r5 = r0.f353311e
            uh5.a r9 = uh5.a.f373049d
            int r1 = r0.f353313g
            r2 = 1
            if (r1 == 0) goto L36
            if (r1 != r2) goto L2e
            java.lang.Object r6 = r0.f353310d
            android.view.View r6 = (android.view.View) r6
            kotlin.ResultKt.throwOnFailure(r5)
            goto L4a
        L2e:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L36:
            kotlin.ResultKt.throwOnFailure(r5)
            r3 = 0
            int r5 = (r7 > r3 ? 1 : (r7 == r3 ? 0 : -1))
            if (r5 <= 0) goto L6f
            r0.f353310d = r6
            r0.f353313g = r2
            java.lang.Object r5 = kotlinx.coroutines.j1.b(r7, r0)
            if (r5 != r9) goto L4a
            goto L71
        L4a:
            if (r6 == 0) goto L55
            android.view.ViewPropertyAnimator r5 = r6.animate()
            if (r5 == 0) goto L55
            r5.cancel()
        L55:
            if (r6 == 0) goto L6f
            android.view.ViewPropertyAnimator r5 = r6.animate()
            if (r5 == 0) goto L6f
            r6 = 0
            android.view.ViewPropertyAnimator r5 = r5.alpha(r6)
            if (r5 == 0) goto L6f
            r6 = 300(0x12c, double:1.48E-321)
            android.view.ViewPropertyAnimator r5 = r5.setDuration(r6)
            if (r5 == 0) goto L6f
            r5.start()
        L6f:
            oh5.f0 r9 = oh5.f0.f319900a
        L71:
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: s72.x4.M3(s72.x4, android.view.View, long, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0019  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object N3(s72.x4 r14, android.view.View r15, long r16, kotlin.coroutines.Continuation r18) {
        /*
            Method dump skipped, instructions count: 372
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: s72.x4.N3(s72.x4, android.view.View, long, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x014d  */
    @Override // u42.c
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void C3() {
        /*
            Method dump skipped, instructions count: 574
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: s72.x4.C3():void");
    }

    @Override // u42.c
    public void D3() {
        FinderItem feedObject;
        jp1 liveInfo;
        u42.g gVar = this.f369882d;
        BaseFinderFeed baseFinderFeed = gVar.f369889h;
        if ((baseFinderFeed == null || (feedObject = baseFinderFeed.getFeedObject()) == null || (liveInfo = feedObject.getLiveInfo()) == null || liveInfo.getInteger(2) != 2) ? false : true) {
            return;
        }
        v42.e eVar = (v42.e) B3(v42.e.class);
        View viewM3 = eVar != null ? ((v32.l) eVar).M3() : null;
        if (viewM3 != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            View view = viewM3;
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/convert/convertcontroller/LiveEntryController", "onFocusFeedCenter", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewM3.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/finder/live/convert/convertcontroller/LiveEntryController", "onFocusFeedCenter", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        kotlinx.coroutines.x0 x0Var = gVar.f369888g;
        if (x0Var != null) {
            kotlinx.coroutines.l.d(x0Var, null, null, new w4(viewM3, this, null), 3, null);
        }
    }

    @Override // u42.c
    public void I3() {
        v42.e eVar = (v42.e) B3(v42.e.class);
        View viewM3 = eVar != null ? ((v32.l) eVar).M3() : null;
        if (viewM3 == null) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(viewM3, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/convert/convertcontroller/LiveEntryController", "onUnFocusFeedCenter", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewM3.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(viewM3, "com/tencent/mm/plugin/finder/live/convert/convertcontroller/LiveEntryController", "onUnFocusFeedCenter", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }
}
