package com.tencent.mm.plugin.webwx.ui;

import android.animation.Animator;
import android.animation.AnimatorInflater;
import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import androidx.recyclerview.widget.c2;
import androidx.recyclerview.widget.h3;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.ad;
import com.tencent.mm.ui.widget.progress.MMProgressWheel;
import java.util.ArrayList;
import java.util.Collections;
import nt0.w1;

/* loaded from: classes7.dex */
public final class m extends c2 {

    /* renamed from: d, reason: collision with root package name */
    public final ArrayList f177852d;

    /* renamed from: e, reason: collision with root package name */
    public int f177853e;

    /* renamed from: f, reason: collision with root package name */
    public final r f177854f;

    public m(ArrayList onlineInfoList, int i16, r rVar) {
        kotlin.jvm.internal.o.g(onlineInfoList, "onlineInfoList");
        this.f177852d = onlineInfoList;
        this.f177853e = i16;
        this.f177854f = rVar;
    }

    @Override // androidx.recyclerview.widget.c2
    public int getItemCount() {
        return this.f177852d.size();
    }

    @Override // androidx.recyclerview.widget.c2
    public void onBindViewHolder(h3 h3Var, int i16) throws Resources.NotFoundException {
        int i17;
        k0 viewHolder = (k0) h3Var;
        kotlin.jvm.internal.o.g(viewHolder, "viewHolder");
        Object obj = this.f177852d.get(i16);
        kotlin.jvm.internal.o.f(obj, "get(...)");
        q53.k kVar = (q53.k) obj;
        boolean z16 = this.f177853e == i16;
        int i18 = kVar.f400920n;
        RelativeLayout relativeLayout = viewHolder.f177834i;
        if (i18 != 6 || x8.K0(kVar.f333354z)) {
            relativeLayout.setVisibility(8);
        } else {
            relativeLayout.setVisibility(0);
            relativeLayout.setOnClickListener(new s(kVar, viewHolder));
        }
        if (!ho.b.p() || kVar.H) {
            View view = viewHolder.f177839q;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/webwx/ui/LoginDeviceViewHolder", "fillContent", "(Lcom/tencent/mm/plugin/messenger/extdevice/NetSceneGetOnlineInfo$LocalOnlineInfo;IZ)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/webwx/ui/LoginDeviceViewHolder", "fillContent", "(Lcom/tencent/mm/plugin/messenger/extdevice/NetSceneGetOnlineInfo$LocalOnlineInfo;IZ)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewHolder.f177828J = false;
        } else {
            boolean zL = w1.L();
            viewHolder.f177828J = zL;
            viewHolder.i(zL);
            viewHolder.f177840r.setOnClickListener(new v(viewHolder, kVar));
        }
        viewHolder.f177836n.setVisibility(z16 ? 0 : 8);
        viewHolder.f177835m.setRotation(z16 ? 270.0f : 90.0f);
        viewHolder.f177831f.setOnClickListener(new w(kVar, z16, viewHolder, i16));
        m2.j("MicroMsg.LoginDeviceAdapter", kVar.f400920n + ", need hide lock bt : " + kVar.G + ", isLock:" + viewHolder.K + ", isWebWXLocked:" + kVar.f333346J, null);
        boolean z17 = kVar.G;
        LinearLayout linearLayout = viewHolder.f177842t;
        if (z17) {
            linearLayout.setVisibility(8);
        } else {
            linearLayout.setVisibility(0);
            Context context = viewHolder.f177829d;
            Animator animatorLoadAnimator = AnimatorInflater.loadAnimator(context, R.animator.f34807e);
            MMProgressWheel mMProgressWheel = viewHolder.f177846x;
            animatorLoadAnimator.setTarget(mMProgressWheel);
            Animator animatorLoadAnimator2 = AnimatorInflater.loadAnimator(context, R.animator.f34808f);
            animatorLoadAnimator2.setTarget(mMProgressWheel);
            animatorLoadAnimator2.addListener(new x(viewHolder));
            viewHolder.I = animatorLoadAnimator2;
            boolean z18 = kVar.f333346J;
            viewHolder.K = z18;
            viewHolder.j(z18);
            viewHolder.f177843u.setOnClickListener(new z(viewHolder, kVar, animatorLoadAnimator));
        }
        m2.j("MicroMsg.LoginDeviceAdapter", kVar.f400920n + ", need hide file bt:" + kVar.I, null);
        boolean z19 = kVar.I;
        LinearLayout linearLayout2 = viewHolder.f177847y;
        if (z19) {
            linearLayout2.setVisibility(8);
        } else {
            linearLayout2.setVisibility(0);
            viewHolder.f177848z.setOnClickListener(new a0(viewHolder, kVar));
        }
        View view2 = viewHolder.f177839q;
        if (view2.getVisibility() == 0 && linearLayout.getVisibility() == 0 && linearLayout2.getVisibility() == 0) {
            View view3 = viewHolder.G;
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList2.add(0);
            Collections.reverse(arrayList2);
            ie0.a.d(view3, arrayList2.toArray(), "com/tencent/mm/plugin/webwx/ui/LoginDeviceViewHolder", "updateCenterArea", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view3.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(view3, "com/tencent/mm/plugin/webwx/ui/LoginDeviceViewHolder", "updateCenterArea", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            View view4 = viewHolder.H;
            ArrayList arrayList3 = new ArrayList();
            arrayList3.add(0);
            Collections.reverse(arrayList3);
            ie0.a.d(view4, arrayList3.toArray(), "com/tencent/mm/plugin/webwx/ui/LoginDeviceViewHolder", "updateCenterArea", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view4.setVisibility(((Integer) arrayList3.get(0)).intValue());
            ie0.a.f(view4, "com/tencent/mm/plugin/webwx/ui/LoginDeviceViewHolder", "updateCenterArea", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        } else if (view2.getVisibility() == 8 && linearLayout.getVisibility() == 8 && linearLayout2.getVisibility() == 8) {
            View view5 = viewHolder.G;
            ArrayList arrayList4 = new ArrayList();
            ThreadLocal threadLocal3 = je0.c.f279565a;
            arrayList4.add(8);
            Collections.reverse(arrayList4);
            ie0.a.d(view5, arrayList4.toArray(), "com/tencent/mm/plugin/webwx/ui/LoginDeviceViewHolder", "updateCenterArea", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view5.setVisibility(((Integer) arrayList4.get(0)).intValue());
            ie0.a.f(view5, "com/tencent/mm/plugin/webwx/ui/LoginDeviceViewHolder", "updateCenterArea", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            View view6 = viewHolder.H;
            ArrayList arrayList5 = new ArrayList();
            arrayList5.add(8);
            Collections.reverse(arrayList5);
            ie0.a.d(view6, arrayList5.toArray(), "com/tencent/mm/plugin/webwx/ui/LoginDeviceViewHolder", "updateCenterArea", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view6.setVisibility(((Integer) arrayList5.get(0)).intValue());
            ie0.a.f(view6, "com/tencent/mm/plugin/webwx/ui/LoginDeviceViewHolder", "updateCenterArea", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        } else if (view2.getVisibility() == 8 && linearLayout.getVisibility() == 0 && linearLayout2.getVisibility() == 0) {
            View view7 = viewHolder.G;
            ArrayList arrayList6 = new ArrayList();
            ThreadLocal threadLocal4 = je0.c.f279565a;
            arrayList6.add(8);
            Collections.reverse(arrayList6);
            ie0.a.d(view7, arrayList6.toArray(), "com/tencent/mm/plugin/webwx/ui/LoginDeviceViewHolder", "updateCenterArea", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view7.setVisibility(((Integer) arrayList6.get(0)).intValue());
            ie0.a.f(view7, "com/tencent/mm/plugin/webwx/ui/LoginDeviceViewHolder", "updateCenterArea", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            View view8 = viewHolder.H;
            ArrayList arrayList7 = new ArrayList();
            arrayList7.add(0);
            Collections.reverse(arrayList7);
            ie0.a.d(view8, arrayList7.toArray(), "com/tencent/mm/plugin/webwx/ui/LoginDeviceViewHolder", "updateCenterArea", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view8.setVisibility(((Integer) arrayList7.get(0)).intValue());
            ie0.a.f(view8, "com/tencent/mm/plugin/webwx/ui/LoginDeviceViewHolder", "updateCenterArea", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        } else if (view2.getVisibility() == 0 && linearLayout.getVisibility() == 8 && linearLayout2.getVisibility() == 0) {
            View view9 = viewHolder.G;
            ArrayList arrayList8 = new ArrayList();
            ThreadLocal threadLocal5 = je0.c.f279565a;
            arrayList8.add(8);
            Collections.reverse(arrayList8);
            ie0.a.d(view9, arrayList8.toArray(), "com/tencent/mm/plugin/webwx/ui/LoginDeviceViewHolder", "updateCenterArea", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view9.setVisibility(((Integer) arrayList8.get(0)).intValue());
            ie0.a.f(view9, "com/tencent/mm/plugin/webwx/ui/LoginDeviceViewHolder", "updateCenterArea", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            View view10 = viewHolder.H;
            ArrayList arrayList9 = new ArrayList();
            arrayList9.add(0);
            Collections.reverse(arrayList9);
            ie0.a.d(view10, arrayList9.toArray(), "com/tencent/mm/plugin/webwx/ui/LoginDeviceViewHolder", "updateCenterArea", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view10.setVisibility(((Integer) arrayList9.get(0)).intValue());
            ie0.a.f(view10, "com/tencent/mm/plugin/webwx/ui/LoginDeviceViewHolder", "updateCenterArea", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        } else if (view2.getVisibility() == 0 && linearLayout.getVisibility() == 0 && linearLayout2.getVisibility() == 8) {
            View view11 = viewHolder.G;
            ArrayList arrayList10 = new ArrayList();
            ThreadLocal threadLocal6 = je0.c.f279565a;
            arrayList10.add(0);
            Collections.reverse(arrayList10);
            ie0.a.d(view11, arrayList10.toArray(), "com/tencent/mm/plugin/webwx/ui/LoginDeviceViewHolder", "updateCenterArea", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view11.setVisibility(((Integer) arrayList10.get(0)).intValue());
            ie0.a.f(view11, "com/tencent/mm/plugin/webwx/ui/LoginDeviceViewHolder", "updateCenterArea", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            View view12 = viewHolder.H;
            ArrayList arrayList11 = new ArrayList();
            arrayList11.add(8);
            Collections.reverse(arrayList11);
            ie0.a.d(view12, arrayList11.toArray(), "com/tencent/mm/plugin/webwx/ui/LoginDeviceViewHolder", "updateCenterArea", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view12.setVisibility(((Integer) arrayList11.get(0)).intValue());
            ie0.a.f(view12, "com/tencent/mm/plugin/webwx/ui/LoginDeviceViewHolder", "updateCenterArea", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        } else if (view2.getVisibility() == 0 && linearLayout.getVisibility() == 8 && linearLayout2.getVisibility() == 8) {
            View view13 = viewHolder.G;
            ArrayList arrayList12 = new ArrayList();
            ThreadLocal threadLocal7 = je0.c.f279565a;
            arrayList12.add(8);
            Collections.reverse(arrayList12);
            ie0.a.d(view13, arrayList12.toArray(), "com/tencent/mm/plugin/webwx/ui/LoginDeviceViewHolder", "updateCenterArea", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view13.setVisibility(((Integer) arrayList12.get(0)).intValue());
            ie0.a.f(view13, "com/tencent/mm/plugin/webwx/ui/LoginDeviceViewHolder", "updateCenterArea", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            View view14 = viewHolder.H;
            ArrayList arrayList13 = new ArrayList();
            arrayList13.add(8);
            Collections.reverse(arrayList13);
            ie0.a.d(view14, arrayList13.toArray(), "com/tencent/mm/plugin/webwx/ui/LoginDeviceViewHolder", "updateCenterArea", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view14.setVisibility(((Integer) arrayList13.get(0)).intValue());
            ie0.a.f(view14, "com/tencent/mm/plugin/webwx/ui/LoginDeviceViewHolder", "updateCenterArea", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        } else if (view2.getVisibility() == 8 && linearLayout.getVisibility() == 0 && linearLayout2.getVisibility() == 8) {
            View view15 = viewHolder.G;
            ArrayList arrayList14 = new ArrayList();
            ThreadLocal threadLocal8 = je0.c.f279565a;
            arrayList14.add(8);
            Collections.reverse(arrayList14);
            ie0.a.d(view15, arrayList14.toArray(), "com/tencent/mm/plugin/webwx/ui/LoginDeviceViewHolder", "updateCenterArea", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view15.setVisibility(((Integer) arrayList14.get(0)).intValue());
            ie0.a.f(view15, "com/tencent/mm/plugin/webwx/ui/LoginDeviceViewHolder", "updateCenterArea", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            View view16 = viewHolder.H;
            ArrayList arrayList15 = new ArrayList();
            arrayList15.add(8);
            Collections.reverse(arrayList15);
            ie0.a.d(view16, arrayList15.toArray(), "com/tencent/mm/plugin/webwx/ui/LoginDeviceViewHolder", "updateCenterArea", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view16.setVisibility(((Integer) arrayList15.get(0)).intValue());
            ie0.a.f(view16, "com/tencent/mm/plugin/webwx/ui/LoginDeviceViewHolder", "updateCenterArea", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        } else if (view2.getVisibility() == 8 && linearLayout.getVisibility() == 8 && linearLayout2.getVisibility() == 0) {
            View view17 = viewHolder.G;
            ArrayList arrayList16 = new ArrayList();
            ThreadLocal threadLocal9 = je0.c.f279565a;
            arrayList16.add(8);
            Collections.reverse(arrayList16);
            ie0.a.d(view17, arrayList16.toArray(), "com/tencent/mm/plugin/webwx/ui/LoginDeviceViewHolder", "updateCenterArea", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view17.setVisibility(((Integer) arrayList16.get(0)).intValue());
            ie0.a.f(view17, "com/tencent/mm/plugin/webwx/ui/LoginDeviceViewHolder", "updateCenterArea", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            View view18 = viewHolder.H;
            ArrayList arrayList17 = new ArrayList();
            arrayList17.add(8);
            Collections.reverse(arrayList17);
            ie0.a.d(view18, arrayList17.toArray(), "com/tencent/mm/plugin/webwx/ui/LoginDeviceViewHolder", "updateCenterArea", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view18.setVisibility(((Integer) arrayList17.get(0)).intValue());
            ie0.a.f(view18, "com/tencent/mm/plugin/webwx/ui/LoginDeviceViewHolder", "updateCenterArea", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        boolean z26 = kVar.K;
        RelativeLayout relativeLayout2 = viewHolder.C;
        if (z26) {
            relativeLayout2.setVisibility(0);
            viewHolder.D.setChecked(kVar.L);
            relativeLayout2.setOnClickListener(new d0(kVar, viewHolder));
        } else {
            relativeLayout2.setVisibility(8);
        }
        boolean z27 = kVar.M;
        RelativeLayout relativeLayout3 = viewHolder.E;
        if (z27) {
            relativeLayout3.setVisibility(0);
            viewHolder.F.setChecked(kVar.N);
            relativeLayout3.setOnClickListener(new i0(kVar, viewHolder));
            i17 = 8;
        } else {
            i17 = 8;
            relativeLayout3.setVisibility(8);
        }
        int visibility = view2.getVisibility();
        RelativeLayout relativeLayout4 = viewHolder.f177837o;
        if (visibility == i17 && linearLayout.getVisibility() == i17 && linearLayout2.getVisibility() == i17) {
            relativeLayout4.setVisibility(i17);
            View view19 = viewHolder.f177838p;
            ArrayList arrayList18 = new ArrayList();
            ThreadLocal threadLocal10 = je0.c.f279565a;
            arrayList18.add(8);
            Collections.reverse(arrayList18);
            ie0.a.d(view19, arrayList18.toArray(), "com/tencent/mm/plugin/webwx/ui/LoginDeviceViewHolder", "fillContent", "(Lcom/tencent/mm/plugin/messenger/extdevice/NetSceneGetOnlineInfo$LocalOnlineInfo;IZ)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view19.setVisibility(((Integer) arrayList18.get(0)).intValue());
            ie0.a.f(view19, "com/tencent/mm/plugin/webwx/ui/LoginDeviceViewHolder", "fillContent", "(Lcom/tencent/mm/plugin/messenger/extdevice/NetSceneGetOnlineInfo$LocalOnlineInfo;IZ)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        } else {
            relativeLayout4.setVisibility(0);
            View view20 = viewHolder.f177838p;
            ArrayList arrayList19 = new ArrayList();
            ThreadLocal threadLocal11 = je0.c.f279565a;
            arrayList19.add(0);
            Collections.reverse(arrayList19);
            ie0.a.d(view20, arrayList19.toArray(), "com/tencent/mm/plugin/webwx/ui/LoginDeviceViewHolder", "fillContent", "(Lcom/tencent/mm/plugin/messenger/extdevice/NetSceneGetOnlineInfo$LocalOnlineInfo;IZ)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view20.setVisibility(((Integer) arrayList19.get(0)).intValue());
            ie0.a.f(view20, "com/tencent/mm/plugin/webwx/ui/LoginDeviceViewHolder", "fillContent", "(Lcom/tencent/mm/plugin/messenger/extdevice/NetSceneGetOnlineInfo$LocalOnlineInfo;IZ)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        if (!x8.K0(kVar.f333353y)) {
            viewHolder.B.setText(kVar.f333353y);
        }
        viewHolder.A.setOnClickListener(new j0(kVar, viewHolder));
        viewHolder.k(kVar);
    }

    @Override // androidx.recyclerview.widget.c2
    public h3 onCreateViewHolder(ViewGroup viewGroup, int i16) {
        kotlin.jvm.internal.o.g(viewGroup, "viewGroup");
        Context context = viewGroup.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        View viewInflate = ad.b(viewGroup.getContext()).inflate(R.layout.bsx, viewGroup, false);
        kotlin.jvm.internal.o.f(viewInflate, "inflate(...)");
        return new k0(context, viewInflate, this.f177854f);
    }
}
