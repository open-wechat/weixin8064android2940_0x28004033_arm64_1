package ug0;

import androidx.lifecycle.c1;
import androidx.lifecycle.f1;
import java.lang.reflect.InvocationTargetException;

/* loaded from: classes6.dex */
public final class e implements f1 {

    /* renamed from: a */
    public final /* synthetic */ o f372750a;

    public e(o oVar) {
        this.f372750a = oVar;
    }

    @Override // androidx.lifecycle.f1
    public c1 a(Class modelClass) throws IllegalAccessException, InstantiationException, IllegalArgumentException, InvocationTargetException {
        kotlin.jvm.internal.o.g(modelClass, "modelClass");
        Object objNewInstance = modelClass.getConstructor(o.class).newInstance(this.f372750a);
        kotlin.jvm.internal.o.f(objNewInstance, "newInstance(...)");
        return (c1) objNewInstance;
    }
}
