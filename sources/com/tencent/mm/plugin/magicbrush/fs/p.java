package com.tencent.mm.plugin.magicbrush.fs;

import java.util.LinkedList;
import java.util.Map;

/* loaded from: classes8.dex */
public final class p extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ s f139258d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p(s sVar) {
        super(0);
        this.f139258d = sVar;
    }

    @Override // di5.a
    public Object invoke() {
        LinkedList linkedList = new LinkedList();
        for (Map.Entry entry : this.f139258d.f139265c.entrySet()) {
            String str = (String) entry.getKey();
            if (((a) entry.getValue()).f139216c != null) {
                linkedList.add(str);
            }
        }
        return linkedList;
    }
}
