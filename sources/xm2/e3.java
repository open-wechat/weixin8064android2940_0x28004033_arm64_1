package xm2;

import android.content.Context;
import com.tencent.mm.plugin.finder.video.FinderLivePlayView;
import dz0.qa;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import wq4.jp1;

/* loaded from: classes3.dex */
public final class e3 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f424876d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Long f424877e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f424878f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ jp1 f424879g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ FinderLivePlayView f424880h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e3(Long l16, String str, jp1 jp1Var, FinderLivePlayView finderLivePlayView, Continuation continuation) {
        super(2, continuation);
        this.f424877e = l16;
        this.f424878f = str;
        this.f424879g = jp1Var;
        this.f424880h = finderLivePlayView;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new e3(this.f424877e, this.f424878f, this.f424879g, this.f424880h, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((e3) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f424876d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            qa qaVar = (qa) bv4.n0.c(qa.class);
            long jLongValue = this.f424877e.longValue();
            String str = this.f424878f;
            long j16 = this.f424879g.getLong(0);
            Context context = this.f424880h.getContext();
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            this.f424876d = 1;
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
