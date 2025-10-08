package sx3;

import android.app.Activity;
import android.content.Context;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.oj;
import com.tencent.mm.ui.widget.dialog.o3;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.jvm.internal.o;
import org.chromium.base.BaseSwitches;
import org.json.JSONArray;
import org.json.JSONObject;
import rx3.k;

/* loaded from: classes7.dex */
public abstract class e {
    public static final void a(Context context, String callbackId, JSONObject paramsJson, k callbackInterface) {
        String str;
        String str2;
        ArrayList arrayList;
        ArrayList arrayList2;
        ArrayList arrayList3;
        xx3.c cVar;
        ArrayList arrayList4;
        Object obj;
        Iterator it;
        boolean zB;
        String str3 = "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.h5component.wheelpicker.WheelPickerCaller";
        SnsMethodCalculate.markStartTimeMs("handleOpenWheelPicker", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.h5component.wheelpicker.WheelPickerCaller");
        o.g(context, "context");
        o.g(callbackId, "callbackId");
        o.g(paramsJson, "paramsJson");
        o.g(callbackInterface, "callbackInterface");
        if (!(context instanceof Activity)) {
            m2.s("WheelPickerCaller", "handleOpenWheelPicker error", null);
            SnsMethodCalculate.markEndTimeMs("handleOpenWheelPicker", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.h5component.wheelpicker.WheelPickerCaller");
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(paramsJson.optString("pickerParams"));
            String strOptString = jSONObject.optString(FFmpegMetadataRetriever.METADATA_KEY_TITLE);
            if (strOptString == null) {
                strOptString = "";
            }
            SnsMethodCalculate.markStartTimeMs("parseJson", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.h5component.wheelpicker.JsDataMapper");
            int iOptInt = jSONObject.optInt("deep");
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("default");
            ArrayList arrayList5 = new ArrayList();
            ArrayList arrayList6 = new ArrayList();
            String str4 = "k";
            if (jSONArrayOptJSONArray != null) {
                arrayList = arrayList5;
                int length = jSONArrayOptJSONArray.length();
                str = "handleOpenWheelPicker";
                int i16 = 0;
                while (i16 < length) {
                    int i17 = length;
                    JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i16);
                    JSONArray jSONArray = jSONArrayOptJSONArray;
                    String strOptString2 = jSONObjectOptJSONObject != null ? jSONObjectOptJSONObject.optString("k") : null;
                    String str5 = str3;
                    String str6 = strOptString2 == null ? "" : strOptString2;
                    String strOptString3 = jSONObjectOptJSONObject != null ? jSONObjectOptJSONObject.optString(BaseSwitches.V) : null;
                    if (strOptString3 == null) {
                        strOptString3 = "";
                    }
                    arrayList6.add(new xx3.d(str6, strOptString3));
                    i16++;
                    length = i17;
                    jSONArrayOptJSONArray = jSONArray;
                    str3 = str5;
                }
                str2 = str3;
            } else {
                str = "handleOpenWheelPicker";
                str2 = "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.h5component.wheelpicker.WheelPickerCaller";
                arrayList = arrayList5;
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            JSONArray jSONArrayOptJSONArray2 = jSONObject.optJSONArray("transferTable");
            if (jSONArrayOptJSONArray2 != null) {
                int length2 = jSONArrayOptJSONArray2.length();
                int i18 = 0;
                while (i18 < length2) {
                    int i19 = length2;
                    JSONObject jSONObjectOptJSONObject2 = jSONArrayOptJSONArray2.optJSONObject(i18);
                    String strOptString4 = jSONObjectOptJSONObject2.optString(str4);
                    JSONArray jSONArray2 = jSONArrayOptJSONArray2;
                    String str7 = strOptString4 == null ? "" : strOptString4;
                    String strOptString5 = jSONObjectOptJSONObject2.optString(BaseSwitches.V);
                    o.f(strOptString5, "optString(...)");
                    linkedHashMap.put(str7, strOptString5);
                    i18++;
                    length2 = i19;
                    str4 = str4;
                    jSONArrayOptJSONArray2 = jSONArray2;
                }
            }
            JSONArray jSONArrayOptJSONArray3 = jSONObject.optJSONArray("data");
            ArrayList arrayList7 = new ArrayList();
            xx3.c cVar2 = new xx3.c("root", "root", arrayList7, null);
            if (jSONArrayOptJSONArray3 != null) {
                arrayList2 = arrayList6;
                arrayList3 = arrayList;
                b.f359495a.a(jSONArrayOptJSONArray3, arrayList7, cVar2, 0, iOptInt, linkedHashMap);
            } else {
                arrayList2 = arrayList6;
                arrayList3 = arrayList;
            }
            xx3.c cVar3 = cVar2;
            int i26 = 0;
            while (i26 < iOptInt) {
                List listA = cVar3.a();
                if (listA != null) {
                    Iterator it5 = listA.iterator();
                    while (true) {
                        if (!it5.hasNext()) {
                            cVar = cVar3;
                            arrayList4 = arrayList2;
                            obj = null;
                            break;
                        }
                        Object next = it5.next();
                        xx3.c cVar4 = (xx3.c) next;
                        cVar = cVar3;
                        if (arrayList2.size() > i26) {
                            String strB = cVar4.b();
                            xx3.d dVar = (xx3.d) arrayList2.get(i26);
                            dVar.getClass();
                            arrayList4 = arrayList2;
                            it = it5;
                            SnsMethodCalculate.markStartTimeMs("getKey", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.widget.wheelpickerview.PickItem");
                            SnsMethodCalculate.markEndTimeMs("getKey", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.widget.wheelpickerview.PickItem");
                            zB = o.b(strB, dVar.f428231a);
                        } else {
                            arrayList4 = arrayList2;
                            it = it5;
                            zB = false;
                        }
                        if (zB) {
                            obj = next;
                            break;
                        } else {
                            cVar3 = cVar;
                            arrayList2 = arrayList4;
                            it5 = it;
                        }
                    }
                    xx3.c cVar5 = (xx3.c) obj;
                    if (cVar5 != null) {
                        arrayList3.add(cVar5);
                        cVar3 = cVar5;
                    }
                    i26++;
                    arrayList2 = arrayList4;
                } else {
                    cVar = cVar3;
                    arrayList4 = arrayList2;
                }
                cVar3 = cVar;
                i26++;
                arrayList2 = arrayList4;
            }
            a aVar = new a(iOptInt, cVar2, arrayList3);
            SnsMethodCalculate.markEndTimeMs("parseJson", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.h5component.wheelpicker.JsDataMapper");
            yx3.c cVar6 = new yx3.c(context, aVar);
            o3 o3Var = new o3(context, 1, 2);
            o3Var.m(context.getString(R.string.f46319sg), context.getString(R.string.f46478x1));
            o3Var.o(0);
            c cVar7 = new c(callbackInterface, callbackId, o3Var);
            d dVar2 = new d(cVar6, callbackInterface, callbackId, o3Var);
            o3Var.D = cVar7;
            o3Var.E = dVar2;
            LinearLayout linearLayout = new LinearLayout(context);
            TextView textView = new TextView(context);
            textView.setGravity(17);
            int iH = is4.a.h(context, R.dimen.f37409aa1);
            textView.setText(strOptString);
            oj.o0(textView.getPaint(), 0.8f);
            textView.setTextColor(is4.a.d(context, R.color.f35725k2));
            textView.setTextSize(0, iH);
            linearLayout.addView(textView, new LinearLayout.LayoutParams(-1, is4.a.f(context, R.dimen.a_v)));
            linearLayout.setGravity(17);
            o3Var.r(linearLayout);
            RelativeLayout relativeLayout = new RelativeLayout(context);
            SnsMethodCalculate.markStartTimeMs("getContainerView", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.widget.wheelpickerview.view.MultiPickerWheelViewController");
            LinearLayout linearLayout2 = cVar6.f440260c;
            SnsMethodCalculate.markEndTimeMs("getContainerView", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.widget.wheelpickerview.view.MultiPickerWheelViewController");
            relativeLayout.addView(linearLayout2, -1, is4.a.f(context, R.dimen.a_u));
            o3Var.j(relativeLayout);
            o3Var.A();
            SnsMethodCalculate.markEndTimeMs(str, str2);
        } catch (Exception unused) {
            m2.s("WheelPickerCaller", "handleOpenWheelPicker error params", null);
            SnsMethodCalculate.markEndTimeMs("handleOpenWheelPicker", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.h5component.wheelpicker.WheelPickerCaller");
        }
    }
}
