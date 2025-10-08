package ub4;

import android.os.SystemClock;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.nio.ByteBuffer;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes7.dex */
public final class a extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ b f371869d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f371870e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(b bVar, int i16, Continuation continuation) {
        super(2, continuation);
        this.f371869d = bVar;
        this.f371870e = i16;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new a(this.f371869d, this.f371870e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        a aVar = (a) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        aVar.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        fo.c cVar;
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        b bVar = this.f371869d;
        if (!bVar.f371881n) {
            boolean z16 = x8.f182599a;
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            ByteBuffer byteBuffer = bVar.f371878h;
            if (byteBuffer != null) {
                byteBuffer.clear();
            }
            ByteBuffer byteBuffer2 = bVar.f371878h;
            if (byteBuffer2 != null) {
                byteBuffer2.position(0);
            }
            while (!bVar.f371888u && (cVar = bVar.f371876f) != null && cVar.c() >= 0) {
                try {
                    ByteBuffer byteBuffer3 = bVar.f371878h;
                    if (byteBuffer3 != null) {
                        fo.c cVar2 = bVar.f371876f;
                        int iF = cVar2 != null ? cVar2.f(byteBuffer3, bVar.f371880m + 7) : -1;
                        if (iF > 2) {
                            int i16 = iF + 7;
                            v63.a.a(byteBuffer3, bVar.f371880m, i16, bVar.f371885r, bVar.f371886s, bVar.f371887t);
                            bVar.f371880m += i16;
                        }
                        fo.c cVar3 = bVar.f371876f;
                        if (cVar3 != null) {
                            cVar3.a();
                        }
                    }
                } catch (Exception e16) {
                    m2.n("MicroMsg.EditCaptionDataManager", e16, "loadAudioTrackData error:" + e16.getMessage(), new Object[0]);
                }
            }
            m2.j("MicroMsg.EditCaptionDataManager", "[" + bVar.hashCode() + "]load audio track size:" + bVar.f371880m + " cost:" + (SystemClock.elapsedRealtime() - jElapsedRealtime), null);
            bVar.f371881n = true;
        }
        b bVar2 = this.f371869d;
        int i17 = this.f371870e;
        bVar2.getClass();
        boolean z17 = x8.f182599a;
        long jElapsedRealtime2 = SystemClock.elapsedRealtime();
        int i18 = 1;
        int i19 = 0;
        while (true) {
            int i26 = bVar2.f371880m;
            if (i19 >= i26) {
                break;
            }
            int i27 = 167116 + i19;
            if (i27 <= i26) {
                i26 = i27;
            }
            ByteBuffer byteBuffer4 = bVar2.f371878h;
            if (byteBuffer4 != null) {
                byteBuffer4.position(i19);
            }
            int i28 = i26 - i19;
            byte[] bArr = new byte[i28];
            ByteBuffer byteBuffer5 = bVar2.f371878h;
            if (byteBuffer5 != null) {
                byteBuffer5.get(bArr);
            }
            bVar2.a(i17, new com.tencent.mm.protobuf.g(bArr, 0, i28), i18, i19);
            i18++;
            i19 = i26;
        }
        m2.j("MicroMsg.EditCaptionDataManager", "[" + bVar2.hashCode() + "]do net cost:" + (SystemClock.elapsedRealtime() - jElapsedRealtime2), null);
        ByteBuffer byteBuffer6 = bVar2.f371878h;
        if (byteBuffer6 != null) {
            byteBuffer6.clear();
        }
        return oh5.f0.f319900a;
    }
}
