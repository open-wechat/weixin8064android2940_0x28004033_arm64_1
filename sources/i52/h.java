package i52;

import android.content.Context;
import android.graphics.Bitmap;
import android.view.MenuItem;
import android.view.View;
import com.tencent.mm.plugin.finder.feed.ui.fragment.FinderCommentShareDialogFragment;
import dz0.d2;
import dz0.pa;
import java.io.IOException;
import tw4.t4;

/* loaded from: classes3.dex */
public final class h implements t4 {

    /* renamed from: d */
    public final /* synthetic */ FinderCommentShareDialogFragment f267068d;

    /* renamed from: e */
    public final /* synthetic */ View f267069e;

    public h(FinderCommentShareDialogFragment finderCommentShareDialogFragment, View view) {
        this.f267068d = finderCommentShareDialogFragment;
        this.f267069e = view;
    }

    @Override // tw4.t4
    public final void onMMMenuItemSelected(MenuItem menuItem, int i16) throws IOException {
        Bitmap bitmapW;
        int itemId = menuItem.getItemId();
        FinderCommentShareDialogFragment finderCommentShareDialogFragment = this.f267068d;
        if (itemId == 20011) {
            View container = this.f267069e;
            kotlin.jvm.internal.o.f(container, "$container");
            int i17 = FinderCommentShareDialogFragment.f104287n;
            Context context = finderCommentShareDialogFragment.getContext();
            if (context != null && (bitmapW = com.tencent.mm.sdk.platformtools.x.W(container)) != null) {
                String strKa = ((d2) ((pa) bv4.n0.c(pa.class))).Ka();
                com.tencent.mm.sdk.platformtools.x.z0(bitmapW, 80, Bitmap.CompressFormat.JPEG, strKa, true);
                ((m70.g) ((n70.b0) bv4.n0.c(n70.b0.class))).aa(context, strKa, new q(context));
            }
        }
        finderCommentShareDialogFragment.dismiss();
    }
}
