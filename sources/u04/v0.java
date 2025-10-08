package u04;

import android.os.Bundle;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.ArrayList;
import kotlinx.coroutines.o2;
import kotlinx.coroutines.q2;

/* loaded from: classes4.dex */
public final class v0 extends t {

    /* renamed from: n, reason: collision with root package name */
    public q2 f368875n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v0(s04.b pcContext) {
        super(pcContext);
        kotlin.jvm.internal.o.g(pcContext, "pcContext");
    }

    @Override // s04.a
    public ArrayList b() {
        SnsMethodCalculate.markStartTimeMs("dependComponents", "com.tencent.mm.plugin.sns.ui.widget.multi_image.component.MultiPicMediaErrorPc");
        ArrayList arrayList = new ArrayList();
        arrayList.add(l());
        SnsMethodCalculate.markEndTimeMs("dependComponents", "com.tencent.mm.plugin.sns.ui.widget.multi_image.component.MultiPicMediaErrorPc");
        return arrayList;
    }

    @Override // s04.a
    public String d() {
        SnsMethodCalculate.markStartTimeMs("getTag", "com.tencent.mm.plugin.sns.ui.widget.multi_image.component.MultiPicMediaErrorPc");
        SnsMethodCalculate.markEndTimeMs("getTag", "com.tencent.mm.plugin.sns.ui.widget.multi_image.component.MultiPicMediaErrorPc");
        return "SnsPublish.MultiPicMediaErrorPc";
    }

    @Override // s04.a
    public boolean h(Bundle bundle) {
        SnsMethodCalculate.markStartTimeMs("onCreate", "com.tencent.mm.plugin.sns.ui.widget.multi_image.component.MultiPicMediaErrorPc");
        if (!super.h(bundle)) {
            SnsMethodCalculate.markEndTimeMs("onCreate", "com.tencent.mm.plugin.sns.ui.widget.multi_image.component.MultiPicMediaErrorPc");
            return false;
        }
        SnsMethodCalculate.markStartTimeMs("initCollectLivePhotoWorkFlowJob", "com.tencent.mm.plugin.sns.ui.widget.multi_image.component.MultiPicMediaErrorPc");
        this.f368875n = kotlinx.coroutines.l.d(o().p(), null, null, new u0(this, null), 3, null);
        SnsMethodCalculate.markEndTimeMs("initCollectLivePhotoWorkFlowJob", "com.tencent.mm.plugin.sns.ui.widget.multi_image.component.MultiPicMediaErrorPc");
        SnsMethodCalculate.markEndTimeMs("onCreate", "com.tencent.mm.plugin.sns.ui.widget.multi_image.component.MultiPicMediaErrorPc");
        return true;
    }

    @Override // s04.a
    public void i() {
        SnsMethodCalculate.markStartTimeMs("onDestroy", "com.tencent.mm.plugin.sns.ui.widget.multi_image.component.MultiPicMediaErrorPc");
        super.i();
        q2 q2Var = this.f368875n;
        if (q2Var != null) {
            o2.a(q2Var, null, 1, null);
        }
        this.f368875n = null;
        SnsMethodCalculate.markEndTimeMs("onDestroy", "com.tencent.mm.plugin.sns.ui.widget.multi_image.component.MultiPicMediaErrorPc");
    }
}
