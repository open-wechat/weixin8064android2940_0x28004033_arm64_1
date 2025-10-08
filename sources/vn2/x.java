package vn2;

import android.view.View;
import android.view.ViewGroup;
import com.tencent.mm.plugin.finder.view.crit.LivePkCritBuffView;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes3.dex */
public final class x implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ LivePkCritBuffView f385083d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ float f385084e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ float f385085f;

    public x(LivePkCritBuffView livePkCritBuffView, float f16, float f17) {
        this.f385083d = livePkCritBuffView;
        this.f385084e = f16;
        this.f385085f = f17;
    }

    @Override // java.lang.Runnable
    public final void run() {
        LivePkCritBuffView livePkCritBuffView = this.f385083d;
        int left = (int) (livePkCritBuffView.getBuffResultView().getLeft() + this.f385084e + ((this.f385085f / 2) - (livePkCritBuffView.getLIGHT_WIDTH() / 2)));
        View lightView = livePkCritBuffView.getLightView();
        ViewGroup.LayoutParams layoutParams = livePkCritBuffView.getLightView().getLayoutParams();
        ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
        if (marginLayoutParams != null) {
            View lightView2 = livePkCritBuffView.getLightView();
            kotlin.jvm.internal.o.f(lightView2, "access$getLightView(...)");
            ViewGroup.LayoutParams layoutParams2 = lightView2.getLayoutParams();
            ViewGroup.MarginLayoutParams marginLayoutParams2 = layoutParams2 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams2 : null;
            int i16 = marginLayoutParams2 != null ? marginLayoutParams2.topMargin : 0;
            View lightView3 = livePkCritBuffView.getLightView();
            kotlin.jvm.internal.o.f(lightView3, "access$getLightView(...)");
            ViewGroup.LayoutParams layoutParams3 = lightView3.getLayoutParams();
            ViewGroup.MarginLayoutParams marginLayoutParams3 = layoutParams3 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams3 : null;
            int i17 = marginLayoutParams3 != null ? marginLayoutParams3.rightMargin : 0;
            View lightView4 = livePkCritBuffView.getLightView();
            kotlin.jvm.internal.o.f(lightView4, "access$getLightView(...)");
            ViewGroup.LayoutParams layoutParams4 = lightView4.getLayoutParams();
            ViewGroup.MarginLayoutParams marginLayoutParams4 = layoutParams4 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams4 : null;
            marginLayoutParams.setMargins(left, i16, i17, marginLayoutParams4 != null ? marginLayoutParams4.bottomMargin : 0);
        }
        lightView.setLayoutParams(layoutParams);
        View lightView5 = livePkCritBuffView.getLightView();
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(0);
        Collections.reverse(arrayList);
        ie0.a.d(lightView5, arrayList.toArray(), "com/tencent/mm/plugin/finder/view/crit/LivePkCritBuffView$updateBuffDone$1", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        lightView5.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(lightView5, "com/tencent/mm/plugin/finder/view/crit/LivePkCritBuffView$updateBuffDone$1", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }
}
