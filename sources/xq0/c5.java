package xq0;

import com.tencent.mm.R;
import com.tencent.mm.mj_publisher.finder.shoot_composing.ShootComposingPluginLayout;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class c5 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f426262d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ShootComposingPluginLayout f426263e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ boolean f426264f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ b4 f426265g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c5(ShootComposingPluginLayout shootComposingPluginLayout, boolean z16, b4 b4Var, Continuation continuation) {
        super(2, continuation);
        this.f426263e = shootComposingPluginLayout;
        this.f426264f = z16;
        this.f426265g = b4Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new c5(this.f426263e, this.f426264f, this.f426265g, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((c5) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f426262d;
        ShootComposingPluginLayout shootComposingPluginLayout = this.f426263e;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            shootComposingPluginLayout.z0();
            if (!this.f426264f) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ShootComposingPluginLayout", "reportEnterImportPreviewFailed", null);
                ((rj2.p) ((w00.e) bv4.n0.c(w00.e.class))).cb("SCAssetGenerate", "MJShootComposing", ((js0.m7) ((zj0.l0) bv4.n0.c(zj0.l0.class))).ma(), 2);
                tw4.u7.i(shootComposingPluginLayout.getContext(), js4.m.b(shootComposingPluginLayout.getContext(), R.string.m27), 0);
                shootComposingPluginLayout.b1(false, true);
                return oh5.f0.f319900a;
            }
            shootComposingPluginLayout.M1 = this.f426265g;
            this.f426262d = 1;
            obj = shootComposingPluginLayout.f65472v.R(this);
            if (obj == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        shootComposingPluginLayout.getMaterialImportPreviewUIPlugin().d(((Boolean) obj).booleanValue());
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ShootComposingPluginLayout", "reportEnterImportPreviewCompleted", null);
        ((rj2.p) ((w00.e) bv4.n0.c(w00.e.class))).cb("SCAssetGenerate", "MJShootComposing", ((js0.m7) ((zj0.l0) bv4.n0.c(zj0.l0.class))).ma(), 0);
        return oh5.f0.f319900a;
    }
}
