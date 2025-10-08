package x94;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;
import wq4.ox6;

/* loaded from: classes14.dex */
public class u0 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ k94.h f421750d;

    /* renamed from: e */
    public final /* synthetic */ v0 f421751e;

    public u0(v0 v0Var, k94.h hVar) {
        this.f421751e = v0Var;
        this.f421750d = hVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        k94.h hVar = this.f421750d;
        try {
            JSONArray jSONArrayOptJSONArray = new JSONObject(((ox6) hVar.f287859e.f66621b.f66604a).f406877f).optJSONArray("data");
            if (jSONArrayOptJSONArray == null || jSONArrayOptJSONArray.length() <= 0) {
                return;
            }
            List listK = z0.k(this.f421751e.f421753d.f421770a.j6(), jSONArrayOptJSONArray);
            hVar.f287860f.N.f400692i.addAll(listK);
            m2.j("MicroMsg.TopStory.TopStoryVideoDataMgr", "netSceneTopStoryRelevantVideo add result list %d", Integer.valueOf(((ArrayList) listK).size()));
        } catch (Exception unused) {
        }
    }
}
