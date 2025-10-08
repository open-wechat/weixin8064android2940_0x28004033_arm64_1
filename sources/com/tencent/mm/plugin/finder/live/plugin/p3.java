package com.tencent.mm.plugin.finder.live.plugin;

import android.view.ViewGroup;
import com.tencent.mm.R;

/* loaded from: classes3.dex */
public final class p3 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ViewGroup f107781d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p3(ViewGroup viewGroup) {
        super(0);
        this.f107781d = viewGroup;
    }

    @Override // di5.a
    public Object invoke() {
        return (ViewGroup) this.f107781d.findViewById(R.id.r69);
    }
}
