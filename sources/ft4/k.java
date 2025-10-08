package ft4;

import androidx.lifecycle.y;
import com.tencent.mm.sdk.coroutines.SequenceLifecycleScope;
import com.tencent.mm.sdk.statecenter.RootProcessor;

/* loaded from: classes9.dex */
public final class k implements f {

    /* renamed from: d, reason: collision with root package name */
    public final y f233574d;

    /* renamed from: e, reason: collision with root package name */
    public final String f233575e;

    /* renamed from: f, reason: collision with root package name */
    public final SequenceLifecycleScope f233576f;

    /* renamed from: g, reason: collision with root package name */
    public a f233577g;

    /* renamed from: h, reason: collision with root package name */
    public final RootProcessor f233578h;

    /* renamed from: i, reason: collision with root package name */
    public final h f233579i;

    public k(a initState, y lifecycleOwner, String logTag, SequenceLifecycleScope lifecycleScope) {
        kotlin.jvm.internal.o.g(initState, "initState");
        kotlin.jvm.internal.o.g(lifecycleOwner, "lifecycleOwner");
        kotlin.jvm.internal.o.g(logTag, "logTag");
        kotlin.jvm.internal.o.g(lifecycleScope, "lifecycleScope");
        this.f233574d = lifecycleOwner;
        this.f233575e = logTag;
        this.f233576f = lifecycleScope;
        this.f233577g = initState;
        this.f233578h = new RootProcessor();
        this.f233579i = new h(this);
    }

    @Override // ft4.f
    public void W(y owner, c processor) {
        kotlin.jvm.internal.o.g(owner, "owner");
        kotlin.jvm.internal.o.g(processor, "processor");
        this.f233578h.b(owner, processor);
    }

    @Override // ft4.f
    public a getState() {
        return this.f233577g;
    }

    @Override // ft4.f
    public void l3(y owner, final di5.l processor) {
        kotlin.jvm.internal.o.g(owner, "owner");
        kotlin.jvm.internal.o.g(processor, "processor");
        this.f233578h.b(owner, new c(processor) { // from class: ft4.j

            /* renamed from: d, reason: collision with root package name */
            public final /* synthetic */ di5.l f233573d;

            {
                kotlin.jvm.internal.o.g(processor, "function");
                this.f233573d = processor;
            }

            @Override // ft4.c
            public final /* synthetic */ void a(a aVar) {
                this.f233573d.invoke(aVar);
            }
        });
    }

    @Override // ft4.f
    public void o0(y owner, at4.a observer) {
        kotlin.jvm.internal.o.g(owner, "owner");
        kotlin.jvm.internal.o.g(observer, "observer");
        this.f233579i.observe(owner, observer);
    }

    @Override // ft4.f
    public void r(y owner, final di5.l observer) {
        kotlin.jvm.internal.o.g(owner, "owner");
        kotlin.jvm.internal.o.g(observer, "observer");
        this.f233579i.observe(owner, new at4.a(observer) { // from class: ft4.i

            /* renamed from: d, reason: collision with root package name */
            public final /* synthetic */ di5.l f233572d;

            {
                kotlin.jvm.internal.o.g(observer, "function");
                this.f233572d = observer;
            }

            @Override // at4.a
            public final /* synthetic */ void onChanged(Object obj) {
                this.f233572d.invoke(obj);
            }
        });
    }

    @Override // ft4.f
    public void v(d action) {
        kotlin.jvm.internal.o.g(action, "action");
        action.toString();
        us4.i.d(this.f233576f, null, new g(this, action, null), 1, null);
    }

    public /* synthetic */ k(a aVar, y yVar, String str, SequenceLifecycleScope sequenceLifecycleScope, int i16, kotlin.jvm.internal.i iVar) {
        this(aVar, yVar, (i16 & 4) != 0 ? "MicroMsg.State.StateCenter" : str, (i16 & 8) != 0 ? new SequenceLifecycleScope("ServiceStateCenter.LifecycleScope", yVar) : sequenceLifecycleScope);
    }
}
