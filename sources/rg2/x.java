package rg2;

import androidx.fragment.app.Fragment;
import com.tencent.mm.plugin.finder.nest.FinderParentRecyclerView;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import org.json.JSONException;

/* loaded from: classes9.dex */
public final class x extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f345847d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f345848e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ z1 f345849f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x(boolean z16, z1 z1Var, Continuation continuation) {
        super(2, continuation);
        this.f345848e = z16;
        this.f345849f = z1Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new x(this.f345848e, this.f345849f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((x) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) throws JSONException {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f345847d;
        z1 z1Var = this.f345849f;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            if (this.f345848e) {
                v2.f345841b = null;
                Fragment fragment = z1Var.f345865b;
                kotlin.jvm.internal.o.g(fragment, "fragment");
                ((t2) d05.z.f207384a.b(fragment).a(t2.class)).M3();
            }
            v2.f345842c = true;
            this.f345847d = 1;
            if (kotlinx.coroutines.j1.b(250L, this) == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        tg2.m mVar = z1Var.f345896t;
        if (mVar != null) {
            FinderParentRecyclerView finderParentRecyclerView = z1Var.f345881j;
            if (finderParentRecyclerView == null) {
                kotlin.jvm.internal.o.o("recyclerView");
                throw null;
            }
            mVar.a(finderParentRecyclerView);
        }
        return oh5.f0.f319900a;
    }
}
