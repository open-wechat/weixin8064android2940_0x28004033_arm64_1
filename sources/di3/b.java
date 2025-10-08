package di3;

import di5.p;
import hi3.m;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import oh5.f0;
import vh5.l;

/* loaded from: classes6.dex */
public final class b extends l implements p {

    /* renamed from: d, reason: collision with root package name */
    public int f211714d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f211715e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f211716f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f211717g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ m f211718h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ e f211719i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ Long f211720m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.protobuf.g f211721n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(int i16, int i17, int i18, m mVar, e eVar, Long l16, com.tencent.mm.protobuf.g gVar, Continuation continuation) {
        super(2, continuation);
        this.f211715e = i16;
        this.f211716f = i17;
        this.f211717g = i18;
        this.f211718h = mVar;
        this.f211719i = eVar;
        this.f211720m = l16;
        this.f211721n = gVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new b(this.f211715e, this.f211716f, this.f211717g, this.f211718h, this.f211719i, this.f211720m, this.f211721n, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((b) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0175  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0178 A[SYNTHETIC] */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r33) {
        /*
            Method dump skipped, instructions count: 429
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: di3.b.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
