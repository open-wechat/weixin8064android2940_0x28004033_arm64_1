package qd2;

import android.content.Context;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.feed.model.internal.r0;
import com.tencent.mm.sdk.platformtools.a3;
import java.text.SimpleDateFormat;
import java.util.Locale;
import tw4.u7;
import wq4.ym2;

/* loaded from: classes3.dex */
public final class k0 extends t {

    /* renamed from: J, reason: collision with root package name */
    public static final SimpleDateFormat f335597J = new SimpleDateFormat(is4.a.r(a3.f181960a, R.string.edf), Locale.ENGLISH);
    public final String A;
    public final String B;
    public final long C;
    public final int D;
    public final String E;
    public final String F;
    public boolean G;
    public boolean H;
    public String I;

    /* renamed from: v, reason: collision with root package name */
    public ym2 f335598v;

    /* renamed from: w, reason: collision with root package name */
    public final String f335599w;

    /* renamed from: x, reason: collision with root package name */
    public final String f335600x;

    /* renamed from: y, reason: collision with root package name */
    public final int f335601y;

    /* renamed from: z, reason: collision with root package name */
    public final String f335602z;

    /* JADX WARN: Removed duplicated region for block: B:68:0x0212  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public k0(wq4.ym2 r22) {
        /*
            Method dump skipped, instructions count: 642
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: qd2.k0.<init>(wq4.ym2):void");
    }

    @Override // dz0.sa
    public com.tencent.mm.protobuf.g a() {
        return this.f335624e;
    }

    @Override // dz0.sa
    public com.tencent.mm.protobuf.f b() {
        return this.f335598v;
    }

    @Override // dz0.sa
    public long c() {
        return this.f335623d;
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.r0
    public int d(r0 obj) {
        kotlin.jvm.internal.o.g(obj, "obj");
        return ((obj instanceof k0) && kotlin.jvm.internal.o.b(((k0) obj).f335600x, this.f335600x)) ? 0 : -1;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!kotlin.jvm.internal.o.b(k0.class, obj != null ? obj.getClass() : null)) {
            return false;
        }
        kotlin.jvm.internal.o.e(obj, "null cannot be cast to non-null type com.tencent.mm.plugin.finder.live.view.convert.ShopWindowCouponItem");
        return kotlin.jvm.internal.o.b(this.f335600x, ((k0) obj).f335600x);
    }

    public final boolean g() {
        return this.H;
    }

    @Override // c75.c
    public long getItemId() {
        return this.f335600x != null ? r0.hashCode() : 0;
    }

    @Override // c75.c
    public int h() {
        return 2;
    }

    public int hashCode() {
        String str = this.f335600x;
        if (str != null) {
            return str.hashCode();
        }
        return 0;
    }

    public final void i(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        if (this.D == 1) {
            u7.m(context, is4.a.r(context, R.string.edl));
        } else {
            u7.h(context, is4.a.r(context, R.string.edk));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0011  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void j(java.lang.String r5, int r6, java.lang.Integer r7, int r8) {
        /*
            r4 = this;
            r0 = 0
            r1 = 1
            if (r5 == 0) goto L11
            int r2 = r5.length()
            if (r2 <= 0) goto Lc
            r2 = r1
            goto Ld
        Lc:
            r2 = r0
        Ld:
            if (r2 != r1) goto L11
            r2 = r1
            goto L12
        L11:
            r2 = r0
        L12:
            if (r2 == 0) goto L16
            r4.I = r5
        L16:
            if (r6 == 0) goto L27
            wq4.ym2 r5 = r4.f335598v
            r2 = 3
            java.lang.Integer r3 = java.lang.Integer.valueOf(r6)
            r5.set(r2, r3)
            if (r6 != r1) goto L25
            r0 = r1
        L25:
            r4.H = r0
        L27:
            if (r7 == 0) goto L3b
            r7.intValue()
            wq4.ym2 r5 = r4.f335598v
            int r6 = r7.intValue()
            r7 = 21
            java.lang.Integer r6 = java.lang.Integer.valueOf(r6)
            r5.set(r7, r6)
        L3b:
            if (r8 == 0) goto L48
            wq4.ym2 r5 = r4.f335598v
            r6 = 23
            java.lang.Integer r7 = java.lang.Integer.valueOf(r8)
            r5.set(r6, r7)
        L48:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: qd2.k0.j(java.lang.String, int, java.lang.Integer, int):void");
    }

    public String toString() {
        return "ShopWindowCouponItem " + this.f335600x + ' ' + this.f335601y + ' ' + this.B + ' ' + this.A + ' ' + this.f335602z + ' ' + this.f335598v.getInteger(4) + ' ' + this.f335598v.getInteger(3) + ' ' + this.I + ' ' + this.D + ' ' + this.C;
    }
}
