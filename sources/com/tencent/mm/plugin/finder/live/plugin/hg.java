package com.tencent.mm.plugin.finder.live.plugin;

import android.content.Context;
import android.content.Intent;

/* loaded from: classes3.dex */
public final class hg extends kotlin.jvm.internal.q implements di5.q {

    /* renamed from: d */
    public final /* synthetic */ jg f106873d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hg(jg jgVar) {
        super(3);
        this.f106873d = jgVar;
    }

    @Override // di5.q
    public Object invoke(Object obj, Object obj2, Object obj3) {
        Context context = (Context) obj;
        Intent intent = (Intent) obj2;
        Integer num = (Integer) obj3;
        kotlin.jvm.internal.o.g(context, "context");
        qb2.dd ddVarV0 = this.f106873d.V0();
        if (ddVarV0 != null) {
            ((qb2.e4) ddVarV0).U(context, intent, num);
        }
        return oh5.f0.f319900a;
    }
}
