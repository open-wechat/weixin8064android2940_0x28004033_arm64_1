package com.tencent.mm.plugin.finder.feed;

import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.plugin.finder.storage.FeedData;
import com.tencent.mm.plugin.finder.storage.a20;
import com.tencent.mm.ui.MMActivity;

/* loaded from: classes2.dex */
public abstract class o9 {

    /* renamed from: a */
    public final MMActivity f102770a;

    /* renamed from: b */
    public boolean f102771b;

    /* renamed from: c */
    public long f102772c;

    /* renamed from: d */
    public int f102773d;

    /* renamed from: e */
    public FeedData f102774e;

    /* renamed from: f */
    public boolean f102775f;

    /* renamed from: g */
    public RecyclerView f102776g;

    /* renamed from: h */
    public final int f102777h;

    /* renamed from: i */
    public final h42.d f102778i;

    public o9(MMActivity activity) {
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f102770a = activity;
        a20 a20Var = a20.f118939a;
        this.f102777h = ((Number) ((o32.g) ((oh5.n) a20.H).getValue()).p()).intValue();
        this.f102778i = new n9(this);
    }

    public abstract void a(h42.s sVar);

    public abstract void b();

    public void c(long j16) {
        this.f102771b = true;
    }

    public void d(long j16) {
        this.f102775f = true;
    }
}
