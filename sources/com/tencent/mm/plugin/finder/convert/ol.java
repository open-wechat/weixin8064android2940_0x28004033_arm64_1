package com.tencent.mm.plugin.finder.convert;

import android.view.View;
import android.widget.SeekBar;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.video.FinderVideoGreenSeekBar;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes2.dex */
public final class ol implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c75.s0 f98510d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ lm f98511e;

    public ol(c75.s0 s0Var, lm lmVar) {
        this.f98510d = s0Var;
        this.f98511e = lmVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        c75.s0 s0Var = this.f98510d;
        View viewN = s0Var.n(R.id.frs);
        if (viewN.getVisibility() == 0 && !((FinderVideoGreenSeekBar) s0Var.n(R.id.frt)).f122924q1) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(viewN, arrayList.toArray(), "com/tencent/mm/plugin/finder/convert/FinderLongVideoConvert$checkHideSeekBar$1", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewN.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(viewN, "com/tencent/mm/plugin/finder/convert/FinderLongVideoConvert$checkHideSeekBar$1", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            View viewN2 = s0Var.n(R.id.g99);
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(8);
            Collections.reverse(arrayList2);
            ie0.a.d(viewN2, arrayList2.toArray(), "com/tencent/mm/plugin/finder/convert/FinderLongVideoConvert$checkHideSeekBar$1", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewN2.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(viewN2, "com/tencent/mm/plugin/finder/convert/FinderLongVideoConvert$checkHideSeekBar$1", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        SeekBar seekBar = (SeekBar) s0Var.n(R.id.f43684oy0);
        if (seekBar != null) {
            seekBar.setVisibility(0);
        }
        this.f98511e.f98284y0 = null;
    }
}
