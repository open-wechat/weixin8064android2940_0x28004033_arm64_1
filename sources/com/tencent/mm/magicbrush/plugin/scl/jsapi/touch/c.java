package com.tencent.mm.magicbrush.plugin.scl.jsapi.touch;

import com.tencent.mm.ipcinvoker.r;
import di5.p;
import kotlin.jvm.internal.q;
import oh5.f0;

/* loaded from: classes3.dex */
public final class c extends q implements p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ r f64664d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(r rVar) {
        super(2);
        this.f64664d = rVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        long jLongValue = ((Number) obj).longValue();
        String str = (String) obj2;
        r rVar = this.f64664d;
        if (rVar != null) {
            rVar.a(new MBJsApiSetGestureRects$IPCCallback(jLongValue, str));
        }
        return f0.f319900a;
    }
}
