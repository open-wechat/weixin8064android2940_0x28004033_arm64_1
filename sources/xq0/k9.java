package xq0;

import com.tencent.maas.camerafun.MJAuditCaptureSettings;
import com.tencent.mm.mj_publisher.finder.shoot_composing.ShootComposingPluginLayout;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class k9 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f426487d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ShootComposingPluginLayout f426488e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f426489f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ boolean f426490g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k9(ShootComposingPluginLayout shootComposingPluginLayout, int i16, boolean z16, Continuation continuation) {
        super(2, continuation);
        this.f426488e = shootComposingPluginLayout;
        this.f426489f = i16;
        this.f426490g = z16;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new k9(this.f426488e, this.f426489f, this.f426490g, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((k9) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f426487d;
        ShootComposingPluginLayout shootComposingPluginLayout = this.f426488e;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            kotlinx.coroutines.o0 o0Var = kotlinx.coroutines.p1.f293214a;
            kotlinx.coroutines.f3 f3Var = kotlinx.coroutines.internal.b0.f293133a;
            h9 h9Var = new h9(shootComposingPluginLayout, null);
            this.f426487d = 1;
            if (kotlinx.coroutines.l.g(f3Var, h9Var, this) == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        jr0.z7 z7Var = shootComposingPluginLayout.f65472v;
        int i17 = this.f426489f;
        boolean z16 = this.f426490g;
        MJAuditCaptureSettings mJAuditCaptureSettingsA = uj2.a.a(uj2.a.f373432a, shootComposingPluginLayout.R, false, 2, null);
        kotlinx.coroutines.l.d(z7Var.f283093J, null, null, new jr0.w5(z7Var, new j9(shootComposingPluginLayout), z16, i17, mJAuditCaptureSettingsA, null), 3, null);
        return oh5.f0.f319900a;
    }
}
