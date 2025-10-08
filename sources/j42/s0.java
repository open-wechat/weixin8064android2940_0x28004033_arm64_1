package j42;

import com.tencent.mm.plugin.finder.storage.a20;
import wq4.dt5;

/* loaded from: classes2.dex */
public abstract class s0 {
    public static final String a(dt5 dt5Var) {
        boolean z16;
        boolean z17;
        kotlin.jvm.internal.o.g(dt5Var, "<this>");
        if (((Boolean) a20.f118939a.G().p()).booleanValue()) {
            z16 = true;
        } else {
            String str = com.tencent.mm.sdk.platformtools.z.f182616a;
            z16 = false;
        }
        if (z16 || vs4.c.a()) {
            z17 = true;
        } else {
            String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
            z17 = false;
        }
        if (z17) {
            return dt5Var.f397624d + ',' + dt5Var.f397625e + ',' + dt5Var.f397627g + ',' + dt5Var.f397626f;
        }
        StringBuilder sb6 = new StringBuilder();
        sb6.append(dt5Var.f397624d);
        sb6.append(',');
        sb6.append(dt5Var.f397625e);
        sb6.append(',');
        sb6.append(dt5Var.f397627g);
        sb6.append(",iconUrl is null:");
        sb6.append(dt5Var.f397626f == null);
        return sb6.toString();
    }

    /* JADX WARN: Removed duplicated region for block: B:120:0x010c  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x0131  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.String b(wq4.kr2 r7, int r8) {
        /*
            Method dump skipped, instructions count: 375
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: j42.s0.b(wq4.kr2, int):java.lang.String");
    }
}
