package com.tencent.mm.plugin.finder.live.widget;

import android.content.res.Resources;
import android.view.View;
import android.widget.CheckBox;
import android.widget.TextView;
import com.tencent.mm.R;
import java.util.ArrayList;
import java.util.Collections;
import kotlin.coroutines.Continuation;
import wq4.hu1;

/* loaded from: classes3.dex */
public final class np implements kotlinx.coroutines.flow.k {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ rp f112622d;

    public np(rp rpVar) {
        this.f112622d = rpVar;
    }

    @Override // kotlinx.coroutines.flow.k
    public Object emit(Object obj, Continuation continuation) throws Resources.NotFoundException {
        hu1 hu1Var = (hu1) obj;
        rp rpVar = this.f112622d;
        int i16 = 1;
        if (rpVar.f113071o == null) {
            View viewF3 = rpVar.F3(R.id.l0j);
            rpVar.f113071o = viewF3;
            if (viewF3 != null) {
                viewF3.setOnClickListener(new lp(rpVar));
            }
            View view = rpVar.f113071o;
            CheckBox checkBox = view != null ? (CheckBox) view.findViewById(R.id.l0i) : null;
            rpVar.f113072p = checkBox;
            if (checkBox != null) {
                checkBox.setOnCheckedChangeListener(new mp(rpVar));
            }
            View view2 = rpVar.f113071o;
            TextView textView = view2 != null ? (TextView) view2.findViewById(R.id.l0k) : null;
            rpVar.f113073q = textView;
            if (textView != null) {
                rpVar.R3(textView, hu1Var, null);
            }
            Object objM = rg0.j1.u().d().m(com.tencent.mm.storage.y2.USERINFO_FINDER_LIVE_PRECHECK_BOOLEAN_SYNC, Boolean.FALSE);
            kotlin.jvm.internal.o.e(objM, "null cannot be cast to non-null type kotlin.Boolean");
            boolean zBooleanValue = ((Boolean) objM).booleanValue();
            com.tencent.mm.sdk.platformtools.m2.j("FinderLivePostLicenseWidget", "checkLicenseState hasShowLicense:" + zBooleanValue + ", licenseState:" + rpVar.P3(), null);
            View view3 = rpVar.f113071o;
            if (view3 != null) {
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(0);
                Collections.reverse(arrayList);
                ie0.a.d(view3, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/widget/FinderLivePostLicenseWidget", "checkLicenseState", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view3.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(view3, "com/tencent/mm/plugin/finder/live/widget/FinderLivePostLicenseWidget", "checkLicenseState", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
            if (zBooleanValue) {
                View view4 = rpVar.f113071o;
                if (view4 != null) {
                    view4.performClick();
                }
            } else {
                ((yc2.h0) bv4.n0.c(yc2.h0.class)).getClass();
                yc2.h4 h4Var = yc2.h0.f433913i;
                if (!h4Var.U) {
                    ((yc2.h0) bv4.n0.c(yc2.h0.class)).getClass();
                    if (!h4Var.V) {
                        if (rpVar.P3() == 1) {
                            View view5 = rpVar.f113071o;
                            if (view5 != null) {
                                view5.performClick();
                            }
                            yc2.g3[] g3VarArr = yc2.g3.f433899d;
                        } else {
                            yc2.g3[] g3VarArr2 = yc2.g3.f433899d;
                            i16 = 2;
                        }
                        bv4.m mVarC = bv4.n0.c(yc2.h0.class);
                        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
                        pp2.qa qaVar = (pp2.qa) mVarC;
                        yc2.a1 a1Var = yc2.a1.f433727e;
                        pp2.qa.wf(qaVar, 10L, String.valueOf(i16), null, 4, null);
                        ((yc2.h0) bv4.n0.c(yc2.h0.class)).getClass();
                        h4Var.L = i16;
                    }
                }
            }
        } else {
            CheckBox checkBox2 = rpVar.f113072p;
            if (checkBox2 != null) {
                checkBox2.setChecked(rpVar.P3() == 1);
            }
            TextView textView2 = rpVar.f113073q;
            if (textView2 != null) {
                rpVar.R3(textView2, hu1Var, null);
            }
        }
        return oh5.f0.f319900a;
    }
}
