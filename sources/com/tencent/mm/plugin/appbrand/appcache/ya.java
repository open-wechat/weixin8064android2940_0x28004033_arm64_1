package com.tencent.mm.plugin.appbrand.appcache;

import java.util.Map;
import java.util.Set;

/* loaded from: classes8.dex */
public final class ya extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ jb f71677d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ya(jb jbVar) {
        super(0);
        this.f71677d = jbVar;
    }

    @Override // di5.a
    public Object invoke() {
        jb jbVar = this.f71677d;
        Set<Map.Entry> setEntrySet = jbVar.f71227e.entrySet();
        kotlin.jvm.internal.o.f(setEntrySet, "<get-entries>(...)");
        for (Map.Entry entry : setEntrySet) {
            kotlin.jvm.internal.o.d(entry);
            ((h8) entry.getValue()).close();
        }
        jbVar.f71227e.clear();
        jbVar.f71228f.clear();
        return oh5.f0.f319900a;
    }
}
