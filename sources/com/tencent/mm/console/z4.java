package com.tencent.mm.console;

import android.content.Intent;
import com.tencent.wcdb.Cursor;
import java.util.HashSet;

/* loaded from: classes10.dex */
public class z4 implements d5 {
    @Override // com.tencent.mm.console.d5
    public void a(Intent intent) throws Throwable {
        if (com.tencent.mm.sdk.platformtools.a3.q()) {
            vl1.x xVar = vl1.x.f384279a;
            xVar.r(null, null);
            HashSet hashSet = new HashSet();
            Cursor cursorRawQuery = xVar.l().f424677d.r().rawQuery("SELECT msgId FROM WxFileIndex3 WHERE msgSubType IN (?,?)", new String[]{String.valueOf(23), String.valueOf(3)});
            while (cursorRawQuery.moveToNext()) {
                hashSet.add(Long.valueOf(cursorRawQuery.getLong(0)));
            }
            cursorRawQuery.close();
            io1.l0 l0Var = io1.l0.f271564a;
            io1.l0.f271572i.add(new y4(this));
            l0Var.k(hashSet, false);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Shell", "startCompressOriginalMediaTaskAsync backup done", null);
        }
    }
}
