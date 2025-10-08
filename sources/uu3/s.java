package uu3;

import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public final class s implements View.OnLayoutChangeListener {

    /* renamed from: d */
    public final /* synthetic */ o0 f376008d;

    /* renamed from: e */
    public final /* synthetic */ View f376009e;

    /* renamed from: f */
    public final /* synthetic */ d3 f376010f;

    /* renamed from: g */
    public final /* synthetic */ View f376011g;

    /* renamed from: h */
    public final /* synthetic */ FrameLayout f376012h;

    /* renamed from: i */
    public final /* synthetic */ ViewGroup.MarginLayoutParams f376013i;

    public s(o0 o0Var, View view, d3 d3Var, View view2, FrameLayout frameLayout, ViewGroup.MarginLayoutParams marginLayoutParams) {
        this.f376008d = o0Var;
        this.f376009e = view;
        this.f376010f = d3Var;
        this.f376011g = view2;
        this.f376012h = frameLayout;
        this.f376013i = marginLayoutParams;
    }

    @Override // android.view.View.OnLayoutChangeListener
    public final void onLayoutChange(View view, int i16, int i17, int i18, int i19, int i26, int i27, int i28, int i29) {
        Object next;
        SnsMethodCalculate.markStartTimeMs("onLayoutChange", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.AbsDynamicComponent$measureAbsolute$1$2$1");
        o0 o0Var = this.f376008d;
        String strJ = o0Var.j();
        StringBuilder sb6 = new StringBuilder("onLayoutChange pa = ");
        p4 p4Var = p4.f375976a;
        View view2 = this.f376009e;
        JSONObject jSONObjectG = p4Var.g(view2);
        d3 d3Var = this.f376010f;
        sb6.append(jSONObjectG != null ? d3Var.k(jSONObjectG) : null);
        sb6.append(" cd = ");
        View view3 = this.f376011g;
        JSONObject jSONObjectG2 = p4Var.g(view3);
        sb6.append(jSONObjectG2 != null ? d3Var.k(jSONObjectG2) : null);
        sb6.append("  ");
        sb6.append(i16);
        sb6.append(' ');
        sb6.append(i17);
        sb6.append(' ');
        sb6.append(i18);
        sb6.append(' ');
        sb6.append(i19);
        sb6.append("   ");
        sb6.append(i26);
        sb6.append(' ');
        sb6.append(i27);
        sb6.append(' ');
        sb6.append(i28);
        sb6.append(' ');
        sb6.append(i29);
        com.tencent.mm.sdk.platformtools.m2.j(strJ, sb6.toString(), null);
        int[] iArr = new int[2];
        int[] iArr2 = new int[2];
        if (view2.getParent() instanceof View) {
            FrameLayout frameLayout = this.f376012h;
            if (!kotlin.jvm.internal.o.b(view2, frameLayout) && !kotlin.jvm.internal.o.b(view2.getParent(), frameLayout)) {
                frameLayout.getLocationInWindow(iArr);
                Object parent = view2.getParent();
                View view4 = parent instanceof View ? (View) parent : null;
                if (view4 != null) {
                    view4.getLocationInWindow(iArr2);
                }
            }
        }
        View view5 = this.f376011g;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(0);
        Collections.reverse(arrayList);
        ie0.a.d(view5, arrayList.toArray(), "com/tencent/mm/plugin/sns/ad/timeline/item/dynamicview/AbsDynamicComponent$measureAbsolute$1$2$1", "onLayoutChange", "(Landroid/view/View;IIIIIIII)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view5.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view5, "com/tencent/mm/plugin/sns/ad/timeline/item/dynamicview/AbsDynamicComponent$measureAbsolute$1$2$1", "onLayoutChange", "(Landroid/view/View;IIIIIIII)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        ViewGroup.LayoutParams layoutParams = view3.getLayoutParams();
        FrameLayout.LayoutParams layoutParams2 = layoutParams instanceof FrameLayout.LayoutParams ? (FrameLayout.LayoutParams) layoutParams : null;
        if (layoutParams2 == null) {
            layoutParams2 = new FrameLayout.LayoutParams(0, 0);
        }
        oh5.l[] lVarArr = new oh5.l[6];
        Integer numValueOf = Integer.valueOf(layoutParams2.leftMargin);
        int i36 = (iArr2[0] - iArr[0]) + i16;
        ViewGroup.MarginLayoutParams marginLayoutParams = this.f376013i;
        lVarArr[0] = new oh5.l(numValueOf, Integer.valueOf(i36 + (marginLayoutParams != null ? marginLayoutParams.leftMargin : 0)));
        lVarArr[1] = new oh5.l(Integer.valueOf(layoutParams2.topMargin), Integer.valueOf((iArr2[1] - iArr[1]) + i17 + (marginLayoutParams != null ? marginLayoutParams.topMargin : 0)));
        lVarArr[2] = new oh5.l(Integer.valueOf(layoutParams2.rightMargin), Integer.valueOf(marginLayoutParams != null ? marginLayoutParams.rightMargin : 0));
        lVarArr[3] = new oh5.l(Integer.valueOf(layoutParams2.bottomMargin), Integer.valueOf(marginLayoutParams != null ? marginLayoutParams.bottomMargin : 0));
        int i37 = i18 - i16;
        lVarArr[4] = new oh5.l(Integer.valueOf(layoutParams2.width), Integer.valueOf(i37));
        int i38 = i19 - i17;
        lVarArr[5] = new oh5.l(Integer.valueOf(layoutParams2.height), Integer.valueOf(i38));
        Iterator it = ph5.c0.k(lVarArr).iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            oh5.l lVar = (oh5.l) next;
            if (((Number) lVar.f319907d).intValue() != ((Number) lVar.f319908e).intValue()) {
                break;
            }
        }
        if (next != null) {
            layoutParams2.leftMargin = (iArr2[0] - iArr[0]) + i16 + (marginLayoutParams != null ? marginLayoutParams.leftMargin : 0);
            layoutParams2.topMargin = (iArr2[1] - iArr[1]) + i17 + (marginLayoutParams != null ? marginLayoutParams.topMargin : 0);
            layoutParams2.rightMargin = marginLayoutParams != null ? marginLayoutParams.rightMargin : 0;
            layoutParams2.bottomMargin = marginLayoutParams != null ? marginLayoutParams.bottomMargin : 0;
            layoutParams2.width = i37;
            layoutParams2.height = i38;
            view3.setLayoutParams(layoutParams2);
            kotlinx.coroutines.x0 x0VarH = o0Var.h();
            if (x0VarH != null) {
                kotlinx.coroutines.l.d(x0VarH, null, null, new r(view3, null), 3, null);
            }
        }
        SnsMethodCalculate.markEndTimeMs("onLayoutChange", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.AbsDynamicComponent$measureAbsolute$1$2$1");
    }
}
