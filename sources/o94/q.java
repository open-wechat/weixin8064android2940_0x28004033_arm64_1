package o94;

import com.tencent.mm.plugin.topstory.ui.home.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.vfs.r6;
import com.tencent.mm.vfs.w6;
import com.tencent.tmassistantsdk.protocol.ProtocolPackage;
import wq4.y96;

/* loaded from: classes8.dex */
public class q implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p f317446d;

    public q(p pVar) {
        this.f317446d = pVar;
    }

    @Override // java.lang.Runnable
    public void run() throws Throwable {
        p pVar = this.f317446d;
        m2 m2VarAa = pVar.aa();
        m2VarAa.getClass();
        r6 r6Var = new r6(h94.b0.g());
        int i16 = -1;
        if (r6Var.m()) {
            r6[] r6VarArrE = r6Var.E();
            if (r6VarArrE == null || r6VarArrE.length <= 0) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TopStory.TopStoryWebViewMgr", "loadHomeDataCache Folder Not Files %s", r6Var.o());
            } else {
                int length = r6VarArrE.length;
                int i17 = 0;
                while (i17 < length) {
                    r6 r6Var2 = r6VarArrE[i17];
                    int iO = x8.O(r6Var2.getName(), i16);
                    if (iO > 0) {
                        y96 y96Var = new y96();
                        try {
                            byte[] bArrO = w6.O(r6Var2.o(), 0, i16);
                            y96Var.parseFrom(bArrO);
                            m2VarAa.f165065f.put(Integer.valueOf(iO), y96Var);
                            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TopStory.TopStoryWebViewMgr", "put home data cache key:%d size:%d", Integer.valueOf(iO), Integer.valueOf(bArrO.length));
                        } catch (Exception e16) {
                            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.TopStory.TopStoryWebViewMgr", e16, "loadHomeDataCache %s", r6Var2.n());
                        }
                    } else {
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TopStory.TopStoryWebViewMgr", "loadHomeDataCache Decode Key Error %s", r6Var2.o());
                    }
                    i17++;
                    i16 = -1;
                }
            }
        } else {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TopStory.TopStoryWebViewMgr", "loadHomeDataCache Folder Not Exist %s", r6Var.o());
        }
        m2 m2VarAa2 = pVar.aa();
        m2VarAa2.getClass();
        r6 r6Var3 = new r6(h94.b0.h());
        if (!r6Var3.m()) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TopStory.TopStoryWebViewMgr", "loadNegDataCache Folder Not Exist %s", r6Var3.o());
            return;
        }
        r6[] r6VarArrE2 = r6Var3.E();
        if (r6VarArrE2 == null || r6VarArrE2.length <= 0) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TopStory.TopStoryWebViewMgr", "loadNegDataCache Folder Not Files %s", r6Var3.o());
            return;
        }
        for (r6 r6Var4 : r6VarArrE2) {
            int iO2 = x8.O(r6Var4.getName(), -1);
            if (iO2 > 0) {
                try {
                    byte[] bArrO2 = w6.O(r6Var4.o(), 0, -1);
                    m2VarAa2.f165066g.put(Integer.valueOf(iO2), new String(bArrO2, ProtocolPackage.ServerEncoding));
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TopStory.TopStoryWebViewMgr", "put neg cache key:%d size:%d", Integer.valueOf(iO2), Integer.valueOf(bArrO2.length));
                } catch (Exception e17) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.TopStory.TopStoryWebViewMgr", e17, "loadNegDataCache %s", r6Var4.n());
                }
            } else {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TopStory.TopStoryWebViewMgr", "loadNegDataCache Decode Key Error %s", r6Var4.o());
            }
        }
    }
}
