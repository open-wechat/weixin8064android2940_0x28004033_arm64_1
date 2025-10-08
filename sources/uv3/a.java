package uv3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import kotlin.jvm.internal.i;
import kotlin.jvm.internal.o;
import rg0.j1;

/* loaded from: classes3.dex */
public final class a {
    public a(i iVar) {
    }

    public final String a(String str) {
        SnsMethodCalculate.markStartTimeMs("generateKey", "com.tencent.mm.plugin.sns.ad.widget.nickname.AdHandleImageSpanLogic$Companion");
        String str2 = str + "_" + j1.b().j();
        o.f(str2, "toString(...)");
        SnsMethodCalculate.markEndTimeMs("generateKey", "com.tencent.mm.plugin.sns.ad.widget.nickname.AdHandleImageSpanLogic$Companion");
        return str2;
    }
}
