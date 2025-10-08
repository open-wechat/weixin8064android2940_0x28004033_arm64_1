package kr0;

import com.tencent.maas.camstudio.MJCDNBridgeService;
import com.tencent.maas.camstudio.MJCDNUploadRequest;
import com.tencent.maas.camstudio.MJCDNUploadResult;
import di5.p;
import java.util.List;
import jr0.z7;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.e1;
import kotlinx.coroutines.f1;
import kotlinx.coroutines.x0;
import oh5.f0;
import oh5.n;
import ph5.b0;
import ph5.n0;
import vh5.l;

/* loaded from: classes6.dex */
public final class h extends l implements p {

    /* renamed from: d */
    public int f293729d;

    /* renamed from: e */
    public final /* synthetic */ MJCDNUploadRequest f293730e;

    /* renamed from: f */
    public final /* synthetic */ z7 f293731f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(MJCDNUploadRequest mJCDNUploadRequest, z7 z7Var, Continuation continuation) {
        super(2, continuation);
        this.f293730e = mJCDNUploadRequest;
        this.f293731f = z7Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new h(this.f293730e, this.f293731f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((h) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f293729d;
        MJCDNUploadRequest mJCDNUploadRequest = this.f293730e;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            e1 e1VarB = vr0.h.f385616a.b(b0.c(mJCDNUploadRequest.f29383c), wr0.p.f416760d, null);
            this.f293729d = 1;
            obj = ((f1) e1VarB).f(this);
            if (obj == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        String str = (String) n0.X((List) obj);
        if (str != null) {
            ((MJCDNBridgeService) ((n) this.f293731f.C).getValue()).d(new MJCDNUploadResult(mJCDNUploadRequest.f29381a, str));
        }
        return f0.f319900a;
    }
}
