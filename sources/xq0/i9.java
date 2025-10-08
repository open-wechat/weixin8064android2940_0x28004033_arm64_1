package xq0;

import com.tencent.mm.mj_publisher.finder.shoot_composing.ShootComposingPluginLayout;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class i9 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ShootComposingPluginLayout f426440d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f426441e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i9(ShootComposingPluginLayout shootComposingPluginLayout, boolean z16, Continuation continuation) {
        super(2, continuation);
        this.f426440d = shootComposingPluginLayout;
        this.f426441e = z16;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new i9(this.f426440d, this.f426441e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        i9 i9Var = (i9) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        i9Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        this.f426440d.s0();
        if (this.f426441e) {
            j3 recordTimePlugin = this.f426440d.getRecordTimePlugin();
            recordTimePlugin.getClass();
            recordTimePlugin.f426448g = System.currentTimeMillis();
            recordTimePlugin.f426449h = ((rd5.t0) rd5.t0.f344539d).e(new h3(recordTimePlugin), 0L, 50L);
        } else {
            this.f426440d.O0();
            this.f426440d.getRecordPlugin().b(false);
            this.f426440d.getRecordPlugin().reset();
            this.f426440d.getRecordPlugin().b(true);
            this.f426440d.getRecordTimePlugin().b();
        }
        return oh5.f0.f319900a;
    }
}
