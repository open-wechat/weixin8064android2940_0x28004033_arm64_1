package ns0;

import com.tencent.mm.sdk.platformtools.r4;

/* loaded from: classes10.dex */
public final class u {

    /* renamed from: a, reason: collision with root package name */
    public static final u f313994a = new u();

    public final r4 a() {
        r4 r4VarH = r4.H("maas_sdk");
        kotlin.jvm.internal.o.f(r4VarH, "getMMKV(...)");
        return r4VarH;
    }

    public final String b() {
        String string = a().getString("KEY_SDK_SHA1", "");
        return string == null ? "" : string;
    }

    public final boolean c() {
        return a().getLong("KEY_SDK_UPDATE_TIME", 0L) < a().getLong("KEY_RES_UPDATE_TIME", 0L);
    }
}
