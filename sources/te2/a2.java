package te2;

import android.app.Activity;
import com.tencent.mm.plugin.lite.LiteAppCenter;
import com.tencent.mm.ui.MMActivity;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class a2 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f363857d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ o2 f363858e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ tb2.e f363859f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ long f363860g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a2(o2 o2Var, tb2.e eVar, long j16, Continuation continuation) {
        super(2, continuation);
        this.f363858e = o2Var;
        this.f363859f = eVar;
        this.f363860g = j16;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new a2(this.f363858e, this.f363859f, this.f363860g, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((a2) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f363857d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            m52.i iVar = m52.i.f302699a;
            MMActivity mMActivity = this.f363858e.f363996e;
            this.f363857d = 1;
            if (iVar.a(mMActivity, this.f363859f, true, this) == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        Object uICallback = LiteAppCenter.getUICallback(this.f363860g);
        Activity activity = uICallback instanceof Activity ? (Activity) uICallback : null;
        if (activity != null) {
            activity.finish();
        }
        return oh5.f0.f319900a;
    }
}
