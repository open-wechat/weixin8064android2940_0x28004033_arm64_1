package fk2;

import com.tencent.mm.plugin.finder.viewmodel.component.FinderHomeUIC;
import com.tencent.mm.ui.MMFragmentActivity;

/* loaded from: classes2.dex */
public final class b1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ MMFragmentActivity f230217d;

    /* renamed from: e */
    public final /* synthetic */ f1 f230218e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b1(MMFragmentActivity mMFragmentActivity, f1 f1Var) {
        super(0);
        this.f230217d = mMFragmentActivity;
        this.f230218e = f1Var;
    }

    @Override // di5.a
    public Object invoke() {
        MMFragmentActivity activity = this.f230217d;
        kotlin.jvm.internal.o.g(activity, "activity");
        return ((FinderHomeUIC) d05.z.f207384a.a(activity).a(FinderHomeUIC.class)).E3(((Number) ((oh5.n) this.f230218e.E).getValue()).intValue());
    }
}
