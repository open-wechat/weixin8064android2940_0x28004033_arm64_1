package vi2;

import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.post.PostMainUIC;

/* loaded from: classes.dex */
public final class h4 implements tw4.o4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ PostMainUIC f382271d;

    public h4(PostMainUIC postMainUIC) {
        this.f382271d = postMainUIC;
    }

    @Override // tw4.o4
    public final void onCreateMMMenu(tw4.g4 g4Var) {
        if (g4Var.z()) {
            PostMainUIC postMainUIC = this.f382271d;
            g4Var.d(10000, postMainUIC.getContext().getResources().getColor(R.color.f35373ac), postMainUIC.getContext().getResources().getString(R.string.ev_));
        }
    }
}
