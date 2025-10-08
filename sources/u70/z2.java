package u70;

import wq4.i95;
import wq4.j95;
import wq4.k95;

/* loaded from: classes13.dex */
public final class z2 {

    /* renamed from: d */
    public static boolean f370711d;

    /* renamed from: i */
    public static boolean f370716i;

    /* renamed from: a */
    public static final z2 f370708a = new z2();

    /* renamed from: b */
    public static final oh5.g f370709b = oh5.h.a(o2.f370561d);

    /* renamed from: c */
    public static final oh5.g f370710c = oh5.h.a(t2.f370647d);

    /* renamed from: e */
    public static String f370712e = "";

    /* renamed from: f */
    public static String f370713f = "";

    /* renamed from: g */
    public static final oh5.g f370714g = oh5.h.a(y2.f370704d);

    /* renamed from: h */
    public static final oh5.g f370715h = oh5.h.a(x2.f370700d);

    public static final void a(i95 i95Var) {
        j95 j95Var = (j95) i95Var.getCustom(5);
        if (j95Var == null) {
            j95Var = new j95();
            i95Var.set(5, j95Var);
        }
        j95Var.set(0, 1);
        j95Var.set(1, 0);
    }

    public static final void b(i95 i95Var, k95 k95Var, i80.t tVar) {
        j95 j95Var = (j95) i95Var.getCustom(5);
        if (j95Var == null) {
            j95Var = new j95();
            i95Var.set(5, j95Var);
        }
        boolean zContains = k95Var.getList(6).contains(Long.valueOf(i95Var.getLong(4)));
        i95 i95Var2 = tVar.f268227b;
        long j16 = i95Var2 != null ? i95Var2.getLong(4) : 0L;
        int i16 = (j16 == 0 || j16 != i95Var.getLong(4)) ? 0 : 1;
        j95Var.set(0, Integer.valueOf(zContains ? 1 : 2));
        j95Var.set(1, Integer.valueOf(i16));
    }

    /* JADX WARN: Removed duplicated region for block: B:206:0x001b  */
    /* JADX WARN: Removed duplicated region for block: B:301:0x0377  */
    /* JADX WARN: Removed duplicated region for block: B:359:0x0477  */
    /* JADX WARN: Removed duplicated region for block: B:361:0x04ad  */
    /* JADX WARN: Removed duplicated region for block: B:367:0x04cc  */
    /* JADX WARN: Removed duplicated region for block: B:368:0x0503  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object c(java.lang.String r27, java.util.List r28, int r29, kotlin.coroutines.Continuation r30) throws org.json.JSONException, java.lang.IllegalAccessException, java.io.IOException, java.lang.IllegalArgumentException, java.lang.reflect.InvocationTargetException {
        /*
            Method dump skipped, instructions count: 1348
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: u70.z2.c(java.lang.String, java.util.List, int, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:113:0x0019  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x014f A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:144:0x0150  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x01b9  */
    /* JADX WARN: Removed duplicated region for block: B:170:0x020a  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x024c  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x025d  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x026c  */
    /* JADX WARN: Removed duplicated region for block: B:181:0x0275  */
    /* JADX WARN: Removed duplicated region for block: B:184:0x0279  */
    /* JADX WARN: Type inference failed for: r10v0 */
    /* JADX WARN: Type inference failed for: r10v10 */
    /* JADX WARN: Type inference failed for: r10v2 */
    /* JADX WARN: Type inference failed for: r10v3, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r10v5 */
    /* JADX WARN: Type inference failed for: r10v9 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object d(java.lang.String r28, java.util.List r29, int r30, kotlin.coroutines.Continuation r31) {
        /*
            Method dump skipped, instructions count: 700
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: u70.z2.d(java.lang.String, java.util.List, int, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final c3 e() {
        return (c3) ((oh5.n) f370715h).getValue();
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x002e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean f(com.tencent.mm.udr.api.WxUdrResource r5) {
        /*
            r4 = this;
            java.util.List r5 = r5.f184896y
            r0 = 0
            if (r5 == 0) goto L2e
            java.util.Iterator r5 = r5.iterator()
        L9:
            boolean r1 = r5.hasNext()
            java.lang.String r2 = "sdkversion"
            if (r1 == 0) goto L20
            java.lang.Object r1 = r5.next()
            r3 = r1
            java.util.Map r3 = (java.util.Map) r3
            boolean r3 = r3.containsKey(r2)
            if (r3 == 0) goto L9
            goto L21
        L20:
            r1 = r0
        L21:
            java.util.Map r1 = (java.util.Map) r1
            if (r1 == 0) goto L2e
            java.lang.Object r5 = r1.get(r2)
            java.lang.String r5 = (java.lang.String) r5
            if (r5 == 0) goto L2e
            goto L30
        L2e:
            java.lang.String r5 = "0"
        L30:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "isPackResourceValidToUse() called resourceSdkVersion:"
            r1.<init>(r2)
            r1.append(r5)
            java.lang.String r2 = " SUPPORT_XSUMMARY_SDK_VERSION:1"
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            java.lang.String r2 = "MicroMsg.RemarkRecommender"
            com.tencent.mm.sdk.platformtools.m2.j(r2, r1, r0)
            java.lang.String r0 = "1"
            boolean r5 = kotlin.jvm.internal.o.b(r5, r0)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: u70.z2.f(com.tencent.mm.udr.api.WxUdrResource):boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x0013  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00c5 A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object g(kotlin.coroutines.Continuation r11) {
        /*
            Method dump skipped, instructions count: 314
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: u70.z2.g(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:107:0x0085 A[Catch: all -> 0x0033, TryCatch #1 {all -> 0x0033, blocks: (B:86:0x002f, B:105:0x0081, B:107:0x0085, B:108:0x0089, B:110:0x0094, B:123:0x00c2, B:124:0x00cb, B:132:0x0106, B:133:0x010f, B:130:0x00fd, B:119:0x00ba, B:117:0x00b0, B:127:0x00e6, B:114:0x00a3), top: B:141:0x002f, inners: #2, #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:108:0x0089 A[Catch: all -> 0x0033, TryCatch #1 {all -> 0x0033, blocks: (B:86:0x002f, B:105:0x0081, B:107:0x0085, B:108:0x0089, B:110:0x0094, B:123:0x00c2, B:124:0x00cb, B:132:0x0106, B:133:0x010f, B:130:0x00fd, B:119:0x00ba, B:117:0x00b0, B:127:0x00e6, B:114:0x00a3), top: B:141:0x002f, inners: #2, #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:123:0x00c2 A[Catch: all -> 0x0033, TryCatch #1 {all -> 0x0033, blocks: (B:86:0x002f, B:105:0x0081, B:107:0x0085, B:108:0x0089, B:110:0x0094, B:123:0x00c2, B:124:0x00cb, B:132:0x0106, B:133:0x010f, B:130:0x00fd, B:119:0x00ba, B:117:0x00b0, B:127:0x00e6, B:114:0x00a3), top: B:141:0x002f, inners: #2, #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:124:0x00cb A[Catch: all -> 0x0033, TRY_LEAVE, TryCatch #1 {all -> 0x0033, blocks: (B:86:0x002f, B:105:0x0081, B:107:0x0085, B:108:0x0089, B:110:0x0094, B:123:0x00c2, B:124:0x00cb, B:132:0x0106, B:133:0x010f, B:130:0x00fd, B:119:0x00ba, B:117:0x00b0, B:127:0x00e6, B:114:0x00a3), top: B:141:0x002f, inners: #2, #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0013  */
    /* JADX WARN: Type inference failed for: r0v10 */
    /* JADX WARN: Type inference failed for: r0v14, types: [kotlinx.coroutines.sync.d] */
    /* JADX WARN: Type inference failed for: r0v17 */
    /* JADX WARN: Type inference failed for: r0v5 */
    /* JADX WARN: Type inference failed for: r0v8 */
    /* JADX WARN: Type inference failed for: r2v9, types: [kotlinx.coroutines.sync.d] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object h(kotlin.coroutines.Continuation r11) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 298
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: u70.z2.h(kotlin.coroutines.Continuation):java.lang.Object");
    }
}
