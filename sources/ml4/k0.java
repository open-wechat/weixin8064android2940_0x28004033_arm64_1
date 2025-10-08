package ml4;

import com.tencent.mm.autogen.events.OpenNoteFromSessionEvent;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import dl.un;
import org.json.JSONException;
import org.json.JSONObject;
import wq4.vl0;

/* loaded from: classes13.dex */
public class k0 extends com.tencent.mm.sdk.event.n {
    public k0() {
        super(0);
    }

    @Override // com.tencent.mm.sdk.event.n
    public boolean callback(IEvent iEvent) throws JSONException {
        OpenNoteFromSessionEvent openNoteFromSessionEvent = (OpenNoteFromSessionEvent) iEvent;
        m2.j("MicroMsg.OpenNoteFromSessionListener", "do OpenNoteFromSessionListener", null);
        vl0 vl0Var = new vl0();
        vl0Var.f412605d = openNoteFromSessionEvent.f51947g.f214270g;
        ol4.v vVar = new ol4.v();
        un unVar = openNoteFromSessionEvent.f51947g;
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("msgId", unVar.f214264a);
            jSONObject.put("talker", unVar.f214269f);
            String str = unVar.f214265b;
            if (str == null) {
                str = "";
            }
            jSONObject.put("noteXmlStr", str);
            jSONObject.put("showShare", unVar.f214267d);
            jSONObject.put(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, unVar.f214270g);
        } catch (Exception e16) {
            m2.n("MicroMsg.Fav.NoteFloatBallHelper", e16, "eventToJson OpenNoteFromSessionEvent", new Object[0]);
        }
        vVar.f320566p = jSONObject.toString();
        vVar.f320567q = 2;
        ((ol4.f) ol4.f.aa()).f320551d = vVar;
        ol4.t tVar = new ol4.t();
        un unVar2 = openNoteFromSessionEvent.f51947g;
        tVar.f320589a = unVar2.f214270g;
        tVar.f320590b = Long.valueOf(unVar2.f214264a);
        un unVar3 = openNoteFromSessionEvent.f51947g;
        String str2 = unVar3.f214269f;
        tVar.f320591c = unVar3.f214265b;
        tVar.f320592d = unVar3.f214267d;
        tVar.f320593e = unVar3.f214268e;
        tVar.f320594f = str2;
        tVar.f320595g = 0;
        tVar.f320596h = 0;
        tVar.f320597i = unVar3.f214272i;
        tVar.f320598j = unVar3.f214273j;
        tVar.f320599k = vl0Var;
        tVar.f320600l = unVar3.f214271h;
        vVar.r(unVar3.f214266c, tVar);
        vVar.f320562i.f320570b = openNoteFromSessionEvent.f51947g.f214267d ? 3 : 2;
        return false;
    }
}
