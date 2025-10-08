package c52;

import android.view.View;
import android.widget.TextView;
import c75.s0;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.video.FinderFullSeekBarLayout;
import com.tencent.mm.ui.widget.imageview.WeImageView;

/* loaded from: classes2.dex */
public final class r {

    /* renamed from: a, reason: collision with root package name */
    public static final r f19660a = new r();

    public final void a(s0 holder) {
        kotlin.jvm.internal.o.g(holder, "holder");
        int iD = is4.a.d(holder.f20431e, R.color.f35821mr);
        WeImageView weImageView = (WeImageView) holder.n(R.id.h6b);
        if (weImageView != null) {
            weImageView.s(R.raw.finder_full_comment_outlined, R.color.f36083u6);
            weImageView.setIconColor(iD);
        }
        View viewN = holder.n(R.id.c79);
        if (viewN != null) {
            viewN.setEnabled(false);
        }
        TextView textView = (TextView) holder.n(R.id.c6s);
        if (textView != null) {
            textView.setTextColor(iD);
        }
        WeImageView weImageView2 = (WeImageView) holder.n(R.id.h6i);
        if (weImageView2 != null) {
            weImageView2.setIconColor(iD);
        }
        View viewN2 = holder.n(R.id.a_x);
        if (viewN2 != null) {
            viewN2.setEnabled(false);
        }
        TextView textView2 = (TextView) holder.n(R.id.i1g);
        if (textView2 != null) {
            textView2.setTextColor(iD);
        }
        View viewN3 = holder.n(R.id.ghd);
        if (viewN3 == null || !(viewN3 instanceof FinderFullSeekBarLayout)) {
            return;
        }
        ((FinderFullSeekBarLayout) viewN3).setHidePrivateLike(true);
    }
}
