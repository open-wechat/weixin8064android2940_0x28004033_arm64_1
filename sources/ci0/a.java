package ci0;

import bv4.n0;
import com.tencent.mm.sdk.platformtools.m2;
import iw1.e0;
import kotlin.jvm.internal.o;
import oy1.e;

/* loaded from: classes.dex */
public final class a {

    /* renamed from: a */
    public static final a f23895a = new a();

    /* renamed from: b */
    public static Boolean f23896b;

    public final synchronized boolean a() {
        if (f23896b == null) {
            String strIa = ((e) ((e0) n0.c(e0.class))).Ia("android_live_rci", "");
            f23896b = Boolean.FALSE;
            if (o.b(strIa, "1")) {
                f23896b = Boolean.TRUE;
            }
            m2.j("RciExpt", "liveUseRci=" + f23896b, null);
        }
        return o.b(f23896b, Boolean.TRUE);
    }
}
