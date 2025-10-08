package g72;

import com.tencent.mm.ui.widget.MMSwitchBtn;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.g3;
import kotlinx.coroutines.x0;
import oh5.f0;

/* loaded from: classes9.dex */
public final class d extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ w f236546d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f236547e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(w wVar, int i16, Continuation continuation) {
        super(2, continuation);
        this.f236546d = wVar;
        this.f236547e = i16;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new d(this.f236546d, this.f236547e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        d dVar = (d) create((x0) obj, (Continuation) obj2);
        f0 f0Var = f0.f319900a;
        dVar.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        w wVar = this.f236546d;
        boolean z16 = this.f236547e == 2;
        tb2.e eVar = wVar.H;
        boolean z17 = z16 && !((ae2.e) eVar.a(ae2.e.class)).f2604o;
        MMSwitchBtn mMSwitchBtn = wVar.X;
        if (mMSwitchBtn == null) {
            kotlin.jvm.internal.o.o("earSwitch");
            throw null;
        }
        mMSwitchBtn.setEnabled(z16);
        MMSwitchBtn mMSwitchBtn2 = wVar.X;
        if (mMSwitchBtn2 == null) {
            kotlin.jvm.internal.o.o("earSwitch");
            throw null;
        }
        mMSwitchBtn2.setCheck(z17);
        ((g3) ((ae2.e) eVar.a(ae2.e.class)).f2603n).i(Boolean.valueOf(z17));
        return f0.f319900a;
    }
}
