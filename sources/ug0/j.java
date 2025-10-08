package ug0;

import androidx.lifecycle.c1;
import androidx.lifecycle.f1;
import java.lang.reflect.InvocationTargetException;

/* loaded from: classes4.dex */
public final class j implements f1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ k f372753a;

    public j(k kVar) {
        this.f372753a = kVar;
    }

    @Override // androidx.lifecycle.f1
    public c1 a(Class modelClass) throws IllegalAccessException, InstantiationException, IllegalArgumentException, InvocationTargetException {
        kotlin.jvm.internal.o.g(modelClass, "modelClass");
        Object objNewInstance = modelClass.getConstructor(jt4.b.class).newInstance(this.f372753a);
        kotlin.jvm.internal.o.f(objNewInstance, "newInstance(...)");
        return (c1) objNewInstance;
    }
}
