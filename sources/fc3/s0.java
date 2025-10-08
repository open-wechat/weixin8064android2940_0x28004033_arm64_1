package fc3;

import com.tencent.mm.autogen.events.OnEnterTopStoryTabEvent;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.platformtools.m2;
import dl.nm;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONException;

/* loaded from: classes9.dex */
public class s0 extends com.tencent.mm.sdk.event.n {
    public s0() {
        super(0);
    }

    @Override // com.tencent.mm.sdk.event.n
    public boolean callback(IEvent iEvent) throws JSONException {
        OnEnterTopStoryTabEvent onEnterTopStoryTabEvent = (OnEnterTopStoryTabEvent) iEvent;
        if (onEnterTopStoryTabEvent.f51914g != null) {
            n0 n0VarMa = n0.ma();
            nm nmVar = onEnterTopStoryTabEvent.f51914g;
            int i16 = nmVar.f213680a;
            long j16 = nmVar.f213681b;
            boolean z16 = nmVar.f213682c;
            boolean z17 = nmVar.f213683d;
            Map map = nmVar.f213684e;
            n0VarMa.getClass();
            if (j16 <= 0) {
                m2.e("MicroMsg.NewLifeReporter", "onEnterTopStoryTab curTabCategory = [%d], inTime err!", Integer.valueOf(i16));
            } else {
                HashMap map2 = new HashMap();
                if (map != null) {
                    map2.putAll(map);
                }
                map2.put("in_time", Long.valueOf(j16));
                map2.put("tab_category_id", Integer.valueOf(i16));
                if (z17) {
                    map2.put("is_open_multi_task", "1");
                } else {
                    map2.put("is_open_multi_task", "2");
                }
                if (z16) {
                    qq1.c cVar = qq1.c.MainUI;
                    map2.put("page_id", String.valueOf(39999));
                    ((f60.v) bv4.n0.c(f60.v.class)).getClass();
                    map2.put("comment_scene", 211);
                    n0VarMa.ya("newlife_session_in", n0VarMa, map2, false);
                    m2.j("MicroMsg.NewLifeReporter", "newlife_session_in  pageId = [%d], inTime = [%d]", 39999, Long.valueOf(j16));
                } else {
                    qq1.c cVar2 = qq1.c.MainUI;
                    map2.put("page_id", String.valueOf(39998));
                    n0VarMa.ya("newlife_topstory_session_in", n0VarMa, map2, false);
                    m2.j("MicroMsg.NewLifeReporter", "newlife_topstory_session_in  pageId = [%d], inTime = [%d]", 39998, Long.valueOf(j16));
                }
            }
        }
        return false;
    }
}
