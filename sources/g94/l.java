package g94;

import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.vfs.r6;
import com.tencent.mm.vfs.w6;
import h94.b0;

/* loaded from: classes.dex */
public class l implements Runnable {
    public l(m mVar, k kVar) {
    }

    @Override // java.lang.Runnable
    public void run() {
        m2.j("MicroMsg.TopStory.PluginTopStory", "Delete sdcard ftsrecommendVideo folder %b", Boolean.valueOf(w6.g(vj0.b.D() + "ftsrecommendVideo/", true)));
        m2.j("MicroMsg.TopStory.PluginTopStory", "Delete sdcard topstory folder %b", Boolean.valueOf(w6.g(vj0.b.D() + "topstory/", true)));
        m2.j("MicroMsg.TopStory.PluginTopStory", "Delete sdcard cache topstory folder %b", Boolean.valueOf(w6.g(a3.f181960a.getCacheDir() + "topstory/", true)));
        r6 r6Var = new r6(b0.i());
        if (!r6Var.m()) {
            w6.v(b0.i());
            w6.v(b0.i() + ".nomedia/");
            m2.j("MicroMsg.TopStory.PluginTopStory", "Create TopStoryCacheFolder", null);
            return;
        }
        r6[] r6VarArrE = r6Var.E();
        if (r6VarArrE != null) {
            for (r6 r6Var2 : r6VarArrE) {
                m2.j("MicroMsg.TopStory.PluginTopStory", "Delete Cache File %s %b", r6Var2.o(), Boolean.valueOf(w6.g(r6Var2.o(), true)));
            }
        }
        w6.v(b0.i() + ".nomedia/");
    }
}
