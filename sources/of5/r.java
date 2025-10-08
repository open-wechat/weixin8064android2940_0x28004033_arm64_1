package of5;

import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import java.util.Map;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import oh5.f0;
import ph5.c1;

/* loaded from: classes8.dex */
public final class r extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f319410d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f319411e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f319412f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r(String str, Object obj, Continuation continuation) {
        super(2, continuation);
        this.f319411e = str;
        this.f319412f = obj;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new r(this.f319411e, this.f319412f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((r) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f319410d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            s sVar = s.f319413b;
            Map mapJ = c1.j(new oh5.l(TPReportKeys.PlayerStep.PLAYER_TRACK_NAME, this.f319411e), new oh5.l("delegate", this.f319412f));
            this.f319410d = 1;
            obj = sVar.j("setDelegate", mapJ, this);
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
