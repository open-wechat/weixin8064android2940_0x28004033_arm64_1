package w23;

import com.tencent.mm.ipcinvoker.type.IPCString;
import com.tencent.mm.plugin.magicbrush.jsapi.base.RequestType;
import java.lang.reflect.InvocationTargetException;
import kotlin.jvm.internal.o;
import l23.a0;
import l23.b0;

/* loaded from: classes.dex */
public final class b extends b0 {

    /* renamed from: e, reason: collision with root package name */
    public final Class f388638e;

    /* renamed from: f, reason: collision with root package name */
    public String f388639f;

    public b(Class taskClass) {
        o.g(taskClass, "taskClass");
        this.f388638e = taskClass;
    }

    @Override // l23.c0
    public String f() {
        if (this.f388639f == null) {
            a aVar = (a) this.f388638e.getAnnotation(a.class);
            String strName = aVar != null ? aVar.name() : null;
            this.f388639f = strName;
            boolean z16 = false;
            if (strName != null) {
                o.d(strName);
                if (strName.length() > 0) {
                    z16 = true;
                }
            }
            nh5.a.g(null, z16);
        }
        String str = this.f388639f;
        o.d(str);
        return str;
    }

    @Override // l23.b0
    public b0 q() throws IllegalAccessException, InstantiationException, IllegalArgumentException, InvocationTargetException {
        Object objNewInstance = b.class.getConstructor(Class.class).newInstance(this.f388638e);
        o.f(objNewInstance, "newInstance(...)");
        return (b0) objNewInstance;
    }

    @Override // l23.b0
    public void s(a0 data) {
        o.g(data, "data");
        com.tencent.mm.plugin.magicbrush.jsapi.base.d dVar = (com.tencent.mm.plugin.magicbrush.jsapi.base.d) this.f388638e.newInstance();
        RequestType requestType = new RequestType(new IPCString(f()), new IPCString(data.toString()));
        o.d(dVar);
        df0.a.b(requestType, dVar, new com.tencent.mm.plugin.magicbrush.jsapi.base.c(this));
    }
}
