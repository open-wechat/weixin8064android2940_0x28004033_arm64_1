package ug0;

import androidx.lifecycle.c1;
import androidx.lifecycle.f1;

/* loaded from: classes3.dex */
public final class h implements f1 {
    @Override // androidx.lifecycle.f1
    public c1 a(Class modelClass) throws IllegalAccessException, InstantiationException {
        kotlin.jvm.internal.o.g(modelClass, "modelClass");
        Object objNewInstance = modelClass.newInstance();
        kotlin.jvm.internal.o.f(objNewInstance, "newInstance(...)");
        return (c1) objNewInstance;
    }
}
