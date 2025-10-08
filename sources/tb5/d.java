package tb5;

import com.tencent.plugin.finder.detector.api.detect.BaseEventDetector;
import di5.p;
import java.util.Map;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import oh5.f0;
import org.json.JSONArray;
import vh5.l;

/* loaded from: classes7.dex */
public final class d extends l implements p {

    /* renamed from: d, reason: collision with root package name */
    public int f363396d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Map.Entry f363397e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f363398f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ JSONArray f363399g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(Map.Entry entry, String str, JSONArray jSONArray, Continuation continuation) {
        super(2, continuation);
        this.f363397e = entry;
        this.f363398f = str;
        this.f363399g = jSONArray;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new d(this.f363397e, this.f363398f, this.f363399g, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((d) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f363396d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            BaseEventDetector baseEventDetector = (BaseEventDetector) this.f363397e.getValue();
            ub5.a aVar2 = new ub5.a(this.f363398f, this.f363399g);
            this.f363396d = 1;
            baseEventDetector.getClass();
            if (BaseEventDetector.b(baseEventDetector, aVar2, this) == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return f0.f319900a;
    }
}
