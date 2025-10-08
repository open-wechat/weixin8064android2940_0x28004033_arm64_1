package com.tencent.matrix.lifecycle.supervisor;

import com.tencent.matrix.lifecycle.IBackgroundStatefulOwner;
import com.tencent.matrix.lifecycle.IStatefulOwner;
import com.tencent.matrix.lifecycle.MultiSourceStatefulOwner;
import com.tencent.matrix.lifecycle.StatefulOwnerKt$reverse$1;
import com.tencent.matrix.lifecycle.StatefulOwnerKt$shadow$1;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000,\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0002\u0018\u00002\u00020\u00012\u00020\u0002B\u0011\u0012\b\b\u0002\u0010\u000e\u001a\u00020\r\u00a2\u0006\u0004\b\u0010\u0010\u0011J\t\u0010\u0004\u001a\u00020\u0003H\u0096\u0001J\u0011\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0096\u0001J\u0019\u0010\u000b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u0005H\u0096\u0001J\u0011\u0010\f\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0096\u0001R\u0014\u0010\u000e\u001a\u00020\r8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\b\u000e\u0010\u000f\u00a8\u0006\u0012"}, d2 = {"com/tencent/matrix/lifecycle/supervisor/ProcessSupervisor$AppStagedBackgroundOwner", "Lcom/tencent/matrix/lifecycle/IBackgroundStatefulOwner;", "Lcom/tencent/matrix/lifecycle/IStatefulOwner;", "", "active", "Lcom/tencent/matrix/lifecycle/k;", "observer", "Loh5/f0;", "observeForever", "Landroidx/lifecycle/y;", "lifecycleOwner", "observeWithLifecycle", "removeObserver", "Lcom/tencent/matrix/lifecycle/MultiSourceStatefulOwner;", "delegate", "Lcom/tencent/matrix/lifecycle/MultiSourceStatefulOwner;", "<init>", "(Lcom/tencent/matrix/lifecycle/MultiSourceStatefulOwner;)V", "matrix-android-lib_release"}, k = 1, mv = {1, 4, 2})
/* loaded from: classes11.dex */
final class ProcessSupervisor$AppStagedBackgroundOwner implements IBackgroundStatefulOwner, IStatefulOwner {
    private final MultiSourceStatefulOwner delegate;

    @Metadata(d1 = {"\u0000\u000f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u00012\u00020\u0002\u00a8\u0006\u0003"}, d2 = {"com/tencent/matrix/lifecycle/supervisor/ProcessSupervisor$AppStagedBackgroundOwner$1", "Lcom/tencent/matrix/lifecycle/MultiSourceStatefulOwner;", "Lcom/tencent/matrix/lifecycle/j;", "matrix-android-lib_release"}, k = 1, mv = {1, 4, 2})
    /* renamed from: com.tencent.matrix.lifecycle.supervisor.ProcessSupervisor$AppStagedBackgroundOwner$1, reason: invalid class name */
    public static final class AnonymousClass1 extends MultiSourceStatefulOwner implements com.tencent.matrix.lifecycle.j {
        final /* synthetic */ d0 this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(d0 d0Var, di5.l lVar, IStatefulOwner[] iStatefulOwnerArr) {
            super(lVar, iStatefulOwnerArr);
            this.this$0 = d0Var;
        }

        @Override // com.tencent.matrix.lifecycle.j
        public boolean serial() {
            return true;
        }
    }

    public ProcessSupervisor$AppStagedBackgroundOwner() {
        this(null, 1, null);
    }

    @Override // com.tencent.matrix.lifecycle.IBackgroundStatefulOwner, com.tencent.matrix.lifecycle.IStatefulOwner, com.tencent.matrix.lifecycle.l
    public boolean active() {
        return this.delegate.active();
    }

    @Override // com.tencent.matrix.lifecycle.IBackgroundStatefulOwner
    public void addLifecycleCallback(androidx.lifecycle.y lifecycleOwner, com.tencent.matrix.lifecycle.i callback) {
        kotlin.jvm.internal.o.g(lifecycleOwner, "lifecycleOwner");
        kotlin.jvm.internal.o.g(callback, "callback");
        throw null;
    }

    @Override // com.tencent.matrix.lifecycle.IBackgroundStatefulOwner
    public boolean isBackground() {
        return active();
    }

    @Override // com.tencent.matrix.lifecycle.IBackgroundStatefulOwner, com.tencent.matrix.lifecycle.IStatefulOwner
    public void observeForever(com.tencent.matrix.lifecycle.k observer) {
        kotlin.jvm.internal.o.g(observer, "observer");
        this.delegate.observeForever(observer);
    }

    @Override // com.tencent.matrix.lifecycle.IBackgroundStatefulOwner, com.tencent.matrix.lifecycle.IStatefulOwner
    public void observeWithLifecycle(androidx.lifecycle.y lifecycleOwner, com.tencent.matrix.lifecycle.k observer) {
        kotlin.jvm.internal.o.g(lifecycleOwner, "lifecycleOwner");
        kotlin.jvm.internal.o.g(observer, "observer");
        this.delegate.observeWithLifecycle(lifecycleOwner, observer);
    }

    @Override // com.tencent.matrix.lifecycle.IBackgroundStatefulOwner
    public void removeLifecycleCallback(com.tencent.matrix.lifecycle.i callback) {
        kotlin.jvm.internal.o.g(callback, "callback");
        throw null;
    }

    @Override // com.tencent.matrix.lifecycle.IBackgroundStatefulOwner, com.tencent.matrix.lifecycle.IStatefulOwner
    public void removeObserver(com.tencent.matrix.lifecycle.k observer) {
        kotlin.jvm.internal.o.g(observer, "observer");
        this.delegate.removeObserver(observer);
    }

    public ProcessSupervisor$AppStagedBackgroundOwner(MultiSourceStatefulOwner delegate) {
        kotlin.jvm.internal.o.g(delegate, "delegate");
        this.delegate = delegate;
    }

    @Override // com.tencent.matrix.lifecycle.IBackgroundStatefulOwner
    public void addLifecycleCallback(com.tencent.matrix.lifecycle.i callback) {
        kotlin.jvm.internal.o.g(callback, "callback");
        throw null;
    }

    @Override // com.tencent.matrix.lifecycle.IBackgroundStatefulOwner
    public void removeLifecycleCallback(com.tencent.matrix.lifecycle.g callback) {
        kotlin.jvm.internal.o.g(callback, "callback");
        com.tencent.matrix.lifecycle.b.c(this, callback);
    }

    public ProcessSupervisor$AppStagedBackgroundOwner(MultiSourceStatefulOwner multiSourceStatefulOwner, int i16, kotlin.jvm.internal.i iVar) {
        if ((i16 & 1) != 0) {
            d0 d0Var = d0.f34247k;
            com.tencent.matrix.lifecycle.s0 s0Var = com.tencent.matrix.lifecycle.s0.f34203d;
            d0Var.getClass();
            IBackgroundStatefulOwner shadow = d0.f34244h;
            kotlin.jvm.internal.o.g(shadow, "$this$shadow");
            IBackgroundStatefulOwner reverse = d0.f34245i;
            kotlin.jvm.internal.o.g(reverse, "$this$reverse");
            multiSourceStatefulOwner = new AnonymousClass1(d0Var, s0Var, new IStatefulOwner[]{new StatefulOwnerKt$shadow$1(shadow, true, true), new StatefulOwnerKt$shadow$1(new StatefulOwnerKt$reverse$1(reverse), true, true)});
        }
        this(multiSourceStatefulOwner);
    }

    @Override // com.tencent.matrix.lifecycle.IBackgroundStatefulOwner
    public void addLifecycleCallback(androidx.lifecycle.y lifecycleOwner, com.tencent.matrix.lifecycle.g callback) {
        kotlin.jvm.internal.o.g(lifecycleOwner, "lifecycleOwner");
        kotlin.jvm.internal.o.g(callback, "callback");
        com.tencent.matrix.lifecycle.b.a(this, lifecycleOwner, callback);
    }

    @Override // com.tencent.matrix.lifecycle.IBackgroundStatefulOwner
    public void addLifecycleCallback(com.tencent.matrix.lifecycle.g callback) {
        kotlin.jvm.internal.o.g(callback, "callback");
        com.tencent.matrix.lifecycle.b.b(this, callback);
    }
}
