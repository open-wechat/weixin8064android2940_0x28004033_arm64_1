package l52;

import android.graphics.Bitmap;
import android.widget.ImageView;
import com.tencent.mm.plugin.finder.floatball.FinderLiveFeedMiniView;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes.dex */
public final class g0 implements oj0.e {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ImageView f295900a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ FinderLiveFeedMiniView f295901b;

    public g0(ImageView imageView, FinderLiveFeedMiniView finderLiveFeedMiniView) {
        this.f295900a = imageView;
        this.f295901b = finderLiveFeedMiniView;
    }

    @Override // oj0.e
    public void a(sj0.a aVar, mj0.n nVar, Object obj) {
        de5.c cVarJ;
        Bitmap bitmap = (Bitmap) obj;
        if (bitmap != null) {
            ImageView imageView = this.f295900a;
            FinderLiveFeedMiniView finderLiveFeedMiniView = this.f295901b;
            rd5.u0 u0Var = rd5.t0.f344539d;
            f0 f0Var = new f0(bitmap, imageView, finderLiveFeedMiniView);
            rd5.t0 t0Var = (rd5.t0) u0Var;
            t0Var.getClass();
            cVarJ = t0Var.j(f0Var, 0L);
        } else {
            cVarJ = null;
        }
        if (cVarJ == null) {
            m2.j("FinderLiveFeedMiniView", "loadBackgroundImage resource is empty!", null);
        }
    }
}
