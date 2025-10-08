package u25;

import c75.s0;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import fs2.q;
import fs2.w;
import hl.j1;
import java.util.List;
import kotlin.jvm.internal.i;
import kotlin.jvm.internal.o;
import s25.h;
import s25.j;

/* loaded from: classes.dex */
public final class b implements t25.c {

    /* renamed from: a */
    public final w f369198a;

    /* renamed from: b */
    public final q f369199b;

    /* renamed from: c */
    public final int f369200c;

    /* renamed from: d */
    public final int f369201d;

    /* renamed from: e */
    public final int f369202e;

    /* renamed from: f */
    public final int f369203f;

    /* renamed from: g */
    public final String f369204g;

    /* renamed from: h */
    public final boolean f369205h;

    public b(w wVar, q qVar, int i16, int i17, int i18, int i19, String compareContent, boolean z16, int i26, i iVar) {
        wVar = (i26 & 1) != 0 ? null : wVar;
        qVar = (i26 & 2) != 0 ? null : qVar;
        i16 = (i26 & 4) != 0 ? 0 : i16;
        i17 = (i26 & 8) != 0 ? 0 : i17;
        i18 = (i26 & 16) != 0 ? 0 : i18;
        i19 = (i26 & 32) != 0 ? 0 : i19;
        compareContent = (i26 & 64) != 0 ? "" : compareContent;
        z16 = (i26 & 128) != 0 ? false : z16;
        o.g(compareContent, "compareContent");
        this.f369198a = wVar;
        this.f369199b = qVar;
        this.f369200c = i16;
        this.f369201d = i17;
        this.f369202e = i18;
        this.f369203f = i19;
        this.f369204g = compareContent;
        this.f369205h = z16;
    }

    @Override // t25.c
    public boolean a(t25.c other) {
        o.g(other, "other");
        if (!(other instanceof b)) {
            return false;
        }
        b bVar = (b) other;
        return o.b(this.f369198a, bVar.f369198a) && o.b(this.f369199b, bVar.f369199b) && this.f369200c == bVar.f369200c && this.f369201d == bVar.f369201d && this.f369202e == bVar.f369202e && this.f369203f == bVar.f369203f && o.b(this.f369204g, bVar.f369204g) && this.f369205h == bVar.f369205h;
    }

    /* JADX WARN: Removed duplicated region for block: B:68:0x0033  */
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
            boolean r0 = r7 instanceof u25.b
            r1 = 0
            if (r0 == 0) goto L83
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
            if (r5 == r0) goto L6d
            int r6 = s25.j.S
            if (r5 != r6) goto L43
            goto L6d
        L43:
            int r6 = s25.j.L
            if (r5 == r6) goto L62
            int r6 = s25.j.M
            if (r5 != r6) goto L4c
            goto L62
        L4c:
            u25.b r7 = (u25.b) r7
            int r5 = r7.f369203f
            int r6 = r4.f369203f
            int r5 = kotlin.jvm.internal.o.i(r6, r5)
            if (r5 == 0) goto L59
            return r5
        L59:
            java.lang.String r5 = r4.f369204g
            java.lang.String r6 = r7.f369204g
            int r5 = r5.compareTo(r6)
            return r5
        L62:
            u25.b r7 = (u25.b) r7
            int r5 = r7.f369202e
            int r6 = r4.f369202e
            int r5 = kotlin.jvm.internal.o.i(r6, r5)
            return r5
        L6d:
            u25.b r7 = (u25.b) r7
            int r5 = r7.f369200c
            int r6 = r4.f369200c
            int r5 = kotlin.jvm.internal.o.i(r6, r5)
            if (r5 == 0) goto L7a
            return r5
        L7a:
            int r5 = r4.f369201d
            int r6 = r7.f369201d
            int r5 = kotlin.jvm.internal.o.i(r5, r6)
            return r5
        L83:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: u25.b.b(s25.j, s25.j, t25.c):int");
    }

    @Override // t25.c
    public int c() {
        return this.f369203f;
    }

    @Override // t25.c
    public boolean d(j item) {
        o.g(item, "item");
        h hVar = j.G;
        if (item.f351529e == j.S) {
            t25.c cVar = item.f351532h;
            o.e(cVar, "null cannot be cast to non-null type com.tencent.mm.ui.mvvm.item.extension.addressbook.LabelListItemExtension");
            if (!((b) cVar).f369205h) {
                return true;
            }
        }
        return false;
    }

    @Override // t25.c
    public void e(j1 uiBinding, s0 holder, j item, int i16, int i17, boolean z16, List list) {
        o.g(uiBinding, "uiBinding");
        o.g(holder, "holder");
        o.g(item, "item");
        super.e(uiBinding, holder, item, i16, i17, z16, list);
        WeImageView weImageViewE = uiBinding.e();
        if (weImageViewE.getVisibility() == 0) {
            weImageViewE.setOnClickListener(new a(this, holder, item));
        }
    }
}
