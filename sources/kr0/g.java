package kr0;

import com.tencent.maas.camstudio.MJCDNBridgeService;
import com.tencent.maas.camstudio.MJCDNDownloadRequest;
import com.tencent.maas.instamovie.base.MJError;
import di5.p;
import java.util.Collection;
import java.util.Iterator;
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
import ph5.b1;
import vh5.l;

/* loaded from: classes6.dex */
public final class g extends l implements p {

    /* renamed from: d */
    public int f293726d;

    /* renamed from: e */
    public final /* synthetic */ MJCDNDownloadRequest f293727e;

    /* renamed from: f */
    public final /* synthetic */ z7 f293728f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(MJCDNDownloadRequest mJCDNDownloadRequest, z7 z7Var, Continuation continuation) {
        super(2, continuation);
        this.f293727e = mJCDNDownloadRequest;
        this.f293728f = z7Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new g(this.f293727e, this.f293728f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((g) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f293726d;
        MJCDNDownloadRequest mJCDNDownloadRequest = this.f293727e;
        boolean z16 = true;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            e1 e1VarA = vr0.h.f385616a.a(b0.c(mJCDNDownloadRequest.f29379c), wr0.p.f416760d, null, b1.d(new oh5.l(mJCDNDownloadRequest.f29379c, mJCDNDownloadRequest.f29380d)));
            this.f293726d = 1;
            obj = ((f1) e1VarA).f(this);
            if (obj == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        List list = (List) obj;
        if ((list instanceof Collection) && list.isEmpty()) {
            z16 = false;
        } else {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                if (((String) it.next()).length() == 0) {
                    break;
                }
            }
            z16 = false;
        }
        f0 f0Var = f0.f319900a;
        z7 z7Var = this.f293728f;
        if (z16) {
            ((MJCDNBridgeService) ((n) z7Var.C).getValue()).a(mJCDNDownloadRequest.f29377a, new MJError(MJError.MaasEC.NetworkFailed.getErrorCode(), ""));
            return f0Var;
        }
        ((MJCDNBridgeService) ((n) z7Var.C).getValue()).c(mJCDNDownloadRequest.f29377a);
        return f0Var;
    }
}
