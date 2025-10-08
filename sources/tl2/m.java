package tl2;

import android.graphics.Bitmap;
import com.tencent.mm.plugin.finder.ui.fragment.FinderFavFeedFragment;
import rd5.t0;

/* loaded from: classes2.dex */
public final class m implements oj0.e {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ FinderFavFeedFragment f365457a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f365458b;

    public m(FinderFavFeedFragment finderFavFeedFragment, String str) {
        this.f365457a = finderFavFeedFragment;
        this.f365458b = str;
    }

    @Override // oj0.e
    public void a(sj0.a aVar, mj0.n nVar, Object obj) {
        ((t0) t0.f344539d).B(new l((Bitmap) obj, this.f365457a, this.f365458b));
    }
}
