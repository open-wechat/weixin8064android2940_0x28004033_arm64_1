package u33;

import com.tencent.mm.plugin.magicbrush.api.WxaMagicPkgInfo;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.vfs.w6;
import java.io.IOException;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArraySet;
import org.json.JSONArray;
import org.json.JSONException;

/* loaded from: classes8.dex */
public class e {

    /* renamed from: a */
    public static e f369563a;

    /* renamed from: b */
    public static boolean f369564b;

    public static e a() {
        if (f369563a == null) {
            synchronized (e.class) {
                f369563a = new e();
            }
        }
        return f369563a;
    }

    public Set b() {
        CopyOnWriteArraySet copyOnWriteArraySet = new CopyOnWriteArraySet();
        WxaMagicPkgInfo wxaMagicPkgInfoG = j.f().g("MagicPkgConfig".toLowerCase());
        if (wxaMagicPkgInfoG != null && !x8.K0(wxaMagicPkgInfoG.f139154p)) {
            try {
                JSONArray jSONArray = new JSONArray(w6.N(wxaMagicPkgInfoG.f139154p));
                for (int i16 = 0; i16 < jSONArray.length(); i16++) {
                    copyOnWriteArraySet.add(jSONArray.getString(i16));
                }
            } catch (IOException e16) {
                m2.n("MicroMsg.MagicPkgConfig", e16, "getMagicPkgConfigList IOException", new Object[0]);
            } catch (JSONException e17) {
                m2.n("MicroMsg.MagicPkgConfig", e17, "getMagicPkgConfigList JSONException", new Object[0]);
            }
        }
        return copyOnWriteArraySet;
    }
}
