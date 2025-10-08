package com.tencent.mm.plugin.sns.ui.improve.repository;

import androidx.lifecycle.y;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.plugin.sns.model.d6;
import com.tencent.mm.plugin.sns.model.l4;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import cw3.i0;
import cw3.z;
import gr1.e;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.jvm.internal.o;
import kotlinx.coroutines.q;

@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u00012\u00020\u0002B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\u0004\b\u0005\u0010\u0006\u00a8\u0006\u0007"}, d2 = {"Lcom/tencent/mm/plugin/sns/ui/improve/repository/SnsInfoImproveOnlineRepository;", "Lcom/tencent/mm/plugin/sns/ui/improve/repository/SnsBaseRepository;", "Lcw3/i0;", "Landroidx/lifecycle/y;", "lifecycle", "<init>", "(Landroidx/lifecycle/y;)V", "plugin-sns_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes4.dex */
public final class SnsInfoImproveOnlineRepository extends SnsBaseRepository implements i0 {

    /* renamed from: e */
    public final d6 f159200e;

    /* renamed from: f */
    public q f159201f;

    /* renamed from: g */
    public q f159202g;

    /* renamed from: h */
    public q f159203h;

    /* renamed from: i */
    public boolean f159204i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SnsInfoImproveOnlineRepository(y lifecycle) {
        super(lifecycle);
        o.g(lifecycle, "lifecycle");
        this.f159200e = l4.Jc();
        this.f159204i = true;
    }

    @Override // cw3.i0
    public void Q2(String str, boolean z16, int i16, z zVar) {
        SnsMethodCalculate.markStartTimeMs("onNpAddSize", "com.tencent.mm.plugin.sns.ui.improve.repository.SnsInfoImproveOnlineRepository");
        StringBuilder sb6 = new StringBuilder("onNpAddSize respMinSeq:");
        sb6.append(str);
        sb6.append(" isOnRecentErr:");
        sb6.append(z16);
        sb6.append(" recentErrType:");
        sb6.append(i16);
        sb6.append(" count:");
        sb6.append(zVar != null ? Integer.valueOf(zVar.m()) : null);
        m2.j("MicroMsg.Improve.DataFlow", sb6.toString(), null);
        boolean z17 = false;
        boolean z18 = i16 != 207;
        boolean z19 = (zVar != null ? zVar.m() : 0) > 0;
        if (z18 && z19) {
            z17 = true;
        }
        this.f159204i = z17;
        q qVar = this.f159202g;
        if (qVar != null) {
            qVar.resumeWith(Result.m311constructorimpl(zVar));
        }
        this.f159202g = null;
        SnsMethodCalculate.markEndTimeMs("onNpAddSize", "com.tencent.mm.plugin.sns.ui.improve.repository.SnsInfoImproveOnlineRepository");
        e.f255482a.b(12076, "next_page_count", 1);
    }

    @Override // cw3.i0
    public void W5(int i16, int i17, String str, n1 n1Var) {
        SnsMethodCalculate.markStartTimeMs("onError", "com.tencent.mm.plugin.sns.ui.improve.repository.SnsInfoImproveOnlineRepository");
        m2.j("MicroMsg.Improve.DataFlow", "onError errType:" + i16 + " errCode:" + i17 + " errMsg:" + str, null);
        q qVar = this.f159201f;
        if (qVar != null) {
            if (qVar != null) {
                Result.Companion companion = Result.INSTANCE;
                qVar.resumeWith(Result.m311constructorimpl(0));
            }
            this.f159201f = null;
        }
        q qVar2 = this.f159202g;
        if (qVar2 != null) {
            if (qVar2 != null) {
                qVar2.resumeWith(Result.m311constructorimpl(null));
            }
            this.f159202g = null;
        }
        q qVar3 = this.f159203h;
        if (qVar3 != null) {
            if (qVar3 != null) {
                qVar3.resumeWith(Result.m311constructorimpl(null));
            }
            this.f159203h = null;
        }
        SnsMethodCalculate.markEndTimeMs("onError", "com.tencent.mm.plugin.sns.ui.improve.repository.SnsInfoImproveOnlineRepository");
    }

    @Override // cw3.i0
    public void X3(String str, String str2, boolean z16, int i16, z zVar, boolean z17) {
        SnsMethodCalculate.markStartTimeMs("onOtherAddSize", "com.tencent.mm.plugin.sns.ui.improve.repository.SnsInfoImproveOnlineRepository");
        StringBuilder sb6 = new StringBuilder("onOtherAddSize respMinSeq:");
        sb6.append(str2);
        sb6.append(" isOnRecentErr:");
        sb6.append(z16);
        sb6.append(" recentErrType:");
        sb6.append(i16);
        sb6.append(" count:");
        sb6.append(zVar != null ? Integer.valueOf(zVar.m()) : null);
        m2.j("MicroMsg.Improve.DataFlow", sb6.toString(), null);
        q qVar = this.f159203h;
        if (qVar != null) {
            qVar.resumeWith(Result.m311constructorimpl(zVar));
        }
        this.f159203h = null;
        SnsMethodCalculate.markEndTimeMs("onOtherAddSize", "com.tencent.mm.plugin.sns.ui.improve.repository.SnsInfoImproveOnlineRepository");
    }

    @Override // com.tencent.mm.plugin.sns.ui.improve.repository.SnsBaseRepository
    public void a() {
        SnsMethodCalculate.markStartTimeMs("onCreate", "com.tencent.mm.plugin.sns.ui.improve.repository.SnsInfoImproveOnlineRepository");
        m2.j("MicroMsg.Improve.DataOnlineRepository", "onCreate", null);
        this.f159200e.w(1, "", this);
        SnsMethodCalculate.markEndTimeMs("onCreate", "com.tencent.mm.plugin.sns.ui.improve.repository.SnsInfoImproveOnlineRepository");
    }

    @Override // com.tencent.mm.plugin.sns.ui.improve.repository.SnsBaseRepository
    public void b() {
        SnsMethodCalculate.markStartTimeMs("onDestroy", "com.tencent.mm.plugin.sns.ui.improve.repository.SnsInfoImproveOnlineRepository");
        m2.j("MicroMsg.Improve.DataOnlineRepository", "onDestroy", null);
        this.f159200e.c(this, 1);
        SnsMethodCalculate.markEndTimeMs("onDestroy", "com.tencent.mm.plugin.sns.ui.improve.repository.SnsInfoImproveOnlineRepository");
    }

    @Override // cw3.i0
    public void w2(String str, boolean z16, int i16, z zVar) {
        SnsMethodCalculate.markStartTimeMs("onFpSetSize", "com.tencent.mm.plugin.sns.ui.improve.repository.SnsInfoImproveOnlineRepository");
        StringBuilder sb6 = new StringBuilder("onFpSetSize respMinSeq:");
        sb6.append(str);
        sb6.append(" isOnRecentErr:");
        sb6.append(z16);
        sb6.append(" recentErrType:");
        sb6.append(i16);
        sb6.append(" count:");
        sb6.append(zVar != null ? Integer.valueOf(zVar.m()) : null);
        m2.j("MicroMsg.Improve.DataFlow", sb6.toString(), null);
        this.f159204i = i16 != 207;
        q qVar = this.f159201f;
        if (qVar != null) {
            qVar.resumeWith(Result.m311constructorimpl(Integer.valueOf(zVar != null ? zVar.m() : 0)));
        }
        this.f159201f = null;
        SnsMethodCalculate.markEndTimeMs("onFpSetSize", "com.tencent.mm.plugin.sns.ui.improve.repository.SnsInfoImproveOnlineRepository");
    }
}
