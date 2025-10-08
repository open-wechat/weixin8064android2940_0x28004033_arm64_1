package ri2;

import com.tencent.live2.jsplugin.V2TXJSAdapterConstants;
import com.tencent.mm.plugin.finder.viewmodel.component.ua;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import oh5.f0;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes14.dex */
public final class l extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ ArrayList f346355d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(ArrayList arrayList) {
        super(0);
        this.f346355d = arrayList;
    }

    @Override // di5.a
    public Object invoke() throws JSONException {
        o oVar = o.f346360a;
        HashMap map = new HashMap();
        for (h hVar : this.f346355d) {
            StringBuilder sb6 = new StringBuilder();
            sb6.append(hVar.f346324a);
            sb6.append('#');
            int i16 = hVar.f346325b;
            sb6.append(i16);
            String string = sb6.toString();
            Object hVar2 = map.get(string);
            if (hVar2 == null) {
                hVar2 = new h(hVar.f346324a, i16);
                map.put(string, hVar2);
            }
            h hVar3 = (h) hVar2;
            hVar3.f346336m += hVar.b();
            hVar3.f346335l += hVar.f346335l;
            hVar3.f346334k.addAll(hVar.f346334k);
        }
        Collection<h> collectionValues = map.values();
        kotlin.jvm.internal.o.f(collectionValues, "<get-values>(...)");
        for (h hVar4 : collectionValues) {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, hVar4.f346324a);
            jSONObject.put(V2TXJSAdapterConstants.PUSHER_KEY_FPS, hVar4.a());
            int[] iArr = new int[5];
            int[] iArr2 = new int[5];
            Iterator it = hVar4.f346334k.iterator();
            while (it.hasNext()) {
                int iIntValue = ((Number) it.next()).intValue();
                if (iIntValue >= 42) {
                    iArr[4] = iArr[4] + 1;
                    iArr2[4] = iArr2[4] + iIntValue;
                } else if (iIntValue >= 24) {
                    iArr[3] = iArr[3] + 1;
                    iArr2[3] = iArr2[3] + iIntValue;
                } else if (iIntValue >= 9) {
                    iArr[2] = iArr[2] + 1;
                    iArr2[2] = iArr2[2] + iIntValue;
                } else if (iIntValue >= 2) {
                    iArr[1] = iArr[1] + 1;
                    iArr2[1] = iArr2[1] + iIntValue;
                } else {
                    iArr[0] = iArr[0] + 1;
                    int i17 = iArr2[0];
                    if (iIntValue < 0) {
                        iIntValue = 0;
                    }
                    iArr2[0] = i17 + iIntValue;
                }
            }
            int i18 = iArr2[1];
            int i19 = iArr2[2];
            int i26 = iArr2[3];
            int i27 = iArr2[4];
            int i28 = i18 + i19 + i26 + i27;
            float f16 = i28 <= 0 ? 0.0f : (i27 * 80.0f) / i28;
            float f17 = i28 <= 0 ? 0.0f : (i26 * 60.0f) / i28;
            float f18 = i28 <= 0 ? 0.0f : (i19 * 40.0f) / i28;
            float f19 = i28 <= 0 ? 0.0f : (i18 * 20.0f) / i28;
            int i29 = iArr[4] + iArr[3] + iArr[2] + iArr[1] + iArr[0];
            float f26 = f16 + f17 + f18 + f19;
            int i36 = hVar4.f346325b;
            jSONObject.put(oa.b.SCORE, fi5.d.b(f26));
            String str = String.format("%.2f", Arrays.copyOf(new Object[]{Float.valueOf(1.0f - (hVar4.f346335l / (hVar4.b() / (1000.0f / i36))))}, 1));
            kotlin.jvm.internal.o.f(str, "format(...)");
            jSONObject.put("dropRate", str);
            jSONObject.put("frameCnt", hVar4.f346335l);
            jSONObject.put("durationMS", hVar4.b());
            jSONObject.put("indexCnt", i29);
            jSONObject.put("frozenIndexCnt", iArr[4]);
            jSONObject.put("highIndexCnt", iArr[3]);
            jSONObject.put("middleIndexCnt", iArr[2]);
            jSONObject.put("normalIndexCnt", iArr[1]);
            jSONObject.put("bestIndexCnt", iArr[0]);
            jSONObject.put("refreshRate", i36);
            jSONObject.put("deviceLevel", o.f346361b);
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("batteryPercentage", ua.f128000e);
            jSONObject2.put("isPowerSaveMode", ua.f128001f);
            jSONObject2.put("isLowBattery", ua.f128002g);
            jSONObject.put("battery", jSONObject2);
            jSONObject.put("isBatteryEnough", (ua.f128002g || ua.f128001f || ua.f128000e < 30) ? false : true);
            o.f346360a.a(hVar4.f346324a, jSONObject);
        }
        return f0.f319900a;
    }
}
