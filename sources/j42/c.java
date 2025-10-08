package j42;

import com.tencent.mm.plugin.finder.storage.a20;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes.dex */
public abstract class c {
    public static final void a(Exception exc, String extraMsg) {
        boolean z16;
        kotlin.jvm.internal.o.g(exc, "<this>");
        kotlin.jvm.internal.o.g(extraMsg, "extraMsg");
        boolean z17 = true;
        if (((Boolean) a20.f118939a.G().p()).booleanValue()) {
            z16 = true;
        } else {
            String str = com.tencent.mm.sdk.platformtools.z.f182616a;
            z16 = false;
        }
        if (!z16 && !vs4.c.a()) {
            String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
            z17 = false;
        }
        if (z17) {
            throw exc;
        }
        StringBuilder sb6 = new StringBuilder();
        sb6.append(extraMsg);
        sb6.append(' ');
        sb6.append(exc.getMessage());
        sb6.append(' ');
        Throwable cause = exc.getCause();
        sb6.append(cause != null ? cause.getMessage() : null);
        m2.o("FinderExt", sb6.toString(), new Object[0]);
        m2.n("FinderExt", exc, "", new Object[0]);
    }
}
