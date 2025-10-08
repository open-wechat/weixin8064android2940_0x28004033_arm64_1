package hf2;

import android.app.Activity;
import android.view.View;
import android.widget.Button;
import com.tencent.mm.sdk.platformtools.m2;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class m0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f261172d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f261173e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ y0 f261174f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f261175g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ Integer f261176h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ Integer f261177i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ int f261178m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ Button f261179n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ View f261180o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ View f261181p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ di5.l f261182q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m0(boolean z16, y0 y0Var, String str, Integer num, Integer num2, int i16, Button button, View view, View view2, di5.l lVar, Continuation continuation) {
        super(2, continuation);
        this.f261173e = z16;
        this.f261174f = y0Var;
        this.f261175g = str;
        this.f261176h = num;
        this.f261177i = num2;
        this.f261178m = i16;
        this.f261179n = button;
        this.f261180o = view;
        this.f261181p = view2;
        this.f261182q = lVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new m0(this.f261173e, this.f261174f, this.f261175g, this.f261176h, this.f261177i, this.f261178m, this.f261179n, this.f261180o, this.f261181p, this.f261182q, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((m0) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        Object objD3;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f261172d;
        String str = this.f261175g;
        boolean z16 = this.f261173e;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            m2.j("Finder.FinderMemberPayUIC", "doPay subscribe: " + z16, null);
            y0 y0Var = this.f261174f;
            y0Var.f261245e = false;
            y0Var.f261246f = str;
            Activity context = y0Var.getContext();
            String str2 = this.f261175g;
            int iIntValue = this.f261176h.intValue();
            Integer num = this.f261177i;
            boolean z17 = this.f261173e;
            int i17 = this.f261178m;
            this.f261172d = 1;
            objD3 = y0Var.D3(context, str2, iIntValue, num, z17, i17, this);
            if (objD3 == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            objD3 = obj;
        }
        b0 b0Var = (b0) objD3;
        y0 y0Var2 = this.f261174f;
        y0Var2.f261247g = false;
        this.f261179n.setClickable(true);
        this.f261180o.setClickable(true);
        this.f261181p.setClickable(true);
        if (z16) {
            y0Var2.f261245e = b0Var.f261098a;
        } else {
            y0.B3(y0Var2, y0Var2.getContext());
            if (b0Var.f261098a) {
                y0Var2.C3(y0Var2.getContext(), str, false, false);
            }
        }
        di5.l lVar = this.f261182q;
        if (lVar != null) {
            lVar.invoke(Boolean.valueOf(b0Var.f261098a));
        }
        return oh5.f0.f319900a;
    }
}
