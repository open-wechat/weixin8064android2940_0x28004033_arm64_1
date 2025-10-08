package do0;

import java.util.ArrayList;

/* loaded from: classes9.dex */
public final class k extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ long f215142d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ float f215143e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f215144f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ ArrayList f215145g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(long j16, float f16, String str, ArrayList arrayList) {
        super(1);
        this.f215142d = j16;
        this.f215143e = f16;
        this.f215144f = str;
        this.f215145g = arrayList;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0049  */
    @Override // di5.l
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object invoke(java.lang.Object r15) {
        /*
            r14 = this;
            org.json.JSONObject r15 = (org.json.JSONObject) r15
            java.lang.String r0 = "sent"
            kotlin.jvm.internal.o.g(r15, r0)
            float r7 = r14.f215143e
            java.lang.String r8 = r14.f215144f
            java.lang.String r0 = "$mainLangId"
            kotlin.jvm.internal.o.f(r8, r0)
            oh5.g r0 = do0.m.f215149a
            java.lang.String r0 = "text"
            java.lang.String r0 = r15.optString(r0)
            if (r0 == 0) goto L25
            int r0 = r0.length()
            if (r0 != 0) goto L23
            goto L25
        L23:
            r0 = 0
            goto L26
        L25:
            r0 = 1
        L26:
            if (r0 == 0) goto L29
            goto L49
        L29:
            java.lang.String r0 = "ms_end"
            r1 = 0
            long r9 = r15.optLong(r0, r1)
            java.lang.String r0 = "ms_begin"
            long r11 = r15.optLong(r0, r1)
            int r0 = (r9 > r11 ? 1 : (r9 == r11 ? 0 : -1))
            if (r0 > 0) goto L3e
            goto L49
        L3e:
            r0 = r15
            r1 = r8
            r2 = r11
            r4 = r9
            r6 = r7
            java.util.List r0 = do0.m.d(r0, r1, r2, r4, r6)
            if (r0 != 0) goto L4b
        L49:
            r15 = 0
            goto L7c
        L4b:
            wq4.n34 r13 = new wq4.n34
            r13.<init>()
            r13.f405350h = r8
            r13.f405352m = r11
            long r1 = r14.f215142d
            long r1 = r1 + r11
            r13.f405346d = r1
            long r1 = r9 - r11
            float r1 = (float) r1
            float r1 = r1 / r7
            long r1 = (long) r1
            r13.f405347e = r1
            java.util.LinkedList r1 = r13.f405348f
            r1.addAll(r0)
            java.lang.String r0 = "translations"
            org.json.JSONArray r15 = r15.optJSONArray(r0)
            if (r15 != 0) goto L6f
            goto L7b
        L6f:
            do0.j r0 = new do0.j
            r1 = r0
            r2 = r13
            r3 = r11
            r5 = r9
            r1.<init>(r2, r3, r5, r7)
            ys4.c.d(r15, r0)
        L7b:
            r15 = r13
        L7c:
            if (r15 == 0) goto L83
            java.util.ArrayList r0 = r14.f215145g
            r0.add(r15)
        L83:
            oh5.f0 r15 = oh5.f0.f319900a
            return r15
        */
        throw new UnsupportedOperationException("Method not decompiled: do0.k.invoke(java.lang.Object):java.lang.Object");
    }
}
