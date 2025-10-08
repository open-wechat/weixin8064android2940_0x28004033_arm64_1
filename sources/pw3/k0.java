package pw3;

import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.pluginsdk.model.app.t4;

/* loaded from: classes4.dex */
public class k0 implements t4 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f331522a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f331523b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f331524c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f331525d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ c f331526e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f331527f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ SnsInfo f331528g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f331529h;

    public k0(int i16, String str, String str2, String str3, c cVar, String str4, SnsInfo snsInfo, int i17) {
        this.f331522a = i16;
        this.f331523b = str;
        this.f331524c = str2;
        this.f331525d = str3;
        this.f331526e = cVar;
        this.f331527f = str4;
        this.f331528g = snsInfo;
        this.f331529h = i17;
    }

    @Override // com.tencent.mm.pluginsdk.model.app.t4
    public void a(boolean z16, boolean z17) {
        qw3.i iVar;
        SnsMethodCalculate.markStartTimeMs("onLaunchApp", "com.tencent.mm.plugin.sns.data.SnsAdUtil$5");
        String str = this.f331525d;
        String str2 = this.f331524c;
        String str3 = this.f331523b;
        int i16 = this.f331522a;
        if (z16) {
            c cVar = this.f331526e;
            if (i16 != 2) {
                l0.s0(str3, str2, str, 2, "0");
                nr3.z.c(cVar);
            }
            nr3.z.f(cVar, 1);
            String str4 = this.f331527f;
            String str5 = this.f331523b;
            String str6 = this.f331524c;
            String str7 = this.f331525d;
            SnsInfo snsInfo = this.f331528g;
            int i17 = cVar.f331399m;
            SnsMethodCalculate.markStartTimeMs("newInstance", "com.tencent.mm.plugin.sns.device.appstore.ApkWatcherInfo");
            try {
                iVar = new qw3.i(str4, str5, str6, str7, snsInfo, true, i17);
                SnsMethodCalculate.markEndTimeMs("newInstance", "com.tencent.mm.plugin.sns.device.appstore.ApkWatcherInfo");
            } catch (Throwable unused) {
                SnsMethodCalculate.markEndTimeMs("newInstance", "com.tencent.mm.plugin.sns.device.appstore.ApkWatcherInfo");
                iVar = null;
            }
            if (iVar != null) {
                if (this.f331529h == 4) {
                    iVar.f340701j = 2;
                }
                qw3.h.i(iVar);
            }
        } else if (i16 != 2) {
            l0.s0(str3, str2, str, 2, "2");
        }
        SnsMethodCalculate.markEndTimeMs("onLaunchApp", "com.tencent.mm.plugin.sns.data.SnsAdUtil$5");
    }
}
