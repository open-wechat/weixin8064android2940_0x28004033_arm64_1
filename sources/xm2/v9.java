package xm2;

import android.content.Context;
import com.tencent.mm.plugin.finder.video.LiveFeedPlayerView;
import dz0.qa;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import wq4.jp1;

/* loaded from: classes3.dex */
public final class v9 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f425242d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Long f425243e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f425244f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ jp1 f425245g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ LiveFeedPlayerView f425246h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v9(Long l16, String str, jp1 jp1Var, LiveFeedPlayerView liveFeedPlayerView, Continuation continuation) {
        super(2, continuation);
        this.f425243e = l16;
        this.f425244f = str;
        this.f425245g = jp1Var;
        this.f425246h = liveFeedPlayerView;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new v9(this.f425243e, this.f425244f, this.f425245g, this.f425246h, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((v9) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f425242d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            qa qaVar = (qa) bv4.n0.c(qa.class);
            long jLongValue = this.f425243e.longValue();
            String str = this.f425244f;
            long j16 = this.f425245g.getLong(0);
            Context context = this.f425246h.getContext();
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            this.f425242d = 1;
            obj = ((f12.a1) qaVar).fa(jLongValue, str, j16, context, this);
            if (obj == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return obj;
    }
}
