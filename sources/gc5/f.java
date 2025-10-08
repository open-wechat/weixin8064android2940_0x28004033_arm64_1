package gc5;

import android.graphics.Point;
import java.nio.ByteBuffer;

/* loaded from: classes13.dex */
public final class f extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f237328d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ com.tencent.wechat.aff.iam_scan.o f237329e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ v f237330f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ byte[] f237331g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ Point f237332h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f237333i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ int f237334m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ boolean f237335n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ long f237336o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(boolean z16, com.tencent.wechat.aff.iam_scan.o oVar, v vVar, byte[] bArr, Point point, int i16, int i17, boolean z17, ByteBuffer byteBuffer, long j16) {
        super(0);
        this.f237328d = z16;
        this.f237329e = oVar;
        this.f237330f = vVar;
        this.f237331g = bArr;
        this.f237332h = point;
        this.f237333i = i16;
        this.f237334m = i17;
        this.f237335n = z17;
        this.f237336o = j16;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0039  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0012  */
    @Override // di5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object invoke() {
        /*
            r15 = this;
            byte[] r0 = r15.f237331g
            gc5.v r1 = r15.f237330f
            boolean r2 = r15.f237328d
            if (r2 == 0) goto L39
            com.tencent.wechat.aff.iam_scan.o r3 = r15.f237329e
            if (r3 == 0) goto L12
            boolean r3 = r3.f202896d
            r4 = 1
            if (r3 != r4) goto L12
            goto L13
        L12:
            r4 = 0
        L13:
            if (r4 == 0) goto L39
            com.tencent.qbar.ScanIdentifyReportInfo r3 = new com.tencent.qbar.ScanIdentifyReportInfo
            android.graphics.Point r7 = r15.f237332h
            int r8 = r15.f237333i
            int r9 = r15.f237334m
            if (r0 == 0) goto L2a
            int r4 = r0.length
            byte[] r0 = java.util.Arrays.copyOf(r0, r4)
            java.lang.String r4 = "copyOf(...)"
            kotlin.jvm.internal.o.f(r0, r4)
            goto L2b
        L2a:
            r0 = 0
        L2b:
            r6 = r0
            r10 = 0
            r11 = 0
            r12 = 0
            r13 = 64
            r14 = 0
            r5 = r3
            r5.<init>(r6, r7, r8, r9, r10, r11, r12, r13, r14)
            r1.f237444e = r3
            goto L43
        L39:
            if (r2 == 0) goto L43
            gc5.e r3 = new gc5.e
            r3.<init>(r1, r0)
            zs4.b.g(r3)
        L43:
            boolean r0 = r15.f237335n
            if (r0 == 0) goto L4b
            r1.getClass()
            goto L50
        L4b:
            if (r2 == 0) goto L50
            r1.getClass()
        L50:
            java.util.HashMap r0 = r1.f237450k
            long r2 = r15.f237336o
            java.lang.Long r2 = java.lang.Long.valueOf(r2)
            r0.remove(r2)
            java.util.HashMap r0 = r1.f237450k
            r0.size()
            oh5.f0 r0 = oh5.f0.f319900a
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: gc5.f.invoke():java.lang.Object");
    }
}
