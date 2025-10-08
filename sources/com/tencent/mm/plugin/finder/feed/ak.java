package com.tencent.mm.plugin.finder.feed;

import com.tencent.mm.R;

/* loaded from: classes.dex */
public final class ak extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ di5.p f100408d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ zk f100409e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ak(di5.p pVar, zk zkVar) {
        super(0);
        this.f100408d = pVar;
        this.f100409e = zkVar;
    }

    @Override // di5.a
    public Object invoke() {
        di5.p pVar = this.f100408d;
        if (pVar != null) {
            pVar.invoke(-4036, this.f100409e.f105435d.getResources().getString(R.string.f7n));
        }
        return oh5.f0.f319900a;
    }
}
