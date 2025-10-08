package com.tencent.mm.plugin.finder.activity.uic;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes2.dex */
public final class n extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ o f96420d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(o oVar) {
        super(1);
        this.f96420d = oVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        String it = (String) obj;
        kotlin.jvm.internal.o.g(it, "it");
        m2.j("FinderActivityEventUIC", "setAnnounceView", null);
        j42.h.g(this.f96420d.getContext());
        return oh5.f0.f319900a;
    }
}
