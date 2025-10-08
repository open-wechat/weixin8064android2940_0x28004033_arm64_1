package hd0;

import com.tencent.pigeon.flutter_voip_status.GetFinderImageFileRequest;
import com.tencent.pigeon.flutter_voip_status.GetFinderImageFileResponse;
import di5.p;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.p1;
import kotlinx.coroutines.x0;
import oh5.f0;
import vh5.l;

/* loaded from: classes12.dex */
public final class a extends l implements p {

    /* renamed from: d, reason: collision with root package name */
    public int f260598d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ GetFinderImageFileRequest f260599e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ di5.l f260600f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(GetFinderImageFileRequest getFinderImageFileRequest, di5.l lVar, Continuation continuation) {
        super(2, continuation);
        this.f260599e = getFinderImageFileRequest;
        this.f260600f = lVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new a(this.f260599e, this.f260600f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((a) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        GetFinderImageFileRequest getFinderImageFileRequest = this.f260599e;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f260598d;
        f0 f0Var = f0.f319900a;
        di5.l lVar = this.f260600f;
        try {
            if (i16 == 0) {
                ResultKt.throwOnFailure(obj);
                String username = getFinderImageFileRequest.getUsername();
                String url = getFinderImageFileRequest.getUrl();
                String urlToken = getFinderImageFileRequest.getUrlToken();
                String decodeKey = getFinderImageFileRequest.getDecodeKey();
                this.f260598d = 1;
                obj = kotlinx.coroutines.l.g(p1.f293216c, new gd0.g(username, url, urlToken, decodeKey, null), this);
                if (obj == aVar) {
                    return aVar;
                }
            } else {
                if (i16 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            String str = (String) obj;
            Result.Companion companion = Result.INSTANCE;
            lVar.invoke(Result.m310boximpl(Result.m311constructorimpl(new GetFinderImageFileResponse(str))));
            return f0Var;
        } catch (Exception e16) {
            Result.Companion companion2 = Result.INSTANCE;
            lVar.invoke(Result.m310boximpl(Result.m311constructorimpl(ResultKt.createFailure(e16))));
            return f0Var;
        }
    }
}
