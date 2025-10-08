package ie2;

import android.view.View;
import android.widget.TextView;
import com.tencent.mm.R;

/* loaded from: classes3.dex */
public final class v implements c {

    /* renamed from: a, reason: collision with root package name */
    public View f269590a;

    /* renamed from: b, reason: collision with root package name */
    public TextView f269591b;

    @Override // ie2.c
    public Integer b() {
        return Integer.valueOf(R.id.b1u);
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x00c2  */
    @Override // ie2.c
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public android.view.View c(android.view.View r11, qb2.fd r12, he2.o0 r13) {
        /*
            r10 = this;
            java.lang.String r0 = "rootView"
            kotlin.jvm.internal.o.g(r11, r0)
            java.lang.String r0 = "liveMsg"
            kotlin.jvm.internal.o.g(r12, r0)
            java.lang.String r0 = "widget"
            kotlin.jvm.internal.o.g(r13, r0)
            android.content.Context r2 = r11.getContext()
            r13 = 2131305296(0x7f092350, float:1.8228759E38)
            android.view.View r13 = r11.findViewById(r13)
            java.lang.String r0 = "findViewById(...)"
            kotlin.jvm.internal.o.f(r13, r0)
            r10.f269590a = r13
            r13 = 2131299149(0x7f090b4d, float:1.8216291E38)
            android.view.View r13 = r11.findViewById(r13)
            kotlin.jvm.internal.o.f(r13, r0)
            android.widget.TextView r13 = (android.widget.TextView) r13
            r10.f269591b = r13
            r0 = 3
            r13.setGravity(r0)
            boolean r13 = r12 instanceof qb2.b7
            r0 = 0
            if (r13 == 0) goto L3c
            r13 = r12
            qb2.b7 r13 = (qb2.b7) r13
            goto L3d
        L3c:
            r13 = r0
        L3d:
            java.lang.String r8 = "LiveInteractiveBulletItem"
            if (r13 == 0) goto Lc2
            java.lang.Object r13 = r13.B()
            boolean r1 = r13 instanceof wq4.yc1
            if (r1 == 0) goto L4c
            wq4.yc1 r13 = (wq4.yc1) r13
            goto L4d
        L4c:
            r13 = r0
        L4d:
            if (r13 == 0) goto Lc2
            java.lang.Class<dz0.pa> r1 = dz0.pa.class
            bv4.m r1 = bv4.n0.c(r1)
            java.lang.String r3 = "getService(...)"
            kotlin.jvm.internal.o.f(r1, r3)
            dz0.pa r1 = (dz0.pa) r1
            kotlin.jvm.internal.o.d(r2)
            android.widget.TextView r3 = r10.f269591b
            java.lang.String r9 = "bulletContentTv"
            if (r3 == 0) goto Lbe
            android.text.TextPaint r3 = r3.getPaint()
            java.lang.String r4 = "getPaint(...)"
            kotlin.jvm.internal.o.f(r3, r4)
            java.lang.String r4 = r12.i()
            if (r4 != 0) goto L76
            java.lang.String r4 = ""
        L76:
            r5 = 0
            r6 = 8
            r7 = 0
            java.lang.CharSequence r1 = dz0.pa.Ub(r1, r2, r3, r4, r5, r6, r7)
            java.lang.String r1 = r1.toString()
            android.widget.TextView r2 = r10.f269591b
            if (r2 == 0) goto Lba
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            r3.append(r1)
            r1 = 32
            r3.append(r1)
            r1 = 1
            java.lang.String r4 = r13.getString(r1)
            r3.append(r4)
            java.lang.String r3 = r3.toString()
            r2.setText(r3)
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "show LiveInteractiveBulletItem, tips:"
            r2.<init>(r3)
            java.lang.String r13 = r13.getString(r1)
            r2.append(r13)
            java.lang.String r13 = r2.toString()
            com.tencent.mm.sdk.platformtools.m2.j(r8, r13, r0)
            oh5.f0 r13 = oh5.f0.f319900a
            goto Lc3
        Lba:
            kotlin.jvm.internal.o.o(r9)
            throw r0
        Lbe:
            kotlin.jvm.internal.o.o(r9)
            throw r0
        Lc2:
            r13 = r0
        Lc3:
            if (r13 != 0) goto Ld6
            java.lang.StringBuilder r13 = new java.lang.StringBuilder
            java.lang.String r1 = "invalid livemsg:"
            r13.<init>(r1)
            r13.append(r12)
            java.lang.String r12 = r13.toString()
            com.tencent.mm.sdk.platformtools.m2.e(r8, r12, r0)
        Ld6:
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: ie2.v.c(android.view.View, qb2.fd, he2.o0):android.view.View");
    }

    @Override // ie2.c
    public int getLayoutId() {
        return R.layout.f44953dj3;
    }
}
