package b45;

import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.transmit.SendAppMessageWrapperUI;
import java.util.LinkedList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public class w4 implements com.tencent.mm.ui.widget.dialog.g {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ List f12435a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ SendAppMessageWrapperUI f12436b;

    public w4(SendAppMessageWrapperUI sendAppMessageWrapperUI, List list) {
        this.f12436b = sendAppMessageWrapperUI;
        this.f12435a = list;
    }

    @Override // com.tencent.mm.ui.widget.dialog.g
    public void a(boolean z16, String str, int i16) {
        JSONArray jSONArrayOptJSONArray;
        if (!z16) {
            SendAppMessageWrapperUI.L6(this.f12436b);
            return;
        }
        if (x8.L0(this.f12435a)) {
            return;
        }
        g45.a aVar = g45.b.f236073a;
        int size = this.f12435a.size();
        if (size <= 0) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ReceiveFromWeWorkUtil", "initHelper: size <= 0", null);
        } else {
            g45.b.f236073a = g45.a.f236070e;
            g45.b.f236074b = size;
        }
        SendAppMessageWrapperUI sendAppMessageWrapperUI = this.f12436b;
        w4$$a w4__a = new w4$$a(this, this.f12435a, str);
        int i17 = SendAppMessageWrapperUI.C;
        sendAppMessageWrapperUI.getClass();
        nt0.i2 i2VarC = nt0.k2.d().c("kWXEntryActivity_data_center_session_id", true);
        if (i2VarC == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SendAppMessageWrapperUI", "dealFileInfo fail values is null", null);
            return;
        }
        String str2 = (String) i2VarC.b("kWXEntryActivity_data_center_wework_msg_file_file_info");
        if (x8.K0(str2)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SendAppMessageWrapperUI", "dealFileInfo: fileInfoString isNullOrNil", null);
            w4__a.a(null);
            return;
        }
        LinkedList linkedList = new LinkedList();
        try {
            JSONObject jSONObject = new JSONObject(str2);
            if (jSONObject.has("file_info") && (jSONArrayOptJSONArray = jSONObject.optJSONArray("file_info")) != null) {
                for (int i18 = 0; i18 < jSONArrayOptJSONArray.length(); i18++) {
                    JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i18);
                    if (jSONObjectOptJSONObject != null) {
                        linkedList.add(new r5(sendAppMessageWrapperUI, jSONObjectOptJSONObject.optString("msgId"), jSONObjectOptJSONObject.optString("uri")));
                    }
                }
            }
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.s("dealFileInfo", "Error  json: " + e16.getMessage(), null);
        }
        ((rd5.t0) rd5.t0.f344539d).g(new i5(sendAppMessageWrapperUI, linkedList, w4__a));
    }
}
