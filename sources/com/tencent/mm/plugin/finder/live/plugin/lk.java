package com.tencent.mm.plugin.finder.live.plugin;

import android.content.res.Resources;

/* loaded from: classes3.dex */
public final class lk extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ rk f107347d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lk(rk rkVar) {
        super(1);
        this.f107347d = rkVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) throws Resources.NotFoundException {
        this.f107347d.f108133t.setCurrentItem(((Number) obj).intValue(), false);
        return oh5.f0.f319900a;
    }
}
