package androidx.compose.ui.platform;

import android.view.View;
import com.tencent.mm.R;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes12.dex */
public final class g5 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f6251d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ j1.a4 f6252e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ View f6253f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g5(j1.a4 a4Var, View view, Continuation continuation) {
        super(2, continuation);
        this.f6252e = a4Var;
        this.f6253f = view;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new g5(this.f6252e, this.f6253f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((g5) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f6251d;
        oh5.f0 f0Var = oh5.f0.f319900a;
        j1.a4 a4Var = this.f6252e;
        View view = this.f6253f;
        try {
            if (i16 == 0) {
                ResultKt.throwOnFailure(obj);
                this.f6251d = 1;
                Object objJ = kotlinx.coroutines.flow.l.j(a4Var.f275548o, new j1.r3(null), this);
                if (objJ != aVar) {
                    objJ = f0Var;
                }
                if (objJ == aVar) {
                    return aVar;
                }
            } else {
                if (i16 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            if (p5.b(view) == a4Var) {
                view.setTag(R.id.f39774ux, null);
            }
            return f0Var;
        } finally {
            if (p5.b(view) == a4Var) {
                view.setTag(R.id.f39774ux, null);
            }
        }
    }
}
