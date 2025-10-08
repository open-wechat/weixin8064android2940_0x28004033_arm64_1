package com.tencent.mm.plugin.finder.live.infrastructure.livedata;

import androidx.exifinterface.media.ExifInterface;
import androidx.lifecycle.k0;
import androidx.lifecycle.y;
import di5.p;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import kotlin.jvm.internal.o;
import o82.e;

@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\b\u0012\u0004\u0012\u00028\u00000\u0003:\u0001\tB+\b\u0016\u0012 \b\u0002\u0010\u0006\u001a\u001a\u0012\u0006\u0012\u0004\u0018\u00018\u0000\u0012\u0006\u0012\u0004\u0018\u00018\u0000\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004\u00a2\u0006\u0004\b\u0007\u0010\b\u00a8\u0006\n"}, d2 = {"Lcom/tencent/mm/plugin/finder/live/infrastructure/livedata/DiffMutableLiveData;", "", ExifInterface.GPS_DIRECTION_TRUE, "Lcom/tencent/mm/plugin/finder/live/infrastructure/livedata/LiveMutableData;", "Lkotlin/Function2;", "", "isSame", "<init>", "(Ldi5/p;)V", "o82/e", "plugin-finder-base_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes3.dex */
public final class DiffMutableLiveData<T> extends LiveMutableData<T> {

    /* renamed from: e, reason: collision with root package name */
    public p f105768e;

    public DiffMutableLiveData(p pVar) {
        this.f105768e = pVar;
    }

    @Override // com.tencent.mm.plugin.finder.live.infrastructure.livedata.LiveMutableData, androidx.lifecycle.g0
    public void observe(y owner, k0 observer) {
        o.g(owner, "owner");
        o.g(observer, "observer");
        super.observe(owner, new e(this, observer));
    }

    @Override // androidx.lifecycle.g0
    public void observeForever(k0 observer) {
        o.g(observer, "observer");
        super.observeForever(new e(this, observer));
    }

    public /* synthetic */ DiffMutableLiveData(p pVar, int i16, i iVar) {
        this((i16 & 1) != 0 ? null : pVar);
    }
}
