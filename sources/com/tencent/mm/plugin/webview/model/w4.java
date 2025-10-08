package com.tencent.mm.plugin.webview.model;

import android.os.Bundle;
import com.tencent.mm.autogen.events.ReportAdH5LoadEvent;
import com.tencent.mm.modelsns.SnsAdClick;
import com.tencent.mm.pluginsdk.ui.tools.z8;
import com.tencent.mm.sdk.platformtools.ba;
import com.tencent.mm.sdk.platformtools.m6;
import com.tencent.mm.sdk.platformtools.x8;
import dl.xq;
import java.util.ArrayList;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\t\u001a\u00020\u00062\u000e\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00010\u00000\u00002*\u0010\u0005\u001a&\u0012\f\u0012\n \u0001*\u0004\u0018\u00010\u00040\u0004 \u0001*\u0012\u0012\f\u0012\n \u0001*\u0004\u0018\u00010\u00040\u0004\u0018\u00010\u00030\u0003H\n\u00a2\u0006\u0004\b\u0007\u0010\b"}, d2 = {"Landroid/os/Bundle;", "kotlin.jvm.PlatformType", "data", "Lcom/tencent/mm/ipcinvoker/r;", "Lcom/tencent/mm/ipcinvoker/type/IPCVoid;", "<anonymous parameter 1>", "Loh5/f0;", "invoke", "(Landroid/os/Bundle;Lcom/tencent/mm/ipcinvoker/r;)V", "<anonymous>"}, k = 3, mv = {1, 9, 0})
/* loaded from: classes4.dex */
final class w4<InputType, ResultType> implements com.tencent.mm.ipcinvoker.j {

    /* renamed from: d, reason: collision with root package name */
    public static final w4 f173103d = new w4();

    @Override // com.tencent.mm.ipcinvoker.j
    public void invoke(Object obj, com.tencent.mm.ipcinvoker.r rVar) {
        Bundle bundle = (Bundle) obj;
        ArrayList<String> stringArrayList = bundle.getStringArrayList("reportAdH5Load");
        if (stringArrayList == null || !(!stringArrayList.isEmpty())) {
            return;
        }
        ReportAdH5LoadEvent reportAdH5LoadEvent = new ReportAdH5LoadEvent();
        SnsAdClick snsAdClick = (SnsAdClick) bundle.getParcelable("snsAdClick");
        xq xqVar = reportAdH5LoadEvent.f52028g;
        xqVar.f214594a = snsAdClick;
        String str = stringArrayList.get(0);
        m6 m6Var = z8.f181549a;
        xqVar.f214595b = ba.a(str);
        xqVar.f214597d = x8.D1(stringArrayList.get(1), 0);
        xqVar.f214598e = x8.E1(stringArrayList.get(2));
        xqVar.f214599f = stringArrayList.get(3);
        xqVar.f214596c = bundle.getInt("errCode", 0);
        reportAdH5LoadEvent.e();
    }
}
