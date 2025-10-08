package d72;

import androidx.lifecycle.c1;
import androidx.lifecycle.h1;
import com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController;
import com.tencent.mm.plugin.finder.live.controller.base.LiveRoomControllerStore;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;

/* loaded from: classes9.dex */
public final class z extends h1 {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ d05.f f208555b;

    public z(d05.f fVar) {
        this.f208555b = fVar;
    }

    @Override // androidx.lifecycle.h1, androidx.lifecycle.f1
    public c1 a(Class modelClass) throws NoSuchMethodException, SecurityException {
        kotlin.jvm.internal.o.g(modelClass, "modelClass");
        if (!LiveRoomController.class.isAssignableFrom(modelClass)) {
            c1 c1VarA = super.a(modelClass);
            kotlin.jvm.internal.o.f(c1VarA, "create(...)");
            return c1VarA;
        }
        try {
            Constructor constructor = modelClass.getConstructor(LiveRoomControllerStore.class);
            d05.f fVar = this.f208555b;
            kotlin.jvm.internal.o.e(fVar, "null cannot be cast to non-null type com.tencent.mm.plugin.finder.live.controller.base.LiveRoomControllerStore");
            c1 c1Var = (c1) constructor.newInstance(fVar);
            kotlin.jvm.internal.o.d(c1Var);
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
