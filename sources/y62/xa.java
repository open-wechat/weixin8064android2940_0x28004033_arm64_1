package y62;

import android.graphics.Rect;
import android.view.View;
import java.util.ArrayList;
import java.util.Collections;
import wq4.j76;
import wq4.py1;

/* loaded from: classes.dex */
public final class xa implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ za f432142d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ oh5.l f432143e;

    public xa(za zaVar, oh5.l lVar) {
        this.f432142d = zaVar;
        this.f432143e = lVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        oh5.o oVar;
        View view;
        j76 j76Var = (j76) this.f432143e.f319907d;
        za zaVar = this.f432142d;
        zaVar.getClass();
        py1 py1VarA = py1.a(j76Var.getInteger(1));
        kotlin.jvm.internal.o.f(py1VarA, "forNumber(...)");
        View viewN3 = zaVar.N3(py1VarA);
        View view2 = zaVar.f432319p;
        oh5.f0 f0Var = null;
        if (viewN3 == null || view2 == null) {
            oVar = null;
        } else {
            Rect rectQ = ah0.v.q(viewN3);
            if (ah0.v.s(viewN3)[1] > com.tencent.mm.ui.nk.b(zaVar.B3()).y / 2) {
                View view3 = zaVar.f432320q;
                if (view3 != null) {
                    ArrayList arrayList = new ArrayList();
                    ThreadLocal threadLocal = je0.c.f279565a;
                    arrayList.add(8);
                    Collections.reverse(arrayList);
                    ie0.a.d(view3, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/controller/LiveAnchorTaskBubbleController", "getTargetLoc", "(Lcom/tencent/mm/protocal/protobuf/FinderLiveQuestCommTargetType;)Lkotlin/Triple;", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    view3.setVisibility(((Integer) arrayList.get(0)).intValue());
                    ie0.a.f(view3, "com/tencent/mm/plugin/finder/live/controller/LiveAnchorTaskBubbleController", "getTargetLoc", "(Lcom/tencent/mm/protocal/protobuf/FinderLiveQuestCommTargetType;)Lkotlin/Triple;", "android/view/View_EXEC_", "setVisibility", "(I)V");
                }
                View view4 = zaVar.f432321r;
                if (view4 != null) {
                    ArrayList arrayList2 = new ArrayList();
                    ThreadLocal threadLocal2 = je0.c.f279565a;
                    arrayList2.add(0);
                    Collections.reverse(arrayList2);
                    ie0.a.d(view4, arrayList2.toArray(), "com/tencent/mm/plugin/finder/live/controller/LiveAnchorTaskBubbleController", "getTargetLoc", "(Lcom/tencent/mm/protocal/protobuf/FinderLiveQuestCommTargetType;)Lkotlin/Triple;", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    view4.setVisibility(((Integer) arrayList2.get(0)).intValue());
                    ie0.a.f(view4, "com/tencent/mm/plugin/finder/live/controller/LiveAnchorTaskBubbleController", "getTargetLoc", "(Lcom/tencent/mm/protocal/protobuf/FinderLiveQuestCommTargetType;)Lkotlin/Triple;", "android/view/View_EXEC_", "setVisibility", "(I)V");
                }
                Boolean bool = Boolean.TRUE;
                int i16 = rectQ.left;
                oVar = new oh5.o(bool, Integer.valueOf(i16 + ((rectQ.right - i16) / 2)), Integer.valueOf(rectQ.top));
            } else {
                View view5 = zaVar.f432320q;
                if (view5 != null) {
                    ArrayList arrayList3 = new ArrayList();
                    ThreadLocal threadLocal3 = je0.c.f279565a;
                    arrayList3.add(0);
                    Collections.reverse(arrayList3);
                    ie0.a.d(view5, arrayList3.toArray(), "com/tencent/mm/plugin/finder/live/controller/LiveAnchorTaskBubbleController", "getTargetLoc", "(Lcom/tencent/mm/protocal/protobuf/FinderLiveQuestCommTargetType;)Lkotlin/Triple;", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    view5.setVisibility(((Integer) arrayList3.get(0)).intValue());
                    ie0.a.f(view5, "com/tencent/mm/plugin/finder/live/controller/LiveAnchorTaskBubbleController", "getTargetLoc", "(Lcom/tencent/mm/protocal/protobuf/FinderLiveQuestCommTargetType;)Lkotlin/Triple;", "android/view/View_EXEC_", "setVisibility", "(I)V");
                }
                View view6 = zaVar.f432321r;
                if (view6 != null) {
                    ArrayList arrayList4 = new ArrayList();
                    ThreadLocal threadLocal4 = je0.c.f279565a;
                    arrayList4.add(8);
                    Collections.reverse(arrayList4);
                    ie0.a.d(view6, arrayList4.toArray(), "com/tencent/mm/plugin/finder/live/controller/LiveAnchorTaskBubbleController", "getTargetLoc", "(Lcom/tencent/mm/protocal/protobuf/FinderLiveQuestCommTargetType;)Lkotlin/Triple;", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    view6.setVisibility(((Integer) arrayList4.get(0)).intValue());
                    ie0.a.f(view6, "com/tencent/mm/plugin/finder/live/controller/LiveAnchorTaskBubbleController", "getTargetLoc", "(Lcom/tencent/mm/protocal/protobuf/FinderLiveQuestCommTargetType;)Lkotlin/Triple;", "android/view/View_EXEC_", "setVisibility", "(I)V");
                }
                Boolean bool2 = Boolean.FALSE;
                int i17 = rectQ.left;
                oVar = new oh5.o(bool2, Integer.valueOf(i17 + ((rectQ.right - i17) / 2)), Integer.valueOf(rectQ.bottom));
            }
        }
        View view7 = zaVar.f432319p;
        if (oVar != null && view7 != null) {
            ta.f431769x.a(zaVar.getStore().getLiveRoomData(), 1, 6, zaVar.f432325v, zaVar.f432324u);
            View view8 = zaVar.f432318o;
            if (view8 != null) {
                ArrayList arrayList5 = new ArrayList();
                ThreadLocal threadLocal5 = je0.c.f279565a;
                arrayList5.add(0);
                Collections.reverse(arrayList5);
                ie0.a.d(view8, arrayList5.toArray(), "com/tencent/mm/plugin/finder/live/controller/LiveAnchorTaskBubbleController", "checkLocation", "(Lcom/tencent/mm/protocal/protobuf/TargetItem;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view8.setVisibility(((Integer) arrayList5.get(0)).intValue());
                ie0.a.f(view8, "com/tencent/mm/plugin/finder/live/controller/LiveAnchorTaskBubbleController", "checkLocation", "(Lcom/tencent/mm/protocal/protobuf/TargetItem;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
            int width = view7.getWidth();
            int height = view7.getHeight();
            boolean zBooleanValue = ((Boolean) oVar.f319915d).booleanValue();
            int iIntValue = ((Number) oVar.f319916e).intValue();
            int iIntValue2 = ((Number) oVar.f319917f).intValue();
            int i18 = iIntValue - (width / 2);
            if (i18 < 0) {
                i18 = 0;
            }
            int i19 = com.tencent.mm.ui.nk.b(zaVar.B3()).x - width;
            if (i18 > i19) {
                i18 = i19;
            }
            view7.setTranslationX(i18);
            oh5.g gVar = zaVar.f432323t;
            if (zBooleanValue) {
                View view9 = zaVar.f432321r;
                if (view9 != null) {
                    view9.setTranslationX(((iIntValue - view7.getTranslationX()) - view7.getPaddingLeft()) - (((Number) ((oh5.n) gVar).getValue()).intValue() / 2));
                }
                view7.setTranslationY(iIntValue2 - height);
            } else {
                View view10 = zaVar.f432320q;
                if (view10 != null) {
                    view10.setTranslationX(((iIntValue - view7.getTranslationX()) - view7.getPaddingLeft()) - (((Number) ((oh5.n) gVar).getValue()).intValue() / 2));
                }
                view7.setTranslationY(iIntValue2);
            }
            f0Var = oh5.f0.f319900a;
        }
        if (f0Var != null || (view = zaVar.f432318o) == null) {
            return;
        }
        ArrayList arrayList6 = new ArrayList();
        ThreadLocal threadLocal6 = je0.c.f279565a;
        arrayList6.add(8);
        Collections.reverse(arrayList6);
        ie0.a.d(view, arrayList6.toArray(), "com/tencent/mm/plugin/finder/live/controller/LiveAnchorTaskBubbleController", "checkLocation", "(Lcom/tencent/mm/protocal/protobuf/TargetItem;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList6.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/finder/live/controller/LiveAnchorTaskBubbleController", "checkLocation", "(Lcom/tencent/mm/protocal/protobuf/TargetItem;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }
}
