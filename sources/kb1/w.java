package kb1;

import java.util.List;

/* loaded from: classes8.dex */
public abstract class w {

    /* renamed from: a, reason: collision with root package name */
    public static final v f288093a = new v();

    public static final z a(com.tencent.mm.plugin.appbrand.y component, y listener, List list) {
        z zVarL8;
        kotlin.jvm.internal.o.g(component, "component");
        kotlin.jvm.internal.o.g(listener, "listener");
        x xVar = (x) component.B(x.class);
        return (xVar == null || (zVarL8 = xVar.L8(component, listener, list)) == null) ? f288093a.L8(component, listener, list) : zVarL8;
    }
}
