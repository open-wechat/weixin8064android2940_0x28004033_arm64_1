package bh2;

import di5.p;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import oh5.f0;
import wq4.p22;

/* loaded from: classes9.dex */
public final class c extends vh5.l implements p {

    /* renamed from: d, reason: collision with root package name */
    public int f15885d;

    /* renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f15886e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ p22 f15887f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f15888g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f15889h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.protobuf.g f15890i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ fc5.e f15891m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ zg2.j f15892n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(p22 p22Var, int i16, int i17, com.tencent.mm.protobuf.g gVar, fc5.e eVar, zg2.j jVar, Continuation continuation) {
        super(2, continuation);
        this.f15887f = p22Var;
        this.f15888g = i16;
        this.f15889h = i17;
        this.f15890i = gVar;
        this.f15891m = eVar;
        this.f15892n = jVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        c cVar = new c(this.f15887f, this.f15888g, this.f15889h, this.f15890i, this.f15891m, this.f15892n, continuation);
        cVar.f15886e = obj;
        return cVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((c) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00df  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00e7  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00f0  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00f8  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0101  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0104  */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r18) {
        /*
            Method dump skipped, instructions count: 277
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: bh2.c.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
