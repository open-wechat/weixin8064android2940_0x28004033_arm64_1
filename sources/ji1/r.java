package ji1;

import android.content.Context;
import android.view.ViewGroup;
import com.tencent.mm.plugin.ball.view.CircleAnimateView;
import java.util.ArrayList;
import java.util.List;
import ph5.n0;

/* loaded from: classes13.dex */
public final class r {

    /* renamed from: a, reason: collision with root package name */
    public final Context f280195a;

    /* renamed from: b, reason: collision with root package name */
    public ViewGroup f280196b;

    /* renamed from: c, reason: collision with root package name */
    public final ArrayList f280197c;

    /* renamed from: d, reason: collision with root package name */
    public List f280198d;

    public r(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        this.f280197c = new ArrayList();
        this.f280195a = context;
    }

    public final void a(int i16, boolean z16) {
        CircleAnimateView circleAnimateView = (CircleAnimateView) n0.Y(this.f280197c, i16);
        if (circleAnimateView == null) {
            return;
        }
        circleAnimateView.setVisibility(z16 ? 0 : 8);
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0060  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void b(int r6) {
        /*
            r5 = this;
            java.util.ArrayList r0 = r5.f280197c
            java.lang.Object r0 = ph5.n0.Y(r0, r6)
            com.tencent.mm.plugin.ball.view.CircleAnimateView r0 = (com.tencent.mm.plugin.ball.view.CircleAnimateView) r0
            java.util.List r1 = r5.f280198d
            if (r1 == 0) goto L8e
            boolean r1 = ji1.w.a(r1)
            if (r1 == 0) goto L8e
            java.util.List r1 = r5.f280198d
            kotlin.jvm.internal.o.d(r1)
            int r1 = r1.size()
            if (r1 <= r6) goto L8e
            java.util.List r1 = r5.f280198d
            if (r1 == 0) goto L28
            java.lang.Object r6 = ph5.n0.Y(r1, r6)
            com.tencent.mm.plugin.ball.model.BallInfo r6 = (com.tencent.mm.plugin.ball.model.BallInfo) r6
            goto L29
        L28:
            r6 = 0
        L29:
            if (r6 != 0) goto L2c
            return
        L2c:
            int r1 = ji1.w.o(r6)
            r2 = -1
            if (r2 == r1) goto L66
            fv4.a r2 = new fv4.a
            r2.<init>()
            android.content.Context r3 = com.tencent.mm.sdk.platformtools.a3.f181960a
            boolean r3 = com.tencent.mm.sdk.platformtools.y1.b(r3, r1)
            if (r3 != 0) goto L60
            android.content.Context r3 = r5.f280195a
            android.content.res.Resources r4 = r3.getResources()
            boolean r2 = r2.g(r4, r1)
            if (r2 != 0) goto L4d
            goto L60
        L4d:
            android.content.res.Resources r2 = r3.getResources()
            android.graphics.drawable.Drawable r1 = r2.getDrawable(r1)
            java.lang.String r2 = "getDrawable(...)"
            kotlin.jvm.internal.o.f(r1, r2)
            if (r0 == 0) goto L78
            r0.setImageDrawable(r1)
            goto L78
        L60:
            if (r0 == 0) goto L78
            r0.setImageResource(r1)
            goto L78
        L66:
            android.graphics.drawable.Drawable r1 = r6.f87649v
            if (r1 == 0) goto L78
            if (r0 == 0) goto L6f
            r0.setImageDrawable(r1)
        L6f:
            boolean r2 = r1 instanceof android.graphics.drawable.AnimationDrawable
            if (r2 == 0) goto L78
            android.graphics.drawable.AnimationDrawable r1 = (android.graphics.drawable.AnimationDrawable) r1
            r1.start()
        L78:
            long r1 = r6.A
            r3 = 0
            int r6 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r6 < 0) goto L86
            if (r0 == 0) goto L8e
            r0.setProgress(r1)
            goto L8e
        L86:
            if (r0 == 0) goto L8e
            r1 = -2147483648(0xffffffff80000000, double:NaN)
            r0.setProgress(r1)
        L8e:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: ji1.r.b(int):void");
    }
}
