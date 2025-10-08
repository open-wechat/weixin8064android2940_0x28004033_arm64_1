package com.tencent.mm.plugin.finder.convert;

import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.video.FinderVideoGreenSeekBar;
import com.tencent.mm.plugin.finder.video.FinderVideoLayout;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes2.dex */
public final class sl extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ View f98841d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ FinderVideoGreenSeekBar f98842e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ c75.s0 f98843f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sl(View view, FinderVideoGreenSeekBar finderVideoGreenSeekBar, c75.s0 s0Var) {
        super(0);
        this.f98841d = view;
        this.f98842e = finderVideoGreenSeekBar;
        this.f98843f = s0Var;
    }

    @Override // di5.a
    public Object invoke() {
        View view = this.f98841d;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/convert/FinderLongVideoConvert$convertMedia$3", "invoke", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/finder/convert/FinderLongVideoConvert$convertMedia$3", "invoke", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        FinderVideoGreenSeekBar finderVideoGreenSeekBar = this.f98842e;
        xm2.m9 m9Var = finderVideoGreenSeekBar.f122926y0;
        if (m9Var != null) {
            ((FinderVideoLayout) m9Var).P(finderVideoGreenSeekBar.f152728p / finderVideoGreenSeekBar.f152727o);
        }
        finderVideoGreenSeekBar.f122924q1 = false;
        c75.s0 s0Var = this.f98843f;
        if (s0Var.n(R.id.frs).getVisibility() == 0) {
            View viewN = s0Var.n(R.id.g99);
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(0);
            Collections.reverse(arrayList2);
            ie0.a.d(viewN, arrayList2.toArray(), "com/tencent/mm/plugin/finder/convert/FinderLongVideoConvert$convertMedia$3", "invoke", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewN.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(viewN, "com/tencent/mm/plugin/finder/convert/FinderLongVideoConvert$convertMedia$3", "invoke", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        return oh5.f0.f319900a;
    }
}
