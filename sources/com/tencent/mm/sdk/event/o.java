package com.tencent.mm.sdk.event;

import androidx.lifecycle.c1;
import androidx.lifecycle.f1;

/* loaded from: classes4.dex */
public final class o implements f1 {
    @Override // androidx.lifecycle.f1
    public c1 a(Class eventClass) throws IllegalAccessException, InstantiationException {
        kotlin.jvm.internal.o.g(eventClass, "eventClass");
        Object objNewInstance = eventClass.newInstance();
        kotlin.jvm.internal.o.f(objNewInstance, "newInstance(...)");
        return (c1) objNewInstance;
    }
}
