package do0;

import java.util.ArrayList;
import org.json.JSONArray;

/* loaded from: classes3.dex */
public final class p extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d */
    public final /* synthetic */ boolean f215154d;

    /* renamed from: e */
    public final /* synthetic */ JSONArray f215155e;

    /* renamed from: f */
    public final /* synthetic */ String f215156f;

    /* renamed from: g */
    public final /* synthetic */ String f215157g;

    /* renamed from: h */
    public final /* synthetic */ String f215158h;

    /* renamed from: i */
    public final /* synthetic */ ArrayList f215159i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p(boolean z16, JSONArray jSONArray, String str, String str2, String str3, ArrayList arrayList) {
        super(2);
        this.f215154d = z16;
        this.f215155e = jSONArray;
        this.f215156f = str;
        this.f215157g = str2;
        this.f215158h = str3;
        this.f215159i = arrayList;
    }

    /* JADX WARN: Removed duplicated region for block: B:76:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00a5  */
    @Override // di5.p
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object invoke(java.lang.Object r18, java.lang.Object r19) {
        /*
            r17 = this;
            r0 = r17
            r1 = r18
            java.lang.Number r1 = (java.lang.Number) r1
            int r1 = r1.intValue()
            r2 = r19
            org.json.JSONObject r2 = (org.json.JSONObject) r2
            java.lang.String r3 = "word"
            kotlin.jvm.internal.o.g(r2, r3)
            boolean r3 = r0.f215154d
            r4 = 0
            if (r3 == 0) goto L20
            java.lang.String r3 = "stable_flag"
            boolean r3 = r2.optBoolean(r3, r4)
            if (r3 == 0) goto Lb6
        L20:
            org.json.JSONArray r3 = r0.f215155e
            int r5 = r3.length()
            do0.o r6 = new do0.o
            r6.<init>(r3)
            java.lang.String r3 = r0.f215156f
            java.lang.String r8 = r2.optString(r3)
            java.lang.String r3 = r0.f215157g
            r9 = 0
            long r13 = r2.optLong(r3, r9)
            java.lang.String r3 = r0.f215158h
            long r15 = r2.optLong(r3, r9)
            kotlin.jvm.internal.o.d(r8)
            int r2 = r8.length()
            r3 = 1
            if (r2 <= 0) goto L4b
            r2 = r3
            goto L4c
        L4b:
            r2 = r4
        L4c:
            if (r2 == 0) goto Lae
            int r2 = (r15 > r13 ? 1 : (r15 == r13 ? 0 : -1))
            if (r2 < 0) goto Lae
            if (r1 <= 0) goto La5
            boolean r2 = do0.t.d(r8)
            if (r2 == 0) goto La5
            int r2 = r1 + (-1)
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            int r5 = r5 - r3
            if (r1 != r5) goto L64
            goto L66
        L64:
            int r1 = r1 + 1
        L66:
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            java.lang.Object r1 = r6.invoke(r2, r1)
            java.lang.Iterable r1 = (java.lang.Iterable) r1
            boolean r2 = r1 instanceof java.util.Collection
            if (r2 == 0) goto L7e
            r2 = r1
            java.util.Collection r2 = (java.util.Collection) r2
            boolean r2 = r2.isEmpty()
            if (r2 == 0) goto L7e
            goto L95
        L7e:
            java.util.Iterator r1 = r1.iterator()
        L82:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto L95
            java.lang.Object r2 = r1.next()
            java.lang.String r2 = (java.lang.String) r2
            boolean r2 = do0.t.d(r2)
            if (r2 != 0) goto L82
            goto L96
        L95:
            r4 = r3
        L96:
            if (r4 == 0) goto La5
            do0.n r1 = new do0.n
            java.lang.String r2 = " "
            java.lang.String r12 = r2.concat(r8)
            r11 = r1
            r11.<init>(r12, r13, r15)
            goto Laf
        La5:
            do0.n r1 = new do0.n
            r7 = r1
            r9 = r13
            r11 = r15
            r7.<init>(r8, r9, r11)
            goto Laf
        Lae:
            r1 = 0
        Laf:
            if (r1 == 0) goto Lb6
            java.util.ArrayList r2 = r0.f215159i
            r2.add(r1)
        Lb6:
            oh5.f0 r1 = oh5.f0.f319900a
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: do0.p.invoke(java.lang.Object, java.lang.Object):java.lang.Object");
    }
}
