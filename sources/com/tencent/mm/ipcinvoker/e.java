package com.tencent.mm.ipcinvoker;

import android.os.Parcelable;

/* loaded from: classes3.dex */
public final class e implements r {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ di5.l f64341d;

    public e(di5.l lVar) {
        this.f64341d = lVar;
    }

    @Override // com.tencent.mm.ipcinvoker.r
    public void a(Object obj) {
        Parcelable parcelable = (Parcelable) obj;
        kotlin.jvm.internal.o.d(parcelable);
        this.f64341d.invoke(parcelable);
    }
}
