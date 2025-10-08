package r33;

import java.lang.reflect.InvocationTargetException;
import kotlin.jvm.internal.o;
import l23.b0;

/* loaded from: classes6.dex */
public abstract class c extends b0 {

    /* renamed from: e, reason: collision with root package name */
    public final String f341774e;

    public c(String authKey) {
        o.g(authKey, "authKey");
        this.f341774e = authKey;
    }

    @Override // l23.b0
    public b0 q() throws IllegalAccessException, InstantiationException, IllegalArgumentException, InvocationTargetException {
        Object objNewInstance = getClass().getConstructor(String.class).newInstance(this.f341774e);
        o.f(objNewInstance, "newInstance(...)");
        return (b0) objNewInstance;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0031  */
    @Override // l23.b0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void s(l23.a0 r9) {
        /*
            Method dump skipped, instructions count: 292
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: r33.c.s(l23.a0):void");
    }

    public abstract int t();
}
