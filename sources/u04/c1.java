package u04;

import android.os.Bundle;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.plugin.sns.ui.t4;
import com.tencent.mm.plugin.sns.ui.u4;
import java.util.ArrayList;

/* loaded from: classes4.dex */
public final class c1 extends t {

    /* renamed from: n, reason: collision with root package name */
    public u4 f368812n;

    /* renamed from: o, reason: collision with root package name */
    public boolean f368813o;

    /* renamed from: p, reason: collision with root package name */
    public final t4 f368814p;

    /* renamed from: q, reason: collision with root package name */
    public final k04.d f368815q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c1(s04.b pcContext) {
        super(pcContext);
        kotlin.jvm.internal.o.g(pcContext, "pcContext");
        this.f368814p = new b1(this);
        this.f368815q = new a1(this);
    }

    @Override // s04.a
    public String d() {
        SnsMethodCalculate.markStartTimeMs("getTag", "com.tencent.mm.plugin.sns.ui.widget.multi_image.component.MultiPicPreviewViewPc");
        SnsMethodCalculate.markEndTimeMs("getTag", "com.tencent.mm.plugin.sns.ui.widget.multi_image.component.MultiPicPreviewViewPc");
        return "SnsPublish.PicPreviewViewPc";
    }

    @Override // s04.a
    public boolean h(Bundle bundle) {
        SnsMethodCalculate.markStartTimeMs("onCreate", "com.tencent.mm.plugin.sns.ui.widget.multi_image.component.MultiPicPreviewViewPc");
        if (!super.h(bundle)) {
            SnsMethodCalculate.markEndTimeMs("onCreate", "com.tencent.mm.plugin.sns.ui.widget.multi_image.component.MultiPicPreviewViewPc");
            return false;
        }
        this.f368813o = c().getIntent().getBooleanExtra("KBlockAdd", false);
        SnsMethodCalculate.markEndTimeMs("onCreate", "com.tencent.mm.plugin.sns.ui.widget.multi_image.component.MultiPicPreviewViewPc");
        return true;
    }

    @Override // s04.a
    public void i() {
        SnsMethodCalculate.markStartTimeMs("onDestroy", "com.tencent.mm.plugin.sns.ui.widget.multi_image.component.MultiPicPreviewViewPc");
        super.i();
        u4 u4Var = this.f368812n;
        if (u4Var != null) {
            ((k04.s) u4Var).d();
        }
        SnsMethodCalculate.markEndTimeMs("onDestroy", "com.tencent.mm.plugin.sns.ui.widget.multi_image.component.MultiPicPreviewViewPc");
    }

    public final void p() {
        SnsMethodCalculate.markStartTimeMs("changePreview", "com.tencent.mm.plugin.sns.ui.widget.multi_image.component.MultiPicPreviewViewPc");
        u4 u4Var = this.f368812n;
        if (u4Var != null) {
            ((k04.s) u4Var).g(new ArrayList(m().v().e()), 9);
        }
        u4 u4Var2 = this.f368812n;
        k04.j jVar = u4Var2 instanceof k04.j ? (k04.j) u4Var2 : null;
        if (jVar != null) {
            jVar.f(m().v().f());
        }
        SnsMethodCalculate.markEndTimeMs("changePreview", "com.tencent.mm.plugin.sns.ui.widget.multi_image.component.MultiPicPreviewViewPc");
    }
}
