package fc3;

import com.tencent.mm.autogen.events.OnTopStoryAppInEvent;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.platformtools.m2;
import dl.gn;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONException;

/* loaded from: classes9.dex */
public final class y0 extends com.tencent.mm.sdk.event.n {
    public y0() {
        super(0);
    }

    @Override // com.tencent.mm.sdk.event.n
    public boolean callback(IEvent iEvent) throws JSONException {
        OnTopStoryAppInEvent event = (OnTopStoryAppInEvent) iEvent;
        kotlin.jvm.internal.o.g(event, "event");
        gn gnVar = event.f51933g;
        if (gnVar != null) {
            n0 n0VarMa = n0.ma();
            int i16 = gnVar.f212942a;
            long j16 = gnVar.f212943b;
            boolean z16 = gnVar.f212944c;
            boolean z17 = gnVar.f212945d;
            boolean z18 = gnVar.f212946e;
            boolean z19 = gnVar.f212947f;
            Map map = gnVar.f212948g;
            n0VarMa.getClass();
            if (j16 <= 0) {
                m2.e("MicroMsg.NewLifeReporter", " onTopStoryForeground curTabCategory = [%d], inTime err!", Integer.valueOf(i16));
            } else {
                HashMap map2 = new HashMap();
                if (map != null) {
                    map2.putAll(map);
                }
                map2.put("in_time", Long.valueOf(j16));
                map2.put("tab_category_id", Integer.valueOf(i16));
                if (z17) {
                    map2.put("special_enter_source", "1");
                } else {
                    map2.put("special_enter_source", "0");
                }
                if (z19) {
                    map2.put("is_open_multi_task", "1");
                } else {
                    map2.put("is_open_multi_task", "2");
                }
                if (z18) {
                    map2.put("is_from_multi_task", "1");
                } else {
                    map2.put("is_from_multi_task", "2");
                }
                if (z16) {
                    ((f60.v) bv4.n0.c(f60.v.class)).getClass();
                    map2.put("comment_scene", 211);
                    qq1.c cVar = qq1.c.MainUI;
                    map2.put("page_id", String.valueOf(39999));
                    n0VarMa.ya("newlife_app_in", n0VarMa, map2, false);
                    m2.j("MicroMsg.NewLifeReporter", "newlife_app_in tab_category_id = [%d],  pageId = [%d], inTime = [%d], isSpecialEnter = [%b]", Integer.valueOf(i16), 39999, Long.valueOf(j16), Boolean.valueOf(z17));
                } else {
                    qq1.c cVar2 = qq1.c.MainUI;
                    map2.put("page_id", String.valueOf(39998));
                    n0VarMa.ya("newlife_topstory_app_in", n0VarMa, map2, false);
                    m2.j("MicroMsg.NewLifeReporter", "newlife_topstory_app_in  tab_category_id = [%d] pageId = [%d], inTime = [%d], isSpecialEnter = [%b]", Integer.valueOf(i16), 39998, Long.valueOf(j16), Boolean.valueOf(z17));
                }
            }
        }
        return false;
    }
}
