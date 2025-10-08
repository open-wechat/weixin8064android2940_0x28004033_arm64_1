package b72;

import android.content.Context;
import android.content.Intent;
import android.view.MenuItem;
import bv4.n0;
import com.tencent.mm.plugin.finder.live.controller.anchormilestoneshare.view.AnchorMilestoneShareView;
import com.tencent.mm.protocal.protobuf.FinderContact;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.MMFragmentActivity;
import com.tencent.mm.ui.widget.dialog.i1;
import dz0.w6;
import pp2.f5;
import tw4.t4;
import v80.d2;
import w80.i2;

/* loaded from: classes.dex */
public final class e implements t4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ i1 f12876d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f12877e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ AnchorMilestoneShareView f12878f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ di5.p f12879g;

    public e(i1 i1Var, String str, AnchorMilestoneShareView anchorMilestoneShareView, di5.p pVar) {
        this.f12876d = i1Var;
        this.f12877e = str;
        this.f12878f = anchorMilestoneShareView;
        this.f12879g = pVar;
    }

    @Override // tw4.t4
    public final void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        Integer numValueOf = menuItem != null ? Integer.valueOf(menuItem.getItemId()) : null;
        di5.p pVar = this.f12879g;
        AnchorMilestoneShareView anchorMilestoneShareView = this.f12878f;
        String str = this.f12877e;
        if (numValueOf != null && numValueOf.intValue() == 0) {
            int i17 = AnchorMilestoneShareView.f105707t;
            Intent intent = new Intent();
            intent.putExtra("Retr_File_Name", str);
            intent.putExtra("Retr_Compress_Type", 0);
            intent.putExtra("Retr_Msg_Type", 0);
            String str2 = anchorMilestoneShareView.f105711g;
            if (str2 != null) {
                ((d2) ((i2) n0.c(i2.class))).ga(intent, str2, 4);
            }
            Context context = anchorMilestoneShareView.getContext();
            kotlin.jvm.internal.o.e(context, "null cannot be cast to non-null type com.tencent.mm.ui.MMFragmentActivity");
            oq4.l.x((MMFragmentActivity) context, ".ui.transmit.MsgRetransmitUI", intent, 1014, new h(pVar));
        } else if (numValueOf != null && numValueOf.intValue() == 1) {
            int i18 = AnchorMilestoneShareView.f105707t;
            Intent intent2 = new Intent();
            intent2.putExtra("Ksnsupload_type", 0);
            intent2.putExtra("sns_kemdia_path", str);
            String str3 = anchorMilestoneShareView.f105711g;
            if (str3 != null) {
                ((d2) ((i2) n0.c(i2.class))).ga(intent2, str3, 4);
            }
            Context context2 = anchorMilestoneShareView.getContext();
            kotlin.jvm.internal.o.e(context2, "null cannot be cast to non-null type com.tencent.mm.ui.MMActivity");
            oq4.l.w((MMActivity) context2, ".plugin.sns.ui.SnsUploadUI", intent2, 1017, new i(pVar));
        } else if (numValueOf != null && numValueOf.intValue() == 2) {
            int i19 = AnchorMilestoneShareView.f105707t;
            f5 f5Var = (f5) n0.c(f5.class);
            FinderContact finderContact = anchorMilestoneShareView.f105709e;
            if (finderContact == null) {
                kotlin.jvm.internal.o.o("contact");
                throw null;
            }
            String username = finderContact.getUsername();
            if (username == null) {
                username = "";
            }
            Context context3 = anchorMilestoneShareView.getContext();
            kotlin.jvm.internal.o.e(context3, "null cannot be cast to non-null type com.tencent.mm.ui.MMActivity");
            ((w6) f5Var).Yf(str, username, (MMActivity) context3);
        }
        this.f12876d.t();
    }
}
