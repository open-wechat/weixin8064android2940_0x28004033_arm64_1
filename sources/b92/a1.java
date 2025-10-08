package b92;

import com.tencent.mm.plugin.finder.live.ktv.view.render.KtvRenderLayoutView;
import com.tencent.mm.sdk.platformtools.m2;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes13.dex */
public final class a1 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f13219d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ long f13220e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ c1 f13221f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f13222g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a1(long j16, c1 c1Var, int i16, Continuation continuation) {
        super(2, continuation);
        this.f13220e = j16;
        this.f13221f = c1Var;
        this.f13222g = i16;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new a1(this.f13220e, this.f13221f, this.f13222g, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((a1) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f13219d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            this.f13219d = 1;
            if (kotlinx.coroutines.j1.b(this.f13220e, this) == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        c1 c1Var = this.f13221f;
        c1Var.getClass();
        StringBuilder sb6 = new StringBuilder("realStartPlay startTime: ");
        int i17 = this.f13222g;
        sb6.append(i17);
        m2.j(c1Var.f13233e, sb6.toString(), null);
        KtvRenderLayoutView ktvRenderLayoutView = (KtvRenderLayoutView) c1Var.f13234f;
        ktvRenderLayoutView.f105798n = i17;
        ktvRenderLayoutView.f105797m = System.currentTimeMillis();
        if (ktvRenderLayoutView.f105796i) {
            e92.e eVar = ktvRenderLayoutView.f105793f;
            if (eVar == null) {
                kotlin.jvm.internal.o.o("drawerLooper");
                throw null;
            }
            eVar.d();
        }
        ktvRenderLayoutView.f105796i = false;
        return oh5.f0.f319900a;
    }
}
