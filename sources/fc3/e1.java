package fc3;

import com.tencent.mm.autogen.events.OnQuitTopStoryTabEvent;
import com.tencent.mm.pointers.PString;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.platformtools.m2;
import dl.zm;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONException;

/* loaded from: classes9.dex */
public class e1 extends com.tencent.mm.sdk.event.n {
    public e1() {
        super(0);
    }

    @Override // com.tencent.mm.sdk.event.n
    public boolean callback(IEvent iEvent) throws JSONException {
        boolean z16;
        OnQuitTopStoryTabEvent onQuitTopStoryTabEvent = (OnQuitTopStoryTabEvent) iEvent;
        if (onQuitTopStoryTabEvent.f51926g == null) {
            return false;
        }
        n0 n0VarMa = n0.ma();
        zm zmVar = onQuitTopStoryTabEvent.f51926g;
        int i16 = zmVar.f214762a;
        long j16 = zmVar.f214763b;
        long j17 = zmVar.f214764c;
        long j18 = zmVar.f214765d;
        boolean z17 = zmVar.f214766e;
        boolean z18 = zmVar.f214767f;
        boolean z19 = zmVar.f214768g;
        boolean z26 = zmVar.f214769h;
        int i17 = zmVar.f214770i;
        Map map = zmVar.f214771j;
        n0VarMa.getClass();
        if (j16 <= 0 || j17 <= 0 || j17 <= j16 || j18 <= 0) {
            m2.e("MicroMsg.NewLifeReporter", "onQuitTopStoryTab curTabCategory = [%d], inTime = [%d], outTime = [%d], stayTime = [%d]", Integer.valueOf(i16), Long.valueOf(j16), Long.valueOf(j17), Long.valueOf(j18));
            return false;
        }
        HashMap map2 = new HashMap();
        if (map != null) {
            map2.putAll(map);
        }
        map2.put("in_time", Long.valueOf(j16));
        map2.put("out_time", Long.valueOf(j17));
        map2.put("stay_time_ms", Long.valueOf(j18));
        map2.put("tab_category_id", Integer.valueOf(i16));
        map2.put("from_tab_category_id", Integer.valueOf(i17));
        if (z18) {
            map2.put("special_enter_source", "1");
            z16 = z18;
        } else {
            z16 = z18;
            map2.put("special_enter_source", "0");
        }
        if (z26) {
            map2.put("is_open_multi_task", "1");
        } else {
            map2.put("is_open_multi_task", "2");
        }
        if (z19) {
            map2.put("is_from_multi_task", "1");
        } else {
            map2.put("is_from_multi_task", "2");
        }
        if (!z17) {
            qq1.c cVar = qq1.c.MainUI;
            map2.put("page_id", String.valueOf(39998));
            n0VarMa.ya("newlife_topstory_session_out", n0VarMa, map2, false);
            m2.j("MicroMsg.NewLifeReporter", "newlife_topstory_session_out  tab_category_id = [%d], from_tab_category_id = [%d],  pageId = [%d], inTime = [%d], outTime = [%d], stayTime = [%d], isSpecialEnter = [%b]", Integer.valueOf(i16), Integer.valueOf(i17), 39998, Long.valueOf(j16), Long.valueOf(j17), Long.valueOf(j18), Boolean.valueOf(z16));
            return false;
        }
        qq1.c cVar2 = qq1.c.MainUI;
        map2.put("page_id", String.valueOf(39999));
        ((f60.v) bv4.n0.c(f60.v.class)).getClass();
        map2.put("comment_scene", 211);
        PString pString = new PString();
        PString pString2 = new PString();
        n0VarMa.ga(1, pString, pString2);
        map2.put("feedid", pString.value);
        map2.put("session_buffer", pString2.value);
        n0VarMa.ya("newlife_session_out", n0VarMa, map2, false);
        m2.j("MicroMsg.NewLifeReporter", "newlife_session_out   tab_category_id = [%d], from_tab_category_id = [%d], pageId = [%d], inTime = [%d], outTime = [%d], stayTime = [%d], isSpecialEnter = [%b]", Integer.valueOf(i16), Integer.valueOf(i17), 39999, Long.valueOf(j16), Long.valueOf(j17), Long.valueOf(j18), Boolean.valueOf(z16));
        return false;
    }
}
