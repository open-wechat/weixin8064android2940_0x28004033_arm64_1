package com.tencent.mm.plugin.luckymoney.ui;

import android.view.View;
import com.tencent.mm.view.MMPAGView;
import java.util.ArrayList;
import java.util.Collections;
import wq4.em3;
import wq4.fm3;

/* loaded from: classes10.dex */
public final class hd {
    public hd(kotlin.jvm.internal.i iVar) {
    }

    public final void a(em3 em3Var, View view, MMPAGView mMPAGView, View view2, MMPAGView mMPAGView2, s65.v1 v1Var, kotlinx.coroutines.x0 x0Var) {
        int i16;
        int i17;
        View view3;
        kotlinx.coroutines.x0 x0Var2;
        boolean z16;
        int i18;
        kotlinx.coroutines.x0 x0Var3;
        fm3 fm3Var;
        if ((em3Var != null ? em3Var.f398299g : null) != null) {
            if (!com.tencent.mm.sdk.platformtools.x8.K0((em3Var == null || (fm3Var = em3Var.f398299g) == null) ? null : fm3Var.f399184x)) {
                fm3 fm3Var2 = em3Var.f398299g;
                Integer numValueOf = fm3Var2 != null ? Integer.valueOf(fm3Var2.D) : null;
                if (mMPAGView != null) {
                    mMPAGView.a(v1Var);
                }
                if (mMPAGView != null) {
                    mMPAGView.setRepeatCount(0);
                }
                if (mMPAGView != null) {
                    mMPAGView.setScaleMode(3);
                }
                if (mMPAGView2 != null) {
                    mMPAGView2.a(v1Var);
                }
                if (mMPAGView2 != null) {
                    mMPAGView2.setRepeatCount(0);
                }
                if (mMPAGView2 != null) {
                    mMPAGView2.setScaleMode(3);
                }
                long jCurrentTimeMillis = System.currentTimeMillis();
                if (numValueOf != null && numValueOf.intValue() == 2) {
                    if (view == null) {
                        i18 = 1;
                        x0Var3 = x0Var;
                    } else {
                        ArrayList arrayList = new ArrayList();
                        ThreadLocal threadLocal = je0.c.f279565a;
                        arrayList.add(8);
                        Collections.reverse(arrayList);
                        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyNewReceiveUI$Companion", "renderEnvelopeDynamicStatic", "(Lcom/tencent/mm/protocal/protobuf/HbEnvelopSource;Landroid/view/View;Lcom/tencent/mm/view/MMPAGView;Landroid/view/View;Lcom/tencent/mm/view/MMPAGView;Lcom/tencent/mm/view/MMPAGView$MMPAGViewListener;Lkotlinx/coroutines/CoroutineScope;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                        view.setVisibility(((Integer) arrayList.get(0)).intValue());
                        i18 = 1;
                        x0Var3 = x0Var;
                        ie0.a.f(view, "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyNewReceiveUI$Companion", "renderEnvelopeDynamicStatic", "(Lcom/tencent/mm/protocal/protobuf/HbEnvelopSource;Landroid/view/View;Lcom/tencent/mm/view/MMPAGView;Landroid/view/View;Lcom/tencent/mm/view/MMPAGView;Lcom/tencent/mm/view/MMPAGView$MMPAGViewListener;Lkotlinx/coroutines/CoroutineScope;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    }
                    com.tencent.mm.plugin.luckymoney.model.d3.f136561a.b(em3Var, i18, x0Var3, new ed(jCurrentTimeMillis, view2, em3Var, mMPAGView2));
                    return;
                }
                if (view2 == null) {
                    view3 = view2;
                    x0Var2 = x0Var;
                    z16 = true;
                } else {
                    ArrayList arrayList2 = new ArrayList();
                    ThreadLocal threadLocal2 = je0.c.f279565a;
                    arrayList2.add(8);
                    Collections.reverse(arrayList2);
                    view3 = view2;
                    x0Var2 = x0Var;
                    z16 = true;
                    ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyNewReceiveUI$Companion", "renderEnvelopeDynamicStatic", "(Lcom/tencent/mm/protocal/protobuf/HbEnvelopSource;Landroid/view/View;Lcom/tencent/mm/view/MMPAGView;Landroid/view/View;Lcom/tencent/mm/view/MMPAGView;Lcom/tencent/mm/view/MMPAGView$MMPAGViewListener;Lkotlinx/coroutines/CoroutineScope;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    view3.setVisibility(((Integer) arrayList2.get(0)).intValue());
                    ie0.a.f(view2, "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyNewReceiveUI$Companion", "renderEnvelopeDynamicStatic", "(Lcom/tencent/mm/protocal/protobuf/HbEnvelopSource;Landroid/view/View;Lcom/tencent/mm/view/MMPAGView;Landroid/view/View;Lcom/tencent/mm/view/MMPAGView;Lcom/tencent/mm/view/MMPAGView$MMPAGViewListener;Lkotlinx/coroutines/CoroutineScope;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                }
                float fB = is4.a.b(com.tencent.mm.sdk.platformtools.a3.f181960a, 8);
                if (view != null) {
                    view.setOutlineProvider(new t55.a(z16, z16, fB));
                }
                if (view != null) {
                    view.setClipToOutline(z16);
                }
                com.tencent.mm.plugin.luckymoney.model.d3.f136561a.b(em3Var, z16 ? 1 : 0, x0Var2, new gd(jCurrentTimeMillis, view2, view, em3Var, mMPAGView));
                return;
            }
        }
        if (view == null) {
            i17 = 0;
            i16 = 8;
        } else {
            ArrayList arrayList3 = new ArrayList();
            ThreadLocal threadLocal3 = je0.c.f279565a;
            arrayList3.add(8);
            Collections.reverse(arrayList3);
            i16 = 8;
            i17 = 0;
            ie0.a.d(view, arrayList3.toArray(), "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyNewReceiveUI$Companion", "renderEnvelopeDynamicStatic", "(Lcom/tencent/mm/protocal/protobuf/HbEnvelopSource;Landroid/view/View;Lcom/tencent/mm/view/MMPAGView;Landroid/view/View;Lcom/tencent/mm/view/MMPAGView;Lcom/tencent/mm/view/MMPAGView$MMPAGViewListener;Lkotlinx/coroutines/CoroutineScope;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList3.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyNewReceiveUI$Companion", "renderEnvelopeDynamicStatic", "(Lcom/tencent/mm/protocal/protobuf/HbEnvelopSource;Landroid/view/View;Lcom/tencent/mm/view/MMPAGView;Landroid/view/View;Lcom/tencent/mm/view/MMPAGView;Lcom/tencent/mm/view/MMPAGView$MMPAGViewListener;Lkotlinx/coroutines/CoroutineScope;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        if (view2 == null) {
            return;
        }
        ArrayList arrayList4 = new ArrayList();
        ThreadLocal threadLocal4 = je0.c.f279565a;
        arrayList4.add(Integer.valueOf(i16));
        Collections.reverse(arrayList4);
        ie0.a.d(view2, arrayList4.toArray(), "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyNewReceiveUI$Companion", "renderEnvelopeDynamicStatic", "(Lcom/tencent/mm/protocal/protobuf/HbEnvelopSource;Landroid/view/View;Lcom/tencent/mm/view/MMPAGView;Landroid/view/View;Lcom/tencent/mm/view/MMPAGView;Lcom/tencent/mm/view/MMPAGView$MMPAGViewListener;Lkotlinx/coroutines/CoroutineScope;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view2.setVisibility(((Integer) arrayList4.get(i17)).intValue());
        ie0.a.f(view2, "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyNewReceiveUI$Companion", "renderEnvelopeDynamicStatic", "(Lcom/tencent/mm/protocal/protobuf/HbEnvelopSource;Landroid/view/View;Lcom/tencent/mm/view/MMPAGView;Landroid/view/View;Lcom/tencent/mm/view/MMPAGView;Lcom/tencent/mm/view/MMPAGView$MMPAGViewListener;Lkotlinx/coroutines/CoroutineScope;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }
}
