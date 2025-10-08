package p72;

import android.content.Context;
import android.content.Intent;
import android.view.MenuItem;
import com.tencent.mm.plugin.finder.live.controller.screenshotshare.view.ShellView;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.MMFragmentActivity;
import com.tencent.mm.ui.widget.dialog.i1;
import tw4.t4;

/* loaded from: classes.dex */
public final class j implements t4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ i1 f325615d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f325616e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ ShellView f325617f;

    public j(i1 i1Var, String str, ShellView shellView) {
        this.f325615d = i1Var;
        this.f325616e = str;
        this.f325617f = shellView;
    }

    @Override // tw4.t4
    public final void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        Integer numValueOf = menuItem != null ? Integer.valueOf(menuItem.getItemId()) : null;
        ShellView shellView = this.f325617f;
        String str = this.f325616e;
        if (numValueOf != null && numValueOf.intValue() == 0) {
            int i17 = ShellView.f105746i;
            Intent intent = new Intent();
            intent.putExtra("Retr_File_Name", str);
            intent.putExtra("Retr_Compress_Type", 0);
            intent.putExtra("Retr_Msg_Type", 0);
            Context context = shellView.getContext();
            kotlin.jvm.internal.o.e(context, "null cannot be cast to non-null type com.tencent.mm.ui.MMFragmentActivity");
            oq4.l.x((MMFragmentActivity) context, ".ui.transmit.MsgRetransmitUI", intent, 1014, m.f325624d);
        } else if (numValueOf != null && numValueOf.intValue() == 1) {
            int i18 = ShellView.f105746i;
            Intent intent2 = new Intent();
            intent2.putExtra("Ksnsupload_type", 0);
            intent2.putExtra("sns_kemdia_path", str);
            Context context2 = shellView.getContext();
            kotlin.jvm.internal.o.e(context2, "null cannot be cast to non-null type com.tencent.mm.ui.MMActivity");
            oq4.l.w((MMActivity) context2, ".plugin.sns.ui.SnsUploadUI", intent2, 1017, n.f325625d);
        }
        this.f325615d.t();
    }
}
