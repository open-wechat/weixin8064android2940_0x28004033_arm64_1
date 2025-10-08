package xq0;

import com.tencent.maas.camerafun.MJRecordingFinishInfo;
import com.tencent.mm.R;
import com.tencent.mm.mj_publisher.finder.shoot_composing.ShootComposingPluginLayout;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class k5 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public Object f426469d;

    /* renamed from: e, reason: collision with root package name */
    public int f426470e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ as0.f0 f426471f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ boolean f426472g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ cr0.j f426473h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ di5.q f426474i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ ShootComposingPluginLayout f426475m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k5(as0.f0 f0Var, boolean z16, cr0.j jVar, di5.q qVar, ShootComposingPluginLayout shootComposingPluginLayout, Continuation continuation) {
        super(2, continuation);
        this.f426471f = f0Var;
        this.f426472g = z16;
        this.f426473h = jVar;
        this.f426474i = qVar;
        this.f426475m = shootComposingPluginLayout;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new k5(this.f426471f, this.f426472g, this.f426473h, this.f426474i, this.f426475m, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((k5) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        String endReason;
        MJRecordingFinishInfo mJRecordingFinishInfo;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f426470e;
        ShootComposingPluginLayout shootComposingPluginLayout = this.f426475m;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            as0.f0 f0Var = this.f426471f;
            if (f0Var.isShowing()) {
                f0Var.dismiss();
            }
            if (this.f426472g) {
                endReason = "UserExit";
            } else {
                cr0.j jVar = this.f426473h;
                String str = (jVar == null || (mJRecordingFinishInfo = jVar.f205493c) == null) ? null : mJRecordingFinishInfo.f29330a;
                if (str != null) {
                    this.f426469d = "Completed";
                    this.f426470e = 1;
                    if (this.f426474i.invoke(str, jVar, this) == aVar) {
                        return aVar;
                    }
                    endReason = "Completed";
                } else {
                    tw4.u7.i(shootComposingPluginLayout.getContext(), shootComposingPluginLayout.getContext().getString(R.string.llf), 0);
                    endReason = "Error";
                }
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            endReason = (String) this.f426469d;
            ResultKt.throwOnFailure(obj);
        }
        js0.m7 m7Var = (js0.m7) ((zj0.l0) bv4.n0.c(zj0.l0.class));
        m7Var.getClass();
        kotlin.jvm.internal.o.g(endReason, "endReason");
        kotlinx.coroutines.l.d(m7Var.ga(), null, null, new js0.b2(m7Var, endReason, null), 3, null);
        shootComposingPluginLayout.getMaterialImportPreviewUIPlugin().b();
        return oh5.f0.f319900a;
    }
}
