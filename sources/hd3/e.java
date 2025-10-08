package hd3;

import com.tencent.mm.sdk.platformtools.c4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes13.dex */
public class e {

    /* renamed from: b, reason: collision with root package name */
    public int f260681b;

    /* renamed from: a, reason: collision with root package name */
    public final com.tencent.mm.plugin.notification.base.k f260680a = new com.tencent.mm.plugin.notification.base.k();

    /* renamed from: c, reason: collision with root package name */
    public final ArrayList f260682c = new ArrayList();

    /* renamed from: d, reason: collision with root package name */
    public final ArrayList f260683d = new ArrayList();

    public void a(String str) {
        int i16;
        ArrayList arrayList = this.f260682c;
        ArrayList arrayList2 = this.f260683d;
        com.tencent.mm.plugin.notification.base.k kVar = this.f260680a;
        if (x8.K0(str)) {
            m2.e("MicroMsg.FailMsgFileCache", "[createFromFileContent] content is null! stack:%s", new c4());
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            kVar.f143624a.clear();
            kVar.f143625b = 0;
            arrayList2.clear();
            arrayList.clear();
            JSONArray jSONArray = jSONObject.getJSONArray("msg_list");
            JSONArray jSONArray2 = jSONObject.getJSONArray("fail_msg_list");
            JSONArray jSONArray3 = jSONObject.getJSONArray("success_msg_list");
            int i17 = jSONObject.getInt("current_send_index");
            jSONArray.length();
            jSONArray2.length();
            jSONArray3.length();
            int i18 = 0;
            while (true) {
                i16 = 2;
                if (i18 >= jSONArray.length()) {
                    break;
                }
                String string = jSONArray.getString(i18);
                if (string != null && !string.isEmpty()) {
                    String[] strArrSplit = string.split("|");
                    if (strArrSplit.length == 2) {
                        g73.a aVar = new g73.a(Long.parseLong(strArrSplit[0]), strArrSplit[1]);
                        kVar.f143624a.size();
                        kVar.f143624a.add(aVar);
                    } else {
                        m2.e("MicroMsg.FailMsgFileCache", "parse msgIdTalkerArray error: %s", string);
                    }
                }
                i18++;
            }
            int i19 = 0;
            while (i19 < jSONArray2.length()) {
                String string2 = jSONArray2.getString(i19);
                if (string2 != null && !string2.isEmpty()) {
                    String[] strArrSplit2 = string2.split("|");
                    if (strArrSplit2.length == i16) {
                        arrayList2.add(new g73.a(Long.parseLong(strArrSplit2[0]), strArrSplit2[1]));
                    } else {
                        m2.e("MicroMsg.FailMsgFileCache", "parse failIdTalkerArray error: %s", string2);
                    }
                }
                i19++;
                i16 = 2;
            }
            for (int i26 = 0; i26 < jSONArray3.length(); i26++) {
                String string3 = jSONArray3.getString(i26);
                if (string3 != null && !string3.isEmpty()) {
                    String[] strArrSplit3 = string3.split("|");
                    if (strArrSplit3.length == 2) {
                        arrayList.add(new g73.a(Long.parseLong(strArrSplit3[0]), strArrSplit3[1]));
                    } else {
                        m2.e("MicroMsg.FailMsgFileCache", "parse successIdTalkerArray error: %s", string3);
                    }
                }
            }
            this.f260681b = i17;
        } catch (Exception e16) {
            m2.n("MicroMsg.FailMsgFileCache", e16, str, new Object[0]);
        }
    }
}
