package com.tencent.mm.plugin.finder.live.widget;

import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.tencent.mm.R;
import com.tencent.mm.view.recyclerview.WxRecyclerView;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class im {

    /* renamed from: a, reason: collision with root package name */
    public final View f112097a;

    /* renamed from: b, reason: collision with root package name */
    public final int f112098b;

    /* renamed from: c, reason: collision with root package name */
    public final int f112099c;

    /* renamed from: d, reason: collision with root package name */
    public final int f112100d;

    /* renamed from: e, reason: collision with root package name */
    public final int f112101e;

    /* renamed from: f, reason: collision with root package name */
    public final int f112102f;

    /* renamed from: g, reason: collision with root package name */
    public final int f112103g;

    /* renamed from: h, reason: collision with root package name */
    public final WxRecyclerView f112104h;

    /* renamed from: i, reason: collision with root package name */
    public final ge2.s f112105i;

    /* renamed from: j, reason: collision with root package name */
    public final ArrayList f112106j;

    /* renamed from: k, reason: collision with root package name */
    public di5.l f112107k;

    public im(View root, com.tencent.mm.plugin.finder.live.plugin.i basePlugin) {
        kotlin.jvm.internal.o.g(root, "root");
        kotlin.jvm.internal.o.g(basePlugin, "basePlugin");
        this.f112097a = root;
        this.f112098b = is4.a.b(root.getContext(), 21);
        int i16 = com.tencent.mm.ui.nk.b(root.getContext()).x;
        this.f112099c = i16;
        this.f112100d = is4.a.b(root.getContext(), 80);
        this.f112101e = is4.a.b(root.getContext(), 56);
        this.f112102f = (i16 - is4.a.b(root.getContext(), 192)) / 2;
        this.f112103g = is4.a.b(root.getContext(), 20) / 2;
        ArrayList arrayList = new ArrayList();
        this.f112106j = arrayList;
        WxRecyclerView wxRecyclerView = (WxRecyclerView) root.findViewById(R.id.l_e);
        this.f112104h = wxRecyclerView;
        if (wxRecyclerView != null) {
            LinearLayoutManager linearLayoutManager = new LinearLayoutManager(root.getContext());
            linearLayoutManager.Q(0);
            wxRecyclerView.setLayoutManager(linearLayoutManager);
        }
        ge2.s sVar = new ge2.s(arrayList);
        this.f112105i = sVar;
        if (wxRecyclerView != null) {
            wxRecyclerView.setAdapter(sVar);
        }
        sVar.f20416o = new gm(this);
        if (wxRecyclerView != null) {
            wxRecyclerView.N(new hm(this));
        }
    }

    public final void a(int i16) {
        WxRecyclerView wxRecyclerView = this.f112104h;
        if (wxRecyclerView == null) {
            return;
        }
        wxRecyclerView.setVisibility(i16);
    }
}
