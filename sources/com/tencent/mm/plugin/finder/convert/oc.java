package com.tencent.mm.plugin.finder.convert;

import android.view.View;
import android.widget.LinearLayout;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.plugin.finder.video.seek.FinderSeekBar;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes2.dex */
public final class oc implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ od f98477d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ c75.s0 f98478e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ BaseFinderFeed f98479f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f98480g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ FinderSeekBar f98481h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ LinearLayout f98482i;

    public oc(od odVar, c75.s0 s0Var, BaseFinderFeed baseFinderFeed, int i16, FinderSeekBar finderSeekBar, LinearLayout linearLayout) {
        this.f98477d = odVar;
        this.f98478e = s0Var;
        this.f98479f = baseFinderFeed;
        this.f98480g = i16;
        this.f98481h = finderSeekBar;
        this.f98482i = linearLayout;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/convert/FinderFeedFullConvert$refreshSeekBarAnchor$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        od odVar = this.f98477d;
        c75.s0 s0Var = this.f98478e;
        BaseFinderFeed baseFinderFeed = this.f98479f;
        odVar.B1(s0Var, baseFinderFeed, this.f98480g, false);
        View viewN = s0Var.n(R.id.g99);
        if (viewN != null) {
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList2.add(8);
            Collections.reverse(arrayList2);
            ie0.a.d(viewN, arrayList2.toArray(), "com/tencent/mm/plugin/finder/convert/FinderFeedFullConvert$refreshSeekBarAnchor$1", "onClick", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewN.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(viewN, "com/tencent/mm/plugin/finder/convert/FinderFeedFullConvert$refreshSeekBarAnchor$1", "onClick", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        FinderSeekBar finderSeekBar = this.f98481h;
        if (finderSeekBar != null) {
            finderSeekBar.setVisibility(8);
        }
        LinearLayout linearLayout = this.f98482i;
        if (linearLayout != null) {
            linearLayout.setVisibility(8);
        }
        baseFinderFeed.n1(false);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/convert/FinderFeedFullConvert$refreshSeekBarAnchor$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
