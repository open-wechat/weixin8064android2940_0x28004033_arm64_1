package com.tencent.mm.plugin.finder.feed;

import android.os.SystemClock;
import com.tencent.mm.plugin.finder.storage.a20;
import java.util.List;

/* loaded from: classes9.dex */
public final class hh extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ List f101063d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ kh f101064e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ boolean f101065f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hh(List list, kh khVar, boolean z16) {
        super(0);
        this.f101063d = list;
        this.f101064e = khVar;
        this.f101065f = z16;
    }

    @Override // di5.a
    public Object invoke() {
        StringBuilder sb6 = new StringBuilder("tobe mergeData from db data from DB:");
        List list = this.f101063d;
        sb6.append(list.size());
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveMention.NotifyPresenter", sb6.toString(), null);
        long jUptimeMillis = SystemClock.uptimeMillis() - xh.f105218a;
        a20 a20Var = a20.f118939a;
        ah0.v.T(jUptimeMillis >= ((Number) a20Var.a1().p()).longValue() ? 0L : ((Number) a20Var.a1().p()).longValue() - jUptimeMillis, new gh(this.f101064e, list, this.f101065f));
        return oh5.f0.f319900a;
    }
}
