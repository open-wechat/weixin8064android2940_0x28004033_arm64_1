package com.tencent.mm.plugin.finder.feed.ui;

import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes2.dex */
public final class pe extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderLongFeedDetailUI f104629d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pe(FinderLongFeedDetailUI finderLongFeedDetailUI) {
        super(2);
        this.f104629d = finderLongFeedDetailUI;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        int iIntValue = ((Number) obj).intValue();
        String str = (String) obj2;
        com.tencent.mm.sdk.platformtools.m2.j("FinderLongFeedDetailUI", "showErrUi: errCode=" + iIntValue + ", errMsg=" + str, null);
        FinderLongFeedDetailUI finderLongFeedDetailUI = this.f104629d;
        com.tencent.mm.plugin.finder.feed.w9 w9Var = finderLongFeedDetailUI.f103415v;
        if (w9Var == null) {
            kotlin.jvm.internal.o.o("viewCallback");
            throw null;
        }
        RecyclerView recyclerView = w9Var.getRecyclerView();
        if (recyclerView != null) {
            recyclerView.setVisibility(8);
        }
        View viewFindViewById = finderLongFeedDetailUI.findViewById(R.id.q7o);
        TextView textView = (TextView) viewFindViewById.findViewById(R.id.cti);
        if (textView != null) {
            textView.setTextColor(-1);
        }
        View decorView = finderLongFeedDetailUI.getWindow().getDecorView();
        ViewGroup viewGroup = decorView instanceof ViewGroup ? (ViewGroup) decorView : null;
        ViewGroup viewGroup2 = viewGroup != null ? (ViewGroup) viewGroup.findViewWithTag(Integer.valueOf(R.id.rl8)) : null;
        ViewGroup viewGroup3 = viewGroup2 instanceof ViewGroup ? viewGroup2 : null;
        if (viewGroup3 != null) {
            viewGroup3.setAlpha(1.0f);
        }
        if (iIntValue != -5002) {
            boolean z16 = true;
            if (iIntValue == -4036) {
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(0);
                Collections.reverse(arrayList);
                ie0.a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/plugin/finder/feed/ui/FinderLongFeedDetailUI$initOnCreate$1", "invoke", "(ILjava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/finder/feed/ui/FinderLongFeedDetailUI$initOnCreate$1", "invoke", "(ILjava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                if (str != null && str.length() != 0) {
                    z16 = false;
                }
                if (z16) {
                    textView.setText(R.string.f47928f45);
                } else {
                    textView.setText(str);
                }
            } else if (iIntValue == -4033) {
                ArrayList arrayList2 = new ArrayList();
                ThreadLocal threadLocal2 = je0.c.f279565a;
                arrayList2.add(0);
                Collections.reverse(arrayList2);
                ie0.a.d(viewFindViewById, arrayList2.toArray(), "com/tencent/mm/plugin/finder/feed/ui/FinderLongFeedDetailUI$initOnCreate$1", "invoke", "(ILjava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewFindViewById.setVisibility(((Integer) arrayList2.get(0)).intValue());
                ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/finder/feed/ui/FinderLongFeedDetailUI$initOnCreate$1", "invoke", "(ILjava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                if (str != null && str.length() != 0) {
                    z16 = false;
                }
                if (z16) {
                    textView.setText(R.string.cwu);
                } else {
                    textView.setText(str);
                }
            } else if (iIntValue == -4011) {
                ArrayList arrayList3 = new ArrayList();
                ThreadLocal threadLocal3 = je0.c.f279565a;
                arrayList3.add(0);
                Collections.reverse(arrayList3);
                ie0.a.d(viewFindViewById, arrayList3.toArray(), "com/tencent/mm/plugin/finder/feed/ui/FinderLongFeedDetailUI$initOnCreate$1", "invoke", "(ILjava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewFindViewById.setVisibility(((Integer) arrayList3.get(0)).intValue());
                ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/finder/feed/ui/FinderLongFeedDetailUI$initOnCreate$1", "invoke", "(ILjava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                if (str != null && str.length() != 0) {
                    z16 = false;
                }
                if (z16) {
                    textView.setText(R.string.cv_);
                } else {
                    textView.setText(str);
                }
            }
        } else if (str != null) {
            j42.h.c(finderLongFeedDetailUI, str);
        }
        return oh5.f0.f319900a;
    }
}
