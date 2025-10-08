package cc2;

import android.view.View;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.view.LoadingSwitchBtn;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class x0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public Object f22762d;

    /* renamed from: e, reason: collision with root package name */
    public Object f22763e;

    /* renamed from: f, reason: collision with root package name */
    public int f22764f;

    /* renamed from: g, reason: collision with root package name */
    public /* synthetic */ boolean f22765g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ y0 f22766h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ View f22767i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ LoadingSwitchBtn f22768m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ p8 f22769n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x0(y0 y0Var, View view, LoadingSwitchBtn loadingSwitchBtn, p8 p8Var, Continuation continuation) {
        super(2, continuation);
        this.f22766h = y0Var;
        this.f22767i = view;
        this.f22768m = loadingSwitchBtn;
        this.f22769n = p8Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        x0 x0Var = new x0(this.f22766h, this.f22767i, this.f22768m, this.f22769n, continuation);
        x0Var.f22765g = ((Boolean) obj).booleanValue();
        return x0Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((x0) create(Boolean.valueOf(((Boolean) obj).booleanValue()), (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f22764f;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            boolean z16 = this.f22765g;
            View view = this.f22767i;
            String string = ((TextView) view.findViewById(R.id.c9s)).getText().toString();
            View viewFindViewById = view.findViewById(R.id.hw6);
            kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
            y0 y0Var = this.f22766h;
            y0Var.s(string, viewFindViewById, this.f22768m);
            dc2.e.e(y0Var, false, 1, null);
            p8 p8Var = this.f22769n;
            this.f22762d = p8Var;
            this.f22763e = y0Var;
            this.f22765g = z16;
            this.f22764f = 1;
            kotlinx.coroutines.r rVar = new kotlinx.coroutines.r(uh5.f.b(this), 1);
            rVar.j();
            p8Var.i(512, !z16, y0Var.k(), new w0(z16, p8Var, y0Var, new us4.n(rVar)));
            obj = rVar.i();
            if (obj == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return obj;
    }
}
