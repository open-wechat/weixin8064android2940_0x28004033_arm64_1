package xb3;

import kotlin.jvm.internal.i;
import kotlin.jvm.internal.o;

/* loaded from: classes7.dex */
public final class h {

    /* renamed from: a, reason: collision with root package name */
    public final com.tencent.mm.protobuf.f f422219a;

    /* renamed from: b, reason: collision with root package name */
    public final int f422220b;

    /* renamed from: c, reason: collision with root package name */
    public final String f422221c;

    public h(com.tencent.mm.protobuf.f fVar, int i16, String errMsg, int i17, i iVar) {
        fVar = (i17 & 1) != 0 ? null : fVar;
        i16 = (i17 & 2) != 0 ? 0 : i16;
        errMsg = (i17 & 4) != 0 ? "" : errMsg;
        o.g(errMsg, "errMsg");
        this.f422219a = fVar;
        this.f422220b = i16;
        this.f422221c = errMsg;
    }
}
