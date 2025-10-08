package ki4;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes9.dex */
public final class d0 implements fi4.i {

    /* renamed from: a */
    public final y f290363a;

    /* renamed from: b */
    public final String f290364b;

    /* renamed from: c */
    public final List f290365c;

    /* renamed from: d */
    public final String f290366d;

    /* renamed from: e */
    public boolean f290367e;

    /* renamed from: f */
    public int f290368f;

    /* JADX WARN: Removed duplicated region for block: B:52:0x006f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public d0(ki4.y r9, android.content.Context r10) {
        /*
            r8 = this;
            java.lang.String r0 = "session"
            kotlin.jvm.internal.o.g(r9, r0)
            java.lang.String r1 = "context"
            kotlin.jvm.internal.o.g(r10, r1)
            r8.<init>()
            r8.f290363a = r9
            r1 = 1
            r8.f290368f = r1
            oh5.g r9 = r9.f290473e
            oh5.n r9 = (oh5.n) r9
            java.lang.Object r9 = r9.getValue()
            ki4.i0 r9 = (ki4.i0) r9
            org.json.JSONObject r9 = r9.f290399a
            java.lang.String r2 = "items"
            org.json.JSONArray r2 = r9.optJSONArray(r2)
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>()
            java.util.UUID r4 = java.util.UUID.randomUUID()
            java.lang.String r4 = r4.toString()
            java.lang.String r5 = "toString(...)"
            kotlin.jvm.internal.o.f(r4, r5)
            r8.f290366d = r4
            r4 = 0
            if (r2 == 0) goto L7e
            java.util.List r2 = ii4.a.g(r2)
            java.util.ArrayList r2 = (java.util.ArrayList) r2
            java.util.Iterator r2 = r2.iterator()
        L47:
            boolean r5 = r2.hasNext()
            if (r5 == 0) goto L7e
            java.lang.Object r5 = r2.next()
            org.json.JSONObject r5 = (org.json.JSONObject) r5
            ki4.y r6 = r8.f290363a
            kotlin.jvm.internal.o.g(r6, r0)
            if (r5 != 0) goto L5b
            goto L6f
        L5b:
            java.lang.String r7 = "hotword"
            java.lang.String r7 = r5.optString(r7)
            if (r7 == 0) goto L6c
            int r7 = r7.length()
            if (r7 != 0) goto L6a
            goto L6c
        L6a:
            r7 = r4
            goto L6d
        L6c:
            r7 = r1
        L6d:
            if (r7 == 0) goto L71
        L6f:
            r5 = 0
            goto L77
        L71:
            ki4.e0 r7 = new ki4.e0
            r7.<init>(r8, r5, r6)
            r5 = r7
        L77:
            if (r5 != 0) goto L7a
            goto L47
        L7a:
            r3.add(r5)
            goto L47
        L7e:
            r8.f290365c = r3
            android.content.res.Resources r10 = r10.getResources()
            r0 = 2131768776(0x7f1035c8, float:1.9168808E38)
            java.lang.String r10 = r10.getString(r0)
            java.lang.String r0 = "title"
            java.lang.String r9 = r9.optString(r0, r10)
            java.lang.String r10 = "optString(...)"
            kotlin.jvm.internal.o.f(r9, r10)
            r8.f290364b = r9
            ki4.y r9 = r8.f290363a
            ki4.v r9 = r9.a()
            java.lang.String r10 = "hideVertical"
            org.json.JSONObject r9 = r9.f290468a
            r2 = 0
            long r9 = r9.optLong(r10, r2)
            int r9 = (r9 > r2 ? 1 : (r9 == r2 ? 0 : -1))
            if (r9 != 0) goto Laf
            goto Lb0
        Laf:
            r1 = r4
        Lb0:
            r8.f290367e = r1
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: ki4.d0.<init>(ki4.y, android.content.Context):void");
    }

    @Override // fi4.c
    public void a() {
        Iterator it = ((ArrayList) this.f290365c).iterator();
        while (it.hasNext()) {
            e0 e0Var = (e0) ((fi4.j) it.next());
            e0Var.getClass();
            hi4.c cVarA = e0Var.a(hi4.d.f262000e);
            gi4.k kVar = e0Var.f290372b.f229610b;
            kVar.getClass();
            cVarA.toString();
            kVar.b(cVarA);
        }
    }

    @Override // fi4.c
    public void c(int i16) {
        this.f290368f = i16;
        int i17 = 0;
        for (Object obj : this.f290365c) {
            int i18 = i17 + 1;
            if (i17 < 0) {
                ph5.c0.p();
                throw null;
            }
            ((e0) ((fi4.j) obj)).f290380j = i18;
            i17 = i18;
        }
    }

    @Override // fi4.d
    public String getTitle() {
        return this.f290364b;
    }
}
