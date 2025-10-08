package vi2;

import com.tencent.mm.plugin.finder.view.FinderPostTextModifyView;

/* loaded from: classes2.dex */
public final class o0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ u0 f382324d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o0(u0 u0Var) {
        super(0);
        this.f382324d = u0Var;
    }

    @Override // di5.a
    public Object invoke() {
        FinderPostTextModifyView finderPostTextModifyView = this.f382324d.G;
        if (finderPostTextModifyView != null) {
            finderPostTextModifyView.setVisibility(0);
        }
        return oh5.f0.f319900a;
    }
}
