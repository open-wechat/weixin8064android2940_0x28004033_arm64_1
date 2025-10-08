package rg0;

import com.tencent.mm.sdk.coroutines.LifecycleScope;

/* loaded from: classes9.dex */
public final class b implements androidx.lifecycle.m1, androidx.lifecycle.y {

    /* renamed from: e */
    public LifecycleScope f345451e;

    /* renamed from: d */
    public final androidx.lifecycle.l1 f345450d = new androidx.lifecycle.l1();

    /* renamed from: f */
    public final a f345452f = new a(this);

    @Override // androidx.lifecycle.y
    public androidx.lifecycle.o getLifecycle() {
        return this.f345452f;
    }

    @Override // androidx.lifecycle.m1
    /* renamed from: getViewModelStore */
    public androidx.lifecycle.l1 getViewModel() {
        return this.f345450d;
    }
}
