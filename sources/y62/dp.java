package y62;

import com.tencent.mm.view.recyclerview.WxRecyclerAdapter;

/* loaded from: classes9.dex */
public final class dp extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ er f430481d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dp(er erVar) {
        super(0);
        this.f430481d = erVar;
    }

    @Override // di5.a
    public Object invoke() {
        er erVar = this.f430481d;
        if (erVar.f430569y.size() == 1) {
            erVar.f430569y.remove(0);
            WxRecyclerAdapter wxRecyclerAdapter = erVar.f430559o;
            if (wxRecyclerAdapter != null) {
                wxRecyclerAdapter.notifyItemRemoved(0);
            }
            d72.c0 c0Var = erVar.K;
            if (c0Var != null) {
                c0Var.c(8);
            }
        }
        return oh5.f0.f319900a;
    }
}
