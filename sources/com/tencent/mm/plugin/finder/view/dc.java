package com.tencent.mm.plugin.finder.view;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes3.dex */
public class dc extends com.tencent.mm.plugin.finder.live.widget.f {

    /* renamed from: h, reason: collision with root package name */
    public di5.a f124034h;

    /* renamed from: i, reason: collision with root package name */
    public TextView f124035i;

    /* renamed from: m, reason: collision with root package name */
    public TextView f124036m;

    /* renamed from: n, reason: collision with root package name */
    public WeImageView f124037n;

    /* renamed from: o, reason: collision with root package name */
    public RecyclerView f124038o;

    /* renamed from: p, reason: collision with root package name */
    public bc f124039p;

    /* renamed from: q, reason: collision with root package name */
    public String f124040q;

    /* renamed from: r, reason: collision with root package name */
    public final List f124041r;

    /* renamed from: s, reason: collision with root package name */
    public di5.l f124042s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dc(Context context) {
        super(context, false, null, false, 12, null);
        kotlin.jvm.internal.o.g(context, "context");
        this.f124040q = "";
        this.f124041r = new ArrayList();
        this.f111735g.f389042c.b().setGravity(80);
        this.f111735g.f389042c.b().setWindowAnimations(R.style.f49604dp);
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.f
    public int h() {
        return R.layout.aw7;
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.f
    public int i() {
        return (this instanceof ec) ^ true ? 0 : 8;
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.f
    public View j(ViewGroup root, md2.n4 uiMode) {
        kotlin.jvm.internal.o.g(root, "root");
        kotlin.jvm.internal.o.g(uiMode, "uiMode");
        md2.p4 p4Var = md2.p4.f304158a;
        Context context = this.f111732d;
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(context);
        kotlin.jvm.internal.o.f(layoutInflaterFrom, "from(...)");
        return p4Var.b(R.layout.aw7, root, false, uiMode, context, layoutInflaterFrom);
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.f
    public int k() {
        return (this instanceof ec) ^ true ? 0 : 8;
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.f
    public void m(View rootView) {
        kotlin.jvm.internal.o.g(rootView, "rootView");
        this.f124035i = (TextView) rootView.findViewById(R.id.qb9);
        this.f124036m = (TextView) rootView.findViewById(R.id.orf);
        WeImageView weImageView = (WeImageView) rootView.findViewById(R.id.f40426bz2);
        this.f124037n = weImageView;
        if (weImageView != null) {
            weImageView.setVisibility((this instanceof ec) ^ true ? 8 : 0);
        }
        this.f124038o = (RecyclerView) rootView.findViewById(R.id.q4c);
        Context context = this.f111732d;
        this.f124039p = new bc(this, context);
        RecyclerView recyclerView = this.f124038o;
        if (recyclerView != null) {
            recyclerView.setLayoutManager(new LinearLayoutManager(context));
        }
        RecyclerView recyclerView2 = this.f124038o;
        if (recyclerView2 == null) {
            return;
        }
        recyclerView2.setAdapter(this.f124039p);
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.f
    public boolean p() {
        return !(this instanceof ec);
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.f
    public void r() {
        super.r();
        di5.a aVar = this.f124034h;
        if (aVar != null) {
            aVar.invoke();
        }
    }
}
