package sx3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.ui.widget.dialog.l3;
import com.tencent.mm.ui.widget.dialog.o3;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import kotlin.jvm.internal.o;
import org.chromium.base.BaseSwitches;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import rx3.k;

/* loaded from: classes7.dex */
public final class d implements l3 {

    /* renamed from: a */
    public final /* synthetic */ xx3.b f359499a;

    /* renamed from: b */
    public final /* synthetic */ k f359500b;

    /* renamed from: c */
    public final /* synthetic */ String f359501c;

    /* renamed from: d */
    public final /* synthetic */ o3 f359502d;

    public d(xx3.b bVar, k kVar, String str, o3 o3Var) {
        this.f359499a = bVar;
        this.f359500b = kVar;
        this.f359501c = str;
        this.f359502d = o3Var;
    }

    @Override // com.tencent.mm.ui.widget.dialog.l3
    public final void a() throws JSONException {
        SnsMethodCalculate.markStartTimeMs("onClick", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.h5component.wheelpicker.WheelPickerCaller$handleOpenWheelPicker$2");
        HashMap map = new HashMap();
        map.put("ret", 0);
        try {
            JSONArray jSONArray = new JSONArray();
            Iterator it = ((ArrayList) ((yx3.c) this.f359499a).a()).iterator();
            while (it.hasNext()) {
                xx3.d dVar = (xx3.d) it.next();
                JSONObject jSONObject = new JSONObject();
                dVar.getClass();
                SnsMethodCalculate.markStartTimeMs("getKey", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.widget.wheelpickerview.PickItem");
                SnsMethodCalculate.markEndTimeMs("getKey", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.widget.wheelpickerview.PickItem");
                jSONObject.put("k", dVar.f428231a);
                SnsMethodCalculate.markStartTimeMs("getLabel", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.widget.wheelpickerview.PickItem");
                SnsMethodCalculate.markEndTimeMs("getLabel", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.widget.wheelpickerview.PickItem");
                jSONObject.put(BaseSwitches.V, dVar.f428232b);
                jSONArray.put(jSONObject);
            }
            map.put("jsapi_callback_json_special_key", "result");
            String string = jSONArray.toString();
            o.f(string, "toString(...)");
            map.put("result", string);
        } catch (Exception unused) {
        }
        this.f359500b.e(this.f359501c, "ok", map);
        this.f359502d.z();
        SnsMethodCalculate.markEndTimeMs("onClick", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.h5component.wheelpicker.WheelPickerCaller$handleOpenWheelPicker$2");
    }
}
