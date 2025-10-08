package com.tencent.mm.plugin.magicbrush.fs;

import com.tencent.mm.plugin.appbrand.appcache.h8;
import java.util.Map;
import java.util.Set;
import oh5.f0;

/* loaded from: classes8.dex */
public final class m extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ s f139254d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(s sVar) {
        super(0);
        this.f139254d = sVar;
    }

    @Override // di5.a
    public Object invoke() {
        s sVar = this.f139254d;
        Set<Map.Entry> setEntrySet = sVar.f139264b.entrySet();
        kotlin.jvm.internal.o.f(setEntrySet, "<get-entries>(...)");
        for (Map.Entry entry : setEntrySet) {
            kotlin.jvm.internal.o.d(entry);
            ((h8) entry.getValue()).close();
        }
        sVar.f139264b.clear();
        sVar.f139265c.clear();
        return f0.f319900a;
    }
}
