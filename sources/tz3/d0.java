package tz3;

import android.content.Context;
import android.os.SystemClock;
import android.text.TextUtils;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes3.dex */
public final class d0 implements f4.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f368331a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Context f368332b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ e0 f368333c;

    public d0(String str, Context context, e0 e0Var) {
        this.f368331a = str;
        this.f368332b = context;
        this.f368333c = e0Var;
    }

    @Override // f4.a
    public void accept(Object obj) {
        SnsMethodCalculate.markStartTimeMs("accept", "com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleShareHelper$saveDownloadedVideo$1");
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        SnsMethodCalculate.markStartTimeMs("accept", "com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleShareHelper$saveDownloadedVideo$1");
        String str = this.f368331a;
        if (!zBooleanValue || TextUtils.isEmpty(str)) {
            Context context = this.f368332b;
            co.a.makeText(context, context.getString(R.string.k7a), 1).show();
            m2.s("MicroMsg.FlexibleShareHelper", hashCode() + " save downloaded video fail, granted = " + zBooleanValue + ", fullPath = " + str, null);
            SnsMethodCalculate.markEndTimeMs("accept", "com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleShareHelper$saveDownloadedVideo$1");
        } else {
            boolean z16 = x8.f182599a;
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            n70.b0 b0Var = (n70.b0) bv4.n0.c(n70.b0.class);
            Context context2 = this.f368332b;
            String str2 = this.f368331a;
            ((m70.g) b0Var).ga(context2, str2, new c0(context2, this.f368333c, jElapsedRealtime, str2));
            SnsMethodCalculate.markEndTimeMs("accept", "com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleShareHelper$saveDownloadedVideo$1");
        }
        SnsMethodCalculate.markEndTimeMs("accept", "com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleShareHelper$saveDownloadedVideo$1");
    }
}
