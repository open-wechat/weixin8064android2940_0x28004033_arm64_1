package cc2;

import android.view.View;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.view.LoadingSwitchBtn;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class e0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public Object f22172d;

    /* renamed from: e, reason: collision with root package name */
    public Object f22173e;

    /* renamed from: f, reason: collision with root package name */
    public int f22174f;

    /* renamed from: g, reason: collision with root package name */
    public /* synthetic */ boolean f22175g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ f0 f22176h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ View f22177i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ LoadingSwitchBtn f22178m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ p8 f22179n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e0(f0 f0Var, View view, LoadingSwitchBtn loadingSwitchBtn, p8 p8Var, Continuation continuation) {
        super(2, continuation);
        this.f22176h = f0Var;
        this.f22177i = view;
        this.f22178m = loadingSwitchBtn;
        this.f22179n = p8Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        e0 e0Var = new e0(this.f22176h, this.f22177i, this.f22178m, this.f22179n, continuation);
        e0Var.f22175g = ((Boolean) obj).booleanValue();
        return e0Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((e0) create(Boolean.valueOf(((Boolean) obj).booleanValue()), (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f22174f;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            boolean z16 = this.f22175g;
            View view = this.f22177i;
            String string = ((TextView) view.findViewById(R.id.rbp)).getText().toString();
            View viewFindViewById = view.findViewById(R.id.f41920ra4);
            kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
            f0 f0Var = this.f22176h;
            f0Var.s(string, viewFindViewById, this.f22178m);
            p8 p8Var = this.f22179n;
            this.f22172d = p8Var;
            this.f22173e = f0Var;
            this.f22175g = z16;
            this.f22174f = 1;
            kotlinx.coroutines.r rVar = new kotlinx.coroutines.r(uh5.f.b(this), 1);
            rVar.j();
            p8Var.i(8388608, z16, f0Var.k(), new d0(p8Var, f0Var, z16, new us4.n(rVar)));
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
