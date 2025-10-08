package hw3;

import android.content.Context;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import java.lang.ref.WeakReference;
import org.json.JSONException;

/* loaded from: classes4.dex */
public class d implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ int f265456d;

    /* renamed from: e */
    public final /* synthetic */ String f265457e;

    /* renamed from: f */
    public final /* synthetic */ int f265458f;

    /* renamed from: g */
    public final /* synthetic */ String f265459g;

    /* renamed from: h */
    public final /* synthetic */ e f265460h;

    public d(e eVar, int i16, String str, int i17, String str2) {
        this.f265460h = eVar;
        this.f265456d = i16;
        this.f265457e = str;
        this.f265458f = i17;
        this.f265459g = str2;
    }

    @Override // java.lang.Runnable
    public void run() throws JSONException {
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.controller.HalfScreenAddBrandController$AddContactSceneLandPageEnd$1");
        SnsMethodCalculate.markStartTimeMs("access$700", "com.tencent.mm.plugin.sns.controller.HalfScreenAddBrandController$AddContactSceneLandPageEnd");
        e eVar = this.f265460h;
        WeakReference weakReference = eVar.f265461a;
        SnsMethodCalculate.markEndTimeMs("access$700", "com.tencent.mm.plugin.sns.controller.HalfScreenAddBrandController$AddContactSceneLandPageEnd");
        if (weakReference == null) {
            m2.s("HalfScreenAddBrandController", "AddContactSceneLandPageEnd, controllerRef is null", null);
            SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.controller.HalfScreenAddBrandController$AddContactSceneLandPageEnd$1");
            return;
        }
        SnsMethodCalculate.markStartTimeMs("access$700", "com.tencent.mm.plugin.sns.controller.HalfScreenAddBrandController$AddContactSceneLandPageEnd");
        WeakReference weakReference2 = eVar.f265461a;
        SnsMethodCalculate.markEndTimeMs("access$700", "com.tencent.mm.plugin.sns.controller.HalfScreenAddBrandController$AddContactSceneLandPageEnd");
        f fVar = (f) weakReference2.get();
        if (fVar == null) {
            m2.s("HalfScreenAddBrandController", "AddContactSceneLandPageEnd, controllerRef get is null", null);
            SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.controller.HalfScreenAddBrandController$AddContactSceneLandPageEnd$1");
            return;
        }
        SnsMethodCalculate.markStartTimeMs("access$200", "com.tencent.mm.plugin.sns.controller.HalfScreenAddBrandController");
        Context context = fVar.f265465c;
        SnsMethodCalculate.markEndTimeMs("access$200", "com.tencent.mm.plugin.sns.controller.HalfScreenAddBrandController");
        if (f.a(fVar) != null) {
            f.a(fVar).dismiss();
            SnsMethodCalculate.markStartTimeMs("access$302", "com.tencent.mm.plugin.sns.controller.HalfScreenAddBrandController");
            fVar.f265468f = null;
            SnsMethodCalculate.markEndTimeMs("access$302", "com.tencent.mm.plugin.sns.controller.HalfScreenAddBrandController");
        }
        m2.j("HalfScreenAddBrandController", "catch add Contact errCode: %d && errMsg: %s", Integer.valueOf(this.f265456d), this.f265457e);
        int i16 = this.f265458f;
        int i17 = this.f265456d;
        String str = this.f265457e;
        SnsMethodCalculate.markStartTimeMs("access$800", "com.tencent.mm.plugin.sns.controller.HalfScreenAddBrandController$AddContactSceneLandPageEnd");
        int i18 = eVar.f265462b;
        SnsMethodCalculate.markEndTimeMs("access$800", "com.tencent.mm.plugin.sns.controller.HalfScreenAddBrandController$AddContactSceneLandPageEnd");
        f.b(fVar, context, i16, i17, str, i18, this.f265459g);
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.controller.HalfScreenAddBrandController$AddContactSceneLandPageEnd$1");
    }
}
