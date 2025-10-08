package j00;

import com.tencent.mm.plugin.finder.storage.a20;
import com.tencent.mm.sdk.platformtools.c4;
import com.tencent.mm.sdk.platformtools.z;

/* loaded from: classes3.dex */
public final class o {

    /* renamed from: a */
    public static final o f275256a = new o();

    public final boolean a() {
        boolean z16;
        if (((Boolean) a20.f118939a.G().p()).booleanValue()) {
            z16 = true;
        } else {
            String str = z.f182616a;
            z16 = false;
        }
        if (z16 || vs4.c.a()) {
            return true;
        }
        String str2 = z.f182616a;
        return false;
    }

    public final String b() {
        if (!a()) {
            return "";
        }
        String strB = c4.b(true);
        kotlin.jvm.internal.o.f(strB, "toString(...)");
        return strB;
    }
}
