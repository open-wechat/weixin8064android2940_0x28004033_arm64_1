package bz3;

import android.view.View;
import com.tencent.mm.plugin.sns.ui.improve.component.header.ImproveHeaderUIC;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.storage.y2;
import java.util.ArrayList;
import rg0.j1;

/* loaded from: classes.dex */
public final class p implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ImproveHeaderUIC f18796d;

    public p(ImproveHeaderUIC improveHeaderUIC) {
        this.f18796d = improveHeaderUIC;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        SnsMethodCalculate.markStartTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.improve.component.header.ImproveHeaderUIC$loadAvatar$2$1");
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/sns/ui/improve/component/header/ImproveHeaderUIC$loadAvatar$2$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        if (vs4.c.a()) {
            int iR = j1.u().d().r(y2.USERINFO_SNS_TRIGGER_CRASH_INT_SYNC, 0);
            if (iR == 1) {
                IllegalArgumentException illegalArgumentException = new IllegalArgumentException("trigger sns crash");
                SnsMethodCalculate.markEndTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.improve.component.header.ImproveHeaderUIC$loadAvatar$2$1");
                throw illegalArgumentException;
            }
            if (iR == 2) {
                IllegalArgumentException illegalArgumentException2 = new IllegalArgumentException("trigger Pag crash:org.libpag.PAGView");
                SnsMethodCalculate.markEndTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.improve.component.header.ImproveHeaderUIC$loadAvatar$2$1");
                throw illegalArgumentException2;
            }
        }
        ImproveHeaderUIC.access$jumpToSelfPage(this.f18796d);
        ie0.a.h(this, "com/tencent/mm/plugin/sns/ui/improve/component/header/ImproveHeaderUIC$loadAvatar$2$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
        SnsMethodCalculate.markEndTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.improve.component.header.ImproveHeaderUIC$loadAvatar$2$1");
    }
}
