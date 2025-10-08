package rq0;

import com.tencent.mm.mj_publisher.finder.movie_composing.panel.base.BaseComposingPanel;

/* loaded from: classes6.dex */
public final class x extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ d0 f348464d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x(d0 d0Var) {
        super(0);
        this.f348464d = d0Var;
    }

    @Override // di5.a
    public Object invoke() {
        BaseComposingPanel baseComposingPanel;
        d0 d0Var = this.f348464d;
        if (d0Var.Q3().R3() && (baseComposingPanel = d0Var.Q3().f65158w) != null) {
            baseComposingPanel.e(false, true);
        }
        return oh5.f0.f319900a;
    }
}
