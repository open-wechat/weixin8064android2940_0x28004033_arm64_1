package com.tencent.mm.plugin.finder.live.widget;

import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.widget.MMEditText;
import java.util.ArrayList;
import java.util.Collections;
import wq4.oj1;

/* loaded from: classes3.dex */
public final class mh extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ uh f112503d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mh(uh uhVar) {
        super(0);
        this.f112503d = uhVar;
    }

    @Override // di5.a
    public Object invoke() {
        mh mhVar;
        wq4.um umVar;
        oh5.f0 f0Var;
        oj1 oj1Var;
        zd2.f2 f2Var = (zd2.f2) qb2.nc.f334681a.i(zd2.f2.class);
        if (f2Var == null || (oj1Var = f2Var.f443767g) == null) {
            mhVar = this;
            umVar = null;
        } else {
            umVar = (wq4.um) oj1Var.getCustom(7);
            mhVar = this;
        }
        uh uhVar = mhVar.f112503d;
        uhVar.getClass();
        Context context = uhVar.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        re reVar = new re(context);
        reVar.f113044y = new ph(uhVar);
        reVar.f113043x = umVar;
        reVar.u();
        Context context2 = reVar.f111732d;
        MMActivity mMActivity = context2 instanceof MMActivity ? (MMActivity) context2 : null;
        if (mMActivity != null) {
            com.tencent.mm.plugin.finder.live.viewmodel.h3 h3Var = (com.tencent.mm.plugin.finder.live.viewmodel.h3) d05.z.f207384a.a(mMActivity).a(com.tencent.mm.plugin.finder.live.viewmodel.h3.class);
            h3Var.getClass();
            ArrayList arrayList = h3Var.f110678d;
            if (!arrayList.contains(reVar)) {
                arrayList.add(reVar);
            }
        }
        wq4.um umVar2 = reVar.f113043x;
        oh5.f0 f0Var2 = oh5.f0.f319900a;
        if (umVar2 != null) {
            MMEditText mMEditText = reVar.f113030h;
            if (mMEditText == null) {
                kotlin.jvm.internal.o.o("editView");
                throw null;
            }
            boolean z16 = true;
            mMEditText.setText(umVar2.getString(1));
            reVar.f113041v = umVar2.getString(2);
            String string = umVar2.getString(2);
            if (string != null && string.length() != 0) {
                z16 = false;
            }
            if (z16) {
                View view = reVar.f113031i;
                if (view == null) {
                    kotlin.jvm.internal.o.o("goSelectPhotoView");
                    throw null;
                }
                ArrayList arrayList2 = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList2.add(0);
                Collections.reverse(arrayList2);
                ie0.a.d(view, arrayList2.toArray(), "com/tencent/mm/plugin/finder/live/widget/FinderLiveFansClubAnnouncementEditPanel", "updateContent", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view.setVisibility(((Integer) arrayList2.get(0)).intValue());
                ie0.a.f(view, "com/tencent/mm/plugin/finder/live/widget/FinderLiveFansClubAnnouncementEditPanel", "updateContent", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                View view2 = reVar.f113032m;
                if (view2 == null) {
                    kotlin.jvm.internal.o.o("coverContainer");
                    throw null;
                }
                ArrayList arrayList3 = new ArrayList();
                arrayList3.add(8);
                Collections.reverse(arrayList3);
                ie0.a.d(view2, arrayList3.toArray(), "com/tencent/mm/plugin/finder/live/widget/FinderLiveFansClubAnnouncementEditPanel", "updateContent", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view2.setVisibility(((Integer) arrayList3.get(0)).intValue());
                ie0.a.f(view2, "com/tencent/mm/plugin/finder/live/widget/FinderLiveFansClubAnnouncementEditPanel", "updateContent", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            } else {
                oe2.p1 p1Var = oe2.p1.f319052a;
                fj0.d dVarE = p1Var.e();
                oe2.z3 z3Var = new oe2.z3(umVar2.getString(2), com.tencent.mm.plugin.finder.storage.f40.f119622f);
                ImageView imageView = reVar.f113033n;
                if (imageView == null) {
                    kotlin.jvm.internal.o.o("currentCoverView");
                    throw null;
                }
                dVarE.c(z3Var, imageView, p1Var.h(oe2.o1.f319037s));
                View view3 = reVar.f113032m;
                if (view3 == null) {
                    kotlin.jvm.internal.o.o("coverContainer");
                    throw null;
                }
                ArrayList arrayList4 = new ArrayList();
                ThreadLocal threadLocal2 = je0.c.f279565a;
                arrayList4.add(0);
                Collections.reverse(arrayList4);
                ie0.a.d(view3, arrayList4.toArray(), "com/tencent/mm/plugin/finder/live/widget/FinderLiveFansClubAnnouncementEditPanel", "updateContent", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view3.setVisibility(((Integer) arrayList4.get(0)).intValue());
                ie0.a.f(view3, "com/tencent/mm/plugin/finder/live/widget/FinderLiveFansClubAnnouncementEditPanel", "updateContent", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                View view4 = reVar.f113031i;
                if (view4 == null) {
                    kotlin.jvm.internal.o.o("goSelectPhotoView");
                    throw null;
                }
                ArrayList arrayList5 = new ArrayList();
                arrayList5.add(8);
                Collections.reverse(arrayList5);
                ie0.a.d(view4, arrayList5.toArray(), "com/tencent/mm/plugin/finder/live/widget/FinderLiveFansClubAnnouncementEditPanel", "updateContent", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view4.setVisibility(((Integer) arrayList5.get(0)).intValue());
                ie0.a.f(view4, "com/tencent/mm/plugin/finder/live/widget/FinderLiveFansClubAnnouncementEditPanel", "updateContent", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
            reVar.f113039t = umVar2.getInteger(3);
            reVar.f113040u = umVar2.getInteger(0);
            TextView textView = reVar.f113038s;
            if (textView == null) {
                kotlin.jvm.internal.o.o("visibilityDescTv");
                throw null;
            }
            textView.setText(reVar.x(reVar.f113039t));
            f0Var = f0Var2;
        } else {
            f0Var = null;
        }
        if (f0Var == null) {
            MMEditText mMEditText2 = reVar.f113030h;
            if (mMEditText2 == null) {
                kotlin.jvm.internal.o.o("editView");
                throw null;
            }
            mMEditText2.setText("");
            View view5 = reVar.f113032m;
            if (view5 == null) {
                kotlin.jvm.internal.o.o("coverContainer");
                throw null;
            }
            ArrayList arrayList6 = new ArrayList();
            ThreadLocal threadLocal3 = je0.c.f279565a;
            arrayList6.add(8);
            Collections.reverse(arrayList6);
            ie0.a.d(view5, arrayList6.toArray(), "com/tencent/mm/plugin/finder/live/widget/FinderLiveFansClubAnnouncementEditPanel", "updateContent", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view5.setVisibility(((Integer) arrayList6.get(0)).intValue());
            ie0.a.f(view5, "com/tencent/mm/plugin/finder/live/widget/FinderLiveFansClubAnnouncementEditPanel", "updateContent", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            View view6 = reVar.f113031i;
            if (view6 == null) {
                kotlin.jvm.internal.o.o("goSelectPhotoView");
                throw null;
            }
            ArrayList arrayList7 = new ArrayList();
            arrayList7.add(0);
            Collections.reverse(arrayList7);
            ie0.a.d(view6, arrayList7.toArray(), "com/tencent/mm/plugin/finder/live/widget/FinderLiveFansClubAnnouncementEditPanel", "updateContent", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view6.setVisibility(((Integer) arrayList7.get(0)).intValue());
            ie0.a.f(view6, "com/tencent/mm/plugin/finder/live/widget/FinderLiveFansClubAnnouncementEditPanel", "updateContent", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            TextView textView2 = reVar.f113038s;
            if (textView2 == null) {
                kotlin.jvm.internal.o.o("visibilityDescTv");
                throw null;
            }
            textView2.setText(reVar.x(reVar.f113039t));
        }
        reVar.z();
        return f0Var2;
    }
}
