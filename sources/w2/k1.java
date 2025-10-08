package w2;

import android.text.Layout;
import java.text.BreakIterator;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes12.dex */
public final class k1 {

    /* renamed from: a, reason: collision with root package name */
    public final j1 f388562a;

    /* renamed from: b, reason: collision with root package name */
    public final g f388563b;

    /* renamed from: c, reason: collision with root package name */
    public final long f388564c;

    /* renamed from: d, reason: collision with root package name */
    public final float f388565d;

    /* renamed from: e, reason: collision with root package name */
    public final float f388566e;

    /* renamed from: f, reason: collision with root package name */
    public final List f388567f;

    public k1(j1 j1Var, g gVar, long j16, kotlin.jvm.internal.i iVar) {
        this.f388562a = j1Var;
        this.f388563b = gVar;
        this.f388564c = j16;
        ArrayList arrayList = (ArrayList) gVar.f388518h;
        float fA = 0.0f;
        this.f388565d = arrayList.isEmpty() ? 0.0f : ((e3.c) ((m) arrayList.get(0)).f388570a).f218082d.a(0);
        List list = gVar.f388518h;
        if (!((ArrayList) list).isEmpty()) {
            m mVar = (m) ph5.n0.g0(list);
            e3.c cVar = (e3.c) mVar.f388570a;
            x2.t tVar = cVar.f218082d;
            int i16 = tVar.f419514c;
            int i17 = cVar.f218080b;
            fA = mVar.f388575f + (i17 < i16 ? tVar.a(i17 - 1) : tVar.a(i16 - 1));
        }
        this.f388566e = fA;
        this.f388567f = gVar.f388517g;
    }

    public final h3.e a(int i16) {
        g gVar = this.f388563b;
        gVar.c(i16);
        int length = gVar.f388511a.f388545a.length();
        List list = gVar.f388518h;
        m mVar = (m) ((ArrayList) list).get(i16 == length ? ph5.c0.h(list) : k.a(list, i16));
        return ((e3.c) mVar.f388570a).f218082d.f419513b.isRtlCharAt(mVar.b(i16)) ? h3.e.Rtl : h3.e.Ltr;
    }

    public final z1.g b(int i16) {
        g gVar = this.f388563b;
        j jVar = gVar.f388511a;
        if (!(i16 >= 0 && i16 < jVar.f388545a.f388478d.length())) {
            throw new IllegalArgumentException(("offset(" + i16 + ") is out of bounds [0, " + jVar.f388545a.length() + ')').toString());
        }
        List list = gVar.f388518h;
        m mVar = (m) ((ArrayList) list).get(k.a(list, i16));
        l lVar = mVar.f388570a;
        int iB = mVar.b(i16);
        x2.t tVar = ((e3.c) lVar).f218082d;
        float fD = x2.t.d(tVar, iB, false, 2, null);
        float fD2 = x2.t.d(tVar, iB + 1, false, 2, null);
        int lineForOffset = tVar.f419513b.getLineForOffset(iB);
        return mVar.a(new z1.g(fD, tVar.c(lineForOffset), fD2, tVar.b(lineForOffset)));
    }

    public final z1.g c(int i16) {
        g gVar = this.f388563b;
        gVar.c(i16);
        int length = gVar.f388511a.f388545a.length();
        List list = gVar.f388518h;
        m mVar = (m) ((ArrayList) list).get(i16 == length ? ph5.c0.h(list) : k.a(list, i16));
        l lVar = mVar.f388570a;
        int iB = mVar.b(i16);
        e3.c cVar = (e3.c) lVar;
        e3.e eVar = cVar.f218079a;
        if (iB >= 0 && iB <= eVar.f218089d.length()) {
            x2.t tVar = cVar.f218082d;
            float fD = x2.t.d(tVar, iB, false, 2, null);
            int lineForOffset = tVar.f419513b.getLineForOffset(iB);
            return mVar.a(new z1.g(fD, tVar.c(lineForOffset), fD, tVar.b(lineForOffset)));
        }
        throw new AssertionError("offset(" + iB + ") is out of bounds (0," + eVar.f218089d.length());
    }

    public final float d(int i16) {
        g gVar = this.f388563b;
        gVar.d(i16);
        List list = gVar.f388518h;
        m mVar = (m) ((ArrayList) list).get(k.b(list, i16));
        l lVar = mVar.f388570a;
        return ((e3.c) lVar).f218082d.b(i16 - mVar.f388573d) + mVar.f388575f;
    }

    public final int e(int i16, boolean z16) {
        int lineEnd;
        g gVar = this.f388563b;
        gVar.d(i16);
        List list = gVar.f388518h;
        m mVar = (m) ((ArrayList) list).get(k.b(list, i16));
        l lVar = mVar.f388570a;
        int i17 = i16 - mVar.f388573d;
        x2.t tVar = ((e3.c) lVar).f218082d;
        if (z16) {
            Layout layout = tVar.f419513b;
            lineEnd = layout.getEllipsisStart(i17) == 0 ? layout.getLineVisibleEnd(i17) : layout.getEllipsisStart(i17) + layout.getLineStart(i17);
        } else {
            Layout layout2 = tVar.f419513b;
            lineEnd = layout2.getEllipsisStart(i17) == 0 ? layout2.getLineEnd(i17) : layout2.getText().length();
        }
        return lineEnd + mVar.f388571b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof k1)) {
            return false;
        }
        k1 k1Var = (k1) obj;
        if (!kotlin.jvm.internal.o.b(this.f388562a, k1Var.f388562a) || !kotlin.jvm.internal.o.b(this.f388563b, k1Var.f388563b) || !i3.q.a(this.f388564c, k1Var.f388564c)) {
            return false;
        }
        if (this.f388565d == k1Var.f388565d) {
            return ((this.f388566e > k1Var.f388566e ? 1 : (this.f388566e == k1Var.f388566e ? 0 : -1)) == 0) && kotlin.jvm.internal.o.b(this.f388567f, k1Var.f388567f);
        }
        return false;
    }

    public final int f(int i16) {
        g gVar = this.f388563b;
        gVar.c(i16);
        int length = gVar.f388511a.f388545a.length();
        List list = gVar.f388518h;
        m mVar = (m) ((ArrayList) list).get(i16 == length ? ph5.c0.h(list) : k.a(list, i16));
        return ((e3.c) mVar.f388570a).f218082d.f419513b.getLineForOffset(mVar.b(i16)) + mVar.f388573d;
    }

    public final int g(float f16) {
        g gVar = this.f388563b;
        List list = gVar.f388518h;
        m mVar = (m) ((ArrayList) list).get(f16 <= 0.0f ? 0 : f16 >= gVar.f388515e ? ph5.c0.h(list) : k.c(list, f16));
        int i16 = mVar.f388572c;
        int i17 = mVar.f388571b;
        if (i16 - i17 == 0) {
            return Math.max(0, i17 - 1);
        }
        float f17 = f16 - mVar.f388575f;
        x2.t tVar = ((e3.c) mVar.f388570a).f218082d;
        return tVar.f419513b.getLineForVertical(tVar.f419515d + ((int) f17)) + mVar.f388573d;
    }

    public final float h(int i16) {
        g gVar = this.f388563b;
        gVar.d(i16);
        List list = gVar.f388518h;
        m mVar = (m) ((ArrayList) list).get(k.b(list, i16));
        l lVar = mVar.f388570a;
        return ((e3.c) lVar).f218082d.f419513b.getLineLeft(i16 - mVar.f388573d);
    }

    public int hashCode() {
        return (((((((((this.f388562a.hashCode() * 31) + this.f388563b.hashCode()) * 31) + Long.hashCode(this.f388564c)) * 31) + Float.hashCode(this.f388565d)) * 31) + Float.hashCode(this.f388566e)) * 31) + this.f388567f.hashCode();
    }

    public final float i(int i16) {
        g gVar = this.f388563b;
        gVar.d(i16);
        List list = gVar.f388518h;
        m mVar = (m) ((ArrayList) list).get(k.b(list, i16));
        l lVar = mVar.f388570a;
        return ((e3.c) lVar).f218082d.f419513b.getLineRight(i16 - mVar.f388573d);
    }

    public final int j(int i16) {
        g gVar = this.f388563b;
        gVar.d(i16);
        List list = gVar.f388518h;
        m mVar = (m) ((ArrayList) list).get(k.b(list, i16));
        l lVar = mVar.f388570a;
        return ((e3.c) lVar).f218082d.f419513b.getLineStart(i16 - mVar.f388573d) + mVar.f388571b;
    }

    public final float k(int i16) {
        g gVar = this.f388563b;
        gVar.d(i16);
        List list = gVar.f388518h;
        m mVar = (m) ((ArrayList) list).get(k.b(list, i16));
        l lVar = mVar.f388570a;
        return ((e3.c) lVar).f218082d.c(i16 - mVar.f388573d) + mVar.f388575f;
    }

    public final int l(long j16) {
        g gVar = this.f388563b;
        gVar.getClass();
        float fD = z1.e.d(j16);
        List list = gVar.f388518h;
        m mVar = (m) ((ArrayList) list).get(fD <= 0.0f ? 0 : z1.e.d(j16) >= gVar.f388515e ? ph5.c0.h(list) : k.c(list, z1.e.d(j16)));
        int i16 = mVar.f388572c;
        int i17 = mVar.f388571b;
        if (i16 - i17 == 0) {
            return Math.max(0, i17 - 1);
        }
        long jA = z1.f.a(z1.e.c(j16), z1.e.d(j16) - mVar.f388575f);
        e3.c cVar = (e3.c) mVar.f388570a;
        cVar.getClass();
        int iD = (int) z1.e.d(jA);
        x2.t tVar = cVar.f218082d;
        return tVar.f419513b.getOffsetForHorizontal(tVar.f419513b.getLineForVertical(tVar.f419515d + iD), z1.e.c(jA)) + i17;
    }

    public final h3.e m(int i16) {
        g gVar = this.f388563b;
        gVar.c(i16);
        int length = gVar.f388511a.f388545a.length();
        List list = gVar.f388518h;
        m mVar = (m) ((ArrayList) list).get(i16 == length ? ph5.c0.h(list) : k.a(list, i16));
        l lVar = mVar.f388570a;
        int iB = mVar.b(i16);
        x2.t tVar = ((e3.c) lVar).f218082d;
        return tVar.f419513b.getParagraphDirection(tVar.f419513b.getLineForOffset(iB)) == 1 ? h3.e.Ltr : h3.e.Rtl;
    }

    public final long n(int i16) {
        int iPreceding;
        int iPreceding2;
        int iFollowing;
        int iFollowing2;
        g gVar = this.f388563b;
        gVar.c(i16);
        int length = gVar.f388511a.f388545a.length();
        List list = gVar.f388518h;
        m mVar = (m) ((ArrayList) list).get(i16 == length ? ph5.c0.h(list) : k.a(list, i16));
        l lVar = mVar.f388570a;
        int iB = mVar.b(i16);
        e3.c cVar = (e3.c) lVar;
        y2.c cVar2 = ((y2.a) cVar.f218084f.getValue()).f428750a;
        cVar2.a(iB);
        boolean zE = cVar2.e(cVar2.f428755d.preceding(iB));
        BreakIterator breakIterator = cVar2.f428755d;
        if (zE) {
            cVar2.a(iB);
            iPreceding = iB;
            while (iPreceding != -1) {
                if (cVar2.e(iPreceding) && !cVar2.c(iPreceding)) {
                    break;
                }
                cVar2.a(iPreceding);
                iPreceding = breakIterator.preceding(iPreceding);
            }
        } else {
            cVar2.a(iB);
            if (cVar2.d(iB)) {
                if (!breakIterator.isBoundary(iB) || cVar2.b(iB)) {
                    iPreceding2 = breakIterator.preceding(iB);
                    iPreceding = iPreceding2;
                } else {
                    iPreceding = iB;
                }
            } else if (cVar2.b(iB)) {
                iPreceding2 = breakIterator.preceding(iB);
                iPreceding = iPreceding2;
            } else {
                iPreceding = -1;
            }
        }
        if (iPreceding == -1) {
            iPreceding = iB;
        }
        y2.c cVar3 = ((y2.a) cVar.f218084f.getValue()).f428750a;
        cVar3.a(iB);
        boolean zC = cVar3.c(cVar3.f428755d.following(iB));
        BreakIterator breakIterator2 = cVar3.f428755d;
        if (zC) {
            cVar3.a(iB);
            iFollowing = iB;
            while (iFollowing != -1) {
                if (!cVar3.e(iFollowing) && cVar3.c(iFollowing)) {
                    break;
                }
                cVar3.a(iFollowing);
                iFollowing = breakIterator2.following(iFollowing);
            }
        } else {
            cVar3.a(iB);
            if (cVar3.b(iB)) {
                if (!breakIterator2.isBoundary(iB) || cVar3.d(iB)) {
                    iFollowing2 = breakIterator2.following(iB);
                    iFollowing = iFollowing2;
                } else {
                    iFollowing = iB;
                }
            } else if (cVar3.d(iB)) {
                iFollowing2 = breakIterator2.following(iB);
                iFollowing = iFollowing2;
            } else {
                iFollowing = -1;
            }
        }
        if (iFollowing != -1) {
            iB = iFollowing;
        }
        long jA = n1.a(iPreceding, iB);
        int i17 = m1.f388579c;
        int i18 = mVar.f388571b;
        return n1.a(((int) (jA >> 32)) + i18, m1.c(jA) + i18);
    }

    public String toString() {
        return "TextLayoutResult(layoutInput=" + this.f388562a + ", multiParagraph=" + this.f388563b + ", size=" + ((Object) i3.q.c(this.f388564c)) + ", firstBaseline=" + this.f388565d + ", lastBaseline=" + this.f388566e + ", placeholderRects=" + this.f388567f + ')';
    }
}
