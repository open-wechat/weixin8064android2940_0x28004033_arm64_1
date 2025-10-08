package com.tencent.mm.plugin.finder.ui;

import android.text.Editable;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.CheckBox;
import android.widget.EditText;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.midas.comm.log.util.APLogFileUtil;
import com.tencent.mm.R;
import com.tencent.mm.autogen.mmdata.rpt.FinderCreateButtonClickStruct;
import com.tencent.mm.ui.widget.MMSwitchBtn;
import java.util.ArrayList;

/* loaded from: classes9.dex */
public final class p3 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderCreateContactUI f121906d;

    public p3(FinderCreateContactUI finderCreateContactUI) {
        this.f121906d = finderCreateContactUI;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws Throwable {
        oh5.f0 f0Var;
        String string;
        String string2;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/ui/FinderCreateContactUI$initCreateBtn$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderCreateContactUI", "doClick create contact btn", null);
        FinderCreateContactUI finderCreateContactUI = this.f121906d;
        if (finderCreateContactUI.X != null) {
            com.tencent.mm.plugin.finder.assist.v5 v5Var = com.tencent.mm.plugin.finder.assist.v5.f97131d;
            AppCompatActivity context = finderCreateContactUI.getContext();
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            if (!v5Var.c(context, 1, new o3(finderCreateContactUI))) {
                com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderCreateContactUI", "doClick create contact btn,bind phone return", null);
                ie0.a.h(this, "com/tencent/mm/plugin/finder/ui/FinderCreateContactUI$initCreateBtn$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
                return;
            }
            f0Var = oh5.f0.f319900a;
        } else {
            f0Var = null;
        }
        if (f0Var == null) {
            com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderCreateContactUI", "doClick create contact btn,prepareResp = null", null);
            ie0.a.h(this, "com/tencent/mm/plugin/finder/ui/FinderCreateContactUI$initCreateBtn$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            return;
        }
        FinderCreateButtonClickStruct finderCreateButtonClickStruct = new FinderCreateButtonClickStruct();
        String strYa = ((by1.g) ((iw1.f0) bv4.n0.c(iw1.f0.class))).ya();
        String str = "";
        if (strYa == null) {
            strYa = "";
        }
        finderCreateButtonClickStruct.f53847d = finderCreateButtonClickStruct.b("SessionId", strYa, true);
        finderCreateButtonClickStruct.f53855l = finderCreateContactUI.S;
        String string3 = finderCreateContactUI.getResources().getString(R.string.a6x);
        kotlin.jvm.internal.o.f(string3, "getString(...)");
        String string4 = finderCreateContactUI.getResources().getString(R.string.er6);
        kotlin.jvm.internal.o.f(string4, "getString(...)");
        String string5 = finderCreateContactUI.getResources().getString(R.string.f48867iy4);
        kotlin.jvm.internal.o.f(string5, "getString(...)");
        String string6 = finderCreateContactUI.getResources().getString(R.string.iqg);
        kotlin.jvm.internal.o.f(string6, "getString(...)");
        a3 a3Var = FinderCreateContactUI.f120842x1;
        String str2 = finderCreateContactUI.C;
        if (str2 == null) {
            str2 = "";
        }
        FinderCreateContactUI.f120843y1 = str2;
        EditText editText = finderCreateContactUI.f120855t;
        if (editText == null) {
            kotlin.jvm.internal.o.o("nickEdt");
            throw null;
        }
        Editable text = editText.getText();
        if (text != null && (string = text.toString()) != null && (string2 = wk5.n0.q0(string).toString()) != null) {
            str = string2;
        }
        FinderCreateContactUI.f120844z1 = str;
        FinderCreateContactUI.I1 = ((MMSwitchBtn) ((oh5.n) finderCreateContactUI.f120850q1).getValue()).f197967x;
        ArrayList arrayList2 = new ArrayList();
        if (com.tencent.mm.ui.tools.q3.f(FinderCreateContactUI.f120844z1) > finderCreateContactUI.Y) {
            arrayList2.add(string4);
        }
        ArrayList arrayList3 = new ArrayList();
        if (FinderCreateContactUI.f120843y1.length() == 0) {
            arrayList3.add(string3);
        } else {
            finderCreateButtonClickStruct.f53851h = 1L;
        }
        if (FinderCreateContactUI.f120844z1.length() == 0) {
            arrayList3.add(string4);
        } else {
            finderCreateButtonClickStruct.f53852i = 1L;
        }
        if (!finderCreateContactUI.f120856t1) {
            if (FinderCreateContactUI.A1.length() == 0) {
                arrayList3.add(string5);
            } else {
                finderCreateButtonClickStruct.f53853j = 1L;
            }
            if (com.tencent.mm.sdk.platformtools.x8.K0(FinderCreateContactUI.F1)) {
                arrayList3.add(string6);
            } else {
                finderCreateButtonClickStruct.f53854k = 1L;
            }
        }
        if (!arrayList2.isEmpty()) {
            String strC1 = com.tencent.mm.sdk.platformtools.x8.c1(arrayList2, finderCreateContactUI.getString(R.string.f47273cu1));
            String string7 = finderCreateContactUI.getString(R.string.d0z, strC1);
            kotlin.jvm.internal.o.f(string7, "getString(...)");
            FinderCreateContactUI.d7(finderCreateContactUI, string7, null, null, 6, null);
            finderCreateButtonClickStruct.f53848e = 2L;
            finderCreateButtonClickStruct.f53849f = 1L;
            finderCreateButtonClickStruct.f53850g = finderCreateButtonClickStruct.b("FailReasonWording", finderCreateContactUI.getString(R.string.d0z, strC1), true);
        } else if (arrayList3.isEmpty()) {
            CheckBox checkBox = finderCreateContactUI.P;
            if (checkBox == null) {
                kotlin.jvm.internal.o.o("tipsCheckCB");
                throw null;
            }
            if (checkBox.isChecked()) {
                com.tencent.mm.plugin.report.service.g0.INSTANCE.B(1279L, 31L, 1L);
                com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderCreateContactUI", "createContact avatarPath " + finderCreateContactUI.C + " length=" + (com.tencent.mm.vfs.w6.l(FinderCreateContactUI.f120843y1) / 1024), FinderCreateContactUI.f120843y1);
                String strQ = com.tencent.mm.vfs.w6.q(FinderCreateContactUI.f120843y1);
                int iL = (int) com.tencent.mm.vfs.w6.l(FinderCreateContactUI.f120843y1);
                String strA = a3Var.a(strQ, iL);
                String str3 = (String) FinderCreateContactUI.K1.get(strA);
                if ((strA.length() == 0) || str3 == null) {
                    bv4.m mVarC = bv4.n0.c(ap.i.class);
                    kotlin.jvm.internal.o.f(mVarC, "getService(...)");
                    ap.m0.g((ap.i) mVarC, FinderCreateContactUI.f120843y1, 1, (28 & 4) != 0 ? null : strQ, (28 & 8) != 0 ? 0 : iL, (28 & 16) != 0 ? null : null, (28 & 32) != 0 ? null : new d3(finderCreateContactUI), (28 & 64) != 0 ? null : new f3(finderCreateContactUI));
                } else {
                    finderCreateContactUI.X6(str3);
                }
                finderCreateContactUI.R = tw4.e1.P(finderCreateContactUI, "", finderCreateContactUI.getString(R.string.f46524yb), false, true, null);
                finderCreateButtonClickStruct.f53848e = 1L;
            } else {
                com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderCreateContactUI", "not check agreement", null);
                String string8 = finderCreateContactUI.getString(R.string.ckk);
                kotlin.jvm.internal.o.f(string8, "getString(...)");
                FinderCreateContactUI.d7(finderCreateContactUI, string8, null, null, 6, null);
                Animation animationLoadAnimation = AnimationUtils.loadAnimation(finderCreateContactUI, R.anim.f34582y);
                View view2 = finderCreateContactUI.M;
                if (view2 == null) {
                    kotlin.jvm.internal.o.o("tipsContainer");
                    throw null;
                }
                view2.startAnimation(animationLoadAnimation);
                finderCreateButtonClickStruct.f53848e = 2L;
                finderCreateButtonClickStruct.f53849f = 3L;
                finderCreateButtonClickStruct.f53850g = finderCreateButtonClickStruct.b("FailReasonWording", finderCreateContactUI.getString(R.string.ckk), true);
            }
        } else {
            com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderCreateContactUI", "empty attr " + arrayList3, null);
            String strC12 = com.tencent.mm.sdk.platformtools.x8.c1(arrayList3, finderCreateContactUI.getString(R.string.f47273cu1));
            String string9 = finderCreateContactUI.getString(R.string.d0y, strC12);
            kotlin.jvm.internal.o.f(string9, "getString(...)");
            FinderCreateContactUI.d7(finderCreateContactUI, string9, null, null, 6, null);
            finderCreateButtonClickStruct.f53848e = 2L;
            finderCreateButtonClickStruct.f53849f = 2L;
            finderCreateButtonClickStruct.f53850g = finderCreateButtonClickStruct.b("FailReasonWording", finderCreateContactUI.getString(R.string.d0y, strC12), true);
        }
        finderCreateButtonClickStruct.k();
        String strN = finderCreateButtonClickStruct.n();
        kotlin.jvm.internal.o.f(strN, "toShowString(...)");
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderCreateContactUI", "report19815 ".concat(wk5.i0.r(strN, APLogFileUtil.SEPARATOR_LINE, " ", false)), null);
        FinderCreateContactUI.T6(finderCreateContactUI, 1);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/ui/FinderCreateContactUI$initCreateBtn$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
