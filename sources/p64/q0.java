package p64;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;
import e64.k2;

/* loaded from: classes7.dex */
public final class q0 {

    /* renamed from: a, reason: collision with root package name */
    public static final q0 f325403a = new q0();

    /* renamed from: b, reason: collision with root package name */
    public static final oh5.g f325404b = oh5.h.a(o0.f325393d);

    public final k2 a() {
        try {
            byte[] bArrJ = ((r4) ((oh5.n) f325404b).getValue()).j("KEY_TEXTSTATUS_RECENT_RANGE");
            k2 k2Var = new k2();
            k2Var.parseFrom(bArrJ);
            return k2Var;
        } catch (Exception unused) {
            m2.o("MicroMsg.TextStatusGroupVisibilityHelper", "readRecentRange failed", new Object[0]);
            return null;
        }
    }
}
