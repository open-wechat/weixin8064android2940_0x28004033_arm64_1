package uh3;

import bv4.n0;
import com.tencent.mm.plugin.recordvideo.activity.FinderRedPacketCoverEditUI;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.widget.dialog.r3;
import dz0.w6;
import java.math.BigDecimal;
import pp2.f5;
import wq4.h04;
import wq4.i04;
import wq4.n14;

/* loaded from: classes9.dex */
public final class g implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ FinderRedPacketCoverEditUI f373011d;

    /* renamed from: e */
    public final /* synthetic */ String f373012e;

    public g(FinderRedPacketCoverEditUI finderRedPacketCoverEditUI, String str) {
        this.f373011d = finderRedPacketCoverEditUI;
        this.f373012e = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        FinderRedPacketCoverEditUI finderRedPacketCoverEditUI = this.f373011d;
        r3 r3Var = finderRedPacketCoverEditUI.f146412t;
        if (r3Var != null) {
            r3Var.dismiss();
        }
        finderRedPacketCoverEditUI.f146412t = null;
        String str = this.f373012e;
        if (!(str.length() > 0)) {
            finderRedPacketCoverEditUI.O6();
            return;
        }
        n14 n14Var = new n14();
        n14Var.set(0, str);
        a aVar = finderRedPacketCoverEditUI.f146406n;
        n14Var.set(1, aVar != null ? aVar.getLocalCropRectModel() : null);
        i04 i04Var = new i04();
        i04Var.set(0, Float.valueOf(new BigDecimal(finderRedPacketCoverEditUI.f146409q / 1000.0f).setScale(3, 4).floatValue()));
        i04Var.set(1, Float.valueOf(new BigDecimal((finderRedPacketCoverEditUI.f146410r - finderRedPacketCoverEditUI.f146409q) / 1000.0f).setScale(3, 4).floatValue()));
        n14Var.set(2, i04Var);
        StringBuilder sb6 = new StringBuilder("[callBack] thumbUrl:");
        sb6.append(n14Var.getString(0));
        sb6.append(" range:[");
        i04 i04Var2 = (i04) n14Var.getCustom(2);
        sb6.append(i04Var2 != null ? Float.valueOf(i04Var2.getFloat(0)) : null);
        sb6.append(", ");
        i04 i04Var3 = (i04) n14Var.getCustom(2);
        sb6.append(i04Var3 != null ? Float.valueOf(i04Var3.getFloat(1)) : null);
        sb6.append("] rect:[");
        h04 h04Var = (h04) n14Var.getCustom(1);
        sb6.append(h04Var != null ? Float.valueOf(h04Var.getFloat(0)) : null);
        sb6.append(", ");
        h04 h04Var2 = (h04) n14Var.getCustom(1);
        sb6.append(h04Var2 != null ? Float.valueOf(h04Var2.getFloat(1)) : null);
        sb6.append(", ");
        h04 h04Var3 = (h04) n14Var.getCustom(1);
        sb6.append(h04Var3 != null ? Float.valueOf(h04Var3.getFloat(2)) : null);
        sb6.append(',');
        h04 h04Var4 = (h04) n14Var.getCustom(1);
        sb6.append(h04Var4 != null ? Float.valueOf(h04Var4.getFloat(3)) : null);
        sb6.append(']');
        m2.j("FinderRedPacketCoverEditUI", sb6.toString(), null);
        ((w6) ((f5) n0.c(f5.class))).Af(n14Var);
        finderRedPacketCoverEditUI.finish();
    }
}
