package pc2;

import com.tencent.mm.ui.widget.MMRoundCornerImageView;
import com.tencent.mm.view.MMPAGView;
import di5.p;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import oh5.f0;
import vh5.l;

/* loaded from: classes2.dex */
public final class b extends l implements p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MMRoundCornerImageView f326515d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ MMPAGView f326516e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(MMRoundCornerImageView mMRoundCornerImageView, MMPAGView mMPAGView, Continuation continuation) {
        super(2, continuation);
        this.f326515d = mMRoundCornerImageView;
        this.f326516e = mMPAGView;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new b(this.f326515d, this.f326516e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        b bVar = (b) create((x0) obj, (Continuation) obj2);
        f0 f0Var = f0.f319900a;
        bVar.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        this.f326515d.setVisibility(0);
        this.f326516e.setVisibility(8);
        return f0.f319900a;
    }
}
