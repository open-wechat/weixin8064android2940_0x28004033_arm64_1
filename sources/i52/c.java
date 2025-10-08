package i52;

import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.ProgressBar;
import com.tencent.mm.autogen.mmdata.rpt.FinderCommentResourceLoadingStruct;
import com.tencent.mm.plugin.finder.feed.ui.fragment.FinderCommentShareDialogFragment;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes13.dex */
public final class c implements oj0.a {

    /* renamed from: a */
    public final /* synthetic */ FinderCommentShareDialogFragment f267043a;

    /* renamed from: b */
    public final /* synthetic */ ViewGroup f267044b;

    /* renamed from: c */
    public final /* synthetic */ ProgressBar f267045c;

    /* renamed from: d */
    public final /* synthetic */ ImageView f267046d;

    /* renamed from: e */
    public final /* synthetic */ long f267047e;

    /* renamed from: f */
    public final /* synthetic */ long f267048f;

    /* renamed from: g */
    public final /* synthetic */ long f267049g;

    /* renamed from: h */
    public final /* synthetic */ String f267050h;

    /* renamed from: i */
    public final /* synthetic */ String f267051i;

    /* renamed from: j */
    public final /* synthetic */ kotlin.jvm.internal.g0 f267052j;

    public c(FinderCommentShareDialogFragment finderCommentShareDialogFragment, ViewGroup viewGroup, ProgressBar progressBar, ImageView imageView, long j16, long j17, long j18, String str, String str2, kotlin.jvm.internal.g0 g0Var) {
        this.f267043a = finderCommentShareDialogFragment;
        this.f267044b = viewGroup;
        this.f267045c = progressBar;
        this.f267046d = imageView;
        this.f267047e = j16;
        this.f267048f = j17;
        this.f267049g = j18;
        this.f267050h = str;
        this.f267051i = str2;
        this.f267052j = g0Var;
    }

    @Override // oj0.a
    public final void a(boolean z16, Object[] objArr) {
        m2.j("FinderCommentShareDialogFragment", "imageLoader: download:" + z16, null);
        FinderCommentResourceLoadingStruct finderCommentResourceLoadingStruct = new FinderCommentResourceLoadingStruct();
        finderCommentResourceLoadingStruct.q(ah0.v.t(this.f267047e));
        finderCommentResourceLoadingStruct.p(ah0.v.t(this.f267048f));
        finderCommentResourceLoadingStruct.f53840f = 2L;
        finderCommentResourceLoadingStruct.f53841g = !z16 ? 1L : 0L;
        finderCommentResourceLoadingStruct.f53842h = System.currentTimeMillis() - this.f267049g;
        finderCommentResourceLoadingStruct.f53843i = finderCommentResourceLoadingStruct.b("Url", this.f267050h, true);
        finderCommentResourceLoadingStruct.f53846l = finderCommentResourceLoadingStruct.b("Token", this.f267051i, true);
        finderCommentResourceLoadingStruct.f53844j = this.f267052j.f292780d;
        finderCommentResourceLoadingStruct.k();
        com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(2091L, z16 ? 2L : 3L, 1L, false);
        int i16 = FinderCommentShareDialogFragment.f104287n;
        this.f267043a.getClass();
        ah0.v.V(new a(z16, this.f267044b, this.f267046d, this.f267045c));
    }
}
