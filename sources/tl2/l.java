package tl2;

import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.ui.fragment.FinderFavFeedFragment;
import j42.q0;

/* loaded from: classes2.dex */
public final class l implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Bitmap f365454d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ FinderFavFeedFragment f365455e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f365456f;

    public l(Bitmap bitmap, FinderFavFeedFragment finderFavFeedFragment, String str) {
        this.f365454d = bitmap;
        this.f365455e = finderFavFeedFragment;
        this.f365456f = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Bitmap bitmap = this.f365454d;
        if (bitmap != null) {
            String str = this.f365456f;
            FinderFavFeedFragment finderFavFeedFragment = this.f365455e;
            finderFavFeedFragment.d0().setMMTitle(q0.j(str, finderFavFeedFragment.d0(), '#', new BitmapDrawable(bitmap), R.color.a0c, (int) finderFavFeedFragment.d0().getResources().getDimension(R.dimen.f36518cz)));
        }
    }
}
