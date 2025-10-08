package s72;

import com.tencent.mm.rfx.RfxPagFile;
import com.tencent.mm.view.MMPAGView;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import org.libpag.PAGFile;

/* loaded from: classes2.dex */
public final class v4 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MMPAGView f353423d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v4(MMPAGView mMPAGView, Continuation continuation) {
        super(2, continuation);
        this.f353423d = mMPAGView;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new v4(this.f353423d, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        v4 v4Var = (v4) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        v4Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        MMPAGView mMPAGView = this.f353423d;
        mMPAGView.d();
        mMPAGView.setRepeatCount(0);
        if (mMPAGView.getUseRfx()) {
            mMPAGView.setComposition(RfxPagFile.Load(mMPAGView.getContext().getAssets(), "finder_live_click_guide.pag"));
        } else {
            mMPAGView.setComposition(PAGFile.Load(mMPAGView.getContext().getAssets(), "finder_live_click_guide.pag"));
        }
        return oh5.f0.f319900a;
    }
}
