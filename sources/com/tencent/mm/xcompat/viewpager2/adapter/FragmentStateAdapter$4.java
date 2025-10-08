package com.tencent.mm.xcompat.viewpager2.adapter;

import android.os.Handler;
import androidx.lifecycle.m;
import androidx.lifecycle.v;
import androidx.lifecycle.y;

/* loaded from: classes4.dex */
class FragmentStateAdapter$4 implements v {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Handler f201352d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Runnable f201353e;

    public FragmentStateAdapter$4(b bVar, Handler handler, Runnable runnable) {
        this.f201352d = handler;
        this.f201353e = runnable;
    }

    @Override // androidx.lifecycle.v
    public void onStateChanged(y yVar, m mVar) {
        if (mVar == m.ON_DESTROY) {
            this.f201352d.removeCallbacks(this.f201353e);
            yVar.getLifecycle().c(this);
        }
    }
}
