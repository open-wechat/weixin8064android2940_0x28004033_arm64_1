package lk3;

import com.tencent.mm.plugin.reflect.factory.BootReflectClassFactory;
import java.lang.reflect.InvocationTargetException;
import kotlin.jvm.internal.o;
import kotlin.jvm.internal.q;

/* loaded from: classes8.dex */
public final class d extends q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public static final d f298581d = new d();

    public d() {
        super(0);
    }

    @Override // di5.a
    public Object invoke() throws IllegalAccessException, InstantiationException, IllegalArgumentException, InvocationTargetException {
        try {
            Object objNewInstance = BootReflectClassFactory.class.getConstructors()[0].newInstance(new Object[0]);
            o.e(objNewInstance, "null cannot be cast to non-null type com.tencent.mm.plugin.reflect.IReflectClassFactory");
            return (c) objNewInstance;
        } catch (Exception unused) {
            return new b();
        }
    }
}
