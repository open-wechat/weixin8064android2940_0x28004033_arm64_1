package i52;

import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.view.MenuItem;
import android.view.View;
import com.tencent.mm.plugin.finder.feed.ui.fragment.FinderCommentShareDialogFragment;
import com.tencent.mm.ui.MMFragmentActivity;
import dz0.d2;
import dz0.pa;
import fk2.x1;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import ph5.c1;
import tw4.t4;

/* loaded from: classes3.dex */
public final class g implements t4 {

    /* renamed from: d */
    public final /* synthetic */ FinderCommentShareDialogFragment f267064d;

    /* renamed from: e */
    public final /* synthetic */ View f267065e;

    public g(FinderCommentShareDialogFragment finderCommentShareDialogFragment, View view) {
        this.f267064d = finderCommentShareDialogFragment;
        this.f267065e = view;
    }

    @Override // tw4.t4
    public final void onMMMenuItemSelected(MenuItem menuItem, int i16) throws IllegalAccessException, NoSuchMethodException, SecurityException, IOException, IllegalArgumentException, InvocationTargetException {
        Context context;
        Context context2;
        int itemId = menuItem.getItemId();
        View container = this.f267065e;
        FinderCommentShareDialogFragment finderCommentShareDialogFragment = this.f267064d;
        if (itemId == 20002) {
            kotlin.jvm.internal.o.f(container, "$container");
            int i17 = FinderCommentShareDialogFragment.f104287n;
            finderCommentShareDialogFragment.getClass();
            Bitmap bitmapW = com.tencent.mm.sdk.platformtools.x.W(container);
            if (bitmapW != null && (context = finderCommentShareDialogFragment.getContext()) != null) {
                String strKa = ((d2) ((pa) bv4.n0.c(pa.class))).Ka();
                com.tencent.mm.sdk.platformtools.x.z0(bitmapW, 80, Bitmap.CompressFormat.JPEG, strKa, true);
                Intent intent = new Intent();
                intent.putExtra("Retr_File_Name", strKa);
                intent.putExtra("Retr_Compress_Type", 0);
                intent.putExtra("Retr_Msg_Type", 0);
                intent.putExtra("sourceImgInfo", finderCommentShareDialogFragment.S());
                oq4.l.x((MMFragmentActivity) context, ".ui.transmit.MsgRetransmitUI", intent, 1014, new v(context));
            }
        } else if (itemId == 20003) {
            kotlin.jvm.internal.o.f(container, "$container");
            int i18 = FinderCommentShareDialogFragment.f104287n;
            finderCommentShareDialogFragment.getClass();
            Bitmap bitmapW2 = com.tencent.mm.sdk.platformtools.x.W(container);
            if (bitmapW2 != null && (context2 = finderCommentShareDialogFragment.getContext()) != null) {
                String strKa2 = ((d2) ((pa) bv4.n0.c(pa.class))).Ka();
                com.tencent.mm.sdk.platformtools.x.z0(bitmapW2, 80, Bitmap.CompressFormat.JPEG, strKa2, true);
                Intent intent2 = new Intent();
                intent2.putExtra("Ksnsupload_type", 0);
                intent2.putExtra("sns_kemdia_path", strKa2);
                intent2.putExtra("KFinder_source_url", finderCommentShareDialogFragment.S().f67117d);
                oq4.l.j(context2, "sns", ".ui.SnsUploadUI", intent2, null);
                x1.g(x1.f230685a, context2, "share_comment", false, c1.j(new oh5.l("result", 0), new oh5.l("share_dst_scene", 1)), 4, null);
            }
        }
        finderCommentShareDialogFragment.dismiss();
    }
}
