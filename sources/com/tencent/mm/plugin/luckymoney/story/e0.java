package com.tencent.mm.plugin.luckymoney.story;

import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;
import java.util.Collections;
import wq4.r16;

/* loaded from: classes3.dex */
public class e0 implements i13.e {

    /* renamed from: a */
    public final /* synthetic */ c75.s0 f137158a;

    /* renamed from: b */
    public final /* synthetic */ r16 f137159b;

    public e0(g0 g0Var, c75.s0 s0Var, r16 r16Var) {
        this.f137158a = s0Var;
        this.f137159b = r16Var;
    }

    @Override // i13.e
    public void onComplete(boolean z16) {
        if (z16) {
            c75.s0 s0Var = this.f137158a;
            String str = (String) s0Var.n(R.id.j0a).getTag(R.id.j1c);
            if (x8.K0(str) || !str.equals(this.f137159b.f408646e)) {
                return;
            }
            View viewN = s0Var.n(R.id.j0a);
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(viewN, arrayList.toArray(), "com/tencent/mm/plugin/luckymoney/story/EnvelopeAppBarLayout$StoryConvert$1", "onComplete", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewN.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(viewN, "com/tencent/mm/plugin/luckymoney/story/EnvelopeAppBarLayout$StoryConvert$1", "onComplete", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
    }
}
