package com.tencent.mm.plugin.finder.viewmodel.component;

import android.content.res.Resources;
import android.view.View;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.neattextview.textview.view.NeatTextView;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes.dex */
public final class aa implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ View f125729d;

    /* renamed from: e */
    public final /* synthetic */ TextView f125730e;

    /* renamed from: f */
    public final /* synthetic */ TextView f125731f;

    /* renamed from: g */
    public final /* synthetic */ ca f125732g;

    /* renamed from: h */
    public final /* synthetic */ View f125733h;

    /* renamed from: i */
    public final /* synthetic */ View f125734i;

    /* renamed from: m */
    public final /* synthetic */ NeatTextView f125735m;

    public aa(View view, TextView textView, TextView textView2, ca caVar, View view2, View view3, NeatTextView neatTextView) {
        this.f125729d = view;
        this.f125730e = textView;
        this.f125731f = textView2;
        this.f125732g = caVar;
        this.f125733h = view2;
        this.f125734i = view3;
        this.f125735m = neatTextView;
    }

    @Override // java.lang.Runnable
    public final void run() throws Resources.NotFoundException {
        View view = this.f125729d;
        int measuredWidth = view.getMeasuredWidth();
        TextView textView = this.f125730e;
        float fMeasureText = textView.getPaint().measureText(textView.getText().toString());
        TextView textView2 = this.f125731f;
        float fMeasureText2 = textView2.getPaint().measureText(textView2.getText().toString());
        ca caVar = this.f125732g;
        int dimensionPixelSize = caVar.getContext().getResources().getDimensionPixelSize(R.dimen.dv);
        int dimensionPixelSize2 = this.f125733h.getVisibility() == 0 ? caVar.getContext().getResources().getDimensionPixelSize(R.dimen.c9) : 0;
        float f16 = ((measuredWidth - fMeasureText) - fMeasureText2) - dimensionPixelSize2;
        com.tencent.mm.sdk.platformtools.m2.j("Finder.DescCommentContentUIC", "updatePrefixSize content " + measuredWidth + " prefix " + fMeasureText + " postfix " + fMeasureText2 + " icon " + dimensionPixelSize2, null);
        if (f16 <= dimensionPixelSize) {
            View view2 = this.f125734i;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(4);
            Collections.reverse(arrayList);
            ie0.a.d(view2, arrayList.toArray(), "com/tencent/mm/plugin/finder/viewmodel/component/FinderDescCommentContentUIC$updatePrefixSize$1", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view2, "com/tencent/mm/plugin/finder/viewmodel/component/FinderDescCommentContentUIC$updatePrefixSize$1", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        } else {
            View view3 = this.f125734i;
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList2.add(0);
            Collections.reverse(arrayList2);
            ie0.a.d(view3, arrayList2.toArray(), "com/tencent/mm/plugin/finder/viewmodel/component/FinderDescCommentContentUIC$updatePrefixSize$1", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view3.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(view3, "com/tencent/mm/plugin/finder/viewmodel/component/FinderDescCommentContentUIC$updatePrefixSize$1", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        this.f125735m.setMaxWidth(view.getMeasuredWidth());
    }
}
