package ms3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.Map;

/* loaded from: classes4.dex */
public final class j implements rx3.k {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ls3.d f306514d;

    public j(ls3.d dVar) {
        this.f306514d = dVar;
    }

    @Override // rx3.k
    public final void e(String str, String str2, Map map) {
        SnsMethodCalculate.markStartTimeMs("callJs", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.form.impl.FormJsApiOpenFinderProfile$doAction$2");
        Map mapA = ls3.i.f300281a.a(map);
        m2.j("SnsAdForm.OpenFinderProfile", "the open finder profile callback, " + mapA + "!!", null);
        if (str2 == null) {
            str2 = "";
        }
        this.f306514d.a(str2, mapA);
        SnsMethodCalculate.markEndTimeMs("callJs", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.form.impl.FormJsApiOpenFinderProfile$doAction$2");
    }
}
