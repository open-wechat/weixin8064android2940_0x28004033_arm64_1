package t42;

import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.ui.widget.RoundedCornerFrameLayout;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes.dex */
public final class b2 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ View f360791d;

    /* renamed from: e */
    public final /* synthetic */ View f360792e;

    /* renamed from: f */
    public final /* synthetic */ d2 f360793f;

    /* renamed from: g */
    public final /* synthetic */ View f360794g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b2(View view, View view2, d2 d2Var, View view3) {
        super(0);
        this.f360791d = view;
        this.f360792e = view2;
        this.f360793f = d2Var;
        this.f360794g = view3;
    }

    @Override // di5.a
    public Object invoke() {
        View view = this.f360791d;
        RoundedCornerFrameLayout roundedCornerFrameLayout = (RoundedCornerFrameLayout) view.findViewById(R.id.eej);
        TextView textView = (TextView) view.findViewById(R.id.edk);
        View viewFindViewById = view.findViewById(R.id.pw4);
        ViewGroup viewGroup = (ViewGroup) view.findViewById(R.id.eet);
        RoundedCornerFrameLayout roundedCornerFrameLayout2 = (RoundedCornerFrameLayout) view.findViewById(R.id.eei);
        TextView textView2 = (TextView) view.findViewById(R.id.edj);
        View viewFindViewById2 = view.findViewById(R.id.edl);
        ViewGroup viewGroup2 = (ViewGroup) view.findViewById(R.id.ees);
        View viewFindViewById3 = view.findViewById(R.id.q54);
        this.f360792e.getGlobalVisibleRect(new Rect());
        d2 d2Var = this.f360793f;
        View view2 = this.f360794g;
        View view3 = this.f360792e;
        b52.h.E(d2Var, view2, view3, 0L, null, new a2(view3, view2, viewGroup, viewFindViewById3), 12, null);
        d2 d2Var2 = this.f360793f;
        kotlin.jvm.internal.o.d(roundedCornerFrameLayout2);
        kotlin.jvm.internal.o.d(roundedCornerFrameLayout);
        b52.h.E(d2Var2, roundedCornerFrameLayout2, roundedCornerFrameLayout, 0L, null, null, 28, null);
        d2 d2Var3 = this.f360793f;
        kotlin.jvm.internal.o.d(textView2);
        kotlin.jvm.internal.o.d(textView);
        b52.h.E(d2Var3, textView2, textView, 0L, null, null, 28, null);
        d2 d2Var4 = this.f360793f;
        kotlin.jvm.internal.o.d(viewFindViewById2);
        kotlin.jvm.internal.o.d(viewFindViewById);
        b52.h.E(d2Var4, viewFindViewById2, viewFindViewById, 0L, null, null, 28, null);
        d2 d2Var5 = this.f360793f;
        kotlin.jvm.internal.o.d(viewGroup2);
        Float fValueOf = Float.valueOf(0.0f);
        b52.h.E(d2Var5, viewGroup2, viewGroup2, 0L, fValueOf, null, 20, null);
        viewGroup.setAlpha(0.0f);
        if (viewFindViewById3.getVisibility() == 0) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(fValueOf);
            Collections.reverse(arrayList);
            ie0.a.d(viewFindViewById3, arrayList.toArray(), "com/tencent/mm/plugin/finder/feed/component/FeedBaseCardJumperObserver$originalExpandAnimate$1", "invoke", "()V", "android/view/View_EXEC_", "setAlpha", "(F)V");
            viewFindViewById3.setAlpha(((Float) arrayList.get(0)).floatValue());
            ie0.a.f(viewFindViewById3, "com/tencent/mm/plugin/finder/feed/component/FeedBaseCardJumperObserver$originalExpandAnimate$1", "invoke", "()V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        }
        return oh5.f0.f319900a;
    }
}
