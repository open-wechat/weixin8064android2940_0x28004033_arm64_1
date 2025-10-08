package v52;

import android.widget.FrameLayout;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.live.FinderLiveViewCallback;

/* loaded from: classes3.dex */
public final class g4 implements bd2.k {

    /* renamed from: a, reason: collision with root package name */
    public final float f378484a;

    /* renamed from: b, reason: collision with root package name */
    public final float f378485b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ FinderLiveViewCallback f378486c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ bd2.q f378487d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ xd2.n f378488e;

    public g4(FrameLayout frameLayout, FinderLiveViewCallback finderLiveViewCallback, bd2.q qVar, xd2.n nVar) {
        this.f378486c = finderLiveViewCallback;
        this.f378487d = qVar;
        this.f378488e = nVar;
        this.f378484a = frameLayout.getContext().getResources().getDimension(R.dimen.f36530db);
        this.f378485b = frameLayout.getContext().getResources().getDimension(R.dimen.f36462bl);
    }
}
