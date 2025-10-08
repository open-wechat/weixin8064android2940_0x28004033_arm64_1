package xq0;

import com.tencent.maas.camerafun.MJRecordingFinishInfo;
import com.tencent.mm.mj_publisher.finder.shoot_composing.ShootComposingPluginLayout;
import com.tencent.mm.plugin.recordvideo.jumper.RecordConfigProvider;
import java.util.List;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import wq4.vt2;

/* loaded from: classes6.dex */
public final class r7 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public Object f426685d;

    /* renamed from: e, reason: collision with root package name */
    public int f426686e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ ShootComposingPluginLayout f426687f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ cr0.j f426688g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r7(ShootComposingPluginLayout shootComposingPluginLayout, cr0.j jVar, Continuation continuation) {
        super(2, continuation);
        this.f426687f = shootComposingPluginLayout;
        this.f426688g = jVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new r7(this.f426687f, this.f426688g, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((r7) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        String str;
        Object objA;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f426686e;
        ShootComposingPluginLayout shootComposingPluginLayout = this.f426687f;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            RecordConfigProvider recordConfigProvider = shootComposingPluginLayout.f65455J;
            kotlin.jvm.internal.o.d(recordConfigProvider);
            str = recordConfigProvider.D;
            jr0.z7 z7Var = shootComposingPluginLayout.f65472v;
            kotlin.jvm.internal.o.d(str);
            this.f426685d = str;
            this.f426686e = 1;
            z7Var.getClass();
            th5.n nVar = new th5.n(uh5.f.b(this));
            kotlinx.coroutines.l.d(z7Var.f283093J, null, null, new jr0.r7(z7Var, nVar, false, str, null), 3, null);
            objA = nVar.a();
            if (objA == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                if (i16 != 2 && i16 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return oh5.f0.f319900a;
            }
            str = (String) this.f426685d;
            ResultKt.throwOnFailure(obj);
            objA = obj;
        }
        if (((Boolean) objA).booleanValue()) {
            kotlin.jvm.internal.o.d(str);
            cr0.j jVar = this.f426688g;
            vt2 vt2Var = jVar.f205494d;
            MJRecordingFinishInfo mJRecordingFinishInfo = jVar.f205493c;
            List list = mJRecordingFinishInfo != null ? mJRecordingFinishInfo.f29336g : null;
            if (list == null) {
                list = ph5.p0.f327427d;
            }
            this.f426685d = null;
            this.f426686e = 2;
            if (ShootComposingPluginLayout.i0(shootComposingPluginLayout, str, vt2Var, list, this) == aVar) {
                return aVar;
            }
        } else {
            kotlinx.coroutines.o0 o0Var = kotlinx.coroutines.p1.f293214a;
            kotlinx.coroutines.f3 f3Var = kotlinx.coroutines.internal.b0.f293133a;
            q7 q7Var = new q7(shootComposingPluginLayout, null);
            this.f426685d = null;
            this.f426686e = 3;
            if (kotlinx.coroutines.l.g(f3Var, q7Var, this) == aVar) {
                return aVar;
            }
        }
        return oh5.f0.f319900a;
    }
}
