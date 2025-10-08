package vi2;

import android.content.res.Resources;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.post.PostMainUIC;
import gf5.yk;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import tw4.u7;

/* loaded from: classes2.dex */
public final class e3 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ PostMainUIC f382223d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ oh5.l f382224e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e3(PostMainUIC postMainUIC, oh5.l lVar, Continuation continuation) {
        super(2, continuation);
        this.f382223d = postMainUIC;
        this.f382224e = lVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new e3(this.f382223d, this.f382224e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) throws Resources.NotFoundException {
        e3 e3Var = (e3) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        e3Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) throws Resources.NotFoundException {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        PostMainUIC postMainUIC = this.f382223d;
        postMainUIC.Y3();
        oh5.l lVar = this.f382224e;
        String string = (String) lVar.f319908e;
        if (((Boolean) lVar.f319907d).booleanValue()) {
            PostMainUIC.C3(postMainUIC, yk.FinderModifyFeedRetSuc);
            postMainUIC.getActivity().finish();
        } else {
            PostMainUIC.C3(postMainUIC, yk.FinderModifyFeedRetFail);
            if (string == null || string.length() == 0) {
                string = postMainUIC.getActivity().getResources().getString(R.string.nfy);
            }
        }
        if (!(string == null || string.length() == 0)) {
            u7.m(postMainUIC.getActivity(), string);
        }
        return oh5.f0.f319900a;
    }
}
