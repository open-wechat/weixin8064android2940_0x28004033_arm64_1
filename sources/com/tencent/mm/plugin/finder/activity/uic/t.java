package com.tencent.mm.plugin.finder.activity.uic;

import android.app.Activity;
import android.content.res.Resources;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.view.w2;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.widget.dialog.r3;
import java.util.ArrayList;
import org.json.JSONException;
import tw4.u7;
import wq4.sw0;
import wq4.vr2;

/* loaded from: classes.dex */
public final class t implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderActivityParticipateUIC f96459d;

    public t(FinderActivityParticipateUIC finderActivityParticipateUIC) {
        this.f96459d = finderActivityParticipateUIC;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws JSONException, Resources.NotFoundException {
        boolean z16;
        r3 r3Var;
        sw0 sw0Var;
        sw0 sw0Var2;
        String string;
        sw0 sw0Var3;
        sw0 sw0Var4;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/activity/uic/FinderActivityParticipateUIC$setViewStyle$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        FinderActivityParticipateUIC finderActivityParticipateUIC = this.f96459d;
        finderActivityParticipateUIC.getClass();
        int integer = 0;
        y1 y1Var = new y1(0, 0, 3, null);
        Activity context = finderActivityParticipateUIC.getContext();
        bv4.m mVarC = bv4.n0.c(l00.e.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        switch (l00.e.W4((l00.e) mVarC, context, null, 2, null)) {
            case 1:
                x1[] x1VarArr = x1.f96483d;
                y1Var.f96487b = 2;
                u7.makeText(context, R.string.erh, 0).show();
                y1Var.f96486a = 1;
                z16 = true;
                break;
            case 2:
                w2 w2Var = new w2(context);
                w2Var.f(R.layout.f44912aj2);
                w2Var.f125216f.findViewById(R.id.b5d).setOnClickListener(new u(w2Var));
                w2Var.f125216f.findViewById(R.id.f40608cm1).setOnClickListener(new v(context, w2Var));
                w2Var.i();
                y1Var.f96486a = 1;
                z16 = true;
                break;
            case 3:
                z16 = false;
                break;
            case 4:
                u7.makeText(context, R.string.chi, 0).show();
                y1Var.f96486a = 1;
                z16 = true;
                break;
            case 5:
                u7.makeText(context, R.string.f3m, 0).show();
                y1Var.f96486a = 1;
                z16 = true;
                break;
            case 6:
                x1[] x1VarArr2 = x1.f96483d;
                y1Var.f96487b = 3;
                z16 = false;
                break;
            default:
                y1Var.f96486a = 1;
                z16 = true;
                break;
        }
        if (z16) {
            finderActivityParticipateUIC.P3(y1Var);
        } else {
            vr2 vr2Var = (vr2) finderActivityParticipateUIC.f11289d;
            if ((vr2Var == null || (sw0Var4 = (sw0) vr2Var.getCustom(16)) == null || sw0Var4.getInteger(27) != 1) ? false : true) {
                y1Var.f96486a = 1;
                x1[] x1VarArr3 = x1.f96483d;
                y1Var.f96487b = 5;
                finderActivityParticipateUIC.P3(y1Var);
                vr2 vr2Var2 = (vr2) finderActivityParticipateUIC.f11289d;
                if (vr2Var2 == null || (sw0Var3 = (sw0) vr2Var2.getCustom(16)) == null || (string = sw0Var3.getString(28)) == null) {
                    string = finderActivityParticipateUIC.getContext().getResources().getString(R.string.cia);
                }
                kotlin.jvm.internal.o.d(string);
                u7.m(finderActivityParticipateUIC.getContext(), string);
            } else {
                vr2 vr2Var3 = (vr2) finderActivityParticipateUIC.f11289d;
                if (vr2Var3 != null && (sw0Var2 = (sw0) vr2Var3.getCustom(16)) != null) {
                    integer = sw0Var2.getInteger(12);
                }
                vr2 vr2Var4 = (vr2) finderActivityParticipateUIC.f11289d;
                boolean zK3 = finderActivityParticipateUIC.K3(integer, (vr2Var4 == null || (sw0Var = (sw0) vr2Var4.getCustom(16)) == null) ? 0L : sw0Var.getLong(13));
                m2.j("FinderActivityParticipateUIC", "participateBtn onClick isFinished : " + zK3, null);
                if (zK3) {
                    y1Var.f96486a = 1;
                    x1[] x1VarArr4 = x1.f96483d;
                    y1Var.f96487b = 6;
                    finderActivityParticipateUIC.P3(y1Var);
                } else {
                    finderActivityParticipateUIC.P3(y1Var);
                    vi2.c cVar = finderActivityParticipateUIC.f96334t;
                    if (cVar == null) {
                        finderActivityParticipateUIC.N3();
                    } else if (cVar.f382204e) {
                        di5.a aVar = cVar.f382206g;
                        if (aVar != null) {
                            aVar.invoke();
                        }
                    } else {
                        if (cVar.f382205f == null) {
                            cVar.f382205f = r3.g(cVar.getContext(), cVar.getContext().getString(R.string.cxo), true, 2, null);
                        } else if ((!r10.isShowing()) && (r3Var = cVar.f382205f) != null) {
                            r3Var.show();
                        }
                    }
                }
            }
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/activity/uic/FinderActivityParticipateUIC$setViewStyle$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
