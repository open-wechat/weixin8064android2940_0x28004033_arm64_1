package lz3;

import com.tencent.mm.plugin.sns.ui.improve.item.header.ImproveItemFooter;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.plugin.sns.ui.n9;
import ph5.n0;
import wq4.q84;

/* loaded from: classes4.dex */
public final class j implements n9 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ pz3.a f301554a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ImproveItemFooter f301555b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f301556c;

    public j(pz3.a aVar, ImproveItemFooter improveItemFooter, String str) {
        this.f301554a = aVar;
        this.f301555b = improveItemFooter;
        this.f301556c = str;
    }

    @Override // com.tencent.mm.plugin.sns.ui.n9
    public void c(String workTagId, int i16) {
        SnsMethodCalculate.markStartTimeMs("onProgress", "com.tencent.mm.plugin.sns.ui.improve.item.header.ImproveItemFooter$loadExportVideoLayout$2");
        kotlin.jvm.internal.o.g(workTagId, "workTagId");
        if (kotlin.jvm.internal.o.b(workTagId, ((q84) n0.V(dx3.f.a(this.f301554a.k().m1()))).f408110p0)) {
            ImproveItemFooter.c(this.f301555b).g(this.f301556c, (int) (i16 * 0.8d));
        }
        SnsMethodCalculate.markEndTimeMs("onProgress", "com.tencent.mm.plugin.sns.ui.improve.item.header.ImproveItemFooter$loadExportVideoLayout$2");
    }

    @Override // com.tencent.mm.plugin.sns.ui.n9
    public void d(int i16, sr4.a aVar, String workTagId) {
        SnsMethodCalculate.markStartTimeMs("onFinish", "com.tencent.mm.plugin.sns.ui.improve.item.header.ImproveItemFooter$loadExportVideoLayout$2");
        kotlin.jvm.internal.o.g(workTagId, "workTagId");
        if (kotlin.jvm.internal.o.b(workTagId, ((q84) n0.V(dx3.f.a(this.f301554a.k().m1()))).f408110p0)) {
            int i17 = ImproveItemFooter.f159172v;
            SnsMethodCalculate.markStartTimeMs("access$getMaasVideoHandler$p", "com.tencent.mm.plugin.sns.ui.improve.item.header.ImproveItemFooter");
            h04.d dVar = this.f301555b.f159186t;
            SnsMethodCalculate.markEndTimeMs("access$getMaasVideoHandler$p", "com.tencent.mm.plugin.sns.ui.improve.item.header.ImproveItemFooter");
            dVar.d();
        }
        SnsMethodCalculate.markEndTimeMs("onFinish", "com.tencent.mm.plugin.sns.ui.improve.item.header.ImproveItemFooter$loadExportVideoLayout$2");
    }
}
