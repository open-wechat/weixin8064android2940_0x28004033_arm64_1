package ez3;

import android.view.View;
import com.tencent.mm.plugin.sns.ui.improve.component.unread.ImproveUnreadUIC;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.r4;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Set;
import tw4.u7;
import y00.h0;

/* loaded from: classes4.dex */
public final class p implements View.OnLongClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ImproveUnreadUIC f224714d;

    public p(ImproveUnreadUIC improveUnreadUIC) {
        this.f224714d = improveUnreadUIC;
    }

    @Override // android.view.View.OnLongClickListener
    public final boolean onLongClick(View view) {
        SnsMethodCalculate.markStartTimeMs("onLongClick", "com.tencent.mm.plugin.sns.ui.improve.component.unread.ImproveUnreadUIC$setDebugPrintInfo$1");
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/sns/ui/improve/component/unread/ImproveUnreadUIC$setDebugPrintInfo$1", "android/view/View$OnLongClickListener", "onLongClick", "(Landroid/view/View;)Z", this, array);
        String str = h0.f428584a;
        Set stringSet = r4.G().getStringSet(str, new HashSet());
        if (stringSet != null) {
            stringSet.clear();
        }
        SnsMethodCalculate.markStartTimeMs("access$getMmkv$p", "com.tencent.mm.plugin.sns.ui.improve.component.unread.ImproveUnreadUIC");
        ImproveUnreadUIC improveUnreadUIC = this.f224714d;
        r4 r4Var = improveUnreadUIC.f159111e;
        SnsMethodCalculate.markEndTimeMs("access$getMmkv$p", "com.tencent.mm.plugin.sns.ui.improve.component.unread.ImproveUnreadUIC");
        r4Var.putStringSet(str, stringSet);
        r4.G().C("SnsSpring2025_ShowPostRedDot", false);
        r4.G().remove(h0.f428585b);
        u7.h(improveUnreadUIC.getContext(), "\u521d\u59cb\u5316\u5b8c\u6bd5");
        ie0.a.i(true, this, "com/tencent/mm/plugin/sns/ui/improve/component/unread/ImproveUnreadUIC$setDebugPrintInfo$1", "android/view/View$OnLongClickListener", "onLongClick", "(Landroid/view/View;)Z");
        SnsMethodCalculate.markEndTimeMs("onLongClick", "com.tencent.mm.plugin.sns.ui.improve.component.unread.ImproveUnreadUIC$setDebugPrintInfo$1");
        return true;
    }
}
