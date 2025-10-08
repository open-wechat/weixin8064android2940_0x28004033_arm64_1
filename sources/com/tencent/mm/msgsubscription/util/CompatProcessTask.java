package com.tencent.mm.msgsubscription.util;

import android.os.Parcelable;
import kotlin.Metadata;
import oh5.g;
import oh5.h;
import oh5.n;
import rd5.t0;
import rd5.u0;

@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b'\u0018\u00002\u00020\u0001\u00a8\u0006\u0002"}, d2 = {"Lcom/tencent/mm/msgsubscription/util/CompatProcessTask;", "Landroid/os/Parcelable;", "wxbiz-msgsubscription-sdk_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes6.dex */
public abstract class CompatProcessTask implements Parcelable {

    /* renamed from: d, reason: collision with root package name */
    public final g f67767d = h.a(new ww0.h(this));

    public final void b() {
        u0 u0Var = t0.f344539d;
        ((t0) u0Var).h(new ww0.g(this), "CompatProcessTask_" + ((String) ((n) this.f67767d).getValue()));
    }

    public void c() {
    }

    public abstract void d();

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }
}
