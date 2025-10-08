package com.tencent.mm.plugin.finder.live.plugin;

import android.view.ViewGroup;
import com.tencent.mm.R;

/* loaded from: classes.dex */
public final class q3 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ViewGroup f107921d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q3(ViewGroup viewGroup) {
        super(0);
        this.f107921d = viewGroup;
    }

    @Override // di5.a
    public Object invoke() {
        return Integer.valueOf(is4.a.f(this.f107921d.getContext(), R.dimen.f36490c9));
    }
}
