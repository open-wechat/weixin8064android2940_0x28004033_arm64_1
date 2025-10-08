package u25;

import fs2.q;
import fs2.w;
import kotlin.jvm.internal.i;
import kotlin.jvm.internal.o;
import s25.h;
import s25.j;

/* loaded from: classes.dex */
public final class d implements t25.c {

    /* renamed from: i */
    public static final c f369206i = new c(null);

    /* renamed from: a */
    public final w f369207a;

    /* renamed from: b */
    public final q f369208b;

    /* renamed from: c */
    public final int f369209c;

    /* renamed from: d */
    public final int f369210d;

    /* renamed from: e */
    public final int f369211e;

    /* renamed from: f */
    public int f369212f;

    /* renamed from: g */
    public String f369213g;

    /* renamed from: h */
    public final boolean f369214h;

    public d(w wVar, q qVar, int i16, int i17, int i18, int i19, String compareContent, boolean z16, int i26, i iVar) {
        wVar = (i26 & 1) != 0 ? null : wVar;
        qVar = (i26 & 2) != 0 ? null : qVar;
        i16 = (i26 & 4) != 0 ? 0 : i16;
        i17 = (i26 & 8) != 0 ? 0 : i17;
        i18 = (i26 & 16) != 0 ? 0 : i18;
        i19 = (i26 & 32) != 0 ? 0 : i19;
        compareContent = (i26 & 64) != 0 ? "" : compareContent;
        z16 = (i26 & 128) != 0 ? false : z16;
        o.g(compareContent, "compareContent");
        this.f369207a = wVar;
        this.f369208b = qVar;
        this.f369209c = i16;
        this.f369210d = i17;
        this.f369211e = i18;
        this.f369212f = i19;
        this.f369213g = compareContent;
        this.f369214h = z16;
    }

    @Override // t25.c
    public boolean a(t25.c other) {
        o.g(other, "other");
        if (!(other instanceof d)) {
            return false;
        }
        d dVar = (d) other;
        return o.b(this.f369207a, dVar.f369207a) && o.b(this.f369208b, dVar.f369208b) && this.f369209c == dVar.f369209c && this.f369210d == dVar.f369210d && this.f369211e == dVar.f369211e && this.f369212f == dVar.f369212f && o.b(this.f369213g, dVar.f369213g) && this.f369214h == dVar.f369214h;
    }

    /* JADX WARN: Removed duplicated region for block: B:72:0x0033  */
    @Override // t25.c
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public int b(s25.j r5, s25.j r6, t25.c r7) {
        /*
            r4 = this;
            java.lang.String r0 = "thisItem"
            kotlin.jvm.internal.o.g(r5, r0)
            java.lang.String r0 = "otherItem"
            kotlin.jvm.internal.o.g(r6, r0)
            java.lang.String r0 = "other"
            kotlin.jvm.internal.o.g(r7, r0)
            boolean r0 = r7 instanceof u25.d
            r1 = 0
            if (r0 == 0) goto L8b
            int r0 = s25.j.T
            int r5 = r5.f351529e
            r2 = 1
            if (r5 != r0) goto L1c
            goto L20
        L1c:
            int r3 = s25.j.S
            if (r5 != r3) goto L22
        L20:
            r3 = r2
            goto L23
        L22:
            r3 = r1
        L23:
            int r6 = r6.f351529e
            if (r3 == 0) goto L33
            if (r6 != r0) goto L2a
            goto L30
        L2a:
            int r3 = s25.j.S
            if (r6 != r3) goto L2f
            goto L30
        L2f:
            r2 = r1
        L30:
            if (r2 == 0) goto L33
            goto L37
        L33:
            int r1 = kotlin.jvm.internal.o.i(r5, r6)
        L37:
            if (r1 == 0) goto L3a
            return r1
        L3a:
            s25.h r6 = s25.j.G
            if (r5 == r0) goto L75
            int r6 = s25.j.S
            if (r5 != r6) goto L43
            goto L75
        L43:
            int r6 = s25.j.L
            if (r5 == r6) goto L6a
            int r6 = s25.j.M
            if (r5 == r6) goto L6a
            int r6 = s25.j.I
            if (r5 == r6) goto L6a
            int r6 = s25.j.K
            if (r5 != r6) goto L54
            goto L6a
        L54:
            int r5 = r4.f369212f
            u25.d r7 = (u25.d) r7
            int r6 = r7.f369212f
            int r5 = kotlin.jvm.internal.o.i(r5, r6)
            if (r5 == 0) goto L61
            return r5
        L61:
            java.lang.String r5 = r4.f369213g
            java.lang.String r6 = r7.f369213g
            int r5 = r5.compareTo(r6)
            return r5
        L6a:
            u25.d r7 = (u25.d) r7
            int r5 = r7.f369211e
            int r6 = r4.f369211e
            int r5 = kotlin.jvm.internal.o.i(r6, r5)
            return r5
        L75:
            u25.d r7 = (u25.d) r7
            int r5 = r7.f369209c
            int r6 = r4.f369209c
            int r5 = kotlin.jvm.internal.o.i(r6, r5)
            if (r5 == 0) goto L82
            return r5
        L82:
            int r5 = r4.f369210d
            int r6 = r7.f369210d
            int r5 = kotlin.jvm.internal.o.i(r5, r6)
            return r5
        L8b:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: u25.d.b(s25.j, s25.j, t25.c):int");
    }

    @Override // t25.c
    public int c() {
        return this.f369212f;
    }

    @Override // t25.c
    public boolean d(j item) {
        o.g(item, "item");
        h hVar = j.G;
        if (item.f351529e == j.S) {
            t25.c cVar = item.f351532h;
            o.e(cVar, "null cannot be cast to non-null type com.tencent.mm.ui.mvvm.item.extension.addressbook.SelectContactAddressBookListItemExtension");
            if (!((d) cVar).f369214h) {
                return true;
            }
        }
        return false;
    }
}
