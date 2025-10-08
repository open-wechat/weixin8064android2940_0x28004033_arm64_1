package hk1;

import com.tencent.mm.R;
import com.tencent.mm.plugin.brandservice.ui.personalcenter.recentread.BizPCRecentReadUI;
import com.tencent.mm.sdk.platformtools.m2;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import tw4.u7;
import wq4.hq5;
import wq4.rf3;

/* loaded from: classes3.dex */
public final class e0 extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f262352d;

    /* renamed from: e */
    public final /* synthetic */ BizPCRecentReadUI f262353e;

    /* renamed from: f */
    public final /* synthetic */ rf3 f262354f;

    /* renamed from: g */
    public final /* synthetic */ boolean f262355g;

    /* renamed from: h */
    public final /* synthetic */ di5.a f262356h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e0(BizPCRecentReadUI bizPCRecentReadUI, rf3 rf3Var, boolean z16, di5.a aVar, Continuation continuation) {
        super(2, continuation);
        this.f262353e = bizPCRecentReadUI;
        this.f262354f = rf3Var;
        this.f262355g = z16;
        this.f262356h = aVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new e0(this.f262353e, this.f262354f, this.f262355g, this.f262356h, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((e0) create((x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f262352d;
        boolean z16 = this.f262355g;
        BizPCRecentReadUI bizPCRecentReadUI = this.f262353e;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            jk1.m mVar = bizPCRecentReadUI.f88629h;
            this.f262352d = 1;
            mVar.getClass();
            th5.n nVar = new th5.n(uh5.f.b(this));
            new jk1.j(this.f262354f, z16).j().K(new jk1.l(mVar, nVar));
            obj = nVar.a();
            if (obj == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        if (((hq5) obj) == null) {
            m2.j(bizPCRecentReadUI.f88626e, "resp == null", null);
            u7.g(bizPCRecentReadUI.getContext(), bizPCRecentReadUI.getString(R.string.am4));
        } else {
            String string = z16 ? bizPCRecentReadUI.getString(R.string.am3) : bizPCRecentReadUI.getString(R.string.am5);
            kotlin.jvm.internal.o.d(string);
            u7.i(bizPCRecentReadUI.getContext(), string, R.raw.icons_filled_done);
            di5.a aVar2 = this.f262356h;
            if (aVar2 != null) {
                aVar2.invoke();
            }
        }
        return oh5.f0.f319900a;
    }
}
