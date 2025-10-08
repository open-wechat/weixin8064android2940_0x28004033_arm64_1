package com.tencent.mm.console;

import android.content.Intent;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;

/* loaded from: classes9.dex */
public class j3 implements d5 {
    @Override // com.tencent.mm.console.d5
    public void a(Intent intent) {
        String str = new SimpleDateFormat("yyyyMMdd").format(new Date());
        long jCurrentTimeMillis = System.currentTimeMillis();
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(jCurrentTimeMillis);
        int i16 = calendar.get(11);
        calendar.add(10, 1);
        int i17 = calendar.get(11);
        String str2 = String.format("%02d:00", Integer.valueOf(i16));
        String str3 = String.format("%02d:00", Integer.valueOf(i17));
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Shell", "exec() called UPLOAD_RECENT_XLOG date:%s beginHour:%s endHour:%s", str, str2, str3);
        lp3.n.a().c(new j3$$a(), str, str2, str3, "", "");
    }
}
