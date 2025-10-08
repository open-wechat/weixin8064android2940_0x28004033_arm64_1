package com.tencent.mm.plugin.finder.convert;

import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.video.FinderVideoGreenSeekBar;
import com.tencent.mm.plugin.finder.video.FinderVideoLayout;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes2.dex */
public final class rl extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ lm f98764d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ c75.s0 f98765e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ FinderVideoGreenSeekBar f98766f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ View f98767g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rl(lm lmVar, c75.s0 s0Var, FinderVideoGreenSeekBar finderVideoGreenSeekBar, View view) {
        super(0);
        this.f98764d = lmVar;
        this.f98765e = s0Var;
        this.f98766f = finderVideoGreenSeekBar;
        this.f98767g = view;
    }

    @Override // di5.a
    public Object invoke() {
        lm lmVar = this.f98764d;
        c75.s0 s0Var = this.f98765e;
        lm.I1(lmVar, s0Var, true);
        FinderVideoGreenSeekBar finderVideoGreenSeekBar = this.f98766f;
        xm2.m9 m9Var = finderVideoGreenSeekBar.f122926y0;
        if (m9Var != null) {
            ((FinderVideoLayout) m9Var).O();
        }
        finderVideoGreenSeekBar.f122924q1 = true;
        View view = this.f98767g;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(0);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/convert/FinderLongVideoConvert$convertMedia$2", "invoke", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/finder/convert/FinderLongVideoConvert$convertMedia$2", "invoke", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        View viewN = s0Var.n(R.id.g99);
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(8);
        Collections.reverse(arrayList2);
        ie0.a.d(viewN, arrayList2.toArray(), "com/tencent/mm/plugin/finder/convert/FinderLongVideoConvert$convertMedia$2", "invoke", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewN.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(viewN, "com/tencent/mm/plugin/finder/convert/FinderLongVideoConvert$convertMedia$2", "invoke", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        return oh5.f0.f319900a;
    }
}
