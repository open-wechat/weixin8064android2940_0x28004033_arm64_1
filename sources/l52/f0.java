package l52;

import android.graphics.Bitmap;
import android.widget.ImageView;
import com.tencent.mm.plugin.finder.floatball.FinderLiveFeedMiniView;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.ui.oj;

/* loaded from: classes.dex */
public final class f0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Bitmap f295894d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ImageView f295895e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ FinderLiveFeedMiniView f295896f;

    public f0(Bitmap bitmap, ImageView imageView, FinderLiveFeedMiniView finderLiveFeedMiniView) {
        this.f295894d = bitmap;
        this.f295895e = imageView;
        this.f295896f = finderLiveFeedMiniView;
    }

    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        Bitmap bitmap = this.f295894d;
        ah0.v.V(new e0(this.f295895e, this.f295896f, com.tencent.mm.sdk.platformtools.x.N(bitmap, bitmap.getHeight(), (int) (bitmap.getHeight() / (oj.h(a3.f181960a).y / oj.h(a3.f181960a).x)), true, false)));
    }
}
