package gl0;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Map;

/* loaded from: classes10.dex */
public final class x0 {

    /* renamed from: a, reason: collision with root package name */
    public static final x0 f254243a = new x0();

    /* renamed from: b, reason: collision with root package name */
    public static final oh5.g f254244b = oh5.h.a(w0.f254240d);

    public final void a(String stage, di5.l builder) {
        kotlin.jvm.internal.o.g(stage, "stage");
        kotlin.jvm.internal.o.g(builder, "builder");
        if (((Boolean) ((oh5.n) f254244b).getValue()).booleanValue()) {
            u0 u0Var = new u0(null, null, null, 7, null);
            builder.invoke(u0Var);
            ArrayList arrayList = (ArrayList) ph5.n0.T0(u0Var.f254230a);
            arrayList.add(0, stage);
            Throwable th6 = u0Var.f254231b;
            Map map = u0Var.f254232c;
            if (map.isEmpty()) {
                map = null;
            }
            String[] strArr = (String[]) arrayList.toArray(new String[0]);
            zn.a.a(1, "procLifeFunnel", th6, map, (String[]) Arrays.copyOf(strArr, strArr.length));
        }
    }

    public final void b(String stage, String... steps) {
        kotlin.jvm.internal.o.g(stage, "stage");
        kotlin.jvm.internal.o.g(steps, "steps");
        if (((Boolean) ((oh5.n) f254244b).getValue()).booleanValue()) {
            a(stage, new v0(steps));
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0059  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void c(java.lang.String r11, java.lang.String... r12) {
        /*
            Method dump skipped, instructions count: 294
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: gl0.x0.c(java.lang.String, java.lang.String[]):void");
    }
}
