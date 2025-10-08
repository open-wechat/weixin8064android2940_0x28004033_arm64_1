package kk2;

import java.util.logging.Level;
import java.util.logging.Logger;

/* loaded from: classes14.dex */
public final class w extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public static final w f290879d = new w();

    public w() {
        super(0);
    }

    @Override // di5.a
    public Object invoke() {
        String strValueOf;
        int iIndexOf;
        la.b bVar = new la.b();
        la.p pVar = la.p.f296953d;
        la.p pVar2 = bVar.f296932a;
        int i16 = 0;
        if (pVar2 == null) {
            bVar.f296932a = pVar;
            la.w wVar = la.z.f296963p;
            return new la.z(bVar, la.q.f296955a);
        }
        Object[] objArr = {pVar2};
        Object obj = objArr[0];
        try {
            strValueOf = String.valueOf(obj);
        } catch (Exception e16) {
            String str = obj.getClass().getName() + '@' + Integer.toHexString(System.identityHashCode(obj));
            Logger.getLogger("com.google.common.base.Strings").log(Level.WARNING, "Exception during lenientFormat for " + str, (Throwable) e16);
            strValueOf = "<" + str + " threw " + e16.getClass().getName() + ">";
        }
        objArr[0] = strValueOf;
        StringBuilder sb6 = new StringBuilder(52);
        int i17 = 0;
        while (i16 < 1 && (iIndexOf = "Value strength was already set to %s".indexOf("%s", i17)) != -1) {
            sb6.append((CharSequence) "Value strength was already set to %s", i17, iIndexOf);
            sb6.append(objArr[i16]);
            i17 = iIndexOf + 2;
            i16++;
        }
        sb6.append((CharSequence) "Value strength was already set to %s", i17, 36);
        if (i16 < 1) {
            sb6.append(" [");
            sb6.append(objArr[i16]);
            for (int i18 = i16 + 1; i18 < 1; i18++) {
                sb6.append(", ");
                sb6.append(objArr[i18]);
            }
            sb6.append(']');
        }
        throw new IllegalStateException(sb6.toString());
    }
}
