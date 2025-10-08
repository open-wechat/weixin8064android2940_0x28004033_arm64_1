package hf2;

import android.app.Activity;
import android.view.View;
import com.tencent.mm.sdk.platformtools.m2;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class j0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f261139d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ y0 f261140e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f261141f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Integer f261142g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ Integer f261143h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f261144i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ View f261145m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ di5.l f261146n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j0(y0 y0Var, String str, Integer num, Integer num2, int i16, View view, di5.l lVar, Continuation continuation) {
        super(2, continuation);
        this.f261140e = y0Var;
        this.f261141f = str;
        this.f261142g = num;
        this.f261143h = num2;
        this.f261144i = i16;
        this.f261145m = view;
        this.f261146n = lVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new j0(this.f261140e, this.f261141f, this.f261142g, this.f261143h, this.f261144i, this.f261145m, this.f261146n, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((j0) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f261139d;
        String str = this.f261141f;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            m2.j("Finder.FinderMemberPayUIC", "doPay disableSubscribe", null);
            y0 y0Var = this.f261140e;
            y0Var.f261245e = false;
            y0Var.f261246f = str;
            Activity context = y0Var.getContext();
            String str2 = this.f261141f;
            int iIntValue = this.f261142g.intValue();
            Integer num = this.f261143h;
            int i17 = this.f261144i;
            this.f261139d = 1;
            obj = y0Var.D3(context, str2, iIntValue, num, false, i17, this);
            if (obj == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        b0 b0Var = (b0) obj;
        View view = this.f261145m;
        if (view != null) {
            view.setClickable(true);
        }
        y0 y0Var2 = this.f261140e;
        y0.B3(y0Var2, y0Var2.getContext());
        if (b0Var.f261098a) {
            di5.l lVar = this.f261146n;
            if (lVar != null) {
                lVar.invoke(Boolean.TRUE);
            }
            y0Var2.C3(y0Var2.getContext(), str, false, false);
        }
        return oh5.f0.f319900a;
    }
}
