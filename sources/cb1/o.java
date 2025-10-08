package cb1;

/* loaded from: classes8.dex */
public final class o implements rd1.i0 {

    /* renamed from: d, reason: collision with root package name */
    public final byte[] f21634d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ v f21635e;

    public o(v vVar) {
        this.f21635e = vVar;
        int iD = ((ph5.b) n.f21629a).d();
        byte[] bArr = new byte[iD];
        for (int i16 = 0; i16 < iD; i16++) {
            bArr[i16] = 0;
        }
        this.f21634d = bArr;
    }

    @Override // rd1.i0
    public boolean e(boolean z16, rd1.h0 reason) {
        kotlin.jvm.internal.o.g(reason, "reason");
        this.f21634d[reason.ordinal()] = !z16 ? 1 : 0;
        byte[] bArr = this.f21634d;
        kotlin.jvm.internal.o.g(bArr, "<this>");
        int i16 = 0;
        for (byte b16 : bArr) {
            i16 += b16;
        }
        boolean z17 = i16 >= 1;
        StringBuilder sb6 = new StringBuilder("calculateCapsuleVisibility(appId:");
        sb6.append(this.f21635e.f21683a.f70470m);
        sb6.append(", expected:");
        sb6.append(z16);
        sb6.append(", reason:");
        sb6.append(reason);
        sb6.append(") result:");
        boolean z18 = !z17;
        sb6.append(z18);
        com.tencent.mm.sdk.platformtools.m2.j("AppBrandCapsuleBarManager", sb6.toString(), null);
        return z18;
    }
}
