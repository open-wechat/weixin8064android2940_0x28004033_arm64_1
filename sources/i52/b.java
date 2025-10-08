package i52;

import android.graphics.Bitmap;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.ProgressBar;
import com.tencent.mm.plugin.finder.feed.ui.fragment.FinderCommentShareDialogFragment;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes2.dex */
public final class b implements oj0.e {

    /* renamed from: a */
    public final /* synthetic */ FinderCommentShareDialogFragment f267037a;

    /* renamed from: b */
    public final /* synthetic */ ViewGroup f267038b;

    /* renamed from: c */
    public final /* synthetic */ ProgressBar f267039c;

    /* renamed from: d */
    public final /* synthetic */ ImageView f267040d;

    public b(FinderCommentShareDialogFragment finderCommentShareDialogFragment, ViewGroup viewGroup, ProgressBar progressBar, ImageView imageView) {
        this.f267037a = finderCommentShareDialogFragment;
        this.f267038b = viewGroup;
        this.f267039c = progressBar;
        this.f267040d = imageView;
    }

    @Override // oj0.e
    public void a(sj0.a aVar, mj0.n nVar, Object obj) {
        Bitmap bitmap = (Bitmap) obj;
        StringBuilder sb6 = new StringBuilder("imageLoader: result:");
        sb6.append(bitmap != null);
        m2.j("FinderCommentShareDialogFragment", sb6.toString(), null);
        boolean z16 = bitmap != null;
        int i16 = FinderCommentShareDialogFragment.f104287n;
        this.f267037a.getClass();
        ah0.v.V(new a(z16, this.f267038b, this.f267040d, this.f267039c));
    }
}
