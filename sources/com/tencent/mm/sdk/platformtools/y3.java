package com.tencent.mm.sdk.platformtools;

/* loaded from: classes6.dex */
public class y3 extends o {

    /* renamed from: f */
    public final r4 f182610f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y3(r4 slotRecorder, long j16) {
        super(j16, 0, 2, null);
        kotlin.jvm.internal.o.g(slotRecorder, "slotRecorder");
        this.f182610f = slotRecorder;
    }

    public static /* synthetic */ int p(y3 y3Var, String str, int i16, int i17, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: decodeInt");
        }
        if ((i17 & 2) != 0) {
            i16 = 0;
        }
        return y3Var.o(str, i16);
    }

    public static /* synthetic */ long r(y3 y3Var, String str, long j16, int i16, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: decodeLong");
        }
        if ((i16 & 2) != 0) {
            j16 = 0;
        }
        return y3Var.q(str, j16);
    }

    public static /* synthetic */ String t(y3 y3Var, String str, String str2, int i16, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: decodeString");
        }
        if ((i16 & 2) != 0) {
            str2 = "";
        }
        return y3Var.s(str, str2);
    }

    @Override // com.tencent.mm.sdk.platformtools.o
    public void b(long j16, Object obj) {
        r4 slot = (r4) obj;
        kotlin.jvm.internal.o.g(slot, "slot");
        if (slot.g() > 0) {
            slot.clear();
        }
    }

    @Override // com.tencent.mm.sdk.platformtools.o
    public boolean c(Object obj, String key) {
        r4 slot = (r4) obj;
        kotlin.jvm.internal.o.g(slot, "slot");
        kotlin.jvm.internal.o.g(key, "key");
        return slot.f(key);
    }

    @Override // com.tencent.mm.sdk.platformtools.o
    public Object g(String slotKey, long j16) {
        kotlin.jvm.internal.o.g(slotKey, "slotKey");
        return r4.I(slotKey, 2, null);
    }

    @Override // com.tencent.mm.sdk.platformtools.o
    public void j(String slotKey, long j16) {
        kotlin.jvm.internal.o.g(slotKey, "slotKey");
        this.f182610f.putLong(slotKey, j16);
    }

    @Override // com.tencent.mm.sdk.platformtools.o
    public boolean l(String slotKey, long j16) {
        kotlin.jvm.internal.o.g(slotKey, "slotKey");
        return this.f182610f.getLong(slotKey, 0L) == j16;
    }

    public final boolean m(String key) {
        kotlin.jvm.internal.o.g(key, "key");
        r4 r4Var = (r4) d(key);
        if (r4Var != null) {
            return r4Var.f(key);
        }
        return false;
    }

    public final boolean n(String key, boolean z16) {
        kotlin.jvm.internal.o.g(key, "key");
        r4 r4Var = (r4) d(key);
        return r4Var != null ? r4Var.i(key, z16) : z16;
    }

    public final int o(String key, int i16) {
        kotlin.jvm.internal.o.g(key, "key");
        r4 r4Var = (r4) d(key);
        return r4Var != null ? r4Var.n(key, i16) : i16;
    }

    public final long q(String key, long j16) {
        kotlin.jvm.internal.o.g(key, "key");
        r4 r4Var = (r4) d(key);
        return r4Var != null ? r4Var.o(key) : j16;
    }

    public final String s(String key, String str) {
        String strT;
        kotlin.jvm.internal.o.g(key, "key");
        r4 r4Var = (r4) d(key);
        return (r4Var == null || (strT = r4Var.t(key, str)) == null) ? str : strT;
    }
}
