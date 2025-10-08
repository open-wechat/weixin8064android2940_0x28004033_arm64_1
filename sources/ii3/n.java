package ii3;

import android.graphics.Bitmap;
import com.tencent.maas.instamovie.base.MJError;
import com.tencent.maas.model.time.MJTime;
import com.tencent.maas.utils.MJVideoClassifier;
import com.tencent.mm.sdk.platformtools.m2;
import java.nio.ByteBuffer;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.q2;

/* loaded from: classes6.dex */
public final class n extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f270382d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ q f270383e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Bitmap f270384f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f270385g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f270386h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ long f270387i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(q qVar, Bitmap bitmap, int i16, int i17, long j16, Continuation continuation) {
        super(2, continuation);
        this.f270383e = qVar;
        this.f270384f = bitmap;
        this.f270385g = i16;
        this.f270386h = i17;
        this.f270387i = j16;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new n(this.f270383e, this.f270384f, this.f270385g, this.f270386h, this.f270387i, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((n) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        MJError.MaasEC maasEC;
        Bitmap bitmap = this.f270384f;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f270382d;
        q qVar = this.f270383e;
        boolean z16 = true;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            m2.j("MicroMsg.AudioMaasClassifier", "feedVideoFrame " + Thread.currentThread().getName(), null);
            this.f270382d = 1;
            obj = qVar.f(this);
            if (obj == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        oh5.f0 f0Var = oh5.f0.f319900a;
        if (!zBooleanValue) {
            m2.e("MicroMsg.AudioMaasClassifier", "feedVideoFrame but init is error", null);
            return f0Var;
        }
        q2 q2Var = qVar.f270402e;
        if (!(q2Var != null && ((kotlinx.coroutines.a) q2Var).a()) && qVar.f270398a != null) {
            z16 = false;
        }
        if (z16) {
            m2.e("MicroMsg.AudioMaasClassifier", "feedVideoFrame but is release", null);
            return f0Var;
        }
        try {
            ByteBuffer byteBufferAllocate = ByteBuffer.allocate(bitmap.getByteCount());
            bitmap.copyPixelsToBuffer(byteBufferAllocate);
            byte[] bArrArray = byteBufferAllocate.array();
            int length = bArrArray.length / 4;
            int i17 = length * 3;
            byte[] bArr = new byte[i17];
            ph5.x0 it = ji5.p.l(0, length).iterator();
            while (((ji5.j) it).f280347f) {
                int iB = it.b();
                int i18 = iB * 3;
                int i19 = iB * 4;
                bArr[i18] = bArrArray[i19];
                bArr[i18 + 1] = bArrArray[i19 + 1];
                bArr[i18 + 2] = bArrArray[i19 + 2];
            }
            ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(i17);
            byteBufferAllocateDirect.put(bArr);
            MJVideoClassifier mJVideoClassifier = qVar.f270398a;
            MJError mJErrorC = mJVideoClassifier != null ? mJVideoClassifier.c(byteBufferAllocateDirect, this.f270385g, this.f270386h, MJTime.fromMilliseconds(this.f270387i)) : null;
            StringBuilder sb6 = new StringBuilder();
            sb6.append("feedVideoFrame >> ");
            sb6.append((mJErrorC == null || (maasEC = mJErrorC.f29625ec) == null) ? null : new Integer(maasEC.getErrorCode()));
            m2.j("MicroMsg.AudioMaasClassifier", sb6.toString(), null);
        } catch (Exception e16) {
            m2.e("MicroMsg.AudioMaasClassifier", "feedVideoFrame error " + e16.getMessage(), null);
        }
        return f0Var;
    }
}
