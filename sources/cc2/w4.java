package cc2;

import android.view.View;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.view.LoadingSwitchBtn;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class w4 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public Object f22745d;

    /* renamed from: e, reason: collision with root package name */
    public Object f22746e;

    /* renamed from: f, reason: collision with root package name */
    public int f22747f;

    /* renamed from: g, reason: collision with root package name */
    public /* synthetic */ boolean f22748g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ x4 f22749h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ View f22750i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ LoadingSwitchBtn f22751m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ p8 f22752n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w4(x4 x4Var, View view, LoadingSwitchBtn loadingSwitchBtn, p8 p8Var, Continuation continuation) {
        super(2, continuation);
        this.f22749h = x4Var;
        this.f22750i = view;
        this.f22751m = loadingSwitchBtn;
        this.f22752n = p8Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        w4 w4Var = new w4(this.f22749h, this.f22750i, this.f22751m, this.f22752n, continuation);
        w4Var.f22748g = ((Boolean) obj).booleanValue();
        return w4Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((w4) create(Boolean.valueOf(((Boolean) obj).booleanValue()), (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f22747f;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            boolean z16 = this.f22748g;
            View view = this.f22750i;
            String string = ((TextView) view.findViewById(R.id.rbp)).getText().toString();
            View viewFindViewById = view.findViewById(R.id.f41920ra4);
            kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
            x4 x4Var = this.f22749h;
            x4Var.s(string, viewFindViewById, this.f22751m);
            p8 p8Var = this.f22752n;
            this.f22745d = p8Var;
            this.f22746e = x4Var;
            this.f22748g = z16;
            this.f22747f = 1;
            kotlinx.coroutines.r rVar = new kotlinx.coroutines.r(uh5.f.b(this), 1);
            rVar.j();
            p8Var.i(8388608, z16, true, new v4(p8Var, x4Var, new us4.n(rVar)));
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
