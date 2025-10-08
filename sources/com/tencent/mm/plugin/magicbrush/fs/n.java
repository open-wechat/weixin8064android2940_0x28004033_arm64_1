package com.tencent.mm.plugin.magicbrush.fs;

import com.tencent.mm.plugin.appbrand.appcache.h8;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import wk5.i0;

/* loaded from: classes8.dex */
public final class n extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ s f139255d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f139256e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(s sVar, String str) {
        super(0);
        this.f139255d = sVar;
        this.f139256e = str;
    }

    @Override // di5.a
    public Object invoke() {
        s sVar = this.f139255d;
        ConcurrentHashMap concurrentHashMap = sVar.f139265c;
        String str = this.f139256e;
        a aVar = (a) concurrentHashMap.get(str);
        h8 h8Var = aVar != null ? aVar.f139214a : null;
        if (h8Var != null) {
            return h8Var;
        }
        for (Map.Entry entry : sVar.f139265c.entrySet()) {
            String str2 = (String) entry.getKey();
            a aVar2 = (a) entry.getValue();
            if (i0.x(str2, str, false, 2, null)) {
                return aVar2.f139214a;
            }
        }
        return null;
    }
}
