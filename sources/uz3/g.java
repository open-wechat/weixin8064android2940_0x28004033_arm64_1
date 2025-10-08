package uz3;

import android.app.Activity;
import android.view.View;
import android.view.ViewGroup;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.plugin.sns.ui.oa;
import ie0.a;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import mt3.a1;

/* loaded from: classes4.dex */
public class g extends com.tencent.mm.plugin.sns.ui.widget.l {

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.sns.ui.item.n f377126o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(com.tencent.mm.plugin.sns.ui.item.n nVar, String str, androidx.lifecycle.y yVar, View view) {
        super(str, yVar, view);
        this.f377126o = nVar;
    }

    @Override // com.tencent.mm.plugin.sns.ui.widget.l
    public void d(Object obj, boolean z16) {
        SnsMethodCalculate.markStartTimeMs("bindComponentModel", "com.tencent.mm.plugin.sns.ui.item.CardAdTimeLineItem$1");
        SnsMethodCalculate.markStartTimeMs("bindComponentModel", "com.tencent.mm.plugin.sns.ui.item.CardAdTimeLineItem$1");
        SnsMethodCalculate.markEndTimeMs("bindComponentModel", "com.tencent.mm.plugin.sns.ui.item.CardAdTimeLineItem$1");
        SnsMethodCalculate.markEndTimeMs("bindComponentModel", "com.tencent.mm.plugin.sns.ui.item.CardAdTimeLineItem$1");
    }

    @Override // com.tencent.mm.plugin.sns.ui.widget.l
    public boolean n(Object obj) {
        boolean zHasActionBtn;
        SnsMethodCalculate.markStartTimeMs("isComponentExist", "com.tencent.mm.plugin.sns.ui.item.CardAdTimeLineItem$1");
        SnsInfo snsInfo = (SnsInfo) obj;
        SnsMethodCalculate.markStartTimeMs("isComponentExist", "com.tencent.mm.plugin.sns.ui.item.CardAdTimeLineItem$1");
        if (snsInfo == null) {
            SnsMethodCalculate.markEndTimeMs("isComponentExist", "com.tencent.mm.plugin.sns.ui.item.CardAdTimeLineItem$1");
            zHasActionBtn = false;
        } else {
            zHasActionBtn = snsInfo.getAdXml().hasActionBtn();
            SnsMethodCalculate.markEndTimeMs("isComponentExist", "com.tencent.mm.plugin.sns.ui.item.CardAdTimeLineItem$1");
        }
        SnsMethodCalculate.markEndTimeMs("isComponentExist", "com.tencent.mm.plugin.sns.ui.item.CardAdTimeLineItem$1");
        return zHasActionBtn;
    }

    @Override // com.tencent.mm.plugin.sns.ui.widget.l
    public boolean o(Object obj, Object obj2) {
        SnsMethodCalculate.markStartTimeMs("isSameContent", "com.tencent.mm.plugin.sns.ui.item.CardAdTimeLineItem$1");
        SnsInfo snsInfo = (SnsInfo) obj;
        SnsInfo snsInfo2 = (SnsInfo) obj2;
        SnsMethodCalculate.markStartTimeMs("isSameContent", "com.tencent.mm.plugin.sns.ui.item.CardAdTimeLineItem$1");
        if (snsInfo != null) {
            snsInfo.getSnsId();
        }
        if (snsInfo2 != null) {
            snsInfo2.getSnsId();
        }
        SnsMethodCalculate.markEndTimeMs("isSameContent", "com.tencent.mm.plugin.sns.ui.item.CardAdTimeLineItem$1");
        SnsMethodCalculate.markEndTimeMs("isSameContent", "com.tencent.mm.plugin.sns.ui.item.CardAdTimeLineItem$1");
        return false;
    }

    @Override // com.tencent.mm.plugin.sns.ui.widget.l
    public void q(Object obj) {
        SnsMethodCalculate.markStartTimeMs("onEveryFillItem", "com.tencent.mm.plugin.sns.ui.item.CardAdTimeLineItem$1");
        SnsInfo snsInfo = (SnsInfo) obj;
        SnsMethodCalculate.markStartTimeMs("onEveryFillItem", "com.tencent.mm.plugin.sns.ui.item.CardAdTimeLineItem$1");
        com.tencent.mm.plugin.sns.ui.item.n nVar = this.f377126o;
        if (com.tencent.mm.plugin.sns.ui.item.n.G(nVar) == null) {
            SnsMethodCalculate.markEndTimeMs("onEveryFillItem", "com.tencent.mm.plugin.sns.ui.item.CardAdTimeLineItem$1");
        } else {
            if (com.tencent.mm.plugin.sns.ui.item.n.G(nVar).Y0 != null) {
                com.tencent.mm.plugin.sns.ui.item.n.G(nVar).Y0.setVisibility(8);
            }
            if (com.tencent.mm.plugin.sns.ui.item.n.G(nVar).X0 != null) {
                com.tencent.mm.plugin.sns.ui.item.n.G(nVar).X0.setVisibility(8);
            }
            View view = com.tencent.mm.plugin.sns.ui.item.n.G(nVar).Z0;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/sns/ui/item/CardAdTimeLineItem$1", "onEveryFillItem", "(Lcom/tencent/mm/plugin/sns/storage/SnsInfo;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            a.f(view, "com/tencent/mm/plugin/sns/ui/item/CardAdTimeLineItem$1", "onEveryFillItem", "(Lcom/tencent/mm/plugin/sns/storage/SnsInfo;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            SnsMethodCalculate.markStartTimeMs("access$100", "com.tencent.mm.plugin.sns.ui.item.CardAdTimeLineItem");
            oa oaVar = nVar.f159475u;
            SnsMethodCalculate.markEndTimeMs("access$100", "com.tencent.mm.plugin.sns.ui.item.CardAdTimeLineItem");
            if (oaVar == null) {
                Activity activity = nVar.f159342f;
                ViewGroup viewGroup = com.tencent.mm.plugin.sns.ui.item.n.G(nVar).H0;
                a1 a1Var = nVar.f159344h.f160244b.f159688c;
                SnsMethodCalculate.markStartTimeMs("access$200", "com.tencent.mm.plugin.sns.ui.item.CardAdTimeLineItem");
                au3.l lVar = nVar.G;
                SnsMethodCalculate.markEndTimeMs("access$200", "com.tencent.mm.plugin.sns.ui.item.CardAdTimeLineItem");
                oa oaVar2 = new oa(activity, viewGroup, 0, a1Var, lVar);
                SnsMethodCalculate.markStartTimeMs("access$102", "com.tencent.mm.plugin.sns.ui.item.CardAdTimeLineItem");
                nVar.f159475u = oaVar2;
                SnsMethodCalculate.markEndTimeMs("access$102", "com.tencent.mm.plugin.sns.ui.item.CardAdTimeLineItem");
            }
            SnsMethodCalculate.markStartTimeMs("access$100", "com.tencent.mm.plugin.sns.ui.item.CardAdTimeLineItem");
            oa oaVar3 = nVar.f159475u;
            SnsMethodCalculate.markEndTimeMs("access$100", "com.tencent.mm.plugin.sns.ui.item.CardAdTimeLineItem");
            oaVar3.m(snsInfo);
            SnsMethodCalculate.markStartTimeMs("access$100", "com.tencent.mm.plugin.sns.ui.item.CardAdTimeLineItem");
            oa oaVar4 = nVar.f159475u;
            SnsMethodCalculate.markEndTimeMs("access$100", "com.tencent.mm.plugin.sns.ui.item.CardAdTimeLineItem");
            oaVar4.getClass();
            SnsMethodCalculate.markStartTimeMs("getComponentList", "com.tencent.mm.plugin.sns.ui.SnsAdCardActionBtnCtrl");
            List list = oaVar4.f160128x;
            SnsMethodCalculate.markEndTimeMs("getComponentList", "com.tencent.mm.plugin.sns.ui.SnsAdCardActionBtnCtrl");
            v(list);
            e(snsInfo);
            SnsMethodCalculate.markEndTimeMs("onEveryFillItem", "com.tencent.mm.plugin.sns.ui.item.CardAdTimeLineItem$1");
        }
        SnsMethodCalculate.markEndTimeMs("onEveryFillItem", "com.tencent.mm.plugin.sns.ui.item.CardAdTimeLineItem$1");
    }

    @Override // com.tencent.mm.plugin.sns.ui.widget.l
    public void t() {
        SnsMethodCalculate.markStartTimeMs("resetComponentState", "com.tencent.mm.plugin.sns.ui.item.CardAdTimeLineItem$1");
        com.tencent.mm.plugin.sns.ui.item.n nVar = this.f377126o;
        if (com.tencent.mm.plugin.sns.ui.item.n.G(nVar) == null) {
            SnsMethodCalculate.markEndTimeMs("resetComponentState", "com.tencent.mm.plugin.sns.ui.item.CardAdTimeLineItem$1");
            return;
        }
        View view = com.tencent.mm.plugin.sns.ui.item.n.G(nVar).Z0;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/sns/ui/item/CardAdTimeLineItem$1", "resetComponentState", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        a.f(view, "com/tencent/mm/plugin/sns/ui/item/CardAdTimeLineItem$1", "resetComponentState", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        SnsMethodCalculate.markEndTimeMs("resetComponentState", "com.tencent.mm.plugin.sns.ui.item.CardAdTimeLineItem$1");
    }
}
