package com.tencent.mm.plugin.finder.ui;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;

/* loaded from: classes2.dex */
public final class ma implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ RecyclerView f121820d;

    /* renamed from: e */
    public final /* synthetic */ FinderMsgFeedDetailUI f121821e;

    public ma(RecyclerView recyclerView, FinderMsgFeedDetailUI finderMsgFeedDetailUI) {
        this.f121820d = recyclerView;
        this.f121821e = finderMsgFeedDetailUI;
    }

    @Override // java.lang.Runnable
    public final void run() {
        View contentView;
        RecyclerView recyclerView = this.f121820d;
        RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
        LinearLayoutManager linearLayoutManager = layoutManager instanceof LinearLayoutManager ? (LinearLayoutManager) layoutManager : null;
        if (linearLayoutManager != null) {
            androidx.recyclerview.widget.h3 h3VarP0 = recyclerView.p0(linearLayoutManager.w(), false);
            c75.s0 s0Var = h3VarP0 instanceof c75.s0 ? (c75.s0) h3VarP0 : null;
            if (s0Var == null) {
                return;
            }
            Context context = s0Var.f20431e;
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            com.tencent.mm.plugin.finder.view.kk kkVar = new com.tencent.mm.plugin.finder.view.kk(context, null);
            FinderMsgFeedDetailUI finderMsgFeedDetailUI = this.f121821e;
            kkVar.setContentView(com.tencent.mm.ui.ad.b(finderMsgFeedDetailUI).inflate(R.layout.b41, (ViewGroup) null, false));
            TextView textView = (TextView) kkVar.getContentView().findViewById(R.id.o5r);
            if (textView != null) {
                bv4.m mVarC = bv4.n0.c(pp2.w5.class);
                kotlin.jvm.internal.o.f(mVarC, "getService(...)");
                String str = (String) ((oh5.n) finderMsgFeedDetailUI.C).getValue();
                kotlin.jvm.internal.o.f(str, "<get-thankTipsContent>(...)");
                textView.setText(pp2.w5.u5((pp2.w5) mVarC, str, (int) textView.getTextSize(), true, null, 0, null, 56, null));
                kkVar.f124513l = 5000L;
                ArrayList arrayList = new ArrayList();
                ViewGroup viewGroup = (ViewGroup) s0Var.n(R.id.ee3);
                if (viewGroup != null) {
                    int childCount = viewGroup.getChildCount();
                    for (int i16 = 0; i16 < childCount; i16++) {
                        View childAt = viewGroup.getChildAt(i16);
                        if (childAt.getVisibility() == 0) {
                            if ((childAt.getAlpha() == 1.0f) && childAt.getId() != R.id.gbz) {
                                arrayList.add(childAt);
                                ArrayList arrayList2 = new ArrayList();
                                ThreadLocal threadLocal = je0.c.f279565a;
                                arrayList2.add(Float.valueOf(0.3f));
                                Collections.reverse(arrayList2);
                                ie0.a.d(childAt, arrayList2.toArray(), "com/tencent/mm/plugin/finder/ui/FinderMsgFeedDetailUI$showThankTips$1", "run", "()V", "android/view/View_EXEC_", "setAlpha", "(F)V");
                                childAt.setAlpha(((Float) arrayList2.get(0)).floatValue());
                                ie0.a.f(childAt, "com/tencent/mm/plugin/finder/ui/FinderMsgFeedDetailUI$showThankTips$1", "run", "()V", "android/view/View_EXEC_", "setAlpha", "(F)V");
                            }
                        }
                    }
                }
                kkVar.setOnDismissListener(new la(arrayList));
                View viewN = s0Var.n(R.id.a_4);
                kotlin.jvm.internal.o.f(viewN, "getView(...)");
                if (!kkVar.f124510i) {
                    kkVar.getContentView().measure(0, 0);
                    kkVar.f124510i = true;
                }
                int measuredWidth = kkVar.getContentView().getMeasuredWidth();
                int measuredHeight = kkVar.getContentView().getMeasuredHeight();
                viewN.getHeight();
                int[] iArr = new int[2];
                viewN.getLocationInWindow(iArr);
                com.tencent.mm.ui.pg pgVarA = com.tencent.mm.ui.qg.a(kkVar.f124504c);
                int i17 = (iArr[1] - kkVar.f124511j) - measuredHeight;
                kkVar.setAnimationStyle(R.style.rl);
                kkVar.showAtLocation(viewN, 0, 0, i17);
                if (kkVar.f124513l > 0 && (contentView = kkVar.getContentView()) != null) {
                    contentView.postDelayed(new com.tencent.mm.plugin.finder.view.jk(kkVar.f124515n), kkVar.f124513l);
                }
                kotlin.jvm.internal.o.f(String.format("showWithTop: popX:%s, popY:%s, sw:%s, sh:%s, pw:%s, ph:%s", Arrays.copyOf(new Object[]{0, Integer.valueOf(i17), Integer.valueOf(pgVarA.f196354a), Integer.valueOf(pgVarA.f196355b), Integer.valueOf(measuredWidth), Integer.valueOf(measuredHeight)}, 6)), "format(...)");
            }
        }
    }
}
