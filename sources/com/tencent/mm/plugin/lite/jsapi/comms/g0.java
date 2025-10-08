package com.tencent.mm.plugin.lite.jsapi.comms;

import java.util.List;

/* loaded from: classes.dex */
public final class g0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ List f135045d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g0(List list) {
        super(1);
        this.f135045d = list;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        String str = (String) obj;
        if (!(str == null || str.length() == 0)) {
            this.f135045d.add(str);
        }
        return oh5.f0.f319900a;
    }
}
