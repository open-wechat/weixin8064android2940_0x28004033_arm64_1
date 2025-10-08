package com.tencent.mm.plugin.appbrand.debugger.console;

import android.content.Context;
import com.tencent.mm.sdk.platformtools.a3;

/* loaded from: classes6.dex */
public final class m extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ o f73262d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(o oVar) {
        super(0);
        this.f73262d = oVar;
    }

    @Override // di5.a
    public Object invoke() {
        Context context = a3.f181960a;
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        p pVar = new p(context);
        o oVar = this.f73262d;
        pVar.setOnClickListener(new k(oVar));
        pVar.setOnTouchListener(new l(pVar, oVar));
        return pVar;
    }
}
