package e3;

import android.text.Layout;
import android.text.TextUtils;
import java.util.List;
import kotlin.jvm.internal.o;
import w2.l;
import w2.o1;
import w2.s;
import w2.u;
import x2.t;

/* loaded from: classes12.dex */
public final class c implements l {

    /* renamed from: a */
    public final e f218079a;

    /* renamed from: b */
    public final int f218080b;

    /* renamed from: c */
    public final long f218081c;

    /* renamed from: d */
    public final t f218082d;

    /* renamed from: e */
    public final List f218083e;

    /* renamed from: f */
    public final oh5.g f218084f;

    /* JADX WARN: Removed duplicated region for block: B:203:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:234:0x00c4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public c(e3.e r18, int r19, boolean r20, long r21, kotlin.jvm.internal.i r23) {
        /*
            Method dump skipped, instructions count: 626
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: e3.c.<init>(e3.e, int, boolean, long, kotlin.jvm.internal.i):void");
    }

    public final t a(int i16, int i17, TextUtils.TruncateAt truncateAt, int i18) {
        s sVar;
        e eVar = this.f218079a;
        CharSequence charSequence = eVar.f218089d;
        float fH = i3.c.h(this.f218081c);
        f fVar = eVar.f218088c;
        int i19 = eVar.f218092g;
        x2.g gVar = eVar.f218090e;
        o1 o1Var = eVar.f218086a;
        o.g(o1Var, "<this>");
        u uVar = o1Var.f388589c;
        return new t(charSequence, fH, fVar, i16, truncateAt, i19, 1.0f, 0.0f, (uVar == null || (sVar = uVar.f388610b) == null) ? true : sVar.f388605a, true, i18, 0, 0, i17, null, null, gVar, 55424, null);
    }

    public float b() {
        t tVar = this.f218082d;
        boolean z16 = tVar.f419512a;
        Layout layout = tVar.f419513b;
        return (z16 ? layout.getLineBottom(tVar.f419514c - 1) : layout.getHeight()) + tVar.f419515d + tVar.f419516e;
    }

    public float c(int i16, boolean z16) {
        t tVar = this.f218082d;
        return z16 ? t.d(tVar, i16, false, 2, null) : ((x2.c) tVar.f419518g.getValue()).a(i16, false, false);
    }
}
