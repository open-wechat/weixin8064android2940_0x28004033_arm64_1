package xq0;

import com.tencent.mm.mj_publisher.finder.shoot_composing.ShootComposingPluginLayout;
import java.util.List;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class o9 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f426609d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f426610e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ ShootComposingPluginLayout f426611f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ List f426612g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o9(boolean z16, ShootComposingPluginLayout shootComposingPluginLayout, List list, Continuation continuation) {
        super(2, continuation);
        this.f426610e = z16;
        this.f426611f = shootComposingPluginLayout;
        this.f426612g = list;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new o9(this.f426610e, this.f426611f, this.f426612g, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((o9) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f426609d;
        oh5.f0 f0Var = oh5.f0.f319900a;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            if (!this.f426610e && this.f426611f.f65472v.f283110r1 == 1) {
                return f0Var;
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ShootComposingPluginLayout", "changeNormalRecord", null);
            kotlinx.coroutines.o0 o0Var = kotlinx.coroutines.p1.f293214a;
            kotlinx.coroutines.f3 f3Var = kotlinx.coroutines.internal.b0.f293133a;
            n9 n9Var = new n9(this.f426611f, null);
            this.f426609d = 1;
            if (kotlinx.coroutines.l.g(f3Var, n9Var, this) == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                if (i16 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                z.b(this.f426611f, false, false, 2, null);
                return f0Var;
            }
            ResultKt.throwOnFailure(obj);
        }
        this.f426611f.getRecordPlugin().c(9999000);
        this.f426611f.f65472v.f283110r1 = 1;
        ShootComposingPluginLayout shootComposingPluginLayout = this.f426611f;
        jr0.z7 z7Var = shootComposingPluginLayout.f65472v;
        em0.j jVar = shootComposingPluginLayout.f65462q;
        em0.h hVar = jVar instanceof em0.h ? (em0.h) jVar : null;
        List list = this.f426612g;
        this.f426609d = 2;
        z7Var.getClass();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ShootComposingCorePlugin", "switchEmptyTemplate", null);
        kotlinx.coroutines.l.d(z7Var.f283093J, null, null, new jr0.i6(z7Var, hVar, list, null), 3, null);
        if (f0Var == aVar) {
            return aVar;
        }
        z.b(this.f426611f, false, false, 2, null);
        return f0Var;
    }
}
