package oz2;

import com.tencent.mm.view.recyclerview.WxLinearLayoutManager;

/* loaded from: classes3.dex */
public final class e5 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ i5 f323302d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e5(i5 i5Var) {
        super(0);
        this.f323302d = i5Var;
    }

    @Override // di5.a
    public Object invoke() {
        return new WxLinearLayoutManager(this.f323302d.getContext());
    }
}
