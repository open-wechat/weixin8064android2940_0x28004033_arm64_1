package ex3;

import android.view.View;
import android.view.ViewStub;
import com.tencent.mm.autogen.events.NotifyTimelineFpEvent;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.plugin.sns.model.g1;
import com.tencent.mm.plugin.sns.ui.item.BaseTimeLineItem;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.protocal.protobuf.TimeLineObject;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.regex.Pattern;

/* loaded from: classes4.dex */
public class d implements g1, u0 {

    /* renamed from: d, reason: collision with root package name */
    public final Map f224490d = new HashMap();

    /* renamed from: e, reason: collision with root package name */
    public final HashSet f224491e = new HashSet();

    /* renamed from: f, reason: collision with root package name */
    public final HashMap f224492f;

    static {
        Pattern.compile("\\{richtext:([\\s\\S]*?)\\}");
        Pattern.compile("\\{sex:([\\s\\S]*?):([\\s\\S]*?):([\\s\\S]*?)\\}");
    }

    public d() {
        new HashSet();
        this.f224492f = new HashMap();
    }

    @Override // com.tencent.mm.plugin.sns.model.g1
    public void a(int i16, String str, long j16, TimeLineObject timeLineObject, boolean z16) {
        SnsMethodCalculate.markStartTimeMs("onItemRemove", "com.tencent.mm.plugin.sns.newabtest.SnSABTestMgr");
        HashMap map = this.f224492f;
        if (map.containsKey(Long.valueOf(j16))) {
            c cVar = (c) map.get(Long.valueOf(j16));
            if (cVar.f224489a == -1) {
                cVar.f224489a = System.currentTimeMillis();
            }
            cVar.getClass();
            cVar.getClass();
            cVar.a(0, 0, 0, 0);
        }
        SnsMethodCalculate.markEndTimeMs("onItemRemove", "com.tencent.mm.plugin.sns.newabtest.SnSABTestMgr");
    }

    @Override // com.tencent.mm.plugin.sns.model.g1
    public void b(int i16, String str, long j16, TimeLineObject timeLineObject, boolean z16, String str2) {
        SnsMethodCalculate.markStartTimeMs("onItemAdd", "com.tencent.mm.plugin.sns.newabtest.SnSABTestMgr");
        SnsMethodCalculate.markEndTimeMs("onItemAdd", "com.tencent.mm.plugin.sns.newabtest.SnSABTestMgr");
    }

    public final void c(BaseTimeLineItem.BaseViewHolder baseViewHolder) {
        SnsMethodCalculate.markStartTimeMs("dismissAbTestView", "com.tencent.mm.plugin.sns.newabtest.SnSABTestMgr");
        if (baseViewHolder == null) {
            SnsMethodCalculate.markEndTimeMs("dismissAbTestView", "com.tencent.mm.plugin.sns.newabtest.SnSABTestMgr");
            return;
        }
        ViewStub viewStub = baseViewHolder.f159355a0;
        if (viewStub != null) {
            viewStub.setVisibility(8);
        }
        ViewStub viewStub2 = baseViewHolder.f159357b0;
        if (viewStub2 != null) {
            viewStub2.setVisibility(8);
        }
        if (baseViewHolder.f159373j0.getVisibility() == 8) {
            View view = baseViewHolder.f159373j0;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/sns/newabtest/SnSABTestMgr", "dismissAbTestView", "(Lcom/tencent/mm/plugin/sns/ui/item/BaseTimeLineItem$BaseViewHolder;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/sns/newabtest/SnSABTestMgr", "dismissAbTestView", "(Lcom/tencent/mm/plugin/sns/ui/item/BaseTimeLineItem$BaseViewHolder;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        if (baseViewHolder.f159372j.getVisibility() == 8) {
            baseViewHolder.f159372j.setVisibility(0);
        }
        if (baseViewHolder.f159370i.getVisibility() == 8) {
            View view2 = baseViewHolder.f159370i;
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList2.add(0);
            Collections.reverse(arrayList2);
            ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/sns/newabtest/SnSABTestMgr", "dismissAbTestView", "(Lcom/tencent/mm/plugin/sns/ui/item/BaseTimeLineItem$BaseViewHolder;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(view2, "com/tencent/mm/plugin/sns/newabtest/SnSABTestMgr", "dismissAbTestView", "(Lcom/tencent/mm/plugin/sns/ui/item/BaseTimeLineItem$BaseViewHolder;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        SnsMethodCalculate.markEndTimeMs("dismissAbTestView", "com.tencent.mm.plugin.sns.newabtest.SnSABTestMgr");
    }

    @Override // com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, n1 n1Var) {
        SnsMethodCalculate.markStartTimeMs("onSceneEnd", "com.tencent.mm.plugin.sns.newabtest.SnSABTestMgr");
        m2.j("MicroMsg.SnSABTestMgr", "onSceneend " + i16 + " errCode " + i17, null);
        new NotifyTimelineFpEvent().e();
        SnsMethodCalculate.markEndTimeMs("onSceneEnd", "com.tencent.mm.plugin.sns.newabtest.SnSABTestMgr");
    }
}
