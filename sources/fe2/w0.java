package fe2;

import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.live.plugin.ma;
import com.tencent.mm.plugin.finder.live.plugin.ni;
import com.tencent.mm.plugin.finder.live.view.FinderLiveGameWelfareTaskProgressView;

/* loaded from: classes3.dex */
public final class w0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.finder.live.view.k0 f228365d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ l5 f228366e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w0(com.tencent.mm.plugin.finder.live.view.k0 k0Var, l5 l5Var) {
        super(0);
        this.f228365d = k0Var;
        this.f228366e = l5Var;
    }

    @Override // di5.a
    public Object invoke() {
        ViewGroup viewGroup;
        com.tencent.mm.plugin.finder.live.view.k0 k0Var = this.f228365d;
        FrameLayout frameLayout = new FrameLayout(k0Var.getContext());
        ma maVar = this.f228366e.V;
        FinderLiveGameWelfareTaskProgressView finderLiveGameWelfareTaskProgressView = (maVar == null || (viewGroup = maVar.f3734d) == null) ? null : (FinderLiveGameWelfareTaskProgressView) viewGroup.findViewById(R.id.ezi);
        return new ni(frameLayout, finderLiveGameWelfareTaskProgressView instanceof FinderLiveGameWelfareTaskProgressView ? finderLiveGameWelfareTaskProgressView : null, k0Var);
    }
}
