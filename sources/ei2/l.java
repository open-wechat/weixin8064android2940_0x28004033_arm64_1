package ei2;

import com.tencent.mm.protocal.protobuf.FinderObject;
import com.tencent.mm.sdk.platformtools.m2;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import oh5.f0;
import org.json.JSONException;

/* loaded from: classes9.dex */
public final class l extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f221560d;

    /* renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f221561e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ p f221562f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(p pVar, Continuation continuation) {
        super(2, continuation);
        this.f221562f = pVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        l lVar = new l(this.f221562f, continuation);
        lVar.f221561e = obj;
        return lVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((l) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) throws JSONException {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f221560d;
        f0 f0Var = f0.f319900a;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            p pVar = this.f221562f;
            FinderObject finderObject = pVar.f221577r;
            f0 f0Var2 = null;
            if (finderObject != null) {
                if (!(pVar.f221574o && pVar.f221575p > 0 && !pVar.f221566d.contains(new Long(finderObject.getId())))) {
                    finderObject = null;
                }
                if (finderObject != null) {
                    m2.j("FinderLivePlayTogetherBottomBarUIC", "onClick: use cache finderObject", null);
                    p.B3(pVar, finderObject);
                    f0Var2 = f0Var;
                }
            }
            if (f0Var2 == null) {
                this.f221560d = 1;
                if (p.D3(pVar, false, this) == aVar) {
                    return aVar;
                }
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return f0Var;
    }
}
