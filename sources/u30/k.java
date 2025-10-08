package u30;

import com.tencent.mm.sdk.platformtools.m2;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import oh5.f0;

/* loaded from: classes7.dex */
public final class k extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f369229d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ s f369230e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ h30.h f369231f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f369232g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(s sVar, h30.h hVar, String str, Continuation continuation) {
        super(2, continuation);
        this.f369230e = sVar;
        this.f369231f = hVar;
        this.f369232g = str;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new k(this.f369230e, this.f369231f, this.f369232g, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((k) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) throws Throwable {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f369229d;
        String str = this.f369232g;
        s sVar = this.f369230e;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            h30.h hVar = this.f369231f;
            sVar.Ta(hVar);
            boolean zBooleanValue = ((Boolean) ((oh5.n) sVar.f369259m).getValue()).booleanValue();
            this.f369229d = 1;
            if (sVar.cb(hVar, zBooleanValue, this) == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                if (i16 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                m2.j("MicroMsg.ImgUpload.SendImgPreFeatureService", "outFlow " + str, null);
                return f0.f319900a;
            }
            ResultKt.throwOnFailure(obj);
        }
        us4.h hVar2 = (us4.h) ((oh5.n) sVar.f369255f).getValue();
        this.f369229d = 2;
        if (hVar2.d(str, this) == aVar) {
            return aVar;
        }
        m2.j("MicroMsg.ImgUpload.SendImgPreFeatureService", "outFlow " + str, null);
        return f0.f319900a;
    }
}
