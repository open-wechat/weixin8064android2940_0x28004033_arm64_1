package jm2;

import com.tencent.mm.plugin.finder.storage.FinderItem;
import g32.o4;
import wq4.al2;
import wq4.jx0;

/* loaded from: classes2.dex */
public final class l extends r {

    /* renamed from: d */
    public final FinderItem f281124d;

    /* renamed from: e */
    public final long f281125e;

    /* renamed from: f */
    public final String f281126f;

    /* renamed from: g */
    public final boolean f281127g;

    /* renamed from: h */
    public final int f281128h;

    /* renamed from: i */
    public final al2 f281129i;

    /* renamed from: j */
    public final int f281130j;

    /* renamed from: k */
    public final String f281131k;

    /* renamed from: l */
    public final jx0 f281132l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(FinderItem finderObject, long j16, String objectNonceId, boolean z16, int i16, h1 h1Var, al2 contextObj, int i17, String str, jx0 newLifeReportInfo) {
        super(h1Var);
        kotlin.jvm.internal.o.g(finderObject, "finderObject");
        kotlin.jvm.internal.o.g(objectNonceId, "objectNonceId");
        kotlin.jvm.internal.o.g(contextObj, "contextObj");
        kotlin.jvm.internal.o.g(newLifeReportInfo, "newLifeReportInfo");
        this.f281124d = finderObject;
        this.f281125e = j16;
        this.f281126f = objectNonceId;
        this.f281127g = z16;
        this.f281128h = i16;
        this.f281129i = contextObj;
        this.f281130j = i17;
        this.f281131k = str;
        this.f281132l = newLifeReportInfo;
    }

    @Override // jm2.r
    public void a(n1 callback) {
        kotlin.jvm.internal.o.g(callback, "callback");
        super.a(callback);
        boolean zIsQAFeed = this.f281124d.isQAFeed();
        al2 al2Var = this.f281129i;
        if (!zIsQAFeed) {
            new g32.c0(new o4(this.f281125e, this.f281126f, this.f281127g, this.f281128h, this.f281130j, this.f281131k, this.f281132l), al2Var).j().K(new k(this, callback));
            return;
        }
        int i16 = this.f281127g ? 3 : 103;
        String strF = np2.c.f(al2Var);
        String str = this.f281131k;
        if (str == null) {
            str = "";
        }
        new if2.h(i16, strF, str, this.f281124d, "FinderLocal_" + System.nanoTime()).j().K(new j(this, callback));
    }

    @Override // jm2.r
    public String c() {
        return "id_" + this.f281125e + '_' + this.f281127g;
    }

    /* JADX WARN: Removed duplicated region for block: B:98:0x006c A[PHI: r14
  0x006c: PHI (r14v1 int) = (r14v0 int), (r14v4 int) binds: [B:96:0x0068, B:92:0x005b] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void d(jm2.n1 r23, com.tencent.mm.modelbase.f r24) {
        /*
            Method dump skipped, instructions count: 550
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: jm2.l.d(jm2.n1, com.tencent.mm.modelbase.f):void");
    }

    public final void e(FinderItem finderItem, int i16, int i17) {
        if (finderItem == null) {
            return;
        }
        finderItem.setFavFlag(i16);
        finderItem.getFeedObject().setFavCount(i17);
        wb3.d0.a(wb3.d0.b(wb3.d0.c(finderItem.getFeedObject()))).set(3, Integer.valueOf(i17));
    }

    public String toString() {
        return "action_" + this.f281125e + '_' + this.f281127g + '_' + this.f281128h + '_' + this.f281177c;
    }
}
