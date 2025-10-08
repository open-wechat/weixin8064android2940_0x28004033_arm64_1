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
public final class i1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ View f360977d;

    /* renamed from: e */
    public final /* synthetic */ ViewGroup f360978e;

    /* renamed from: f */
    public final /* synthetic */ d2 f360979f;

    /* renamed from: g */
    public final /* synthetic */ ViewGroup f360980g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i1(View view, ViewGroup viewGroup, d2 d2Var, ViewGroup viewGroup2) {
        super(0);
        this.f360977d = view;
        this.f360978e = viewGroup;
        this.f360979f = d2Var;
        this.f360980g = viewGroup2;
    }

    @Override // di5.a
    public Object invoke() {
        View view = this.f360977d;
        RoundedCornerFrameLayout roundedCornerFrameLayout = (RoundedCornerFrameLayout) view.findViewById(R.id.sxb);
        TextView textView = (TextView) view.findViewById(R.id.sx0);
        View viewFindViewById = view.findViewById(R.id.swz);
        ViewGroup viewGroup = (ViewGroup) view.findViewById(R.id.sxe);
        RoundedCornerFrameLayout roundedCornerFrameLayout2 = (RoundedCornerFrameLayout) view.findViewById(R.id.eei);
        TextView textView2 = (TextView) view.findViewById(R.id.edj);
        View viewFindViewById2 = view.findViewById(R.id.edl);
        ViewGroup viewGroup2 = (ViewGroup) view.findViewById(R.id.ees);
        View viewFindViewById3 = view.findViewById(R.id.q54);
        this.f360978e.getGlobalVisibleRect(new Rect());
        d2 d2Var = this.f360979f;
        ViewGroup viewGroup3 = this.f360980g;
        ViewGroup viewGroup4 = this.f360978e;
        b52.h.E(d2Var, viewGroup3, viewGroup4, 250L, null, new h1(viewGroup4, viewGroup3, viewGroup, viewFindViewById3), 8, null);
        d2 d2Var2 = this.f360979f;
        kotlin.jvm.internal.o.d(roundedCornerFrameLayout2);
        kotlin.jvm.internal.o.d(roundedCornerFrameLayout);
        b52.h.E(d2Var2, roundedCornerFrameLayout2, roundedCornerFrameLayout, 250L, null, null, 24, null);
        d2 d2Var3 = this.f360979f;
        kotlin.jvm.internal.o.d(textView2);
        kotlin.jvm.internal.o.d(textView);
        b52.h.E(d2Var3, textView2, textView, 250L, null, null, 24, null);
        d2 d2Var4 = this.f360979f;
        kotlin.jvm.internal.o.d(viewFindViewById2);
        kotlin.jvm.internal.o.d(viewFindViewById);
        b52.h.E(d2Var4, viewFindViewById2, viewFindViewById, 250L, null, null, 24, null);
        d2 d2Var5 = this.f360979f;
        kotlin.jvm.internal.o.d(viewGroup2);
        Float fValueOf = Float.valueOf(0.0f);
        b52.h.E(d2Var5, viewGroup2, viewGroup2, 250L, fValueOf, null, 16, null);
        viewGroup.setAlpha(0.0f);
        if (viewFindViewById3.getVisibility() == 0) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(fValueOf);
            Collections.reverse(arrayList);
            ie0.a.d(viewFindViewById3, arrayList.toArray(), "com/tencent/mm/plugin/finder/feed/component/FeedBaseCardJumperObserver$animateExpandDesc$1", "invoke", "()V", "android/view/View_EXEC_", "setAlpha", "(F)V");
            viewFindViewById3.setAlpha(((Float) arrayList.get(0)).floatValue());
            ie0.a.f(viewFindViewById3, "com/tencent/mm/plugin/finder/feed/component/FeedBaseCardJumperObserver$animateExpandDesc$1", "invoke", "()V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        }
        return oh5.f0.f319900a;
    }
}
