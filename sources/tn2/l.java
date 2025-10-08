package tn2;

import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;
import di5.p;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import kotlinx.coroutines.y0;
import oh5.f0;

/* loaded from: classes2.dex */
public final class l extends vh5.l implements p {

    /* renamed from: d, reason: collision with root package name */
    public int f366014d;

    /* renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f366015e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ di5.l f366016f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ n f366017g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ View f366018h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(di5.l lVar, n nVar, View view, Continuation continuation) {
        super(2, continuation);
        this.f366016f = lVar;
        this.f366017g = nVar;
        this.f366018h = view;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        l lVar = new l(this.f366016f, this.f366017g, this.f366018h, continuation);
        lVar.f366015e = obj;
        return lVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((l) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        x0 x0Var;
        View viewFindViewById;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f366014d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            x0 x0Var2 = (x0) this.f366015e;
            this.f366015e = x0Var2;
            this.f366014d = 1;
            Object objInvoke = this.f366016f.invoke(this);
            if (objInvoke == aVar) {
                return aVar;
            }
            x0Var = x0Var2;
            obj = objInvoke;
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            x0Var = (x0) this.f366015e;
            ResultKt.throwOnFailure(obj);
        }
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        boolean zH = y0.h(x0Var);
        f0 f0Var = f0.f319900a;
        if (!zH) {
            m2.s("Finder.TimelineDrawerBuilder", "showLastViewedAnchor scope canceled", null);
            return f0Var;
        }
        if (this.f366017g.D != null && (viewFindViewById = this.f366018h.findViewById(R.id.hk9)) != null) {
            viewFindViewById.setRotation(zBooleanValue ? 0.0f : 180.0f);
        }
        return f0Var;
    }
}
