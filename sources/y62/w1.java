package y62;

import android.content.Context;
import wq4.cz3;
import wq4.mm2;

/* loaded from: classes.dex */
public final class w1 implements i62.f {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ cz3 f432031a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ y1 f432032b;

    public w1(cz3 cz3Var, y1 y1Var) {
        this.f432031a = cz3Var;
        this.f432032b = y1Var;
    }

    @Override // i62.f
    public void a(int i16, int i17, String str, int i18, mm2 mm2Var) {
        com.tencent.mm.sdk.platformtools.m2.e("FinderLiveAnchorLiveReplaySettingController", "modifyLiveReplaySetting failed, errCode: " + i17 + ", errMsg: " + str, null);
        boolean z16 = str == null || str.length() == 0;
        y1 y1Var = this.f432032b;
        if (z16) {
            ah0.v.V(new u1(y1Var));
            return;
        }
        Context contextB3 = y1Var.B3();
        int i19 = com.tencent.mm.ui.widget.dialog.c4.f198366n;
        com.tencent.mm.ui.widget.dialog.b4 b4Var = new com.tencent.mm.ui.widget.dialog.b4(contextB3);
        b4Var.f198353c = str;
        b4Var.c();
    }

    @Override // i62.f
    public void c(int i16, long j16, mm2 mm2Var) {
        StringBuilder sb6 = new StringBuilder("modifyLiveReplaySetting success, new setting:[");
        cz3 cz3Var = this.f432031a;
        sb6.append(cz3Var.getBoolean(0));
        sb6.append(',');
        sb6.append(cz3Var.getBoolean(1));
        sb6.append(',');
        sb6.append(cz3Var.getBoolean(2));
        sb6.append(',');
        sb6.append(cz3Var.getBoolean(3));
        sb6.append(']');
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveAnchorLiveReplaySettingController", sb6.toString(), null);
        ah0.v.V(new v1(this.f432032b, cz3Var));
    }
}
