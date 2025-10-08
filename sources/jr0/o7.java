package jr0;

import java.util.List;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class o7 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ z7 f282795d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f282796e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ long f282797f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f282798g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ long f282799h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.protobuf.g f282800i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ boolean f282801m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ boolean f282802n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ int f282803o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ em0.h f282804p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ List f282805q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o7(z7 z7Var, String str, long j16, int i16, long j17, com.tencent.mm.protobuf.g gVar, boolean z16, boolean z17, int i17, em0.h hVar, List list, Continuation continuation) {
        super(2, continuation);
        this.f282795d = z7Var;
        this.f282796e = str;
        this.f282797f = j16;
        this.f282798g = i16;
        this.f282799h = j17;
        this.f282800i = gVar;
        this.f282801m = z16;
        this.f282802n = z17;
        this.f282803o = i17;
        this.f282804p = hVar;
        this.f282805q = list;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new o7(this.f282795d, this.f282796e, this.f282797f, this.f282798g, this.f282799h, this.f282800i, this.f282801m, this.f282802n, this.f282803o, this.f282804p, this.f282805q, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((o7) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        int iOrdinal = this.f282795d.f283111s.ordinal();
        oh5.f0 f0Var = oh5.f0.f319900a;
        switch (iOrdinal) {
            case 0:
            case 3:
            case 4:
            case 5:
            case 12:
            case 13:
            case 14:
            case 15:
            case 16:
            case 17:
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ShootComposingCorePlugin", "switchTemplate >> but state is " + this.f282795d.f283111s, null);
                di5.l lVar = this.f282795d.f283107q;
                if (lVar != null) {
                    String str = this.f282796e;
                    lVar.invoke(str != null ? str : "kEmptyTemplateId");
                }
                return f0Var;
            case 1:
                kotlinx.coroutines.l.f(null, new f7(this.f282795d, null), 1, null);
                break;
            case 6:
                di5.l lVar2 = this.f282795d.f283107q;
                if (lVar2 != null) {
                    String str2 = this.f282796e;
                    if (str2 == null) {
                        str2 = "kEmptyTemplateId";
                    }
                    lVar2.invoke(str2);
                }
                kotlinx.coroutines.l.f(null, new h7(this.f282795d, null), 1, null);
                break;
            case 7:
                kotlinx.coroutines.l.f(null, new g7(this.f282795d, null), 1, null);
                break;
            case 8:
                kotlinx.coroutines.l.f(null, new i7(this.f282795d, null), 1, null);
                break;
            case 9:
                kotlinx.coroutines.l.f(null, new j7(this.f282795d, null), 1, null);
                break;
            case 10:
                kotlinx.coroutines.l.f(null, new k7(this.f282795d, null), 1, null);
                break;
            case 11:
                kotlinx.coroutines.l.f(null, new l7(this.f282795d, null), 1, null);
                break;
        }
        zj0.p0 p0Var = this.f282795d.H;
        if (p0Var == null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ShootComposingCorePlugin", "switchTemplate >> but setup is error", null);
            di5.l lVar3 = this.f282795d.f283107q;
            if (lVar3 != null) {
                String str3 = this.f282796e;
                lVar3.invoke(str3 != null ? str3 : "kEmptyTemplateId");
            }
            return f0Var;
        }
        this.f282795d.j0(v.f282948m);
        int i16 = kotlinx.coroutines.q0.J0;
        n7 n7Var = new n7(kotlinx.coroutines.p0.f293213d);
        z7 z7Var = this.f282795d;
        String str4 = this.f282796e;
        z7Var.P = str4 != null ? new cr0.f(str4, this.f282797f, this.f282798g, this.f282799h, this.f282800i, this.f282801m, this.f282802n) : cr0.e.f205477a;
        z7 z7Var2 = this.f282795d;
        z7Var2.f283115u = kotlinx.coroutines.l.d(z7Var2.I, n7Var, null, new m7(z7Var2, p0Var, this.f282796e, this.f282797f, this.f282798g, this.f282799h, this.f282800i, this.f282803o, this.f282804p, this.f282801m, this.f282802n, this.f282805q, null), 2, null);
        return f0Var;
    }
}
