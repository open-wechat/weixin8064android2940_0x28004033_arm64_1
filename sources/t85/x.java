package t85;

import bv4.n0;
import com.tencent.mm.plugin.voip.model.t1;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import i90.p0;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import oh5.f0;
import wk5.i0;

/* loaded from: classes13.dex */
public final class x extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ y f362422d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f362423e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ boolean f362424f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f362425g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f362426h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ b f362427i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x(y yVar, int i16, boolean z16, int i17, int i18, b bVar, Continuation continuation) {
        super(2, continuation);
        this.f362422d = yVar;
        this.f362423e = i16;
        this.f362424f = z16;
        this.f362425g = i17;
        this.f362426h = i18;
        this.f362427i = bVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new x(this.f362422d, this.f362423e, this.f362424f, this.f362425g, this.f362426h, this.f362427i, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) throws IllegalStateException {
        x xVar = (x) create((x0) obj, (Continuation) obj2);
        f0 f0Var = f0.f319900a;
        xVar.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) throws IllegalStateException {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        int i16 = this.f362423e;
        long j16 = i16;
        y yVar = this.f362422d;
        yVar.getClass();
        m2.j("MicroMsg.AudioPlayerImpl", "putModelMd5() called with: sampleRate = " + j16, null);
        StringBuilder sb6 = new StringBuilder();
        t1 t1Var = t1.f166754a;
        t1Var.c(sb6, 112, j16 <= 16000 ? 3 : 4);
        if (sb6.length() > 0) {
            String string = sb6.toString();
            kotlin.jvm.internal.o.f(string, "toString(...)");
            byte[] bArrK = i0.k(string);
            com.tencent.mm.plugin.voipmp.platform.f0 f0Var = com.tencent.mm.plugin.voipmp.platform.f0.f167272b;
            ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(bArrK.length);
            byteBufferAllocateDirect.put(bArrK);
            f0Var.C(951, byteBufferAllocateDirect, bArrK.length);
        }
        StringBuilder sb7 = new StringBuilder();
        t1Var.c(sb7, 112, 13);
        if (sb7.length() > 0) {
            String string2 = sb7.toString();
            kotlin.jvm.internal.o.f(string2, "toString(...)");
            byte[] bArrK2 = i0.k(string2);
            com.tencent.mm.plugin.voipmp.platform.f0 f0Var2 = com.tencent.mm.plugin.voipmp.platform.f0.f167272b;
            ByteBuffer byteBufferAllocateDirect2 = ByteBuffer.allocateDirect(bArrK2.length);
            byteBufferAllocateDirect2.put(bArrK2);
            f0Var2.C(970, byteBufferAllocateDirect2, bArrK2.length);
        }
        if (j16 <= 16000) {
            StringBuilder sb8 = new StringBuilder();
            t1Var.c(sb8, 112, 7);
            if (sb8.length() > 0) {
                String string3 = sb8.toString();
                kotlin.jvm.internal.o.f(string3, "toString(...)");
                byte[] bArrK3 = i0.k(string3);
                com.tencent.mm.plugin.voipmp.platform.f0 f0Var3 = com.tencent.mm.plugin.voipmp.platform.f0.f167272b;
                ByteBuffer byteBufferAllocateDirect3 = ByteBuffer.allocateDirect(bArrK3.length);
                byteBufferAllocateDirect3.put(bArrK3);
                f0Var3.C(952, byteBufferAllocateDirect3, bArrK3.length);
            }
        }
        yVar.getClass();
        boolean zCa = ((up3.t) ((p0) n0.c(p0.class))).Ca();
        int iFa = ((up3.t) ((p0) n0.c(p0.class))).fa();
        int iGa = ((up3.t) ((p0) n0.c(p0.class))).ga();
        m2.j("MicroMsg.AudioPlayerImpl", "WaveHAid, flag:%s, type:%s, device:%s", Boolean.valueOf(zCa), Integer.valueOf(iFa), Integer.valueOf(iGa));
        if (zCa) {
            byte[] bArr = {(byte) (iFa & 255), (byte) ((iFa >> 8) & 255), (byte) ((iFa >> 16) & 255), (byte) ((iFa >> 24) & 255), (byte) (iGa & 255), (byte) ((iGa >> 8) & 255), (byte) ((iGa >> 16) & 255), (byte) ((iGa >> 24) & 255)};
            ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr);
            com.tencent.mm.plugin.voipmp.platform.f0.f167272b.C(com.tencent.mm.plugin.appbrand.jsapi.bio.face.h.CTRL_INDEX, ByteBuffer.allocateDirect(8).order(ByteOrder.LITTLE_ENDIAN).put(bArr), 8);
            m2.j("MicroMsg.AudioPlayerImpl", "WaveHAid, params:%d,%d,%d,%d,%d,%d,%d,%d, size:%d, buffer:%d,%d", Byte.valueOf(bArr[0]), Byte.valueOf(bArr[1]), Byte.valueOf(bArr[2]), Byte.valueOf(bArr[3]), Byte.valueOf(bArr[4]), Byte.valueOf(bArr[5]), Byte.valueOf(bArr[6]), Byte.valueOf(bArr[7]), 8, Byte.valueOf(byteBufferWrap.get()), Byte.valueOf(byteBufferWrap.get()));
        }
        StringBuilder sb9 = new StringBuilder("startPlay() called with: speakerOn = ");
        boolean z16 = this.f362424f;
        sb9.append(z16);
        sb9.append(", sampleRate = ");
        sb9.append(i16);
        sb9.append(", channels = ");
        int i17 = this.f362425g;
        sb9.append(i17);
        sb9.append(", frameDuration = ");
        int i18 = this.f362426h;
        sb9.append(i18);
        sb9.append(", audioDataGetter = ");
        b bVar = this.f362427i;
        sb9.append(bVar);
        m2.j("MicroMsg.AudioPlayerImpl", sb9.toString(), null);
        com.tencent.mm.plugin.voip.model.e eVar = new com.tencent.mm.plugin.voip.model.e();
        eVar.c(i16, i17, i18, 0);
        eVar.b(a3.f181960a, z16);
        eVar.f166373q = new w(yVar, bVar);
        yVar.f362428a = eVar;
        eVar.S = yVar.f362430c;
        eVar.d();
        return f0.f319900a;
    }
}
