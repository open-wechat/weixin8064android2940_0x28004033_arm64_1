package l03;

import com.tencent.mm.plugin.lite.logic.p2;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.vfs.r6;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes.dex */
public class a implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f295004d;

    public a(String str) {
        this.f295004d = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        boolean z16;
        m2.j("MicroMsg.LiteAppRecordCacheClean", "clean audio record file", null);
        r6 r6Var = new r6(p2.e(this.f295004d, "bundle", null), "LiteAppAudioRecorder");
        if (!r6Var.m() || !r6Var.w()) {
            m2.j("MicroMsg.LiteAppRecordCacheClean", "AudioRecord is not exist or not Directory", null);
            return;
        }
        String[] strArrB = r6Var.B();
        if (strArrB == null || strArrB.length == 0) {
            m2.j("MicroMsg.LiteAppRecordCacheClean", "none files exist", null);
            return;
        }
        for (String str : strArrB) {
            Iterator it = ((ArrayList) b.f295008d).iterator();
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
                m2.j("MicroMsg.LiteAppRecordCacheClean", "file is the block file, don't delete", null);
            } else {
                r6 r6Var2 = new r6(r6Var + "/" + str);
                if (!r6Var2.m()) {
                    m2.j("MicroMsg.LiteAppRecordCacheClean", "file not exist", null);
                } else if (r6Var2.w()) {
                    m2.j("MicroMsg.LiteAppRecordCacheClean", "file is directory, don't delete", null);
                } else if (System.currentTimeMillis() - r6Var2.y() > b.f295005a.longValue()) {
                    m2.j("MicroMsg.LiteAppRecordCacheClean", "Clean 1 day file in record file name=%s, path:%s", r6Var2.getName(), r6Var2.o());
                    r6Var2.l();
                } else {
                    m2.j("MicroMsg.LiteAppRecordCacheClean", "not delete the file, file is in valid time for 1 day", null);
                }
            }
        }
    }
}
