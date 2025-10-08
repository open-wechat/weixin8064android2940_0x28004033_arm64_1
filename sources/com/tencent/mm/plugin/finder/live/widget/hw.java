package com.tencent.mm.plugin.finder.live.widget;

import android.app.Activity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes3.dex */
public final class hw {

    /* renamed from: a, reason: collision with root package name */
    public final com.tencent.mm.plugin.finder.live.view.k0 f112012a;

    /* renamed from: b, reason: collision with root package name */
    public final Activity f112013b;

    /* renamed from: c, reason: collision with root package name */
    public final v50 f112014c;

    /* renamed from: d, reason: collision with root package name */
    public final View f112015d;

    /* renamed from: e, reason: collision with root package name */
    public final RecyclerView f112016e;

    /* renamed from: f, reason: collision with root package name */
    public final View f112017f;

    /* renamed from: g, reason: collision with root package name */
    public final View f112018g;

    public hw(com.tencent.mm.plugin.finder.live.view.k0 pluginLayout, Activity activity, tb2.e buContext, md2.n4 uiMode) {
        kotlin.jvm.internal.o.g(pluginLayout, "pluginLayout");
        kotlin.jvm.internal.o.g(activity, "activity");
        kotlin.jvm.internal.o.g(buContext, "buContext");
        kotlin.jvm.internal.o.g(uiMode, "uiMode");
        this.f112012a = pluginLayout;
        this.f112013b = activity;
        v50 v50Var = new v50(uiMode);
        this.f112014c = v50Var;
        md2.p4 p4Var = md2.p4.f304158a;
        LayoutInflater layoutInflater = activity.getLayoutInflater();
        kotlin.jvm.internal.o.f(layoutInflater, "getLayoutInflater(...)");
        ViewGroup viewGroup = (ViewGroup) p4Var.b(R.layout.e5w, null, false, uiMode, activity, layoutInflater);
        this.f112015d = viewGroup;
        View viewFindViewById = viewGroup.findViewById(R.id.ruw);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        RecyclerView recyclerView = (RecyclerView) viewFindViewById;
        this.f112016e = recyclerView;
        View viewFindViewById2 = viewGroup.findViewById(R.id.rnf);
        kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
        this.f112017f = viewFindViewById2;
        View viewFindViewById3 = viewGroup.findViewById(R.id.rjm);
        kotlin.jvm.internal.o.f(viewFindViewById3, "findViewById(...)");
        this.f112018g = viewFindViewById3;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(0);
        Collections.reverse(arrayList);
        ie0.a.d(viewFindViewById3, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/widget/FinderLiveSingerListWidget", "initView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewFindViewById3.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(viewFindViewById3, "com/tencent/mm/plugin/finder/live/widget/FinderLiveSingerListWidget", "initView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        recyclerView.setVisibility(8);
        viewFindViewById2.setOnClickListener(new gw(this));
        recyclerView.setAdapter(v50Var);
        recyclerView.setLayoutManager(new LinearLayoutManager(pluginLayout.getContext()));
    }
}
