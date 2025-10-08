package com.tencent.mm.plugin.finder.viewmodel.component;

import android.view.View;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.Collections;
import wq4.wc2;

/* loaded from: classes.dex */
public final class ns extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ View f127219d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ View f127220e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ TextView f127221f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ wc2 f127222g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ String f127223h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ns(View view, View view2, TextView textView, wc2 wc2Var, String str) {
        super(0);
        this.f127219d = view;
        this.f127220e = view2;
        this.f127221f = textView;
        this.f127222g = wc2Var;
        this.f127223h = str;
    }

    @Override // di5.a
    public Object invoke() {
        View view = this.f127219d;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(4);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/viewmodel/component/FinderNpsSurveyUIC$animateToNextQuestion$1$1", "invoke", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/finder/viewmodel/component/FinderNpsSurveyUIC$animateToNextQuestion$1$1", "invoke", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        View view2 = this.f127220e;
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(4);
        Collections.reverse(arrayList2);
        ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/finder/viewmodel/component/FinderNpsSurveyUIC$animateToNextQuestion$1$1", "invoke", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(view2, "com/tencent/mm/plugin/finder/viewmodel/component/FinderNpsSurveyUIC$animateToNextQuestion$1$1", "invoke", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        String string = this.f127222g.getString(1);
        if (string == null) {
            string = this.f127223h;
        }
        this.f127221f.setText(string);
        return oh5.f0.f319900a;
    }
}
