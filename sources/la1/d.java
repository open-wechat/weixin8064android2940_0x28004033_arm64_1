package la1;

import di5.p;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.o;
import kotlinx.coroutines.x0;
import oh5.f0;
import vh5.l;
import wq4.yf5;

/* loaded from: classes8.dex */
public final class d extends l implements p {

    /* renamed from: d, reason: collision with root package name */
    public int f296982d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ g f296983e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f296984f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.protobuf.f f296985g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ Class f296986h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ e65.b f296987i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ String f296988m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(g gVar, String str, com.tencent.mm.protobuf.f fVar, Class cls, e65.b bVar, String str2, Continuation continuation) {
        super(2, continuation);
        this.f296983e = gVar;
        this.f296984f = str;
        this.f296985g = fVar;
        this.f296986h = cls;
        this.f296987i = bVar;
        this.f296988m = str2;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new d(this.f296983e, this.f296984f, this.f296985g, this.f296986h, this.f296987i, this.f296988m, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((d) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f296982d;
        e65.b bVar = this.f296987i;
        try {
            if (i16 == 0) {
                ResultKt.throwOnFailure(obj);
                g gVar = this.f296983e;
                String str = this.f296984f;
                o.d(str);
                com.tencent.mm.protobuf.f fVar = this.f296985g;
                Class cls = this.f296986h;
                o.e(cls, "null cannot be cast to non-null type java.lang.Class<in com.tencent.mm.protocal.protobuf.ResponseProtoBuf>");
                this.f296982d = 1;
                obj = g.a(gVar, str, fVar, cls, this);
                if (obj == aVar) {
                    return aVar;
                }
            } else {
                if (i16 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            bVar.c((yf5) obj);
        } catch (Exception e16) {
            bVar.a(e16);
        }
        return f0.f319900a;
    }
}
