package com.tencent.mm.plugin.magicbrush.fs;

import com.tencent.mm.plugin.appbrand.appstorage.k1;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes8.dex */
public final class r extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ s f139261d;

    /* renamed from: e */
    public final /* synthetic */ String f139262e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r(s sVar, String str) {
        super(0);
        this.f139261d = sVar;
        this.f139262e = str;
    }

    @Override // di5.a
    public Object invoke() {
        s sVar = this.f139261d;
        ConcurrentHashMap concurrentHashMap = sVar.f139265c;
        String str = this.f139262e;
        a aVar = (a) concurrentHashMap.get(str);
        if (aVar != null) {
            return aVar;
        }
        String[] strArr = {k1.b(str, true), k1.i(str)};
        a aVar2 = null;
        for (int i16 = 0; i16 < 2; i16++) {
            String str2 = strArr[i16];
            if (!kotlin.jvm.internal.o.b(str2, str) && (aVar2 = (a) sVar.f139265c.get(str2)) != null) {
                break;
            }
        }
        return aVar2;
    }
}
