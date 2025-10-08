package is3;

import android.content.Context;
import com.tencent.mm.plugin.sns.ad.adxml.AdClickActionInfo;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import nx3.n0;
import pw3.p;

/* loaded from: classes4.dex */
public final class a {

    /* renamed from: a */
    public static final a f272339a = new a();

    public static final void a(Context context, AdClickActionInfo adClickActionInfo, n0 n0Var, String str) {
        zt3.d dVar;
        SnsMethodCalculate.markStartTimeMs("doAction", "com.tencent.mm.plugin.sns.ad.landingpage.component.handler.ButtonCompPostActionHandler");
        if (str != null) {
            dVar = new zt3.d();
            dVar.b("componentId", str);
        } else {
            dVar = null;
        }
        SnsMethodCalculate.markStartTimeMs("doAction", "com.tencent.mm.plugin.sns.ad.landingpage.component.handler.ButtonCompPostActionHandler");
        if (context == null || adClickActionInfo == null || n0Var == null) {
            m2.e("SnsAd.CompActionHandler", "the context, action info or page is null, when do component post action!!", null);
            SnsMethodCalculate.markEndTimeMs("doAction", "com.tencent.mm.plugin.sns.ad.landingpage.component.handler.ButtonCompPostActionHandler");
        } else {
            try {
                m2.j("SnsAd.CompActionHandler", "it is going to do action, action type is " + adClickActionInfo.f152821b, null);
                f272339a.b(context, adClickActionInfo, n0Var, dVar);
            } catch (Throwable th6) {
                p.c("doPostAction", th6);
            }
            m2.j("SnsAd.CompActionHandler", "the action is done, action type is " + adClickActionInfo.f152821b, null);
            SnsMethodCalculate.markEndTimeMs("doAction", "com.tencent.mm.plugin.sns.ad.landingpage.component.handler.ButtonCompPostActionHandler");
        }
        SnsMethodCalculate.markEndTimeMs("doAction", "com.tencent.mm.plugin.sns.ad.landingpage.component.handler.ButtonCompPostActionHandler");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:102:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x00c3  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x00ca  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x00cc  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x010e  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x0111  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x011a  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x011e  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x012e  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x0131  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x009d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void b(android.content.Context r15, com.tencent.mm.plugin.sns.ad.adxml.AdClickActionInfo r16, nx3.n0 r17, zt3.d r18) {
        /*
            Method dump skipped, instructions count: 321
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: is3.a.b(android.content.Context, com.tencent.mm.plugin.sns.ad.adxml.AdClickActionInfo, nx3.n0, zt3.d):void");
    }
}
