package a12;

import android.content.res.Resources;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.plugin.fav.ui.widget.FavTopTagPanel;
import com.tencent.mm.ui.widget.imageview.WeImageView;

/* loaded from: classes2.dex */
public final class h0 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ FavTopTagPanel f455d;

    /* renamed from: e */
    public final /* synthetic */ WeImageView f456e;

    public h0(FavTopTagPanel favTopTagPanel, WeImageView weImageView) {
        this.f455d = favTopTagPanel;
        this.f456e = weImageView;
    }

    @Override // java.lang.Runnable
    public final void run() throws Resources.NotFoundException {
        FavTopTagPanel favTopTagPanel = this.f455d;
        int iF = is4.a.f(favTopTagPanel.getContext(), R.dimen.dv);
        favTopTagPanel.getClass();
        WeImageView weImageView = this.f456e;
        Object parent = weImageView.getParent();
        kotlin.jvm.internal.o.e(parent, "null cannot be cast to non-null type android.view.View");
        View view = (View) parent;
        view.post(new i0(weImageView, iF, view));
    }
}
