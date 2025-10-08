package hd0;

import com.tencent.pigeon.flutter_voip_status.ProtoBuffer;
import di5.p;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.o;
import kotlinx.coroutines.x0;
import oh5.f0;
import vh5.l;

/* loaded from: classes4.dex */
public final class b extends l implements p {

    /* renamed from: d, reason: collision with root package name */
    public int f260601d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f260602e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ long f260603f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ di5.l f260604g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(String str, long j16, di5.l lVar, Continuation continuation) {
        super(2, continuation);
        this.f260602e = str;
        this.f260603f = j16;
        this.f260604g = lVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new b(this.f260602e, this.f260603f, this.f260604g, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((b) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f260601d;
        f0 f0Var = f0.f319900a;
        di5.l lVar = this.f260604g;
        try {
            if (i16 == 0) {
                ResultKt.throwOnFailure(obj);
                gd0.i iVar = new gd0.i();
                String str = this.f260602e;
                long j16 = this.f260603f;
                this.f260601d = 1;
                obj = iVar.a(str, j16, this);
                if (obj == aVar) {
                    return aVar;
                }
            } else {
                if (i16 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            byte[] byteArray = ((com.tencent.mm.flutter.plugin.proto.d) obj).toByteArray();
            o.f(byteArray, "toByteArray(...)");
            lVar.invoke(Result.m310boximpl(Result.m311constructorimpl(new ProtoBuffer(byteArray))));
            return f0Var;
        } catch (Exception e16) {
            Result.Companion companion = Result.INSTANCE;
            lVar.invoke(Result.m310boximpl(Result.m311constructorimpl(ResultKt.createFailure(e16))));
            return f0Var;
        }
    }
}
