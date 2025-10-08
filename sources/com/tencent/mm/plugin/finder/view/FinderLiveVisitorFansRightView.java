package com.tencent.mm.plugin.finder.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u001b\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u00a2\u0006\u0004\b\u0006\u0010\u0007B#\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\t\u001a\u00020\b\u00a2\u0006\u0004\b\u0006\u0010\n\u00a8\u0006\u000b"}, d2 = {"Lcom/tencent/mm/plugin/finder/view/FinderLiveVisitorFansRightView;", "Landroid/widget/FrameLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "plugin-finder-live_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes3.dex */
public final class FinderLiveVisitorFansRightView extends FrameLayout {

    /* renamed from: d */
    public final View f123445d;

    /* renamed from: e */
    public final LinearLayout f123446e;

    /* renamed from: f */
    public final View f123447f;

    /* renamed from: g */
    public final View f123448g;

    /* renamed from: h */
    public final TextView f123449h;

    /* renamed from: i */
    public final ImageView f123450i;

    /* renamed from: m */
    public final View f123451m;

    /* renamed from: n */
    public final TextView f123452n;

    /* renamed from: o */
    public final ViewGroup f123453o;

    /* renamed from: p */
    public final ViewGroup f123454p;

    /* renamed from: q */
    public final View f123455q;

    /* renamed from: r */
    public final View f123456r;

    /* renamed from: s */
    public final View f123457s;

    /* renamed from: t */
    public final View f123458t;

    /* renamed from: u */
    public final od2.r3 f123459u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FinderLiveVisitorFansRightView(Context context) {
        super(context);
        kotlin.jvm.internal.o.g(context, "context");
        View viewInflate = LayoutInflater.from(getContext()).inflate(R.layout.aql, (ViewGroup) this, true);
        kotlin.jvm.internal.o.f(viewInflate, "inflate(...)");
        this.f123445d = viewInflate;
        this.f123446e = (LinearLayout) viewInflate.findViewById(R.id.dsc);
        this.f123447f = viewInflate.findViewById(R.id.qjx);
        this.f123448g = viewInflate.findViewById(R.id.qjy);
        this.f123449h = (TextView) viewInflate.findViewById(R.id.exg);
        this.f123450i = (ImageView) viewInflate.findViewById(R.id.exi);
        this.f123451m = viewInflate.findViewById(R.id.qjp);
        this.f123452n = (TextView) viewInflate.findViewById(R.id.fpv);
        this.f123453o = (ViewGroup) viewInflate.findViewById(R.id.qqa);
        this.f123454p = (ViewGroup) viewInflate.findViewById(R.id.qq_);
        this.f123455q = viewInflate.findViewById(R.id.qjm);
        this.f123456r = viewInflate.findViewById(R.id.qjn);
        this.f123457s = viewInflate.findViewById(R.id.qjl);
        this.f123458t = viewInflate.findViewById(R.id.qhw);
        od2.r3 r3Var = new od2.r3();
        this.f123459u = r3Var;
        RecyclerView recyclerView = (RecyclerView) viewInflate.findViewById(R.id.m3y);
        recyclerView.setLayoutManager(new LinearLayoutManager(viewInflate.getContext()));
        recyclerView.setAdapter(r3Var);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FinderLiveVisitorFansRightView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        kotlin.jvm.internal.o.g(context, "context");
        View viewInflate = LayoutInflater.from(getContext()).inflate(R.layout.aql, (ViewGroup) this, true);
        kotlin.jvm.internal.o.f(viewInflate, "inflate(...)");
        this.f123445d = viewInflate;
        this.f123446e = (LinearLayout) viewInflate.findViewById(R.id.dsc);
        this.f123447f = viewInflate.findViewById(R.id.qjx);
        this.f123448g = viewInflate.findViewById(R.id.qjy);
        this.f123449h = (TextView) viewInflate.findViewById(R.id.exg);
        this.f123450i = (ImageView) viewInflate.findViewById(R.id.exi);
        this.f123451m = viewInflate.findViewById(R.id.qjp);
        this.f123452n = (TextView) viewInflate.findViewById(R.id.fpv);
        this.f123453o = (ViewGroup) viewInflate.findViewById(R.id.qqa);
        this.f123454p = (ViewGroup) viewInflate.findViewById(R.id.qq_);
        this.f123455q = viewInflate.findViewById(R.id.qjm);
        this.f123456r = viewInflate.findViewById(R.id.qjn);
        this.f123457s = viewInflate.findViewById(R.id.qjl);
        this.f123458t = viewInflate.findViewById(R.id.qhw);
        od2.r3 r3Var = new od2.r3();
        this.f123459u = r3Var;
        RecyclerView recyclerView = (RecyclerView) viewInflate.findViewById(R.id.m3y);
        recyclerView.setLayoutManager(new LinearLayoutManager(viewInflate.getContext()));
        recyclerView.setAdapter(r3Var);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FinderLiveVisitorFansRightView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        kotlin.jvm.internal.o.g(context, "context");
        View viewInflate = LayoutInflater.from(getContext()).inflate(R.layout.aql, (ViewGroup) this, true);
        kotlin.jvm.internal.o.f(viewInflate, "inflate(...)");
        this.f123445d = viewInflate;
        this.f123446e = (LinearLayout) viewInflate.findViewById(R.id.dsc);
        this.f123447f = viewInflate.findViewById(R.id.qjx);
        this.f123448g = viewInflate.findViewById(R.id.qjy);
        this.f123449h = (TextView) viewInflate.findViewById(R.id.exg);
        this.f123450i = (ImageView) viewInflate.findViewById(R.id.exi);
        this.f123451m = viewInflate.findViewById(R.id.qjp);
        this.f123452n = (TextView) viewInflate.findViewById(R.id.fpv);
        this.f123453o = (ViewGroup) viewInflate.findViewById(R.id.qqa);
        this.f123454p = (ViewGroup) viewInflate.findViewById(R.id.qq_);
        this.f123455q = viewInflate.findViewById(R.id.qjm);
        this.f123456r = viewInflate.findViewById(R.id.qjn);
        this.f123457s = viewInflate.findViewById(R.id.qjl);
        this.f123458t = viewInflate.findViewById(R.id.qhw);
        od2.r3 r3Var = new od2.r3();
        this.f123459u = r3Var;
        RecyclerView recyclerView = (RecyclerView) viewInflate.findViewById(R.id.m3y);
        recyclerView.setLayoutManager(new LinearLayoutManager(viewInflate.getContext()));
        recyclerView.setAdapter(r3Var);
    }
}
