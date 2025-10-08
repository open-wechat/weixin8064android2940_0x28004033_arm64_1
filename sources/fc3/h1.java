package fc3;

import com.tencent.mm.autogen.events.OnSwitchTopStoryTabEvent;
import com.tencent.mm.pointers.PString;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.platformtools.m2;
import dl.fn;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONException;

/* loaded from: classes9.dex */
public class h1 extends com.tencent.mm.sdk.event.n {
    public h1() {
        super(0);
    }

    @Override // com.tencent.mm.sdk.event.n
    public boolean callback(IEvent iEvent) throws JSONException {
        Object obj;
        String str;
        Object obj2;
        Object obj3;
        Object obj4;
        Object obj5;
        Object obj6;
        n0 n0Var;
        OnSwitchTopStoryTabEvent onSwitchTopStoryTabEvent = (OnSwitchTopStoryTabEvent) iEvent;
        if (onSwitchTopStoryTabEvent.f51932g == null) {
            return false;
        }
        n0 n0VarMa = n0.ma();
        fn fnVar = onSwitchTopStoryTabEvent.f51932g;
        int i16 = fnVar.f212820c;
        int i17 = fnVar.f212819b;
        int i18 = fnVar.f212818a;
        long j16 = fnVar.f212822e;
        long j17 = fnVar.f212821d;
        long j18 = fnVar.f212823f;
        boolean z16 = fnVar.f212824g;
        boolean z17 = fnVar.f212826i;
        Map map = fnVar.f212828k;
        n0VarMa.getClass();
        Object obj7 = "to_tab_type";
        Object obj8 = "2";
        Object obj9 = "1";
        Object obj10 = "is_open_multi_task";
        if (j16 <= 0 || j17 <= 0 || j17 <= j16 || j18 <= 0) {
            obj = "in_time";
            str = "MicroMsg.NewLifeReporter";
            obj2 = "feedid";
            obj3 = "page_id";
            m2.e(str, "onSwitchOutTopStoryTab curTabCategory = [%d], inTime = [%d], outTime = [%d], stayTime = [%d]", Integer.valueOf(i18), Long.valueOf(j16), Long.valueOf(j17), Long.valueOf(j18));
        } else {
            HashMap map2 = new HashMap();
            if (map != null) {
                map2.putAll(map);
            }
            map2.put("in_time", Long.valueOf(j16));
            obj = "in_time";
            map2.put("out_time", Long.valueOf(j17));
            map2.put("stay_time_ms", Long.valueOf(j18));
            map2.put("tab_category_id", Integer.valueOf(i18));
            map2.put("from_tab_category_id", Integer.valueOf(i16));
            map2.put("to_tab_category_id", Integer.valueOf(i17));
            map2.put("special_enter_source", "0");
            if (z17) {
                obj5 = obj9;
                obj6 = obj10;
                map2.put(obj6, obj5);
                obj4 = obj8;
            } else {
                obj4 = obj8;
                obj5 = obj9;
                obj6 = obj10;
                map2.put(obj6, obj4);
            }
            if (z16) {
                qq1.c cVar = qq1.c.MainUI;
                obj3 = "page_id";
                map2.put(obj3, String.valueOf(39999));
                obj8 = obj4;
                map2.put("from_tab_type", 18);
                map2.put(obj7, 0);
                ((f60.v) bv4.n0.c(f60.v.class)).getClass();
                obj7 = obj7;
                map2.put("comment_scene", 211);
                PString pString = new PString();
                PString pString2 = new PString();
                obj10 = obj6;
                obj9 = obj5;
                n0 n0Var2 = n0VarMa;
                n0Var2.ga(1, pString, pString2);
                String str2 = pString.value;
                obj2 = "feedid";
                map2.put(obj2, str2);
                map2.put("session_buffer", pString2.value);
                n0Var2.ya("newlife_switch_tab", n0Var2, map2, false);
                str = "MicroMsg.NewLifeReporter";
                m2.j(str, "newlife_switch_out_tab   tab_category_id = [%d], pageId = [%d], inTime = [%d], outTime = [%d], stayTime = [%d] , isSpecialEnter = [%b]", Integer.valueOf(i18), 39999, Long.valueOf(j16), Long.valueOf(j17), Long.valueOf(j18), Boolean.FALSE);
                n0Var = n0Var2;
            } else {
                obj10 = obj6;
                obj9 = obj5;
                obj8 = obj4;
                str = "MicroMsg.NewLifeReporter";
                obj2 = "feedid";
                n0Var = n0VarMa;
                obj3 = "page_id";
                qq1.c cVar2 = qq1.c.MainUI;
                map2.put(obj3, String.valueOf(39998));
                m2.j(str, "newlife_topstory_switch_tab_out   tab_category_id = [%d], pageId = [%d], inTime = [%d], outTime = [%d], stayTime = [%d] isSpecialEnter = [%b]", Integer.valueOf(i18), 39998, Long.valueOf(j16), Long.valueOf(j17), Long.valueOf(j18), Boolean.FALSE);
            }
            n0Var.ya("newlife_topstory_switch_tab_out", n0Var, map2, false);
        }
        n0 n0VarMa2 = n0.ma();
        int i19 = fnVar.f212818a;
        int i26 = fnVar.f212819b;
        long j19 = fnVar.f212821d;
        boolean z18 = fnVar.f212825h;
        boolean z19 = fnVar.f212826i;
        Map map3 = fnVar.f212827j;
        n0VarMa2.getClass();
        if (j19 <= 0) {
            m2.e(str, "onSwitchInTopStoryTab curTabCategory = [%d], inTime err!", Integer.valueOf(i26));
            return false;
        }
        HashMap map4 = new HashMap();
        if (map3 != null) {
            map4.putAll(map3);
        }
        map4.put(obj, Long.valueOf(j19));
        map4.put("tab_category_id", Integer.valueOf(i26));
        map4.put("from_tab_category_id", Integer.valueOf(i19));
        map4.put("to_tab_category_id", Integer.valueOf(i26));
        if (z19) {
            map4.put(obj10, obj9);
        } else {
            map4.put(obj10, obj8);
        }
        if (z18) {
            qq1.c cVar3 = qq1.c.MainUI;
            map4.put(obj3, String.valueOf(39999));
            map4.put("from_tab_type", 0);
            map4.put(obj7, 18);
            ((f60.v) bv4.n0.c(f60.v.class)).getClass();
            map4.put("comment_scene", 211);
            PString pString3 = new PString();
            PString pString4 = new PString();
            n0VarMa2.ga(1, pString3, pString4);
            map4.put(obj2, pString3.value);
            map4.put("session_buffer", pString4.value);
            n0VarMa2.ya("newlife_switch_tab", n0VarMa2, map4, false);
            m2.j(str, "newlife_switch_in_tab  pageId = [%d], inTime = [%d]", 39999, Long.valueOf(j19));
        } else {
            qq1.c cVar4 = qq1.c.MainUI;
            map4.put(obj3, String.valueOf(39998));
            m2.j(str, "newlife_topstory_switch_tab_in  pageId = [%d], inTime = [%d]", 39998, Long.valueOf(j19));
        }
        n0VarMa2.ya("newlife_topstory_switch_tab_in", n0VarMa2, map4, false);
        return false;
    }
}
