package com.tencent.mm.plugin.finder.view;

import android.content.Context;
import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;

/* loaded from: classes2.dex */
public final class ij {

    /* renamed from: a */
    public final Context f124360a;

    /* renamed from: b */
    public final oh5.g f124361b;

    /* renamed from: c */
    public final View f124362c;

    /* renamed from: d */
    public final gj f124363d;

    public ij(Context context, long j16) {
        kotlin.jvm.internal.o.g(context, "context");
        this.f124360a = context;
        this.f124361b = oh5.h.a(new hj(this));
        View viewInflate = View.inflate(context, R.layout.e3e, null);
        kotlin.jvm.internal.o.f(viewInflate, "inflate(...)");
        this.f124362c = viewInflate;
        View viewFindViewById = viewInflate.findViewById(R.id.t53);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        RecyclerView recyclerView = (RecyclerView) viewFindViewById;
        gj gjVar = new gj(this);
        this.f124363d = gjVar;
        recyclerView.setFocusable(false);
        recyclerView.setAdapter(gjVar);
        recyclerView.setNestedScrollingEnabled(false);
        recyclerView.setLayoutManager(new LinearLayoutManager(context));
    }
}
