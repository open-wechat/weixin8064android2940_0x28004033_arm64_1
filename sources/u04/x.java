package u04;

import com.tencent.mm.plugin.sns.model.f2;
import com.tencent.mm.plugin.sns.model.h8;
import com.tencent.mm.plugin.sns.model.l4;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.List;
import java.util.concurrent.ExecutorService;

/* loaded from: classes4.dex */
public final class x extends f2 {

    /* renamed from: c, reason: collision with root package name */
    public final h8 f368878c;

    /* renamed from: d, reason: collision with root package name */
    public final List f368879d;

    /* renamed from: e, reason: collision with root package name */
    public final c0 f368880e;

    /* renamed from: f, reason: collision with root package name */
    public final boolean f368881f;

    public x(h8 packHelper, List paths, c0 commitPc, boolean z16) {
        kotlin.jvm.internal.o.g(packHelper, "packHelper");
        kotlin.jvm.internal.o.g(paths, "paths");
        kotlin.jvm.internal.o.g(commitPc, "commitPc");
        this.f368878c = packHelper;
        this.f368879d = paths;
        this.f368880e = commitPc;
        this.f368881f = z16;
        if (z16) {
            commitPc.j().q();
        }
    }

    @Override // com.tencent.mm.plugin.sns.model.f2
    public Object a(Object[] objArr) throws Throwable {
        SnsMethodCalculate.markStartTimeMs("doInBackground", "com.tencent.mm.plugin.sns.ui.widget.multi_image.component.MultiPicCommitPc$CommitTask");
        String[] params = (String[]) objArr;
        SnsMethodCalculate.markStartTimeMs("doInBackground", "com.tencent.mm.plugin.sns.ui.widget.multi_image.component.MultiPicCommitPc$CommitTask");
        kotlin.jvm.internal.o.g(params, "params");
        long jCurrentTimeMillis = System.currentTimeMillis();
        SnsMethodCalculate.markStartTimeMs("access$commitImp", "com.tencent.mm.plugin.sns.ui.widget.multi_image.component.MultiPicCommitPc");
        this.f368880e.getClass();
        SnsMethodCalculate.markStartTimeMs("commitImp", "com.tencent.mm.plugin.sns.ui.widget.multi_image.component.MultiPicCommitPc");
        this.f368878c.V(this.f368879d);
        SnsMethodCalculate.markEndTimeMs("commitImp", "com.tencent.mm.plugin.sns.ui.widget.multi_image.component.MultiPicCommitPc");
        SnsMethodCalculate.markEndTimeMs("access$commitImp", "com.tencent.mm.plugin.sns.ui.widget.multi_image.component.MultiPicCommitPc");
        m2.j("MicroMsg.MMAsyncTask", "commit imp time " + (System.currentTimeMillis() - jCurrentTimeMillis), null);
        Boolean bool = Boolean.TRUE;
        SnsMethodCalculate.markEndTimeMs("doInBackground", "com.tencent.mm.plugin.sns.ui.widget.multi_image.component.MultiPicCommitPc$CommitTask");
        SnsMethodCalculate.markEndTimeMs("doInBackground", "com.tencent.mm.plugin.sns.ui.widget.multi_image.component.MultiPicCommitPc$CommitTask");
        return bool;
    }

    @Override // com.tencent.mm.plugin.sns.model.f2
    public ExecutorService b() {
        SnsMethodCalculate.markStartTimeMs("getExecutor", "com.tencent.mm.plugin.sns.ui.widget.multi_image.component.MultiPicCommitPc$CommitTask");
        ExecutorService executorServiceRd = l4.rd();
        kotlin.jvm.internal.o.f(executorServiceRd, "getTaskExecutor(...)");
        SnsMethodCalculate.markEndTimeMs("getExecutor", "com.tencent.mm.plugin.sns.ui.widget.multi_image.component.MultiPicCommitPc$CommitTask");
        return executorServiceRd;
    }

    @Override // com.tencent.mm.plugin.sns.model.f2
    public void c(Object obj) {
        SnsMethodCalculate.markStartTimeMs("onPostExecute", "com.tencent.mm.plugin.sns.ui.widget.multi_image.component.MultiPicCommitPc$CommitTask");
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        SnsMethodCalculate.markStartTimeMs("onPostExecute", "com.tencent.mm.plugin.sns.ui.widget.multi_image.component.MultiPicCommitPc$CommitTask");
        super.c(Boolean.valueOf(zBooleanValue));
        boolean z16 = this.f368881f;
        c0 c0Var = this.f368880e;
        if (z16) {
            c0Var.j().p();
        }
        SnsMethodCalculate.markStartTimeMs("access$commitDone", "com.tencent.mm.plugin.sns.ui.widget.multi_image.component.MultiPicCommitPc");
        c0Var.p(this.f368878c);
        SnsMethodCalculate.markEndTimeMs("access$commitDone", "com.tencent.mm.plugin.sns.ui.widget.multi_image.component.MultiPicCommitPc");
        SnsMethodCalculate.markEndTimeMs("onPostExecute", "com.tencent.mm.plugin.sns.ui.widget.multi_image.component.MultiPicCommitPc$CommitTask");
        SnsMethodCalculate.markEndTimeMs("onPostExecute", "com.tencent.mm.plugin.sns.ui.widget.multi_image.component.MultiPicCommitPc$CommitTask");
    }
}
