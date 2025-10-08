package ou4;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.vfs.w6;
import kotlin.jvm.internal.o;
import org.json.JSONObject;

/* loaded from: classes10.dex */
public final class g {
    public g(kotlin.jvm.internal.i iVar) {
    }

    public final boolean a(String packDir) {
        o.g(packDir, "packDir");
        if (!w6.k(packDir.concat("config.json"))) {
            return false;
        }
        int iOptInt = new JSONObject(w6.N(packDir.concat("config.json"))).optInt("cache_version", 0);
        m2.j("MicroMsg.StickerPack", "checkLocalCacheVersion: " + iOptInt + ", 2", null);
        if (iOptInt >= 2) {
            return true;
        }
        w6.f(packDir);
        return false;
    }
}
