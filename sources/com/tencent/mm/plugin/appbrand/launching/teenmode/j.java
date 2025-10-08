package com.tencent.mm.plugin.appbrand.launching.teenmode;

import com.tencent.mm.plugin.report.service.g0;
import h21.b5;
import kotlin.jvm.internal.o;
import kotlin.jvm.internal.q;
import oh5.f0;

/* loaded from: classes3.dex */
public final class j extends q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ String f80341d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(String str) {
        super(1);
        this.f80341d = str;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        b5 info = (b5) obj;
        o.g(info, "info");
        g0.INSTANCE.c(20912, 2, 10, this.f80341d, info.field_nickname);
        return f0.f319900a;
    }
}
