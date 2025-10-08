package com.tencent.mm.plugin.mv.ui.view;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.tencent.mm.R;
import com.tencent.mm.ui.nk;
import com.tencent.mm.view.recyclerview.WxRecyclerAdapter;
import com.tencent.mm.view.recyclerview.WxRecyclerView;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes9.dex */
public final class h2 implements com.tencent.mm.modelbase.u0 {

    /* renamed from: o, reason: collision with root package name */
    public static final int f143034o = is4.a.b(com.tencent.mm.sdk.platformtools.a3.f181960a, 4);

    /* renamed from: d, reason: collision with root package name */
    public final Context f143035d;

    /* renamed from: e, reason: collision with root package name */
    public final ArrayList f143036e;

    /* renamed from: f, reason: collision with root package name */
    public final oa3.e f143037f;

    /* renamed from: g, reason: collision with root package name */
    public final TextView f143038g;

    /* renamed from: h, reason: collision with root package name */
    public final oh5.g f143039h;

    /* renamed from: i, reason: collision with root package name */
    public xa3.u f143040i;

    /* renamed from: m, reason: collision with root package name */
    public final View f143041m;

    /* renamed from: n, reason: collision with root package name */
    public c75.w f143042n;

    public h2(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        this.f143035d = context;
        this.f143036e = new ArrayList();
        oa3.e eVar = new oa3.e(context, true);
        this.f143037f = eVar;
        oh5.g gVarA = oh5.h.a(new f2(this));
        this.f143039h = gVarA;
        kotlin.jvm.internal.o.f(Collections.synchronizedList(new ArrayList()), "synchronizedList(...)");
        oh5.g gVarA2 = oh5.h.a(new g2(this));
        View view = eVar.f317518f;
        kotlin.jvm.internal.o.d(view);
        View viewFindViewById = view.findViewById(R.id.av6);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        View view2 = eVar.f317518f;
        kotlin.jvm.internal.o.d(view2);
        LayoutInflater.from(view2.getContext()).inflate(R.layout.c4a, (ViewGroup) viewFindViewById, true);
        View view3 = eVar.f317518f;
        ViewGroup.LayoutParams layoutParams = view3 != null ? view3.getLayoutParams() : null;
        if (layoutParams != null) {
            layoutParams.height = nk.b(context).y / 2;
        }
        View view4 = eVar.f317518f;
        View viewFindViewById2 = view4 != null ? view4.findViewById(R.id.f40426bz2) : null;
        if (viewFindViewById2 != null) {
            viewFindViewById2.setOnClickListener(new b2(this));
        }
        View view5 = eVar.f317518f;
        this.f143038g = view5 != null ? (TextView) view5.findViewById(R.id.odf) : null;
        View view6 = eVar.f317518f;
        WxRecyclerView wxRecyclerView = view6 != null ? (WxRecyclerView) view6.findViewById(R.id.k27) : null;
        if (wxRecyclerView != null) {
            wxRecyclerView.setLayoutManager((LinearLayoutManager) ((oh5.n) gVarA2).getValue());
        }
        if (wxRecyclerView != null) {
            wxRecyclerView.setAdapter((WxRecyclerAdapter) ((oh5.n) gVarA).getValue());
        }
        ((WxRecyclerAdapter) ((oh5.n) gVarA).getValue()).f20416o = new c2(this);
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.c4g, (ViewGroup) wxRecyclerView, false);
        kotlin.jvm.internal.o.f(viewInflate, "inflate(...)");
        this.f143041m = viewInflate;
    }

    @Override // com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) {
        com.tencent.mm.sdk.platformtools.m2.j("Music.Mv.MusicMvListDialog", "onSceneEnd errType:" + i16 + " errCode:" + i17 + " errMsg:" + str + " scene:" + n1Var, null);
    }
}
