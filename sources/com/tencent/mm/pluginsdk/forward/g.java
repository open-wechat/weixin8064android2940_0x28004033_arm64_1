package com.tencent.mm.pluginsdk.forward;

import kotlin.jvm.internal.q;
import oh5.f0;

/* loaded from: classes.dex */
public final class g extends q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ di5.l f178494d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(di5.l lVar) {
        super(1);
        this.f178494d = lVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        String it = (String) obj;
        kotlin.jvm.internal.o.g(it, "it");
        di5.l lVar = this.f178494d;
        if (lVar != null) {
            lVar.invoke(it);
        }
        return f0.f319900a;
    }
}
