package n22;

import android.content.res.Resources;
import com.tencent.mm.plugin.finder.activity.poi.flutter.FinderFlutterPOIActivity;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.j1;
import kotlinx.coroutines.x0;

/* loaded from: classes2.dex */
public final class b0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f308262d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ FinderFlutterPOIActivity f308263e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ double f308264f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ di5.a f308265g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b0(FinderFlutterPOIActivity finderFlutterPOIActivity, double d16, di5.a aVar, Continuation continuation) {
        super(2, continuation);
        this.f308263e = finderFlutterPOIActivity;
        this.f308264f = d16;
        this.f308265g = aVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new b0(this.f308263e, this.f308264f, this.f308265g, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((b0) create((x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) throws Resources.NotFoundException {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f308262d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            int i17 = FinderFlutterPOIActivity.f96068v1;
            this.f308262d = 1;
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
        FinderFlutterPOIActivity finderFlutterPOIActivity = this.f308263e;
        finderFlutterPOIActivity.getClass();
        float fA = ((float) this.f308264f) + s65.x.a(a3.f181960a, 28.0f);
        float fX6 = finderFlutterPOIActivity.X6(finderFlutterPOIActivity.getContainerActivity());
        oh5.f0 f0Var = oh5.f0.f319900a;
        if (fA <= fX6) {
            m2.j("MicroMsg.FinderFlutterPOIActivity", "submitUpdateDrawerExpandHeightTask: skip small", null);
            return f0Var;
        }
        m2.j("MicroMsg.FinderFlutterPOIActivity", "submitUpdateDrawerExpandHeightTask: newHeight " + fA + ", curHeight " + fX6, null);
        this.f308265g.invoke();
        bo2.q qVar = finderFlutterPOIActivity.F;
        if (qVar != null) {
            qVar.setExpandHeightAndLayoutIfNeeded(fA);
        }
        return f0Var;
    }
}
