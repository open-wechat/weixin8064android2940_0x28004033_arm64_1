package tc1;

import android.widget.ImageView;
import com.tencent.mm.plugin.appbrand.utils.v2;
import com.tencent.mm.ui.oj;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes4.dex */
public final class d0 extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f363494d;

    /* renamed from: e */
    public final /* synthetic */ o f363495e;

    /* renamed from: f */
    public final /* synthetic */ y0 f363496f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d0(o oVar, y0 y0Var, Continuation continuation) {
        super(2, continuation);
        this.f363495e = oVar;
        this.f363496f = y0Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new d0(this.f363495e, this.f363496f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((d0) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f363494d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            boolean zC = oj.C();
            o oVar = this.f363495e;
            String str = zC ? ((n) oVar).f363534a.f363564c.f413459h : ((n) oVar).f363534a.f363564c.f413458g;
            if (str == null) {
                str = ((n) oVar).f363534a.f363564c.f413458g;
            }
            if (str != null) {
                ImageView imageView = ((x0) this.f363496f).f363576d;
                this.f363494d = 1;
                if (v2.a(str, imageView, this) == aVar) {
                    return aVar;
                }
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return oh5.f0.f319900a;
    }
}
