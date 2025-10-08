package com.tencent.mm.plugin.appbrand.appcache;

import java.util.LinkedList;
import java.util.Map;

/* loaded from: classes8.dex */
public final class fb extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ jb f71153d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fb(jb jbVar) {
        super(0);
        this.f71153d = jbVar;
    }

    @Override // di5.a
    public Object invoke() {
        LinkedList linkedList = new LinkedList();
        for (Map.Entry entry : this.f71153d.f71228f.entrySet()) {
            String str = (String) entry.getKey();
            if (((x3) entry.getValue()).f71641f != null) {
                linkedList.add(str);
            }
        }
        return linkedList;
    }
}
