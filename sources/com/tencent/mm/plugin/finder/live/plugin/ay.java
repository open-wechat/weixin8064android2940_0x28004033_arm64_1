package com.tencent.mm.plugin.finder.live.plugin;

import android.view.ViewGroup;

/* loaded from: classes3.dex */
public final class ay extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ViewGroup f106031d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ fy f106032e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ay(ViewGroup viewGroup, fy fyVar) {
        super(0);
        this.f106031d = viewGroup;
        this.f106032e = fyVar;
    }

    @Override // di5.a
    public Object invoke() {
        return new ec2.q(this.f106031d, this.f106032e);
    }
}
