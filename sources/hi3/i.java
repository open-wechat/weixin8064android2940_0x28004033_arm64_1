package hi3;

import com.tencent.maas.analytics.MJAssetInfoStatistics;
import java.nio.ByteBuffer;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import oh5.f0;
import zk5.w;

/* loaded from: classes6.dex */
public final class i extends vh5.l implements di5.l {

    /* renamed from: d */
    public int f261938d;

    /* renamed from: e */
    public final /* synthetic */ w f261939e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(w wVar, Continuation continuation) {
        super(1, continuation);
        this.f261939e = wVar;
    }

    @Override // vh5.a
    public final Continuation create(Continuation continuation) {
        return new i(this.f261939e, continuation);
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        return ((i) create((Continuation) obj)).invokeSuspend(f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f261938d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            k kVar = k.f261943a;
            this.f261938d = 1;
            obj = k.a(kVar, this);
            if (obj == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                if (i16 != 2 && i16 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return f0.f319900a;
            }
            ResultKt.throwOnFailure(obj);
        }
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        w wVar = this.f261939e;
        if (zBooleanValue) {
            MJAssetInfoStatistics mJAssetInfoStatistics = k.f261944b;
            ByteBuffer byteBufferE = mJAssetInfoStatistics != null ? mJAssetInfoStatistics.e() : null;
            this.f261938d = 3;
            if (wVar.p(byteBufferE, this) == aVar) {
                return aVar;
            }
        } else {
            this.f261938d = 2;
            if (wVar.p(null, this) == aVar) {
                return aVar;
            }
        }
        return f0.f319900a;
    }
}
