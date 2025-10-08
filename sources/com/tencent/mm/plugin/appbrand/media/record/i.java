package com.tencent.mm.plugin.appbrand.media.record;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.vfs.r6;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes.dex */
public class i implements Runnable {
    @Override // java.lang.Runnable
    public void run() {
        boolean z16;
        m2.j("MicroMsg.Record.AudioRecordCacheClean", "clean audio record file", null);
        r6 r6Var = new r6(vj0.b.D(), "AudioRecord");
        if (!r6Var.m() || !r6Var.w()) {
            m2.j("MicroMsg.Record.AudioRecordCacheClean", "AudioRecord is not exist or not Directory", null);
            return;
        }
        String[] strArrB = r6Var.B();
        if (strArrB == null || strArrB.length == 0) {
            m2.j("MicroMsg.Record.AudioRecordCacheClean", "none files exist", null);
            return;
        }
        for (String str : strArrB) {
            Iterator it = ((ArrayList) j.f80884d).iterator();
            while (true) {
                if (it.hasNext()) {
                    if (str.contains((String) it.next())) {
                        z16 = true;
                        break;
                    }
                } else {
                    z16 = false;
                    break;
                }
            }
            if (z16) {
                m2.j("MicroMsg.Record.AudioRecordCacheClean", "file is the block file, don't delete", null);
            } else {
                r6 r6Var2 = new r6(r6Var + "/" + str);
                if (!r6Var2.m()) {
                    m2.j("MicroMsg.Record.AudioRecordCacheClean", "file not exist", null);
                } else if (r6Var2.w()) {
                    m2.j("MicroMsg.Record.AudioRecordCacheClean", "file is directory, don't delete", null);
                } else if (System.currentTimeMillis() - r6Var2.y() > j.f80881a.longValue()) {
                    m2.e("MicroMsg.Record.AudioRecordCacheClean", "Clean 3 days file in record file name=%s, path:%s", r6Var2.getName(), r6Var2.o());
                    r6Var2.l();
                } else {
                    m2.j("MicroMsg.Record.AudioRecordCacheClean", "not delete the file, file is in valid time for 3 day", null);
                }
            }
        }
    }
}
