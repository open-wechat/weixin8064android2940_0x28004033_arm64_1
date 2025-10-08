package com.tencent.mm.plugin.finder.activity.poi.uic;

import android.content.res.Resources;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.accessibility.base.MapExpandKt;
import com.tencent.mm.plugin.finder.feed.RoundLinearLayout;
import com.tencent.mm.plugin.finder.feed.m10;
import com.tencent.mm.plugin.finder.storage.a20;
import com.tencent.mm.plugin.finder.storage.f40;
import com.tencent.mm.protocal.protobuf.FinderJumpInfo;
import com.tencent.mm.ui.component.UIComponent;
import java.util.ArrayList;
import java.util.Collections;
import oe2.o1;
import oe2.p1;
import oe2.z3;
import wq4.ix4;
import wq4.pg2;

/* loaded from: classes2.dex */
public final class j extends UIComponent {

    /* renamed from: d, reason: collision with root package name */
    public final String f96247d;

    /* renamed from: e, reason: collision with root package name */
    public pg2 f96248e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f96247d = "Finder.FinderPoiGroupBuyUIC";
    }

    public final void B3(View view, ix4 ix4Var) throws Resources.NotFoundException {
        Button button;
        oh5.f0 f0Var = null;
        if (ix4Var != null) {
            RoundLinearLayout roundLinearLayout = (RoundLinearLayout) view.findViewById(R.id.qvd);
            if (roundLinearLayout != null) {
                float dimension = getContext().getResources().getDimension(R.dimen.f36464bn);
                roundLinearLayout.setCornerRadius(new m10(dimension, dimension, dimension, dimension));
            }
            String string = ix4Var.getString(0);
            if (string == null || string.length() == 0) {
                View viewFindViewById = view.findViewById(R.id.qt_);
                if (viewFindViewById != null) {
                    ArrayList arrayList = new ArrayList();
                    ThreadLocal threadLocal = je0.c.f279565a;
                    arrayList.add(8);
                    Collections.reverse(arrayList);
                    ie0.a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/plugin/finder/activity/poi/uic/FinderPoiGroupBuyUIC", "bindGroupBuyItem", "(Landroid/view/View;Lcom/tencent/mm/protocal/protobuf/PoiGroupBuyCoupon;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
                    ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/finder/activity/poi/uic/FinderPoiGroupBuyUIC", "bindGroupBuyItem", "(Landroid/view/View;Lcom/tencent/mm/protocal/protobuf/PoiGroupBuyCoupon;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                }
            } else {
                TextView textView = (TextView) view.findViewById(R.id.qtb);
                if (textView != null) {
                    textView.setText(ix4Var.getString(0));
                }
            }
            TextView textView2 = (TextView) view.findViewById(R.id.qta);
            if (textView2 != null) {
                h12.f.f257991a.k(textView2, 14.0f, false);
                x90.x xVar = (x90.x) bv4.n0.c(x90.x.class);
                AppCompatActivity activity = getActivity();
                String string2 = ix4Var.getString(1);
                ((w90.e) xVar).getClass();
                textView2.setText(com.tencent.mm.pluginsdk.ui.span.a0.i(activity, string2));
            }
            View viewFindViewById2 = view.findViewById(R.id.qth);
            if (viewFindViewById2 != null) {
                C3(viewFindViewById2, ix4Var.getList(2).size() >= 1 ? (String) ix4Var.getList(2).get(0) : null);
            }
            View viewFindViewById3 = view.findViewById(R.id.qti);
            if (viewFindViewById3 != null) {
                C3(viewFindViewById3, ix4Var.getList(2).size() >= 2 ? (String) ix4Var.getList(2).get(1) : null);
            }
            View viewFindViewById4 = view.findViewById(R.id.qtj);
            if (viewFindViewById4 != null) {
                C3(viewFindViewById4, ix4Var.getList(2).size() >= 3 ? (String) ix4Var.getList(2).get(2) : null);
            }
            TextView textView3 = (TextView) view.findViewById(R.id.qtg);
            if (textView3 != null) {
                textView3.setText(ix4Var.getString(3));
            }
            TextView textView4 = (TextView) view.findViewById(R.id.qtf);
            if (textView4 != null) {
                textView4.setText(ix4Var.getString(4));
            }
            TextView textView5 = (TextView) view.findViewById(R.id.qtc);
            if (textView5 != null) {
                textView5.setText(ix4Var.getString(5));
            }
            p1 p1Var = p1.f319052a;
            gj0.c cVarB = p1Var.e().b(new z3(ix4Var.getString(6), f40.f119622f), p1Var.h(o1.f319036r));
            View viewFindViewById5 = view.findViewById(R.id.qvc);
            kotlin.jvm.internal.o.f(viewFindViewById5, "findViewById(...)");
            cVarB.c((ImageView) viewFindViewById5);
            FinderJumpInfo finderJumpInfo = (FinderJumpInfo) ix4Var.getCustom(9);
            if (finderJumpInfo != null && (button = (Button) view.findViewById(R.id.qt8)) != null) {
                button.setOnClickListener(new c(finderJumpInfo, this));
            }
            FinderJumpInfo finderJumpInfo2 = (FinderJumpInfo) ix4Var.getCustom(7);
            if (finderJumpInfo2 != null) {
                view.setOnClickListener(new e(finderJumpInfo2, this));
                f0Var = oh5.f0.f319900a;
            }
        }
        if (f0Var == null) {
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList2.add(8);
            Collections.reverse(arrayList2);
            ie0.a.d(view, arrayList2.toArray(), "com/tencent/mm/plugin/finder/activity/poi/uic/FinderPoiGroupBuyUIC", "bindGroupBuyItem", "(Landroid/view/View;Lcom/tencent/mm/protocal/protobuf/PoiGroupBuyCoupon;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/finder/activity/poi/uic/FinderPoiGroupBuyUIC", "bindGroupBuyItem", "(Landroid/view/View;Lcom/tencent/mm/protocal/protobuf/PoiGroupBuyCoupon;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
    }

    public final void C3(View view, String str) {
        oh5.f0 f0Var;
        if (str != null) {
            MapExpandKt.visitChild(view, new f(str));
            f0Var = oh5.f0.f319900a;
        } else {
            f0Var = null;
        }
        if (f0Var == null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/activity/poi/uic/FinderPoiGroupBuyUIC", "bindItemTag", "(Landroid/view/View;Ljava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/finder/activity/poi/uic/FinderPoiGroupBuyUIC", "bindItemTag", "(Landroid/view/View;Ljava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onCreate(Bundle bundle) {
        a20 a20Var = a20.f118939a;
        if (((Number) ((o32.g) ((oh5.n) a20.J3).getValue()).p()).intValue() == 0) {
            View viewFindViewById = findViewById(R.id.byv);
            if (viewFindViewById != null) {
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(8);
                Collections.reverse(arrayList);
                ie0.a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/plugin/finder/activity/poi/uic/FinderPoiGroupBuyUIC", "onCreate", "(Landroid/os/Bundle;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/finder/activity/poi/uic/FinderPoiGroupBuyUIC", "onCreate", "(Landroid/os/Bundle;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
            RelativeLayout relativeLayout = (RelativeLayout) findViewById(R.id.qvg);
            if (relativeLayout == null) {
                return;
            }
            relativeLayout.setVisibility(8);
        }
    }
}
