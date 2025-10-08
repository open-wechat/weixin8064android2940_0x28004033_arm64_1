package com.tencent.mm.plugin.finder.live.infrastructure.livedata;

import androidx.exifinterface.media.ExifInterface;
import androidx.lifecycle.j0;
import androidx.lifecycle.k0;
import androidx.lifecycle.m;
import androidx.lifecycle.v;
import androidx.lifecycle.y;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import o82.f;
import o82.g;

@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0016\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u00022\u00020\u0003B\u0007\u00a2\u0006\u0004\b\u0004\u0010\u0005\u00a8\u0006\u0006"}, d2 = {"Lcom/tencent/mm/plugin/finder/live/infrastructure/livedata/LiveMutableData;", ExifInterface.GPS_DIRECTION_TRUE, "Landroidx/lifecycle/j0;", "Landroidx/lifecycle/v;", "<init>", "()V", "plugin-finder-base_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes3.dex */
public class LiveMutableData<T> extends j0 implements v {

    /* renamed from: d, reason: collision with root package name */
    public boolean f105769d = true;

    @Override // androidx.lifecycle.g0
    public void observe(y owner, k0 observer) {
        o.g(owner, "owner");
        o.g(observer, "observer");
        owner.getLifecycle().a(this);
        super.observe(owner, new g(this, observer));
    }

    @Override // androidx.lifecycle.v
    public void onStateChanged(y source, m event) {
        o.g(source, "source");
        o.g(event, "event");
        if (f.f317316a[event.ordinal()] == 1) {
            this.f105769d = true;
            source.getLifecycle().c(this);
        }
    }

    @Override // androidx.lifecycle.j0, androidx.lifecycle.g0
    public void setValue(Object obj) {
        this.f105769d = false;
        super.setValue(obj);
    }
}
