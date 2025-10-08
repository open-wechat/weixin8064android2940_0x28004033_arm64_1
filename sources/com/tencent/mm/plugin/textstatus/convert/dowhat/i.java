package com.tencent.mm.plugin.textstatus.convert.dowhat;

import android.view.ViewGroup;
import android.view.animation.AccelerateInterpolator;
import androidx.recyclerview.widget.RecyclerView;
import c75.s0;
import com.tencent.mm.R;
import com.tencent.mm.plugin.textstatus.ui.v6;
import com.tencent.mm.ui.widget.MMEditText;
import java.util.List;

/* loaded from: classes7.dex */
public final class i extends c75.r {

    /* renamed from: e, reason: collision with root package name */
    public final s f163330e;

    /* renamed from: f, reason: collision with root package name */
    public final t f163331f;

    /* renamed from: g, reason: collision with root package name */
    public final long f163332g;

    /* renamed from: h, reason: collision with root package name */
    public final AccelerateInterpolator f163333h;

    /* renamed from: i, reason: collision with root package name */
    public MMEditText f163334i;

    /* renamed from: m, reason: collision with root package name */
    public final String f163335m;

    public i(s onCustomStatusConfirm, t onCustomStatusItemClickListener) {
        kotlin.jvm.internal.o.g(onCustomStatusConfirm, "onCustomStatusConfirm");
        kotlin.jvm.internal.o.g(onCustomStatusItemClickListener, "onCustomStatusItemClickListener");
        this.f163330e = onCustomStatusConfirm;
        this.f163331f = onCustomStatusItemClickListener;
        this.f163332g = 300L;
        this.f163333h = new AccelerateInterpolator();
        this.f163335m = "userdefine";
    }

    @Override // c75.r
    public int e() {
        return R.layout.f45554cz4;
    }

    @Override // c75.r
    public void h(s0 holder, c75.c cVar, int i16, int i17, boolean z16, List list) {
        a64.a item = (a64.a) cVar;
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(item, "item");
        this.f163334i = (MMEditText) holder.n(R.id.dhq);
        ((ViewGroup) holder.n(R.id.cpc)).setOnClickListener(new e(this, holder));
        holder.n(R.id.ool).setOnClickListener(new f(this));
        holder.n(R.id.ole).setOnClickListener(new g(this));
    }

    @Override // c75.r
    public void i(RecyclerView recyclerView, s0 holder, int i16) {
        kotlin.jvm.internal.o.g(recyclerView, "recyclerView");
        kotlin.jvm.internal.o.g(holder, "holder");
        ((v6) this.f163331f).a("ACTION_ENTER");
    }
}
