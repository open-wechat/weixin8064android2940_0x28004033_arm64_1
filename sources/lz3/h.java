package lz3;

import com.tencent.mm.plugin.sns.ui.improve.item.header.ImproveItemFooter;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import jx3.b0;
import jx3.z;
import org.json.JSONObject;
import s65.a1;

/* loaded from: classes4.dex */
public final class h implements xj.j {

    /* renamed from: a */
    public final /* synthetic */ nz3.p f301549a;

    /* renamed from: b */
    public final /* synthetic */ ImproveItemFooter f301550b;

    public h(nz3.p pVar, ImproveItemFooter improveItemFooter) {
        this.f301549a = pVar;
        this.f301550b = improveItemFooter;
    }

    @Override // xj.j
    public void a(boolean z16, String err_msg, JSONObject jSONObject) {
        SnsMethodCalculate.markStartTimeMs("onCallback", "com.tencent.mm.plugin.sns.ui.improve.item.header.ImproveItemFooter$loadBizPostView$callback$1");
        kotlin.jvm.internal.o.g(err_msg, "err_msg");
        m2.j("MicroMsg.Improve.ItemFooter", "postSnsPhotoToBiz: success=" + z16 + ", err_msg=" + err_msg + " extraInfo=" + jSONObject, null);
        b0 b0VarB = z.f284578a.b(this.f301549a.c1());
        if (b0VarB != null) {
            SnsMethodCalculate.markStartTimeMs("setShouldShowShare", "com.tencent.mm.plugin.sns.snstimeline.TimelineSessionPostInfo");
            b0VarB.f284497g = false;
            SnsMethodCalculate.markEndTimeMs("setShouldShowShare", "com.tencent.mm.plugin.sns.snstimeline.TimelineSessionPostInfo");
            a1.f(new g(this.f301550b));
        }
        SnsMethodCalculate.markEndTimeMs("onCallback", "com.tencent.mm.plugin.sns.ui.improve.item.header.ImproveItemFooter$loadBizPostView$callback$1");
    }
}
