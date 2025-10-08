package qv1;

import bv4.n0;
import com.tencent.mm.autogen.events.RtosWatchSaveQuickReplyEvent;
import com.tencent.mm.plugin.exdevice.model.l3;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.platformtools.m2;
import dl.is;
import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class e0 extends com.tencent.mm.sdk.event.n {
    public e0() {
        super(0);
    }

    @Override // com.tencent.mm.sdk.event.n
    public boolean callback(IEvent iEvent) throws Throwable {
        RtosWatchSaveQuickReplyEvent rtosWatchSaveQuickReplyEvent = (RtosWatchSaveQuickReplyEvent) iEvent;
        try {
            JSONArray jSONArray = new JSONObject(rtosWatchSaveQuickReplyEvent.f52064g.f213081a).getJSONArray("replyList");
            ArrayList arrayList = new ArrayList();
            for (int i16 = 0; i16 < jSONArray.length(); i16++) {
                tm3.a aVar = new tm3.a();
                JSONObject jSONObject = jSONArray.getJSONObject(i16);
                aVar.field_orderIndex = jSONObject.getInt(oa.b.INDEX);
                aVar.field_quickMsg = jSONObject.getString("msg");
                arrayList.add(aVar);
            }
            boolean zIsEmpty = arrayList.isEmpty();
            is isVar = rtosWatchSaveQuickReplyEvent.f52065h;
            if (zIsEmpty) {
                l3.Pa().x0();
                isVar.f213188a = "ok";
            } else {
                l3.Pa().x0();
                l3.Pa().O0(arrayList);
                isVar.f213188a = "ok";
            }
            ((sm3.l) ((mm3.e) n0.c(mm3.e.class))).ya();
            return true;
        } catch (Exception e16) {
            m2.n("RtosOnSaveQuickReplyListener", e16, e16.toString(), new Object[0]);
            rtosWatchSaveQuickReplyEvent.f52065h.f213188a = "fail";
            return true;
        }
    }
}
