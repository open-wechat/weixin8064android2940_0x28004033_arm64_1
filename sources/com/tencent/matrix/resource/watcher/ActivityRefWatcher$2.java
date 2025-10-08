package com.tencent.matrix.resource.watcher;

import androidx.lifecycle.y;

/* loaded from: classes11.dex */
class ActivityRefWatcher$2 implements androidx.lifecycle.f {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ f f34385d;

    public ActivityRefWatcher$2(f fVar) {
        this.f34385d = fVar;
    }

    @Override // androidx.lifecycle.f, androidx.lifecycle.h
    public void onDestroy(y yVar) {
        int i16 = f.f34392r;
        f fVar = this.f34385d;
        fVar.c(yVar);
        fVar.f34398j.postDelayed(new c(this), 2000L);
    }
}
