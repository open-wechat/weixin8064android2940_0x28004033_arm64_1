package hy2;

import java.io.IOException;
import java.lang.reflect.InvocationTargetException;

/* loaded from: classes6.dex */
public class x extends ly2.a {

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ r f265689h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x(r rVar, String str, String str2, String str3, boolean z16) {
        super(str, str2, str3, z16);
        this.f265689h = rVar;
    }

    @Override // de5.e
    public void a(Object obj) throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
        r rVar = this.f265689h;
        ly2.a aVar = rVar.f265670d;
        String str = aVar.f301307d;
        if (aVar.f301310g) {
            q.b(1);
        } else {
            q.c(1);
            cb0.m mVar = (cb0.m) bv4.n0.c(cb0.m.class);
            String str2 = rVar.f265670d.f301308e;
            ((bb0.n) mVar).getClass();
            if (str2 != null) {
                ((rd5.t0) rd5.t0.f344539d).g(new bb0.m(str2, ""));
            }
            rVar.b(rVar.f265670d.f301308e);
        }
        rVar.f265670d = null;
    }

    @Override // de5.e
    public /* bridge */ /* synthetic */ void b(Object obj) {
    }
}
