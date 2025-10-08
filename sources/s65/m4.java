package s65;

import com.tencent.mm.view.RefreshLoadMoreLayout;

/* loaded from: classes9.dex */
public final class m4 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ di5.a f352559d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ RefreshLoadMoreLayout f352560e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ q3 f352561f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m4(di5.a aVar, RefreshLoadMoreLayout refreshLoadMoreLayout, q3 q3Var) {
        super(0);
        this.f352559d = aVar;
        this.f352560e = refreshLoadMoreLayout;
        this.f352561f = q3Var;
    }

    @Override // di5.a
    public Object invoke() {
        this.f352559d.invoke();
        o3 actionCallback = this.f352560e.getActionCallback();
        if (actionCallback != null) {
            actionCallback.c(this.f352561f);
        }
        return oh5.f0.f319900a;
    }
}
