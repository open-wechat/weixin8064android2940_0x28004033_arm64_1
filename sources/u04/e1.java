package u04;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import kotlinx.coroutines.p1;
import kotlinx.coroutines.r3;

/* loaded from: classes4.dex */
public final class e1 extends t {

    /* renamed from: n */
    public kotlinx.coroutines.x0 f368821n;

    /* renamed from: o */
    public kotlinx.coroutines.x0 f368822o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e1(s04.b pcContext) {
        super(pcContext);
        kotlin.jvm.internal.o.g(pcContext, "pcContext");
    }

    @Override // s04.a
    public String d() {
        SnsMethodCalculate.markStartTimeMs("getTag", "com.tencent.mm.plugin.sns.ui.widget.multi_image.component.MultiPicScopePc");
        SnsMethodCalculate.markEndTimeMs("getTag", "com.tencent.mm.plugin.sns.ui.widget.multi_image.component.MultiPicScopePc");
        return "SnsPublish.MultiPicScopePc";
    }

    @Override // s04.a
    public void i() {
        SnsMethodCalculate.markStartTimeMs("onDestroy", "com.tencent.mm.plugin.sns.ui.widget.multi_image.component.MultiPicScopePc");
        super.i();
        kotlinx.coroutines.x0 x0Var = this.f368821n;
        if (x0Var != null) {
            kotlinx.coroutines.y0.c(x0Var, null);
        }
        this.f368821n = null;
        kotlinx.coroutines.x0 x0Var2 = this.f368822o;
        if (x0Var2 != null) {
            kotlinx.coroutines.y0.c(x0Var2, null);
        }
        this.f368822o = null;
        SnsMethodCalculate.markEndTimeMs("onDestroy", "com.tencent.mm.plugin.sns.ui.widget.multi_image.component.MultiPicScopePc");
    }

    public final kotlinx.coroutines.x0 p() {
        SnsMethodCalculate.markStartTimeMs("getIoScope", "com.tencent.mm.plugin.sns.ui.widget.multi_image.component.MultiPicScopePc");
        if (this.f368822o == null) {
            this.f368822o = kotlinx.coroutines.y0.a(p1.f293216c.plus(r3.a(null, 1, null)));
        }
        kotlinx.coroutines.x0 x0Var = this.f368822o;
        kotlin.jvm.internal.o.d(x0Var);
        SnsMethodCalculate.markEndTimeMs("getIoScope", "com.tencent.mm.plugin.sns.ui.widget.multi_image.component.MultiPicScopePc");
        return x0Var;
    }

    public final kotlinx.coroutines.x0 q() {
        SnsMethodCalculate.markStartTimeMs("getMainScope", "com.tencent.mm.plugin.sns.ui.widget.multi_image.component.MultiPicScopePc");
        if (this.f368821n == null) {
            this.f368821n = kotlinx.coroutines.y0.b();
        }
        kotlinx.coroutines.x0 x0Var = this.f368821n;
        kotlin.jvm.internal.o.d(x0Var);
        SnsMethodCalculate.markEndTimeMs("getMainScope", "com.tencent.mm.plugin.sns.ui.widget.multi_image.component.MultiPicScopePc");
        return x0Var;
    }
}
