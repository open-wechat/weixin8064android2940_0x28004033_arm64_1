package se2;

import android.content.Context;
import android.content.res.Resources;
import android.view.ViewGroup;
import com.tencent.mm.R;
import com.tencent.mm.feature.finder.live.v4;
import com.tencent.mm.sdk.platformtools.m2;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import tw4.u7;
import wq4.rv1;

/* loaded from: classes3.dex */
public final class y0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f355169d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f355170e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f355171f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ l1 f355172g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ rv1 f355173h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ ko2.e0 f355174i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y0(String str, String str2, l1 l1Var, rv1 rv1Var, ko2.e0 e0Var, Continuation continuation) {
        super(2, continuation);
        this.f355170e = str;
        this.f355171f = str2;
        this.f355172g = l1Var;
        this.f355173h = rv1Var;
        this.f355174i = e0Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new y0(this.f355170e, this.f355171f, this.f355172g, this.f355173h, this.f355174i, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((y0) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) throws Resources.NotFoundException {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f355169d;
        boolean z16 = true;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            com.tencent.mm.modelbase.i iVarRa = ((v4) ((s00.x0) bv4.n0.c(s00.x0.class))).Ra(this.f355170e, this.f355171f, 1, null, 9999999);
            this.f355169d = 1;
            obj = ch0.h.b(iVarRa, this);
            if (obj == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        boolean zB = fVar.b();
        oh5.f0 f0Var = oh5.f0.f319900a;
        l1 l1Var = this.f355172g;
        if (zB) {
            rv1 rv1Var = this.f355173h;
            kotlin.jvm.internal.o.g(rv1Var, "<this>");
            rv1Var.set(1, 0);
            this.f355174i.w(this.f355170e, rv1Var, null);
            aj0.c.e(l1Var.f355047a.A, aj0.b.f3778l3, null, 2, null);
            return f0Var;
        }
        m2.s(l1Var.f355051e, "reserve notice fail " + this.f355171f + ' ' + fVar.f66520a + ' ' + fVar.f66521b, null);
        ViewGroup viewGroup = l1Var.f355048b;
        Context context = viewGroup.getContext();
        String string = fVar.f66522c;
        if (string != null && string.length() != 0) {
            z16 = false;
        }
        if (z16) {
            string = viewGroup.getContext().getResources().getString(R.string.nlg);
        }
        u7.m(context, string);
        return f0Var;
    }
}
