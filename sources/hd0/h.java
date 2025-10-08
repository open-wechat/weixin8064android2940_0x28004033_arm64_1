package hd0;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.pigeon.flutter_voip_status.ProtoBuffer;
import di5.p;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.o;
import kotlinx.coroutines.p1;
import kotlinx.coroutines.x0;
import oh5.f0;
import vh5.l;

/* loaded from: classes4.dex */
public final class h extends l implements p {

    /* renamed from: d, reason: collision with root package name */
    public int f260614d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f260615e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ di5.l f260616f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(String str, di5.l lVar, Continuation continuation) {
        super(2, continuation);
        this.f260615e = str;
        this.f260616f = lVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new h(this.f260615e, this.f260616f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((h) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f260614d;
        di5.l lVar = this.f260616f;
        try {
            if (i16 == 0) {
                ResultKt.throwOnFailure(obj);
                String str = this.f260615e;
                this.f260614d = 1;
                obj = kotlinx.coroutines.l.g(p1.f293216c, new jd0.e(str, null), this);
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
            byte[] byteArray = ((com.tencent.mm.flutter.plugin.proto.f) obj).toByteArray();
            o.f(byteArray, "toByteArray(...)");
            lVar.invoke(Result.m310boximpl(Result.m311constructorimpl(new ProtoBuffer(byteArray))));
        } catch (Exception e16) {
            m2.s("MicroMsg.FlutterPluginTextStatusDataSource", "Failed to get status: " + e16, null);
            Result.Companion companion2 = Result.INSTANCE;
            lVar.invoke(Result.m310boximpl(Result.m311constructorimpl(ResultKt.createFailure(e16))));
        }
        return f0.f319900a;
    }
}
