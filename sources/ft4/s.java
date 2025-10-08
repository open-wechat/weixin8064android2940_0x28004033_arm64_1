package ft4;

import androidx.lifecycle.c1;
import androidx.lifecycle.y;
import com.tencent.mm.sdk.coroutines.LifecycleScope;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.statecenter.RootProcessor;

/* loaded from: classes9.dex */
public final class s extends c1 implements f {

    /* renamed from: d */
    public final y f233588d;

    /* renamed from: e */
    public final oh5.g f233589e;

    /* renamed from: f */
    public final String f233590f;

    /* renamed from: g */
    public a f233591g;

    /* renamed from: h */
    public final RootProcessor f233592h;

    /* renamed from: i */
    public final p f233593i;

    public s(a initState, y lifecycleOwner) {
        kotlin.jvm.internal.o.g(initState, "initState");
        kotlin.jvm.internal.o.g(lifecycleOwner, "lifecycleOwner");
        this.f233588d = lifecycleOwner;
        this.f233589e = oh5.h.a(new o(this));
        String str = "MicroMsg.State.StateCenter" + hashCode();
        this.f233590f = str;
        m2.j(str, "init state center", null);
        this.f233591g = initState;
        this.f233592h = new RootProcessor();
        this.f233593i = new p(this);
    }

    @Override // ft4.f
    public void W(y owner, c processor) {
        kotlin.jvm.internal.o.g(owner, "owner");
        kotlin.jvm.internal.o.g(processor, "processor");
        this.f233592h.b(owner, processor);
    }

    @Override // ft4.f
    public a getState() {
        return this.f233591g;
    }

    @Override // ft4.f
    public void l3(y owner, final di5.l processor) {
        kotlin.jvm.internal.o.g(owner, "owner");
        kotlin.jvm.internal.o.g(processor, "processor");
        this.f233592h.b(owner, new c(processor) { // from class: ft4.r

            /* renamed from: d, reason: collision with root package name */
            public final /* synthetic */ di5.l f233587d;

            {
                kotlin.jvm.internal.o.g(processor, "function");
                this.f233587d = processor;
            }

            @Override // ft4.c
            public final /* synthetic */ void a(a aVar) {
                this.f233587d.invoke(aVar);
            }
        });
    }

    @Override // ft4.f
    public void o0(y owner, at4.a observer) {
        kotlin.jvm.internal.o.g(owner, "owner");
        kotlin.jvm.internal.o.g(observer, "observer");
        this.f233593i.observe(owner, at4.g.MainThread, observer);
    }

    @Override // ft4.f
    public void r(y owner, final di5.l observer) {
        kotlin.jvm.internal.o.g(owner, "owner");
        kotlin.jvm.internal.o.g(observer, "observer");
        this.f233593i.observe(owner, at4.g.MainThread, new at4.a(observer) { // from class: ft4.q

            /* renamed from: d, reason: collision with root package name */
            public final /* synthetic */ di5.l f233586d;

            {
                kotlin.jvm.internal.o.g(observer, "function");
                this.f233586d = observer;
            }

            @Override // at4.a
            public final /* synthetic */ void onChanged(Object obj) {
                this.f233586d.invoke(obj);
            }
        });
    }

    @Override // ft4.f
    public void v(d action) {
        kotlin.jvm.internal.o.g(action, "action");
        action.toString();
        us4.i.d((LifecycleScope) ((oh5.n) this.f233589e).getValue(), null, new n(this, action, null), 1, null);
    }
}
