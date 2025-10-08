package ki3;

import android.graphics.Bitmap;
import android.os.SystemClock;
import java.io.IOException;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class r1 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f290217d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Bitmap f290218e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f290219f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ long f290220g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ b2 f290221h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ di5.l f290222i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r1(Bitmap bitmap, String str, long j16, b2 b2Var, di5.l lVar, Continuation continuation) {
        super(2, continuation);
        this.f290218e = bitmap;
        this.f290219f = str;
        this.f290220g = j16;
        this.f290221h = b2Var;
        this.f290222i = lVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new r1(this.f290218e, this.f290219f, this.f290220g, this.f290221h, this.f290222i, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((r1) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) throws IOException {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f290217d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            StringBuilder sb6 = new StringBuilder("photo width: ");
            Bitmap bitmap = this.f290218e;
            sb6.append(bitmap.getWidth());
            sb6.append("  height:");
            sb6.append(bitmap.getHeight());
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.EditPhotoPluginLayout", sb6.toString(), null);
            Bitmap.CompressFormat compressFormat = Bitmap.CompressFormat.PNG;
            String str = this.f290219f;
            com.tencent.mm.sdk.platformtools.x.z0(bitmap, 100, compressFormat, str, true);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.EditPhotoPluginLayout", "saveBitmapToImage  cost:" + (SystemClock.elapsedRealtime() - this.f290220g) + "  path:" + str, null);
            this.f290221h.f289964s = false;
            kotlinx.coroutines.o0 o0Var = kotlinx.coroutines.p1.f293214a;
            kotlinx.coroutines.f3 f3Var = kotlinx.coroutines.internal.b0.f293133a;
            q1 q1Var = new q1(str, this.f290222i, null);
            this.f290217d = 1;
            if (kotlinx.coroutines.l.g(f3Var, q1Var, this) == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return oh5.f0.f319900a;
    }
}
