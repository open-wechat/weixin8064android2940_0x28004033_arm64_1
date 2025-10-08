package cc2;

import android.view.View;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.view.LoadingSwitchBtn;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class c extends vh5.l implements di5.p {

    /* renamed from: d */
    public Object f22115d;

    /* renamed from: e */
    public Object f22116e;

    /* renamed from: f */
    public int f22117f;

    /* renamed from: g */
    public /* synthetic */ boolean f22118g;

    /* renamed from: h */
    public final /* synthetic */ d f22119h;

    /* renamed from: i */
    public final /* synthetic */ View f22120i;

    /* renamed from: m */
    public final /* synthetic */ LoadingSwitchBtn f22121m;

    /* renamed from: n */
    public final /* synthetic */ p8 f22122n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(d dVar, View view, LoadingSwitchBtn loadingSwitchBtn, p8 p8Var, Continuation continuation) {
        super(2, continuation);
        this.f22119h = dVar;
        this.f22120i = view;
        this.f22121m = loadingSwitchBtn;
        this.f22122n = p8Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        c cVar = new c(this.f22119h, this.f22120i, this.f22121m, this.f22122n, continuation);
        cVar.f22118g = ((Boolean) obj).booleanValue();
        return cVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((c) create(Boolean.valueOf(((Boolean) obj).booleanValue()), (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f22117f;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            boolean z16 = this.f22118g;
            View view = this.f22120i;
            String string = ((TextView) view.findViewById(R.id.u25)).getText().toString();
            View viewFindViewById = view.findViewById(R.id.tbn);
            kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
            d dVar = this.f22119h;
            dVar.s(string, viewFindViewById, this.f22121m);
            p8 p8Var = this.f22122n;
            this.f22115d = p8Var;
            this.f22116e = dVar;
            this.f22118g = z16;
            this.f22117f = 1;
            kotlinx.coroutines.r rVar = new kotlinx.coroutines.r(uh5.f.b(this), 1);
            rVar.j();
            p8Var.i(536870912, !z16, dVar.k(), new b(p8Var, dVar, new us4.n(rVar)));
            if (rVar.i() == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return Boolean.TRUE;
    }
}
