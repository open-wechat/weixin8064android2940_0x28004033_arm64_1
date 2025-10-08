package hd0;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.pigeon.flutter_voip_status.GetTextStatusImageFileRequest;
import com.tencent.pigeon.flutter_voip_status.GetTextStatusImageFileResponse;
import di5.p;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.p1;
import kotlinx.coroutines.x0;
import oh5.f0;
import vh5.l;

/* loaded from: classes7.dex */
public final class g extends l implements p {

    /* renamed from: d, reason: collision with root package name */
    public int f260611d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ GetTextStatusImageFileRequest f260612e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ di5.l f260613f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(GetTextStatusImageFileRequest getTextStatusImageFileRequest, di5.l lVar, Continuation continuation) {
        super(2, continuation);
        this.f260612e = getTextStatusImageFileRequest;
        this.f260613f = lVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new g(this.f260612e, this.f260613f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((g) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        GetTextStatusImageFileRequest getTextStatusImageFileRequest = this.f260612e;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f260611d;
        f0 f0Var = f0.f319900a;
        di5.l lVar = this.f260613f;
        try {
            if (i16 == 0) {
                ResultKt.throwOnFailure(obj);
                String username = getTextStatusImageFileRequest.getUsername();
                String url = getTextStatusImageFileRequest.getUrl();
                String statusId = getTextStatusImageFileRequest.getStatusId();
                this.f260611d = 1;
                obj = kotlinx.coroutines.l.g(p1.f293216c, new jd0.d(statusId, url, username, null), this);
                if (obj == aVar) {
                    return aVar;
                }
            } else {
                if (i16 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            Result.Companion companion = Result.INSTANCE;
            lVar.invoke(Result.m310boximpl(Result.m311constructorimpl(new GetTextStatusImageFileResponse((String) obj))));
            return f0Var;
        } catch (Exception e16) {
            m2.s("MicroMsg.FlutterPluginTextStatusDataSource", "Failed to get image file: " + e16, null);
            Result.Companion companion2 = Result.INSTANCE;
            lVar.invoke(Result.m310boximpl(Result.m311constructorimpl(ResultKt.createFailure(e16))));
            return f0Var;
        }
    }
}
