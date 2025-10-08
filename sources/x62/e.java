package x62;

import android.animation.ValueAnimator;
import android.content.Context;
import android.view.animation.AccelerateDecelerateInterpolator;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.o9;
import com.tencent.mm.ui.oj;
import com.tencent.mm.ui.tools.w3;

/* loaded from: classes3.dex */
public class e implements w3 {

    /* renamed from: d */
    public final /* synthetic */ Context f421018d;

    /* renamed from: e */
    public final /* synthetic */ h f421019e;

    public e(h hVar, Context context) {
        this.f421019e = hVar;
        this.f421018d = context;
    }

    @Override // com.tencent.mm.ui.tools.w3
    public void n2(int i16, boolean z16) {
        m2.j("NoticeCancelEditTipsDialog", "#dismiss height=" + i16 + " isResized=" + z16, null);
        if (o9.c(this.f421018d) || oj.d0() || !eo.h.a(30)) {
            return;
        }
        h hVar = this.f421019e;
        hVar.getClass();
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(0, i16);
        valueAnimatorOfInt.setInterpolator(new AccelerateDecelerateInterpolator());
        valueAnimatorOfInt.addUpdateListener(new g(hVar));
        valueAnimatorOfInt.setDuration(200L);
        valueAnimatorOfInt.start();
    }
}
