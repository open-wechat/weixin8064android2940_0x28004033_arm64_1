package wm2;

import android.view.View;
import b32.k1;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.view.FinderPostOriginView;
import com.tencent.mm.ui.MMActivity;
import wq4.vf2;

/* loaded from: classes2.dex */
public final class m0 implements k1 {

    /* renamed from: d, reason: collision with root package name */
    public final MMActivity f393622d;

    /* renamed from: e, reason: collision with root package name */
    public final FinderPostOriginView f393623e;

    /* renamed from: f, reason: collision with root package name */
    public final j0 f393624f;

    /* renamed from: g, reason: collision with root package name */
    public vf2 f393625g;

    public m0(MMActivity activity) {
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f393622d = activity;
        View viewFindViewById = activity.findViewById(R.id.l1i);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        this.f393623e = (FinderPostOriginView) viewFindViewById;
        this.f393624f = new j0(activity);
    }

    @Override // b32.k1
    public void L0(q12.b account) {
        kotlin.jvm.internal.o.g(account, "account");
        this.f393623e.e();
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x003e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.String a() {
        /*
            r11 = this;
            com.tencent.mm.plugin.finder.view.FinderPostOriginView r0 = r11.f393623e
            r0.getClass()
            r7.i r1 = new r7.i
            r1.<init>()
            int r2 = r0.getVisibility()
            r3 = 1
            r4 = 2
            r5 = 3
            if (r2 != 0) goto L25
            com.tencent.mm.ui.widget.MMSwitchBtn r2 = r0.f123560e
            boolean r6 = r2.isEnabled()
            if (r6 == 0) goto L23
            boolean r2 = r2.f197967x
            if (r2 == 0) goto L21
            r2 = r3
            goto L26
        L21:
            r2 = r4
            goto L26
        L23:
            r2 = r5
            goto L26
        L25:
            r2 = 4
        L26:
            r6 = 0
            if (r2 != r5) goto L3e
            boolean r7 = r0.f123567o
            if (r7 == 0) goto L2f
            r3 = r5
            goto L3f
        L2f:
            int r5 = r0.mediaType
            if (r5 != r4) goto L34
            goto L3f
        L34:
            long r7 = r0.f123575w
            r9 = 5000(0x1388, double:2.4703E-320)
            int r3 = (r7 > r9 ? 1 : (r7 == r9 ? 0 : -1))
            if (r3 >= 0) goto L3e
            r3 = r4
            goto L3f
        L3e:
            r3 = r6
        L3f:
            r7.l r4 = r7.a.f342891a
            r7.e r4 = new r7.e
            r5 = 10
            java.lang.String r2 = java.lang.Integer.toString(r2, r5)
            r4.<init>(r2)
            java.lang.String r2 = "OriginalSwitchStatus"
            r1.h(r2, r4)
            r7.e r2 = new r7.e
            java.lang.String r3 = java.lang.Integer.toString(r3, r5)
            r2.<init>(r3)
            java.lang.String r3 = "DisableReason"
            r1.h(r3, r2)
            boolean r2 = r0.b()
            if (r2 == 0) goto L74
            oh5.o r0 = r0.f123578z
            java.lang.Object r0 = r0.f319917f
            java.lang.String r0 = (java.lang.String) r0
            r7.l r0 = r7.a.b(r0)
            java.lang.String r2 = "get_income_from_friends"
            r1.h(r2, r0)
        L74:
            java.lang.String r0 = r1.toString()
            java.lang.String r1 = "toString(...)"
            kotlin.jvm.internal.o.f(r0, r1)
            java.lang.String r1 = ","
            java.lang.String r2 = ";"
            java.lang.String r0 = wk5.i0.r(r0, r1, r2, r6)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: wm2.m0.a():java.lang.String");
    }
}
