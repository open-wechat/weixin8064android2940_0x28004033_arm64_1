package b92;

import android.os.Vibrator;
import android.view.View;
import android.widget.PopupWindow;
import com.tencent.mm.plugin.finder.live.ktv.view.KTVInteractiveWidget;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedList;
import qb2.w6;
import wq4.dj1;
import wq4.jo1;
import wq4.oo1;

/* loaded from: classes3.dex */
public final class x implements View.OnLongClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ jo1 f13382d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ KTVInteractiveWidget f13383e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ dj1 f13384f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f13385g;

    public x(jo1 jo1Var, KTVInteractiveWidget kTVInteractiveWidget, dj1 dj1Var, String str) {
        this.f13382d = jo1Var;
        this.f13383e = kTVInteractiveWidget;
        this.f13384f = dj1Var;
        this.f13385g = str;
    }

    @Override // android.view.View.OnLongClickListener
    public final boolean onLongClick(View view) {
        r82.r rVar;
        LinkedList list;
        r82.r rVar2;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/ktv/view/KTVInteractiveWidget$updateExposedGiftInfo$3$2", "android/view/View$OnLongClickListener", "onLongClick", "(Landroid/view/View;)Z", this, array);
        w6 w6Var = w6.f335063a;
        z52.f fVar = z52.h.J1;
        jo1 giftInfo = this.f13382d;
        kotlin.jvm.internal.o.f(giftInfo, "$giftInfo");
        w6Var.a(fVar.b(giftInfo));
        KTVInteractiveWidget kTVInteractiveWidget = this.f13383e;
        ka2.w wVar = kTVInteractiveWidget.f105783r;
        String str = this.f13385g;
        if (wVar != null && (rVar2 = (r82.r) wVar.T0(r82.r.class)) != null) {
            rVar2.O3(3, this.f13384f.getInteger(5), str);
        }
        Object obj = kTVInteractiveWidget.f105782q;
        if (obj instanceof Vibrator) {
            ((Vibrator) obj).vibrate(50L);
        }
        oo1 oo1Var = (oo1) giftInfo.getCustom(23);
        if ((oo1Var == null || (list = oo1Var.getList(0)) == null || list.size() != 0) ? false : true) {
            m2.j("KTVInteractiveWidget", "Batch gifting is not supported.", null);
            k82.l1 l1Var = kTVInteractiveWidget.f105790y;
            if (l1Var != null) {
                l1Var.f287199e.dismiss();
            }
        } else {
            k82.l1 l1Var2 = kTVInteractiveWidget.f105790y;
            if (l1Var2 != null) {
                l1Var2.f287203i = giftInfo;
                oo1 oo1Var2 = (oo1) giftInfo.getCustom(23);
                LinkedList list2 = oo1Var2 != null ? oo1Var2.getList(0) : null;
                int size = list2 != null ? list2.size() : 0;
                PopupWindow popupWindow = l1Var2.f287199e;
                if (size == 0) {
                    popupWindow.dismiss();
                } else {
                    LinkedList linkedList = l1Var2.f287201g;
                    linkedList.clear();
                    if (list2 != null) {
                        linkedList.addAll(list2);
                    }
                    l1Var2.f287202h.notifyItemRangeChanged(0, linkedList.size());
                    View view2 = l1Var2.f287198d;
                    ArrayList arrayList2 = new ArrayList();
                    ThreadLocal threadLocal = je0.c.f279565a;
                    arrayList2.add(Float.valueOf(0.0f));
                    Collections.reverse(arrayList2);
                    ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/finder/live/gift/widget/KTVGiftBatchSelectPanelWidget", "showWidget", "(Landroid/view/ViewGroup;Lcom/tencent/mm/protocal/protobuf/FinderLiveGift;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
                    view2.setAlpha(((Float) arrayList2.get(0)).floatValue());
                    ie0.a.f(view2, "com/tencent/mm/plugin/finder/live/gift/widget/KTVGiftBatchSelectPanelWidget", "showWidget", "(Landroid/view/ViewGroup;Lcom/tencent/mm/protocal/protobuf/FinderLiveGift;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
                    popupWindow.showAtLocation(kTVInteractiveWidget, 51, 0, 0);
                    popupWindow.setOnDismissListener(null);
                    l1Var2.f287198d.getViewTreeObserver().addOnPreDrawListener(new k82.k1(l1Var2, kTVInteractiveWidget));
                }
            }
            ka2.w wVar2 = kTVInteractiveWidget.f105783r;
            if (wVar2 != null && (rVar = (r82.r) wVar2.T0(r82.r.class)) != null) {
                rVar.P3(1, str, 0);
            }
        }
        ie0.a.i(true, this, "com/tencent/mm/plugin/finder/live/ktv/view/KTVInteractiveWidget$updateExposedGiftInfo$3$2", "android/view/View$OnLongClickListener", "onLongClick", "(Landroid/view/View;)Z");
        return true;
    }
}
