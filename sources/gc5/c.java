package gc5;

import android.graphics.Point;
import android.graphics.Rect;
import java.nio.ByteBuffer;
import java.util.Objects;

/* loaded from: classes13.dex */
public final class c extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ v f237287d;

    /* renamed from: e */
    public final /* synthetic */ byte[] f237288e;

    /* renamed from: f */
    public final /* synthetic */ Point f237289f;

    /* renamed from: g */
    public final /* synthetic */ int f237290g;

    /* renamed from: h */
    public final /* synthetic */ int f237291h;

    /* renamed from: i */
    public final /* synthetic */ Rect f237292i;

    /* renamed from: m */
    public final /* synthetic */ Rect f237293m;

    /* renamed from: n */
    public final /* synthetic */ long f237294n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(v vVar, byte[] bArr, Point point, int i16, int i17, Rect rect, Rect rect2, long j16) {
        super(0);
        this.f237287d = vVar;
        this.f237288e = bArr;
        this.f237289f = point;
        this.f237290g = i16;
        this.f237291h = i17;
        this.f237292i = rect;
        this.f237293m = rect2;
        this.f237294n = j16;
    }

    @Override // di5.a
    public Object invoke() {
        com.tencent.wechat.aff.iam_scan.f0 f0Var;
        int i16 = this.f237290g;
        int i17 = this.f237291h;
        v vVar = this.f237287d;
        vVar.getClass();
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (vVar.f237446g == 0 && (f0Var = vVar.f237443d) != null) {
            vVar.f237446g = jCurrentTimeMillis - f0Var.f202823g;
        }
        Point point = this.f237289f;
        Objects.toString(point);
        Objects.toString(this.f237292i);
        Rect rect = this.f237293m;
        Objects.toString(rect);
        byte[] bArr = this.f237288e;
        ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(bArr.length);
        byteBufferAllocateDirect.put(bArr);
        long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
        long j16 = vVar.f237451l + 1;
        vVar.f237451l = j16;
        vVar.f237450k.put(Long.valueOf(j16), byteBufferAllocateDirect);
        com.tencent.wechat.aff.iam_scan.n nVar = new com.tencent.wechat.aff.iam_scan.n();
        nVar.f202884d = j16;
        nVar.f202885e = bArr.length;
        nVar.f202886f = point.x;
        nVar.f202887g = point.y;
        nVar.f202888h = i16;
        nVar.f202889i = i17;
        com.tencent.wechat.aff.iam_scan.a0 a0Var = new com.tencent.wechat.aff.iam_scan.a0();
        a0Var.f202777d = rect.top;
        a0Var.f202778e = rect.left;
        a0Var.f202779f = rect.width();
        a0Var.f202780g = rect.height();
        nVar.f202890m = a0Var;
        nVar.f202891n = this.f237294n;
        nVar.f202892o = jCurrentTimeMillis2;
        nVar.f202893p = jCurrentTimeMillis;
        nVar.f202894q = vVar.f237446g;
        com.tencent.wechat.aff.iam_scan.w.f202924b.a(byteBufferAllocateDirect, nVar, new g(jCurrentTimeMillis, vVar, bArr, point, i16, i17, byteBufferAllocateDirect, j16));
        return oh5.f0.f319900a;
    }
}
