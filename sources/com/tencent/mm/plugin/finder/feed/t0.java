package com.tencent.mm.plugin.finder.feed;

import com.tencent.mm.plugin.finder.feed.model.internal.BaseFeedLoader;
import com.tencent.mm.plugin.finder.feed.model.internal.Dispatcher;
import com.tencent.mm.ui.MMActivity;

/* loaded from: classes2.dex */
public abstract class t0 implements gj2.a, c65.b {

    /* renamed from: d */
    public final MMActivity f103190d;

    /* renamed from: e */
    public final BaseFeedLoader f103191e;

    /* renamed from: f */
    public j1 f103192f;

    /* renamed from: g */
    public final s65.q1 f103193g;

    /* renamed from: h */
    public final dj2.f f103194h;

    public t0(MMActivity context, int i16, int i17, BaseFeedLoader feedLoader) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(feedLoader, "feedLoader");
        this.f103190d = context;
        this.f103191e = feedLoader;
        this.f103194h = new dj2.f(context, i17);
        this.f103193g = new s0(this);
    }

    public abstract c75.s c();

    public s65.q1 e() {
        return null;
    }

    public abstract void f();

    public void i() {
    }

    public abstract void k();

    @Override // c65.b
    public void keep(c65.a aVar) {
    }

    public void n(j1 callback) {
        kotlin.jvm.internal.o.g(callback, "callback");
        this.f103192f = callback;
        s65.q1 q1VarE = e();
        if (q1VarE == null) {
            q1VarE = this.f103193g;
        }
        Dispatcher.register$default(this.f103191e, q1VarE, false, 2, null);
        f();
    }

    public void o(s65.q3 reason) {
        kotlin.jvm.internal.o.g(reason, "reason");
    }

    @Override // gj2.a
    public void onDetach() {
        s65.q1 q1VarE = e();
        if (q1VarE == null) {
            q1VarE = this.f103193g;
        }
        this.f103191e.unregister(q1VarE);
        this.f103194h.f();
    }

    public void onRefreshEnd(s65.q3 reason) {
        kotlin.jvm.internal.o.g(reason, "reason");
    }

    public void r() {
    }

    public void s() {
    }

    public abstract void t();
}
