package lz3;

import com.tencent.mm.plugin.sns.ui.improve.item.header.ImproveItemFooter;
import com.tencent.mm.plugin.sns.ui.m9;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.plugin.sns.ui.n9;
import ph5.n0;
import wq4.q84;

/* loaded from: classes4.dex */
public final class i implements n9 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ pz3.a f301551a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ImproveItemFooter f301552b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f301553c;

    public i(pz3.a aVar, ImproveItemFooter improveItemFooter, String str) {
        this.f301551a = aVar;
        this.f301552b = improveItemFooter;
        this.f301553c = str;
    }

    @Override // com.tencent.mm.plugin.sns.ui.n9
    public void c(String workTagId, int i16) {
        SnsMethodCalculate.markStartTimeMs("onProgress", "com.tencent.mm.plugin.sns.ui.improve.item.header.ImproveItemFooter$loadExportVideoLayout$1");
        kotlin.jvm.internal.o.g(workTagId, "workTagId");
        if (kotlin.jvm.internal.o.b(workTagId, ((q84) n0.V(dx3.f.a(this.f301551a.k().m1()))).f408110p0)) {
            ImproveItemFooter.c(this.f301552b).g(this.f301553c, (int) (i16 * 0.8d));
        }
        SnsMethodCalculate.markEndTimeMs("onProgress", "com.tencent.mm.plugin.sns.ui.improve.item.header.ImproveItemFooter$loadExportVideoLayout$1");
    }

    @Override // com.tencent.mm.plugin.sns.ui.n9
    public void d(int i16, sr4.a aVar, String workTagId) {
        SnsMethodCalculate.markStartTimeMs("onFinish", "com.tencent.mm.plugin.sns.ui.improve.item.header.ImproveItemFooter$loadExportVideoLayout$1");
        kotlin.jvm.internal.o.g(workTagId, "workTagId");
        if (kotlin.jvm.internal.o.b(workTagId, ((q84) n0.V(dx3.f.a(this.f301551a.k().m1()))).f408110p0)) {
            int i17 = ImproveItemFooter.f159172v;
            SnsMethodCalculate.markStartTimeMs("access$getNormalVideoHandler$p", "com.tencent.mm.plugin.sns.ui.improve.item.header.ImproveItemFooter");
            m9 m9Var = this.f301552b.f159187u;
            SnsMethodCalculate.markEndTimeMs("access$getNormalVideoHandler$p", "com.tencent.mm.plugin.sns.ui.improve.item.header.ImproveItemFooter");
            m9Var.d();
        }
        SnsMethodCalculate.markEndTimeMs("onFinish", "com.tencent.mm.plugin.sns.ui.improve.item.header.ImproveItemFooter$loadExportVideoLayout$1");
    }
}
