package hw3;

import com.tencent.mm.plugin.sns.model.t;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x3;
import java.lang.ref.WeakReference;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class e implements t {

    /* renamed from: a, reason: collision with root package name */
    public final WeakReference f265461a;

    /* renamed from: b, reason: collision with root package name */
    public final int f265462b;

    public e(f fVar, int i16, a aVar) {
        this.f265461a = new WeakReference(fVar);
        this.f265462b = i16;
    }

    @Override // com.tencent.mm.plugin.sns.model.t
    public void a(Object obj) {
        SnsMethodCalculate.markStartTimeMs("onCallback", "com.tencent.mm.plugin.sns.controller.HalfScreenAddBrandController$AddContactSceneLandPageEnd");
        SnsMethodCalculate.markEndTimeMs("onCallback", "com.tencent.mm.plugin.sns.controller.HalfScreenAddBrandController$AddContactSceneLandPageEnd");
    }

    @Override // com.tencent.mm.plugin.sns.model.t
    public void b(int i16, int i17, Object obj) {
        JSONObject jSONObject;
        SnsMethodCalculate.markStartTimeMs("onCallback", "com.tencent.mm.plugin.sns.controller.HalfScreenAddBrandController$AddContactSceneLandPageEnd");
        if (!(obj instanceof String)) {
            SnsMethodCalculate.markEndTimeMs("onCallback", "com.tencent.mm.plugin.sns.controller.HalfScreenAddBrandController$AddContactSceneLandPageEnd");
            return;
        }
        try {
            jSONObject = new JSONObject((String) obj);
        } catch (Throwable th6) {
            m2.e("HalfScreenAddBrandController", th6.toString(), null);
            jSONObject = null;
        }
        if (jSONObject == null) {
            SnsMethodCalculate.markEndTimeMs("onCallback", "com.tencent.mm.plugin.sns.controller.HalfScreenAddBrandController$AddContactSceneLandPageEnd");
        } else {
            x3.h(new d(this, i17, jSONObject.optString("errMsg"), i16, jSONObject.optString("respUsername")));
            SnsMethodCalculate.markEndTimeMs("onCallback", "com.tencent.mm.plugin.sns.controller.HalfScreenAddBrandController$AddContactSceneLandPageEnd");
        }
    }
}
