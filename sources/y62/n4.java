package y62;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* loaded from: classes.dex */
public final class n4 {

    /* renamed from: a */
    public final View f431308a;

    /* renamed from: b */
    public final List f431309b;

    /* renamed from: c */
    public final View f431310c;

    /* renamed from: d */
    public final View f431311d;

    /* renamed from: e */
    public final ImageView f431312e;

    /* renamed from: f */
    public final TextView f431313f;

    /* renamed from: g */
    public int f431314g;

    /* renamed from: h */
    public kotlinx.coroutines.q2 f431315h;

    /* renamed from: i */
    public final /* synthetic */ u4 f431316i;

    public n4(u4 u4Var, View rootView, List gestureInfoList) {
        kotlin.jvm.internal.o.g(rootView, "rootView");
        kotlin.jvm.internal.o.g(gestureInfoList, "gestureInfoList");
        this.f431316i = u4Var;
        this.f431308a = rootView;
        this.f431309b = gestureInfoList;
        View viewFindViewById = rootView.findViewById(R.id.iqx);
        this.f431310c = viewFindViewById;
        View viewFindViewById2 = viewFindViewById.findViewById(R.id.iqy);
        this.f431311d = viewFindViewById2;
        this.f431312e = (ImageView) viewFindViewById2.findViewById(R.id.oab);
        this.f431313f = (TextView) viewFindViewById2.findViewById(R.id.oac);
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/controller/GestureEffectAnchorSettingController$LoopTips", "<init>", "(Lcom/tencent/mm/plugin/finder/live/controller/GestureEffectAnchorSettingController;Landroid/view/View;Ljava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/finder/live/controller/GestureEffectAnchorSettingController$LoopTips", "<init>", "(Lcom/tencent/mm/plugin/finder/live/controller/GestureEffectAnchorSettingController;Landroid/view/View;Ljava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x0016  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object a(y62.n4 r6, kotlin.coroutines.Continuation r7) {
        /*
            r6.getClass()
            boolean r0 = r7 instanceof y62.k4
            if (r0 == 0) goto L16
            r0 = r7
            y62.k4 r0 = (y62.k4) r0
            int r1 = r0.f431080h
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L16
            int r1 = r1 - r2
            r0.f431080h = r1
            goto L1b
        L16:
            y62.k4 r0 = new y62.k4
            r0.<init>(r6, r7)
        L1b:
            java.lang.Object r7 = r0.f431078f
            uh5.a r1 = uh5.a.f373049d
            int r2 = r0.f431080h
            r3 = 1
            if (r2 == 0) goto L3e
            if (r2 != r3) goto L36
            java.lang.Object r6 = r0.f431077e
            wq4.rk1 r6 = (wq4.rk1) r6
            java.lang.Object r0 = r0.f431076d
            y62.n4 r0 = (y62.n4) r0
            kotlin.ResultKt.throwOnFailure(r7)
            r5 = r7
            r7 = r6
            r6 = r0
            r0 = r5
            goto L64
        L36:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L3e:
            kotlin.ResultKt.throwOnFailure(r7)
            int r7 = r6.f431314g
            java.util.List r2 = r6.f431309b
            int r4 = r2.size()
            int r7 = r7 % r4
            java.lang.Object r7 = ph5.n0.Y(r2, r7)
            wq4.rk1 r7 = (wq4.rk1) r7
            if (r7 != 0) goto L55
            java.lang.Boolean r1 = java.lang.Boolean.FALSE
            goto La7
        L55:
            h82.x r2 = h82.x.f259883a
            r0.f431076d = r6
            r0.f431077e = r7
            r0.f431080h = r3
            java.lang.Object r0 = r2.f(r7, r0)
            if (r0 != r1) goto L64
            goto La7
        L64:
            h82.e r0 = (h82.e) r0
            if (r0 != 0) goto L6b
            java.lang.Boolean r1 = java.lang.Boolean.FALSE
            goto La7
        L6b:
            android.widget.TextView r1 = r6.f431313f
            r2 = 4
            java.lang.String r3 = r7.getString(r2)
            if (r3 == 0) goto L75
            goto L77
        L75:
            java.lang.String r3 = ""
        L77:
            r1.setText(r3)
            java.lang.String r0 = r0.f259822a
            android.graphics.Bitmap r1 = com.tencent.mm.graphics.e.c(r0)
            android.widget.ImageView r6 = r6.f431312e
            r6.setImageBitmap(r1)
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            java.lang.String r1 = "loop tips bindData, "
            r6.<init>(r1)
            java.lang.String r7 = r7.getString(r2)
            r6.append(r7)
            java.lang.String r7 = ", "
            r6.append(r7)
            r6.append(r0)
            java.lang.String r6 = r6.toString()
            r7 = 0
            java.lang.String r0 = "Finder.GestureEffectAnchorSettingController"
            com.tencent.mm.sdk.platformtools.m2.j(r0, r6, r7)
            java.lang.Boolean r1 = java.lang.Boolean.TRUE
        La7:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: y62.n4.a(y62.n4, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final void b() {
        List list = this.f431309b;
        if (list.isEmpty() || ((zd2.v0) this.f431316i.business(zd2.v0.class)).W4()) {
            View view = this.f431310c;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/controller/GestureEffectAnchorSettingController$LoopTips", "startLoop", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/finder/live/controller/GestureEffectAnchorSettingController$LoopTips", "startLoop", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            return;
        }
        com.tencent.mm.storage.r2 r2VarD = rg0.j1.u().d();
        com.tencent.mm.storage.y2 y2Var = com.tencent.mm.storage.y2.USERINFO_FINDER_LIVE_ANCHOR_HAS_SWITCH_GESTURE_TIPS_BOOLEAN_SYNC;
        if (r2VarD.o(y2Var, false)) {
            com.tencent.mm.sdk.platformtools.m2.j("Finder.GestureEffectAnchorSettingController", "startLoop but hasShown", null);
            return;
        }
        rg0.j1.u().d().x(y2Var, Boolean.TRUE);
        kotlinx.coroutines.q2 q2Var = this.f431315h;
        if (q2Var != null) {
            kotlinx.coroutines.o2.a(q2Var, null, 1, null);
        }
        this.f431311d.animate().cancel();
        this.f431314g = 0;
        View view2 = this.f431310c;
        ArrayList arrayList2 = new ArrayList();
        ThreadLocal threadLocal2 = je0.c.f279565a;
        arrayList2.add(0);
        Collections.reverse(arrayList2);
        ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/finder/live/controller/GestureEffectAnchorSettingController$LoopTips", "startLoop", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(view2, "com/tencent/mm/plugin/finder/live/controller/GestureEffectAnchorSettingController$LoopTips", "startLoop", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        this.f431315h = ld2.u.d(this.f431316i, null, null, new m4(this, list.size() > 1, null), 3, null);
    }

    public final void c() {
        kotlinx.coroutines.q2 q2Var = this.f431315h;
        if (q2Var != null) {
            kotlinx.coroutines.o2.a(q2Var, null, 1, null);
        }
        this.f431311d.animate().cancel();
        this.f431314g = 0;
        View view = this.f431310c;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/controller/GestureEffectAnchorSettingController$LoopTips", "stopLoop", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/finder/live/controller/GestureEffectAnchorSettingController$LoopTips", "stopLoop", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }
}
