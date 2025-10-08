package ry3;

import android.view.View;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes4.dex */
public final class o implements av3.c {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ p f350744a;

    public o(p pVar) {
        this.f350744a = pVar;
    }

    @Override // av3.c
    public final void a(View view, av3.b event, int i16, int i17) {
        SnsMethodCalculate.markStartTimeMs("onProgress", "com.tencent.mm.plugin.sns.ui.detail.item.AdDynamicViewDetailItem$videoCallbackListener$1");
        kotlin.jvm.internal.o.g(event, "event");
        SnsMethodCalculate.markStartTimeMs("getTAG", "com.tencent.mm.plugin.sns.ui.detail.item.AdDynamicViewDetailItem$Companion");
        SnsMethodCalculate.markStartTimeMs("access$getTAG$cp", "com.tencent.mm.plugin.sns.ui.detail.item.AdDynamicViewDetailItem");
        SnsMethodCalculate.markEndTimeMs("access$getTAG$cp", "com.tencent.mm.plugin.sns.ui.detail.item.AdDynamicViewDetailItem");
        SnsMethodCalculate.markEndTimeMs("getTAG", "com.tencent.mm.plugin.sns.ui.detail.item.AdDynamicViewDetailItem$Companion");
        m2.j("AdDynamicViewDetailItem", "the video call back " + event + ", duration: " + i16 + ", progress: " + i17, null);
        uu3.m2 m2VarL = this.f350744a.l();
        if (m2VarL != null) {
            m2VarL.U(event, i16, i17);
        }
        SnsMethodCalculate.markEndTimeMs("onProgress", "com.tencent.mm.plugin.sns.ui.detail.item.AdDynamicViewDetailItem$videoCallbackListener$1");
    }
}
