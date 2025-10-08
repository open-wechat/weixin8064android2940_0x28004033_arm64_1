package xm2;

import android.graphics.Bitmap;
import com.tencent.mm.plugin.finder.video.FinderLivePlayView;

/* loaded from: classes9.dex */
public final class u3 implements oj0.e {

    /* renamed from: a */
    public final /* synthetic */ FinderLivePlayView f425219a;

    public u3(FinderLivePlayView finderLivePlayView) {
        this.f425219a = finderLivePlayView;
    }

    @Override // oj0.e
    public void a(sj0.a aVar, mj0.n nVar, Object obj) {
        ah0.v.V(new t3((Bitmap) obj, this.f425219a));
    }
}
