package s65;

import com.tencent.mm.view.RefreshLoadMoreLayout;

/* loaded from: classes9.dex */
public final class j4 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ di5.a f352523d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ RefreshLoadMoreLayout f352524e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ q3 f352525f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j4(di5.a aVar, RefreshLoadMoreLayout refreshLoadMoreLayout, q3 q3Var) {
        super(0);
        this.f352523d = aVar;
        this.f352524e = refreshLoadMoreLayout;
        this.f352525f = q3Var;
    }

    @Override // di5.a
    public Object invoke() {
        this.f352523d.invoke();
        RefreshLoadMoreLayout refreshLoadMoreLayout = this.f352524e;
        o3 actionCallback = refreshLoadMoreLayout.getActionCallback();
        q3 q3Var = this.f352525f;
        if (actionCallback != null) {
            actionCallback.e(q3Var);
        }
        o3 reportCallback = refreshLoadMoreLayout.getReportCallback();
        if (reportCallback != null) {
            reportCallback.e(q3Var);
        }
        return oh5.f0.f319900a;
    }
}
