package cc2;

import android.view.View;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.view.LoadingSwitchBtn;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class s0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public Object f22616d;

    /* renamed from: e, reason: collision with root package name */
    public Object f22617e;

    /* renamed from: f, reason: collision with root package name */
    public int f22618f;

    /* renamed from: g, reason: collision with root package name */
    public /* synthetic */ boolean f22619g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ t0 f22620h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ View f22621i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ LoadingSwitchBtn f22622m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ p8 f22623n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s0(t0 t0Var, View view, LoadingSwitchBtn loadingSwitchBtn, p8 p8Var, Continuation continuation) {
        super(2, continuation);
        this.f22620h = t0Var;
        this.f22621i = view;
        this.f22622m = loadingSwitchBtn;
        this.f22623n = p8Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        s0 s0Var = new s0(this.f22620h, this.f22621i, this.f22622m, this.f22623n, continuation);
        s0Var.f22619g = ((Boolean) obj).booleanValue();
        return s0Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((s0) create(Boolean.valueOf(((Boolean) obj).booleanValue()), (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f22618f;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            boolean z16 = this.f22619g;
            View view = this.f22621i;
            String string = ((TextView) view.findViewById(R.id.onh)).getText().toString();
            View viewFindViewById = view.findViewById(R.id.f41924hx3);
            kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
            t0 t0Var = this.f22620h;
            t0Var.s(string, viewFindViewById, this.f22622m);
            p8 p8Var = this.f22623n;
            this.f22616d = p8Var;
            this.f22617e = t0Var;
            this.f22619g = z16;
            this.f22618f = 1;
            kotlinx.coroutines.r rVar = new kotlinx.coroutines.r(uh5.f.b(this), 1);
            rVar.j();
            p8Var.i(2097152, !z16, t0Var.k(), new r0(p8Var, t0Var, z16, new us4.n(rVar)));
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
