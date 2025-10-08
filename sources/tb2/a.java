package tb2;

import androidx.lifecycle.c1;
import androidx.lifecycle.h1;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import kotlin.jvm.internal.o;

/* loaded from: classes9.dex */
public final class a extends h1 {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ d05.f f362998b;

    public a(d05.f fVar) {
        this.f362998b = fVar;
    }

    @Override // androidx.lifecycle.h1, androidx.lifecycle.f1
    public c1 a(Class modelClass) throws NoSuchMethodException, SecurityException {
        o.g(modelClass, "modelClass");
        if (!zd2.e.class.isAssignableFrom(modelClass)) {
            c1 c1VarA = super.a(modelClass);
            o.f(c1VarA, "create(...)");
            return c1VarA;
        }
        try {
            Constructor constructor = modelClass.getConstructor(e.class);
            d05.f fVar = this.f362998b;
            o.e(fVar, "null cannot be cast to non-null type com.tencent.mm.plugin.finder.live.model.context.LiveBuContext");
            c1 c1Var = (c1) constructor.newInstance(fVar);
            o.d(c1Var);
            return c1Var;
        } catch (IllegalAccessException e16) {
            throw new RuntimeException("Cannot create an instance of " + modelClass, e16);
        } catch (InstantiationException e17) {
            throw new RuntimeException("Cannot create an instance of " + modelClass, e17);
        } catch (NoSuchMethodException e18) {
            throw new RuntimeException("Cannot create an instance of " + modelClass, e18);
        } catch (InvocationTargetException e19) {
            throw new RuntimeException("Cannot create an instance of " + modelClass, e19);
        }
    }
}
