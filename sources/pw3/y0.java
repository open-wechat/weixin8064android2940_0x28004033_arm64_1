package pw3;

import android.content.Context;
import android.view.View;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public final class y0 implements com.tencent.mm.pluginsdk.ui.span.a1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ di5.p f331606a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f331607b;

    public y0(di5.p pVar, String str) {
        this.f331606a = pVar;
        this.f331607b = str;
    }

    @Override // com.tencent.mm.pluginsdk.ui.span.a1
    public final void a(View view, Object obj) {
        SnsMethodCalculate.markStartTimeMs("onClick", "com.tencent.mm.plugin.sns.data.SnsUtilExt$Companion$getDisplayRemarkSpan$snsSpan$1");
        Context context = view.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        this.f331606a.invoke(context, this.f331607b);
        SnsMethodCalculate.markEndTimeMs("onClick", "com.tencent.mm.plugin.sns.data.SnsUtilExt$Companion$getDisplayRemarkSpan$snsSpan$1");
    }
}
