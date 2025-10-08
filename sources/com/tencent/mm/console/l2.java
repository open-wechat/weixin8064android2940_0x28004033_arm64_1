package com.tencent.mm.console;

import android.content.Intent;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportParams;
import java.util.HashMap;

/* loaded from: classes10.dex */
public class l2 implements d5 {
    @Override // com.tencent.mm.console.d5
    public void a(Intent intent) {
        yy0.o1.f440467q = x8.D1(intent.getStringExtra("key"), 0);
        yy0.o1.f440468r = x8.D1(intent.getStringExtra(TPReportParams.JSON_KEY_VAL), 0);
        yy0.o1.f440469s = intent.getStringExtra("str");
        com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.Shell", "dkshell set [%d %d] [%s]", Integer.valueOf(yy0.o1.f440467q), Integer.valueOf(yy0.o1.f440468r), yy0.o1.f440469s);
        int i16 = yy0.o1.f440467q;
        if (10009 == i16) {
            boolean z16 = yy0.o1.f440449a;
            HashMap map = o0.f61748b;
        } else if (10014 == i16 && com.tencent.mm.sdk.platformtools.a3.q()) {
            dv0.y1.aa().c(7L, 1, "", com.tencent.mm.booter.w1.e());
        } else if (10015 == yy0.o1.f440467q) {
            com.tencent.mm.sdk.platformtools.a3.s();
        }
    }
}
