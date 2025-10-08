package hd0;

import com.tencent.pigeon.flutter_voip_status.GetSnsImageFileRequest;
import com.tencent.pigeon.flutter_voip_status.GetSnsImageFileResponse;
import di5.p;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.o;
import kotlinx.coroutines.p1;
import kotlinx.coroutines.x0;
import nt0.w1;
import oh5.f0;
import vh5.l;

/* loaded from: classes4.dex */
public final class d extends l implements p {

    /* renamed from: d, reason: collision with root package name */
    public int f260606d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ GetSnsImageFileRequest f260607e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ di5.l f260608f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(GetSnsImageFileRequest getSnsImageFileRequest, di5.l lVar, Continuation continuation) {
        super(2, continuation);
        this.f260607e = getSnsImageFileRequest;
        this.f260608f = lVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new d(this.f260607e, this.f260608f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((d) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        GetSnsImageFileRequest getSnsImageFileRequest = this.f260607e;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f260606d;
        f0 f0Var = f0.f319900a;
        di5.l lVar = this.f260608f;
        try {
            if (i16 == 0) {
                ResultKt.throwOnFailure(obj);
                o.b("", w1.s());
                String localId = getSnsImageFileRequest.getLocalId();
                String snsId = getSnsImageFileRequest.getSnsId();
                String mediaId = getSnsImageFileRequest.getMediaId();
                boolean requestThumb = getSnsImageFileRequest.getRequestThumb();
                this.f260606d = 1;
                obj = kotlinx.coroutines.l.g(p1.f293216c, new id0.e(localId, snsId, mediaId, requestThumb, null), this);
                if (obj == aVar) {
                    return aVar;
                }
            } else {
                if (i16 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            lVar.invoke(Result.m310boximpl(Result.m311constructorimpl(new GetSnsImageFileResponse((String) obj))));
            return f0Var;
        } catch (Exception e16) {
            Result.Companion companion = Result.INSTANCE;
            lVar.invoke(Result.m310boximpl(Result.m311constructorimpl(ResultKt.createFailure(e16))));
            return f0Var;
        }
    }
}
