package xq0;

import com.tencent.maas.model.time.MJTime;
import com.tencent.mm.mj_publisher.finder.shoot_composing.RecordButtonCircularProgressBar;
import com.tencent.mm.mj_publisher.finder.shoot_composing.ShootComposingPluginLayout;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class n7 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MJTime f426581d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ MJTime f426582e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ ShootComposingPluginLayout f426583f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n7(MJTime mJTime, MJTime mJTime2, ShootComposingPluginLayout shootComposingPluginLayout, Continuation continuation) {
        super(2, continuation);
        this.f426581d = mJTime;
        this.f426582e = mJTime2;
        this.f426583f = shootComposingPluginLayout;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new n7(this.f426581d, this.f426582e, this.f426583f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        n7 n7Var = (n7) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        n7Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        MJTime mJTime = this.f426581d;
        if (mJTime.isNumeric()) {
            MJTime mJTime2 = this.f426582e;
            boolean zIsNumeric = mJTime2.isNumeric();
            ShootComposingPluginLayout shootComposingPluginLayout = this.f426583f;
            if (zIsNumeric) {
                float seconds = (float) ((mJTime.toSeconds() / mJTime2.toSeconds()) * 100);
                RecordButtonCircularProgressBar recordButtonCircularProgressBar = shootComposingPluginLayout.getRecordPlugin().f426373g.f65419g;
                if (recordButtonCircularProgressBar != null) {
                    recordButtonCircularProgressBar.f65449m = seconds;
                    recordButtonCircularProgressBar.invalidate();
                }
            } else {
                float milliseconds = ((((long) mJTime.toMilliseconds()) % 2000) / 2000) * 100;
                RecordButtonCircularProgressBar recordButtonCircularProgressBar2 = shootComposingPluginLayout.getRecordPlugin().f426373g.f65419g;
                if (recordButtonCircularProgressBar2 != null) {
                    recordButtonCircularProgressBar2.f65449m = milliseconds;
                    recordButtonCircularProgressBar2.invalidate();
                }
            }
        }
        return oh5.f0.f319900a;
    }
}
