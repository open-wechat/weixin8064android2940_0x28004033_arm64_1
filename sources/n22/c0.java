package n22;

import com.tencent.mm.plugin.finder.activity.poi.flutter.FinderFlutterPOIActivity;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.j1;
import kotlinx.coroutines.x0;

/* loaded from: classes2.dex */
public final class c0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f308266d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ FinderFlutterPOIActivity f308267e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ double f308268f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ di5.a f308269g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c0(FinderFlutterPOIActivity finderFlutterPOIActivity, double d16, di5.a aVar, Continuation continuation) {
        super(2, continuation);
        this.f308267e = finderFlutterPOIActivity;
        this.f308268f = d16;
        this.f308269g = aVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new c0(this.f308267e, this.f308268f, this.f308269g, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((c0) create((x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        bo2.q qVar;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f308266d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            int i17 = FinderFlutterPOIActivity.f96068v1;
            this.f308266d = 1;
            if (j1.b(50L, this) == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        int i18 = FinderFlutterPOIActivity.f96068v1;
        FinderFlutterPOIActivity finderFlutterPOIActivity = this.f308267e;
        finderFlutterPOIActivity.getClass();
        float fA = (float) (s65.x.a(a3.f181960a, 86.0f) + this.f308268f);
        double d16 = finderFlutterPOIActivity.f96072p1;
        float fA2 = d16 <= 0.0d ? s65.x.a(a3.f181960a, 191.0f) : (float) (s65.x.a(a3.f181960a, 86.0f) + d16);
        oh5.f0 f0Var = oh5.f0.f319900a;
        if (fA <= fA2) {
            m2.j("MicroMsg.FinderFlutterPOIActivity", "submitUpdateDrawerPeekHeightTask: skip small", null);
            return f0Var;
        }
        this.f308269g.invoke();
        if (!finderFlutterPOIActivity.f96089z && (qVar = finderFlutterPOIActivity.F) != null) {
            qVar.setPeekHeightAndLayoutIfNeeded(fA);
        }
        m2.j("MicroMsg.FinderFlutterPOIActivity", "submitUpdateDrawerPeekHeightTask: " + fA + ' ' + fA2, null);
        di5.l lVar = finderFlutterPOIActivity.I;
        if (lVar != null) {
        }
        return f0Var;
    }
}
