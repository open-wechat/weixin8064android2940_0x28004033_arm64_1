package qv1;

import com.tencent.mm.autogen.events.RtosWatchGetQuickReplyEvent;
import com.tencent.mm.plugin.exdevice.model.l3;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class c0 extends com.tencent.mm.sdk.event.n {
    public c0() {
        super(0);
    }

    @Override // com.tencent.mm.sdk.event.n
    public boolean callback(IEvent iEvent) throws Throwable {
        RtosWatchGetQuickReplyEvent rtosWatchGetQuickReplyEvent = (RtosWatchGetQuickReplyEvent) iEvent;
        ArrayList arrayListG0 = l3.Pa().G0();
        JSONArray jSONArray = new JSONArray();
        for (int i16 = 0; i16 < arrayListG0.size(); i16++) {
            try {
                tm3.a aVar = (tm3.a) arrayListG0.get(i16);
                JSONObject jSONObject = new JSONObject();
                jSONObject.putOpt(oa.b.INDEX, Integer.valueOf(aVar.field_orderIndex));
                jSONObject.putOpt("msg", aVar.field_quickMsg);
                jSONArray.put(jSONObject);
            } catch (Exception e16) {
                m2.n("RtosOnGetQuickReplyListener", e16, e16.toString(), new Object[0]);
            }
        }
        if (jSONArray.length() > 0) {
            rtosWatchGetQuickReplyEvent.f52063g.f212958a = oa.b.SUCCESS;
        } else {
            rtosWatchGetQuickReplyEvent.f52063g.f212958a = "fail";
        }
        rtosWatchGetQuickReplyEvent.f52063g.f212959b = jSONArray.toString();
        return true;
    }
}
