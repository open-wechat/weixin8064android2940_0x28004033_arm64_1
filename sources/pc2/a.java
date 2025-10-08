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
public final class a extends l implements p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MMPAGView f326513d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ MMRoundCornerImageView f326514e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(MMPAGView mMPAGView, MMRoundCornerImageView mMRoundCornerImageView, Continuation continuation) {
        super(2, continuation);
        this.f326513d = mMPAGView;
        this.f326514e = mMRoundCornerImageView;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new a(this.f326513d, this.f326514e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        a aVar = (a) create((x0) obj, (Continuation) obj2);
        f0 f0Var = f0.f319900a;
        aVar.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        MMPAGView mMPAGView = this.f326513d;
        mMPAGView.g();
        mMPAGView.setVisibility(0);
        this.f326514e.setVisibility(8);
        return f0.f319900a;
    }
}
