package com.tencent.mm.pluginsdk.ui.otherway;

import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.pluginsdk.model.d2;
import com.tencent.mm.view.recyclerview.WxRecyclerAdapter;

/* loaded from: classes6.dex */
public final class r0 implements c75.u {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ d2 f180557d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ s0 f180558e;

    public r0(d2 d2Var, s0 s0Var) {
        this.f180557d = d2Var;
        this.f180558e = s0Var;
    }

    @Override // c75.u
    public void G(View itemView, c75.c cVar, int i16) {
        u data = (u) cVar;
        kotlin.jvm.internal.o.g(itemView, "itemView");
        kotlin.jvm.internal.o.g(data, "data");
        if (data.f180582h) {
            this.f180557d.f178988k = null;
        }
        Context context = itemView.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        this.f180558e.b(context, data);
    }

    @Override // c75.u
    public boolean y(View itemView, c75.c cVar, int i16) throws Resources.NotFoundException {
        u data = (u) cVar;
        kotlin.jvm.internal.o.g(itemView, "itemView");
        kotlin.jvm.internal.o.g(data, "data");
        s0 s0Var = this.f180558e;
        WxRecyclerAdapter wxRecyclerAdapter = s0Var.f180562o;
        s0Var.j(wxRecyclerAdapter != null ? wxRecyclerAdapter.Y() : null, i16, R.id.e1s, data.b(), new q0(s0Var));
        return true;
    }
}
