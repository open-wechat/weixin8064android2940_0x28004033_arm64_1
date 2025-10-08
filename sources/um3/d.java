package um3;

import android.view.View;
import com.tencent.mm.autogen.events.RtosWatchSaveQuickReplyEvent;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class d implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public static final d f374342d = new d();

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws JSONException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/rtos/ui/RepairerRtosWatchUI$onCreate$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        m2.j("MicroMsg.Rtos.RepairerRtosWatchUI", "save quick reply.", null);
        JSONArray jSONArray = new JSONArray();
        for (int i16 = 0; i16 < 4; i16++) {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(oa.b.INDEX, i16);
            jSONObject.put("msg", "Quick Reply " + i16);
            jSONArray.put(jSONObject);
        }
        RtosWatchSaveQuickReplyEvent rtosWatchSaveQuickReplyEvent = new RtosWatchSaveQuickReplyEvent();
        rtosWatchSaveQuickReplyEvent.f52064g.f213081a = jSONArray.toString();
        rtosWatchSaveQuickReplyEvent.e();
        m2.j("MicroMsg.Rtos.RepairerRtosWatchUI", rtosWatchSaveQuickReplyEvent.f52065h.f213188a, null);
        ie0.a.h(this, "com/tencent/mm/plugin/rtos/ui/RepairerRtosWatchUI$onCreate$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
