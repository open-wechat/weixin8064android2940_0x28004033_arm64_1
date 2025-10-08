package com.tencent.mm.plugin.finder.extension.reddot;

import java.lang.ref.WeakReference;

/* loaded from: classes9.dex */
public final class k5 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ r5 f99821d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k5(r5 r5Var) {
        super(0);
        this.f99821d = r5Var;
    }

    @Override // di5.a
    public Object invoke() {
        final r5 r5Var = this.f99821d;
        return new androidx.lifecycle.v() { // from class: com.tencent.mm.plugin.finder.extension.reddot.FinderRedDotFreqCtrlWindow$lifecycleObserver$2$1
            @Override // androidx.lifecycle.v
            public final void onStateChanged(androidx.lifecycle.y source, androidx.lifecycle.m event) {
                WeakReference weakReference;
                androidx.lifecycle.y yVar;
                androidx.lifecycle.o lifecycle;
                kotlin.jvm.internal.o.g(source, "source");
                kotlin.jvm.internal.o.g(event, "event");
                androidx.lifecycle.m mVar = androidx.lifecycle.m.ON_PAUSE;
                r5 r5Var2 = r5Var;
                if (event == mVar) {
                    r5Var2.d();
                } else {
                    if (event != androidx.lifecycle.m.ON_DESTROY || (weakReference = r5Var2.f100061l) == null || (yVar = (androidx.lifecycle.y) weakReference.get()) == null || (lifecycle = yVar.getLifecycle()) == null) {
                        return;
                    }
                    lifecycle.c((androidx.lifecycle.v) ((oh5.n) r5Var2.f100062m).getValue());
                }
            }
        };
    }
}
