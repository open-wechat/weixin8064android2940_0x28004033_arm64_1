package cc2;

import com.tencent.mm.R;
import com.tencent.mm.ui.MMActivity;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class v1 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m82.h f22692d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f22693e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ MMActivity f22694f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v1(m82.h hVar, Continuation continuation, String str, MMActivity mMActivity) {
        super(2, continuation);
        this.f22692d = hVar;
        this.f22693e = str;
        this.f22694f = mMActivity;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new v1(this.f22692d, continuation, this.f22693e, this.f22694f);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        v1 v1Var = (v1) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        v1Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        com.tencent.mm.sdk.platformtools.m2.j("AnchorMoreLiveNoticeOption", "createNotice: getLivePrepare error: " + ((m82.a) ((m82.b) this.f22692d).f303333b) + ", source=" + this.f22693e, null);
        tw4.u7.makeText(this.f22694f, R.string.msg_net_error, 0).show();
        return oh5.f0.f319900a;
    }
}
