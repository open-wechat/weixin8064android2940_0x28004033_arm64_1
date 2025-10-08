package ot1;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.c2;
import androidx.recyclerview.widget.h3;
import com.tencent.mm.R;
import com.tencent.mm.ui.ad;
import gf5.f7;
import java.util.ArrayList;
import java.util.LinkedList;
import mu1.m0;
import mu1.p0;
import ph5.n0;

/* loaded from: classes10.dex */
public final class e extends c2 {

    /* renamed from: d, reason: collision with root package name */
    public final String f322263d;

    /* renamed from: e, reason: collision with root package name */
    public final String f322264e;

    /* renamed from: f, reason: collision with root package name */
    public final int f322265f;

    /* renamed from: g, reason: collision with root package name */
    public final boolean f322266g;

    /* renamed from: h, reason: collision with root package name */
    public p0 f322267h;

    /* renamed from: i, reason: collision with root package name */
    public di5.a f322268i;

    /* renamed from: m, reason: collision with root package name */
    public final String f322269m;

    /* renamed from: n, reason: collision with root package name */
    public final LinkedList f322270n;

    public e(String finderUserName, String sdkRequestID, int i16, boolean z16) {
        kotlin.jvm.internal.o.g(finderUserName, "finderUserName");
        kotlin.jvm.internal.o.g(sdkRequestID, "sdkRequestID");
        this.f322263d = finderUserName;
        this.f322264e = sdkRequestID;
        this.f322265f = i16;
        this.f322266g = z16;
        this.f322269m = String.valueOf(System.currentTimeMillis());
        this.f322270n = new LinkedList();
    }

    @Override // androidx.recyclerview.widget.c2
    public int getItemCount() {
        return this.f322270n.size();
    }

    @Override // androidx.recyclerview.widget.c2
    public void onBindViewHolder(h3 h3Var, int i16) {
        di5.a aVar;
        x holder = (x) h3Var;
        kotlin.jvm.internal.o.g(holder, "holder");
        m0 m0Var = new m0();
        f7 f7Var = (f7) n0.Y(this.f322270n, i16);
        pt1.i iVar = new pt1.i(f7Var);
        iVar.c(3);
        com.tencent.mm.plugin.emoji.model.p pVar = com.tencent.mm.plugin.emoji.model.q.f92199c;
        iVar.b(pVar.b(), null, pVar.a(f7Var != null ? f7Var.f239852d : null));
        m0Var.f307045a = iVar;
        holder.f307044e = m0Var;
        holder.h(m0Var, new ArrayList());
        if (i16 < getItemCount() - 3 || (aVar = this.f322268i) == null) {
            return;
        }
        aVar.invoke();
    }

    @Override // androidx.recyclerview.widget.c2
    public h3 onCreateViewHolder(ViewGroup parent, int i16) {
        kotlin.jvm.internal.o.g(parent, "parent");
        View viewInflate = ad.b(parent.getContext()).inflate(R.layout.dby, parent, false);
        ViewGroup.LayoutParams layoutParams = viewInflate.getLayoutParams();
        kotlin.jvm.internal.o.e(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        marginLayoutParams.leftMargin = marginLayoutParams.getMarginEnd();
        viewInflate.setLayoutParams(marginLayoutParams);
        Context context = parent.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        return new x(context, viewInflate, this.f322267h, this.f322263d, this.f322264e, this.f322265f, this.f322269m, this.f322266g);
    }
}
