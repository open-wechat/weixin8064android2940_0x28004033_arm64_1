package com.tencent.mm.plugin.finder.view;

import android.content.Context;
import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;

/* loaded from: classes2.dex */
public final class xh {

    /* renamed from: a */
    public final Context f125318a;

    /* renamed from: b */
    public final int f125319b;

    /* renamed from: c */
    public final oh5.g f125320c;

    /* renamed from: d */
    public final oh5.g f125321d;

    /* renamed from: e */
    public final oh5.g f125322e;

    /* renamed from: f */
    public final oh5.g f125323f;

    /* renamed from: g */
    public final View f125324g;

    /* renamed from: h */
    public final RecyclerView f125325h;

    /* renamed from: i */
    public final RecyclerView f125326i;

    /* renamed from: j */
    public final RecyclerView f125327j;

    /* renamed from: k */
    public final rh f125328k;

    /* renamed from: l */
    public final rh f125329l;

    /* renamed from: m */
    public final rh f125330m;

    /* renamed from: n */
    public final TextView f125331n;

    /* renamed from: o */
    public final TextView f125332o;

    /* renamed from: p */
    public final TextView f125333p;

    /* renamed from: q */
    public tw4.o4 f125334q;

    /* renamed from: r */
    public tw4.o4 f125335r;

    /* renamed from: s */
    public tw4.o4 f125336s;

    /* renamed from: t */
    public tw4.r4 f125337t;

    static {
        com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getDimension(R.dimen.cn);
    }

    public xh(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        this.f125318a = context;
        this.f125319b = context.getResources().getDisplayMetrics().widthPixels >= 1440 ? 5 : 4;
        this.f125320c = oh5.h.a(new th(this));
        this.f125321d = oh5.h.a(new wh(this));
        this.f125322e = oh5.h.a(new uh(this));
        this.f125323f = oh5.h.a(new vh(this));
        View viewInflate = View.inflate(context, R.layout.dlr, null);
        kotlin.jvm.internal.o.f(viewInflate, "inflate(...)");
        this.f125324g = viewInflate;
        View viewFindViewById = viewInflate.findViewById(R.id.qsv);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        RecyclerView recyclerView = (RecyclerView) viewFindViewById;
        this.f125325h = recyclerView;
        View viewFindViewById2 = viewInflate.findViewById(R.id.qsr);
        kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
        RecyclerView recyclerView2 = (RecyclerView) viewFindViewById2;
        this.f125326i = recyclerView2;
        View viewFindViewById3 = viewInflate.findViewById(R.id.qst);
        kotlin.jvm.internal.o.f(viewFindViewById3, "findViewById(...)");
        RecyclerView recyclerView3 = (RecyclerView) viewFindViewById3;
        this.f125327j = recyclerView3;
        View viewFindViewById4 = viewInflate.findViewById(R.id.qsu);
        kotlin.jvm.internal.o.f(viewFindViewById4, "findViewById(...)");
        TextView textView = (TextView) viewFindViewById4;
        this.f125331n = textView;
        View viewFindViewById5 = viewInflate.findViewById(R.id.qsq);
        kotlin.jvm.internal.o.f(viewFindViewById5, "findViewById(...)");
        TextView textView2 = (TextView) viewFindViewById5;
        this.f125332o = textView2;
        View viewFindViewById6 = viewInflate.findViewById(R.id.qss);
        kotlin.jvm.internal.o.f(viewFindViewById6, "findViewById(...)");
        TextView textView3 = (TextView) viewFindViewById6;
        this.f125333p = textView3;
        com.tencent.mm.ui.sj.a(textView);
        com.tencent.mm.ui.sj.a(textView2);
        com.tencent.mm.ui.sj.a(textView3);
        rh rhVar = new rh(this);
        this.f125328k = rhVar;
        rh rhVar2 = new rh(this);
        this.f125329l = rhVar2;
        rh rhVar3 = new rh(this);
        this.f125330m = rhVar3;
        a(recyclerView, rhVar);
        a(recyclerView2, rhVar2);
        a(recyclerView3, rhVar3);
    }

    public final void a(RecyclerView recyclerView, rh rhVar) {
        recyclerView.setFocusable(false);
        recyclerView.setAdapter(rhVar);
        recyclerView.setLayoutManager(new GridLayoutManager(this.f125318a, this.f125319b));
    }
}
