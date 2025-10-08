package jt4;

import androidx.lifecycle.c1;
import androidx.lifecycle.l1;
import androidx.lifecycle.m1;
import java.util.Set;

/* loaded from: classes4.dex */
public abstract class a extends c1 implements m1, b {

    /* renamed from: d, reason: collision with root package name */
    public final l1 f284127d = new l1();

    public abstract Set A3();

    @Override // androidx.lifecycle.m1
    public l1 getViewModelStore() {
        return this.f284127d;
    }

    @Override // androidx.lifecycle.c1
    public void onCleared() {
        super.onCleared();
        this.f284127d.a();
    }
}
