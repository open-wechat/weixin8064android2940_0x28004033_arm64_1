package jr0;

import java.util.List;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class m7 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f282725d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ z7 f282726e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ zj0.p0 f282727f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f282728g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ long f282729h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f282730i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ long f282731m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.protobuf.g f282732n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ int f282733o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ em0.h f282734p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ boolean f282735q;

    /* renamed from: r, reason: collision with root package name */
    public final /* synthetic */ boolean f282736r;

    /* renamed from: s, reason: collision with root package name */
    public final /* synthetic */ List f282737s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m7(z7 z7Var, zj0.p0 p0Var, String str, long j16, int i16, long j17, com.tencent.mm.protobuf.g gVar, int i17, em0.h hVar, boolean z16, boolean z17, List list, Continuation continuation) {
        super(2, continuation);
        this.f282726e = z7Var;
        this.f282727f = p0Var;
        this.f282728g = str;
        this.f282729h = j16;
        this.f282730i = i16;
        this.f282731m = j17;
        this.f282732n = gVar;
        this.f282733o = i17;
        this.f282734p = hVar;
        this.f282735q = z16;
        this.f282736r = z17;
        this.f282737s = list;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new m7(this.f282726e, this.f282727f, this.f282728g, this.f282729h, this.f282730i, this.f282731m, this.f282732n, this.f282733o, this.f282734p, this.f282735q, this.f282736r, this.f282737s, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((m7) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f282725d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            z7 z7Var = this.f282726e;
            zj0.p0 p0Var = this.f282727f;
            String str = this.f282728g;
            long j16 = this.f282729h;
            int i17 = this.f282730i;
            long j17 = this.f282731m;
            com.tencent.mm.protobuf.g gVar = this.f282732n;
            int i18 = this.f282733o;
            em0.h hVar = this.f282734p;
            boolean z16 = this.f282735q;
            boolean z17 = this.f282736r;
            List list = this.f282737s;
            this.f282725d = 1;
            if (z7.d(z7Var, p0Var, str, j16, i17, j17, gVar, i18, hVar, z16, z17, list, this) == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return oh5.f0.f319900a;
    }
}
