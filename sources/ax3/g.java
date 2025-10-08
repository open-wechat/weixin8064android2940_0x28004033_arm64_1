package ax3;

import android.content.Context;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.lk;
import com.tencent.mm.ui.nk;
import com.tencent.mm.ui.pg;
import com.tencent.mm.ui.qg;
import kotlin.jvm.internal.o;

/* loaded from: classes7.dex */
public final class g {

    /* renamed from: a */
    public static final g f10275a = new g();

    /* renamed from: b */
    public static a f10276b = null;

    /* renamed from: c */
    public static int f10277c = -1;

    public final a a(int i16) {
        SnsMethodCalculate.markStartTimeMs("calculateResolutionRadioConfig", "com.tencent.mm.plugin.sns.model.resolutionratio.SnsResolutionRadioConfigManager");
        Context context = a3.f181960a;
        pg pgVarA = qg.a(null);
        int i17 = pgVarA.f196354a;
        int i18 = (i17 * 16) / 9;
        if (i16 == -1) {
            SnsMethodCalculate.markStartTimeMs("updateNavigationBarHeightValue", "com.tencent.mm.plugin.sns.model.resolutionratio.SnsResolutionRadioConfigManager");
            f10277c = nk.c(a3.f181960a);
            SnsMethodCalculate.markEndTimeMs("updateNavigationBarHeightValue", "com.tencent.mm.plugin.sns.model.resolutionratio.SnsResolutionRadioConfigManager");
            SnsMethodCalculate.markStartTimeMs("getNavigationBarHeight", "com.tencent.mm.plugin.sns.model.resolutionratio.SnsResolutionRadioConfigManager");
            int i19 = f10277c;
            SnsMethodCalculate.markEndTimeMs("getNavigationBarHeight", "com.tencent.mm.plugin.sns.model.resolutionratio.SnsResolutionRadioConfigManager");
            i16 = i19;
        }
        f10277c = i16;
        int iH = nk.h(a3.f181960a);
        int iE = lk.e(context, R.dimen.ay);
        int i26 = i16 + iH + iE + i18;
        int i27 = pgVarA.f196355b;
        a cVar = i27 >= i26 ? new c() : i27 > i18 + i16 ? new d(true) : i27 > i18 ? new e(true, true) : i27 == i18 ? new b(true, true) : i27 < i18 ? new f(true, true) : null;
        StringBuilder sb6 = new StringBuilder("calculateResolutionRadioConfig: config:");
        sb6.append(cVar != null ? cVar.getClass().getCanonicalName() : null);
        sb6.append(", shortSide:");
        sb6.append(i17);
        sb6.append(", longSide:");
        sb6.append(i27);
        sb6.append(", bottomHeight:");
        sb6.append(i16);
        sb6.append(", statusBarHeight:");
        sb6.append(iH);
        sb6.append(", actionbarHeight:");
        sb6.append(iE);
        m2.j("MicroMsg.SnsResolutionRadioConfigManager", sb6.toString(), null);
        o.d(cVar);
        SnsMethodCalculate.markEndTimeMs("calculateResolutionRadioConfig", "com.tencent.mm.plugin.sns.model.resolutionratio.SnsResolutionRadioConfigManager");
        return cVar;
    }
}
