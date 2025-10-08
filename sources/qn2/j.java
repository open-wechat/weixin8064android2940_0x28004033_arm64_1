package qn2;

import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.Collections;
import kotlin.jvm.internal.q;
import oh5.f0;

/* loaded from: classes.dex */
public final class j extends q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ View f338199d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ TextView f338200e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ ViewGroup f338201f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f338202g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(View view, TextView textView, ViewGroup viewGroup, int i16) {
        super(0);
        this.f338199d = view;
        this.f338200e = textView;
        this.f338201f = viewGroup;
        this.f338202g = i16;
    }

    @Override // di5.a
    public Object invoke() {
        View view = this.f338199d;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Float.valueOf(1.0f));
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/view/animation/btncarousel/ToolbarButtonCarouselAnimationHelper$getSingleButtonEduAnimator$onAnimationComplete$1", "invoke", "()V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        view.setAlpha(((Float) arrayList.get(0)).floatValue());
        ie0.a.f(view, "com/tencent/mm/plugin/finder/view/animation/btncarousel/ToolbarButtonCarouselAnimationHelper$getSingleButtonEduAnimator$onAnimationComplete$1", "invoke", "()V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        this.f338199d.setTranslationY(0.0f);
        TextView textView = this.f338200e;
        textView.setAlpha(0.0f);
        textView.setTranslationY(0.0f);
        textView.setVisibility(8);
        ViewGroup viewGroup = this.f338201f;
        ViewGroup.LayoutParams layoutParams = viewGroup.getLayoutParams();
        layoutParams.height = this.f338202g;
        viewGroup.setLayoutParams(layoutParams);
        return f0.f319900a;
    }
}
