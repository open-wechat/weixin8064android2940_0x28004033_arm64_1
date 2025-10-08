package ez3;

import android.content.Context;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.sns.ui.improve.component.unread.ImproveUnreadTierView;
import com.tencent.mm.plugin.sns.ui.improve.component.unread.ImproveUnreadUIC;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;
import d05.z;
import s65.n0;

/* loaded from: classes4.dex */
public final class a extends n0 {

    /* renamed from: a */
    public final /* synthetic */ ImproveUnreadTierView f224692a;

    public a(ImproveUnreadTierView improveUnreadTierView) {
        this.f224692a = improveUnreadTierView;
    }

    @Override // s65.n0
    public long getExposedId(View view) {
        SnsMethodCalculate.markStartTimeMs("getExposedId", "com.tencent.mm.plugin.sns.ui.improve.component.unread.ImproveUnreadTierView$1");
        kotlin.jvm.internal.o.g(view, "view");
        long jHashCode = this.f224692a.hashCode();
        SnsMethodCalculate.markEndTimeMs("getExposedId", "com.tencent.mm.plugin.sns.ui.improve.component.unread.ImproveUnreadTierView$1");
        return jHashCode;
    }

    @Override // s65.n0
    public void onViewExposed(View view, long j16, long j17, boolean z16) {
        SnsMethodCalculate.markStartTimeMs("onViewExposed", "com.tencent.mm.plugin.sns.ui.improve.component.unread.ImproveUnreadTierView$1");
        kotlin.jvm.internal.o.g(view, "view");
        if (z16) {
            long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
            r4.G().y("Key-Unread-Expose", jCurrentTimeMillis);
            Context context = this.f224692a.getContext();
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            z zVar = z.f207384a;
            if (!(context instanceof AppCompatActivity)) {
                throw new IllegalStateException("Check failed.".toString());
            }
            ImproveUnreadUIC improveUnreadUIC = (ImproveUnreadUIC) zVar.a((AppCompatActivity) context).a(ImproveUnreadUIC.class);
            improveUnreadUIC.getClass();
            SnsMethodCalculate.markStartTimeMs("unreadBtnExpose", "com.tencent.mm.plugin.sns.ui.improve.component.unread.ImproveUnreadUIC");
            improveUnreadUIC.f159118o++;
            if (improveUnreadUIC.f159119p <= 0) {
                improveUnreadUIC.f159119p = System.currentTimeMillis();
            }
            SnsMethodCalculate.markEndTimeMs("unreadBtnExpose", "com.tencent.mm.plugin.sns.ui.improve.component.unread.ImproveUnreadUIC");
            hz3.e eVar = hz3.e.f265863a;
            SnsMethodCalculate.markStartTimeMs("setUnreadTierExposed", "com.tencent.mm.plugin.sns.ui.improve.finder.FinderTierManager");
            hz3.e.f265869g = true;
            SnsMethodCalculate.markEndTimeMs("setUnreadTierExposed", "com.tencent.mm.plugin.sns.ui.improve.finder.FinderTierManager");
            m2.j("MicroMsg.ImproveUnreadTierView", "markTierIndicatorExpose time:" + jCurrentTimeMillis, null);
        }
        SnsMethodCalculate.markEndTimeMs("onViewExposed", "com.tencent.mm.plugin.sns.ui.improve.component.unread.ImproveUnreadTierView$1");
    }
}
