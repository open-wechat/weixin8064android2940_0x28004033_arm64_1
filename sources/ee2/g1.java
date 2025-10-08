package ee2;

import android.widget.FrameLayout;
import com.tencent.mm.plugin.finder.live.plugin.ni;
import com.tencent.mm.plugin.finder.live.view.FinderLiveGameWelfareTaskProgressView;

/* loaded from: classes3.dex */
public final class g1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ td2.b f220620d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ FinderLiveGameWelfareTaskProgressView f220621e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g1(td2.b bVar, FinderLiveGameWelfareTaskProgressView finderLiveGameWelfareTaskProgressView) {
        super(0);
        this.f220620d = bVar;
        this.f220621e = finderLiveGameWelfareTaskProgressView;
    }

    @Override // di5.a
    public Object invoke() {
        td2.b bVar = this.f220620d;
        return new ni(new FrameLayout(bVar.getContext()), this.f220621e, bVar);
    }
}
