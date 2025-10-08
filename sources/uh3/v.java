package uh3;

import android.content.res.Resources;
import com.tencent.mm.R;
import com.tencent.mm.plugin.recordvideo.activity.FinderRedPacketCoverEditUI;
import com.tencent.mm.ui.widget.dialog.r3;
import tw4.e1;

/* loaded from: classes3.dex */
public final class v implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ FinderRedPacketCoverEditUI f373033d;

    public v(FinderRedPacketCoverEditUI finderRedPacketCoverEditUI) {
        this.f373033d = finderRedPacketCoverEditUI;
    }

    @Override // java.lang.Runnable
    public final void run() throws Resources.NotFoundException {
        FinderRedPacketCoverEditUI finderRedPacketCoverEditUI = this.f373033d;
        r3 r3Var = finderRedPacketCoverEditUI.f146412t;
        if (r3Var != null) {
            r3Var.dismiss();
        }
        String string = finderRedPacketCoverEditUI.getResources().getString(R.string.g01);
        kotlin.jvm.internal.o.f(string, "getString(...)");
        r3 r3VarP = e1.P(finderRedPacketCoverEditUI, "", string, true, true, new u(finderRedPacketCoverEditUI));
        finderRedPacketCoverEditUI.f146412t = r3VarP;
        if (r3VarP != null) {
            r3VarP.show();
        }
    }
}
