package com.tencent.mm.plugin.finder.convert;

import android.content.Context;
import android.view.View;
import com.tencent.mm.view.RefreshLoadMoreLayout;
import java.util.ArrayList;

/* loaded from: classes2.dex */
public final class nv implements a65.a {

    /* renamed from: a */
    public final /* synthetic */ kotlin.jvm.internal.h0 f98436a;

    /* renamed from: b */
    public final /* synthetic */ RefreshLoadMoreLayout f98437b;

    /* renamed from: c */
    public final /* synthetic */ View f98438c;

    /* renamed from: d */
    public final /* synthetic */ Context f98439d;

    /* renamed from: e */
    public final /* synthetic */ com.tencent.mm.ui.widget.dialog.v1 f98440e;

    /* renamed from: f */
    public final /* synthetic */ ArrayList f98441f;

    public nv(kotlin.jvm.internal.h0 h0Var, RefreshLoadMoreLayout refreshLoadMoreLayout, View view, Context context, com.tencent.mm.ui.widget.dialog.v1 v1Var, ArrayList arrayList) {
        this.f98436a = h0Var;
        this.f98437b = refreshLoadMoreLayout;
        this.f98438c = view;
        this.f98439d = context;
        this.f98440e = v1Var;
        this.f98441f = arrayList;
    }

    @Override // a65.a
    public Object call(Object obj) {
        ah0.v.V(new mv((com.tencent.mm.modelbase.f) obj, this.f98436a, this.f98437b, this.f98438c, this.f98439d, this.f98440e, this.f98441f));
        return oh5.f0.f319900a;
    }
}
