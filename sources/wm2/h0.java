package wm2;

import com.tencent.mm.plugin.finder.post.PostMainUIC;
import com.tencent.mm.ui.MMActivity;

/* loaded from: classes2.dex */
public final class h0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ j0 f393602d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h0(j0 j0Var) {
        super(0);
        this.f393602d = j0Var;
    }

    @Override // di5.a
    public Object invoke() {
        MMActivity activity = this.f393602d.f393607d;
        kotlin.jvm.internal.o.g(activity, "activity");
        return (PostMainUIC) d05.z.f207384a.a(activity).a(PostMainUIC.class);
    }
}
