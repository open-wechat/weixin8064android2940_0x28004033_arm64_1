package dt;

import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.tencent.mm.R;
import com.tencent.mm.plugin.mvvmlist.MvvmList;
import com.tencent.mm.ui.ad;

/* loaded from: classes7.dex */
public final class s0 extends m {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s0(rs.f uiParams, MvvmList<rs.b> mvvmList) {
        super(uiParams, mvvmList);
        kotlin.jvm.internal.o.g(uiParams, "uiParams");
        kotlin.jvm.internal.o.g(mvvmList, "mvvmList");
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x0069  */
    @Override // dt.m
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void n(android.widget.FrameLayout r3, rs.b r4, int r5, int r6) {
        /*
            r2 = this;
            java.lang.String r5 = "containerView"
            kotlin.jvm.internal.o.g(r3, r5)
            java.lang.String r5 = "item"
            kotlin.jvm.internal.o.g(r4, r5)
            r5 = 2131309426(0x7f093372, float:1.8237135E38)
            android.view.View r5 = r3.findViewById(r5)
            android.widget.ImageView r5 = (android.widget.ImageView) r5
            if (r5 != 0) goto L16
            return
        L16:
            r6 = 2131321430(0x7f096256, float:1.8261482E38)
            android.view.View r6 = r3.findViewById(r6)
            android.widget.TextView r6 = (android.widget.TextView) r6
            if (r6 != 0) goto L22
            return
        L22:
            xn4.h r0 = r4.f348870e
            int r1 = r0.f329097d
            int r1 = r1 + 2
            int r0 = r0.getInteger(r1)
            r1 = 34
            if (r0 == r1) goto L69
            switch(r0) {
                case 39: goto L69;
                case 40: goto L5b;
                case 41: goto L4a;
                case 42: goto L39;
                default: goto L33;
            }
        L33:
            dt.r1 r0 = new dt.r1
            r0.<init>()
            goto L79
        L39:
            dt.r1 r0 = new dt.r1
            r0.<init>()
            dt.l0 r1 = dt.l0.f215883d
            r0.f215907a = r1
            dt.m0 r1 = new dt.m0
            r1.<init>(r2)
            r0.f215908b = r1
            goto L79
        L4a:
            dt.r1 r0 = new dt.r1
            r0.<init>()
            dt.n0 r1 = dt.n0.f215891d
            r0.f215907a = r1
            dt.o0 r1 = new dt.o0
            r1.<init>(r2)
            r0.f215908b = r1
            goto L79
        L5b:
            dt.r1 r0 = new dt.r1
            r0.<init>()
            dt.p0 r1 = dt.p0.f215898d
            r0.f215907a = r1
            dt.q0 r1 = dt.q0.f215900d
            r0.f215908b = r1
            goto L79
        L69:
            dt.r1 r0 = new dt.r1
            r0.<init>()
            dt.i0 r1 = dt.i0.f215870d
            r0.f215907a = r1
            dt.k0 r1 = new dt.k0
            r1.<init>(r2)
            r0.f215908b = r1
        L79:
            di5.q r1 = r0.f215907a
            r1.invoke(r4, r5, r6)
            dt.r0 r5 = new dt.r0
            r5.<init>(r0, r4)
            r3.setOnClickListener(r5)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: dt.s0.n(android.widget.FrameLayout, rs.b, int, int):void");
    }

    @Override // dt.m
    public void p(FrameLayout containerView, int i16) {
        kotlin.jvm.internal.o.g(containerView, "containerView");
        ad.b(containerView.getContext()).inflate(R.layout.eaa, (ViewGroup) containerView, true);
    }
}
