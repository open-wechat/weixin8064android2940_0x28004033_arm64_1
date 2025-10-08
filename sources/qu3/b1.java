package qu3;

import com.tencent.mm.plugin.sns.model.l4;
import com.tencent.mm.plugin.sns.storage.ADInfo;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.d3;
import com.tencent.mm.storage.o3;
import java.util.Iterator;
import java.util.LinkedList;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class b1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f340252d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f340253e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ c1 f340254f;

    public b1(c1 c1Var, String str, String str2) {
        this.f340254f = c1Var;
        this.f340252d = str;
        this.f340253e = str2;
    }

    @Override // java.lang.Runnable
    public void run() {
        String str;
        String str2 = this.f340252d;
        c1 c1Var = this.f340254f;
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.ad.timeline.helper.DynamicDataReqHelper$AdChainSceneEndCallback$2");
        try {
            c1.b(c1Var, str2);
        } catch (Throwable th6) {
            th = th6;
            str = "run";
        }
        if (c1.a(c1Var) == null) {
            m2.e("DynamicDataReqHelper", "adInfo is null, can not update AdInfo, snsId = " + str2, null);
            SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ad.timeline.helper.DynamicDataReqHelper$AdChainSceneEndCallback$2");
            return;
        }
        pw3.a aVar = new pw3.a();
        LinkedList linkedList = aVar.f331356d;
        str = "run";
        try {
            JSONObject jSONObject = new JSONObject(this.f340253e);
            if (jSONObject.has("WordingComplexString")) {
                aVar.f331359g = jSONObject.optString("WordingComplexString");
            }
            if (jSONObject.has("WordingComplexExchangeValue")) {
                aVar.f331360h = jSONObject.optInt("WordingComplexExchangeValue");
            }
            if (jSONObject.has("WordingLink")) {
                aVar.f331355c = jSONObject.optString("WordingLink");
            } else {
                aVar.f331355c = null;
            }
            if (jSONObject.has("WordingType")) {
                int iOptInt = jSONObject.optInt("WordingType");
                aVar.f331353a = iOptInt;
                if (iOptInt == ADInfo.ADChainStrengthenUserInfoFormatWording) {
                    if (jSONObject.has("UserNameList")) {
                        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("UserNameList");
                        linkedList.clear();
                        for (int i16 = 0; i16 < jSONArrayOptJSONArray.length(); i16++) {
                            linkedList.add(jSONArrayOptJSONArray.optString(i16));
                        }
                    } else {
                        linkedList.clear();
                    }
                    if (jSONObject.has("WordingRepAndroid")) {
                        String strOptString = jSONObject.optString("WordingRepAndroid");
                        boolean z16 = strOptString.indexOf("%s") >= 0;
                        int iIndexOf = strOptString.indexOf("%");
                        int iLastIndexOf = strOptString.lastIndexOf("%");
                        if (!x8.K0(strOptString) && z16 && iIndexOf == iLastIndexOf) {
                            aVar.f331354b = strOptString;
                        }
                        if (!x8.K0(aVar.f331354b)) {
                            String str3 = "";
                            Iterator it = linkedList.iterator();
                            while (it.hasNext()) {
                                String str4 = (String) it.next();
                                d3 d3VarF0 = ((o3) l4.Ta()).f0(str4);
                                if (d3VarF0 != null) {
                                    String strL2 = d3VarF0.l2();
                                    str3 = x8.K0(strL2) ? str3 + str4 : str3 + strL2;
                                } else {
                                    str3 = str3 + str4;
                                }
                                if (linkedList.getLast() != str4) {
                                    str3 = str3 + ",";
                                }
                            }
                            aVar.f331357e = str3;
                            aVar.f331358f = String.format(aVar.f331354b, str3);
                        }
                    } else {
                        c1.c(c1Var, aVar);
                    }
                } else if (iOptInt == ADInfo.ADChainStrengthenDefaultWording && jSONObject.has("Wording")) {
                    aVar.f331354b = jSONObject.optString("Wording");
                } else {
                    c1.c(c1Var, aVar);
                }
            } else {
                c1.c(c1Var, aVar);
            }
            c1.d(c1Var, aVar);
        } catch (Throwable th7) {
            th = th7;
            m2.e("DynamicDataReqHelper", th.toString(), null);
            SnsMethodCalculate.markEndTimeMs(str, "com.tencent.mm.plugin.sns.ad.timeline.helper.DynamicDataReqHelper$AdChainSceneEndCallback$2");
        }
        SnsMethodCalculate.markEndTimeMs(str, "com.tencent.mm.plugin.sns.ad.timeline.helper.DynamicDataReqHelper$AdChainSceneEndCallback$2");
    }
}
