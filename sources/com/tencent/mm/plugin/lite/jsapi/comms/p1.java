package com.tencent.mm.plugin.lite.jsapi.comms;

import java.util.List;

/* loaded from: classes.dex */
public final class p1 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ List f135140d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p1(List list) {
        super(1);
        this.f135140d = list;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        this.f135140d.add(Integer.valueOf(((Number) obj).intValue()));
        return oh5.f0.f319900a;
    }
}
