package uh3;

import android.content.DialogInterface;
import android.content.res.Resources;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.plugin.recordvideo.activity.FinderRedPacketCoverEditUI;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.widget.dialog.b4;
import com.tencent.mm.ui.widget.dialog.c4;

/* loaded from: classes3.dex */
public final class u implements DialogInterface.OnCancelListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderRedPacketCoverEditUI f373032d;

    public u(FinderRedPacketCoverEditUI finderRedPacketCoverEditUI) {
        this.f373032d = finderRedPacketCoverEditUI;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) throws Resources.NotFoundException {
        int i16 = FinderRedPacketCoverEditUI.f146399u;
        FinderRedPacketCoverEditUI finderRedPacketCoverEditUI = this.f373032d;
        finderRedPacketCoverEditUI.getClass();
        m2.j("FinderRedPacketCoverEditUI", "[cancelUpload]", null);
        ah0.v.J(null, new h(finderRedPacketCoverEditUI));
        String string = finderRedPacketCoverEditUI.getResources().getString(R.string.cn8);
        kotlin.jvm.internal.o.f(string, "getString(...)");
        AppCompatActivity context = finderRedPacketCoverEditUI.getContext();
        int i17 = c4.f198366n;
        b4 b4Var = new b4(context);
        b4Var.f198353c = string;
        b4Var.b(R.raw.icons_filled_info);
        b4Var.c();
    }
}
