package hr0;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes6.dex */
public final class d {
    public d(kotlin.jvm.internal.i iVar) {
    }

    public static void a(d dVar, boolean z16, di5.a aVar, int i16, Object obj) {
        String str;
        if ((i16 & 2) != 0) {
            aVar = null;
        }
        dVar.getClass();
        if (z16) {
            return;
        }
        String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
        if (aVar == null || (str = (String) aVar.invoke()) == null) {
            str = "Assertion failed";
        }
        m2.e("MicroMsg.BackgroundPlugin", str, null);
    }
}
