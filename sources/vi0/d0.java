package vi0;

import com.tencent.mm.sdk.platformtools.c4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes9.dex */
public final class d0 {

    /* renamed from: a */
    public static final d0 f381965a = new d0();

    /* renamed from: b */
    public static final boolean f381966b;

    /* renamed from: c */
    public static k f381967c;

    /* renamed from: d */
    public static final kotlinx.coroutines.sync.d f381968d;

    /* renamed from: e */
    public static boolean f381969e;

    /* renamed from: f */
    public static final List f381970f;

    /* renamed from: g */
    public static String f381971g;

    /* renamed from: h */
    public static String f381972h;

    /* renamed from: i */
    public static String f381973i;

    /* renamed from: j */
    public static String f381974j;

    /* renamed from: k */
    public static final List f381975k;

    /* renamed from: l */
    public static final oh5.g f381976l;

    /* JADX WARN: Removed duplicated region for block: B:37:0x003b  */
    static {
        /*
            vi0.d0 r0 = new vi0.d0
            r0.<init>()
            vi0.d0.f381965a = r0
            java.lang.Class<lc0.s> r0 = lc0.s.class
            bv4.m r0 = bv4.n0.c(r0)
            lc0.s r0 = (lc0.s) r0
            lc0.u r1 = lc0.u.f297412g
            java.lang.String r2 = "FaceBeautyLevel"
            wm4.v2 r0 = (wm4.v2) r0
            java.lang.String r0 = r0.aa(r1, r2)
            r1 = 0
            r2 = 1
            if (r0 == 0) goto L26
            int r3 = r0.length()
            if (r3 != 0) goto L24
            goto L26
        L24:
            r3 = r1
            goto L27
        L26:
            r3 = r2
        L27:
            if (r3 != 0) goto L3b
            float r3 = com.tencent.mm.sdk.platformtools.x8.B1(r0)
            r4 = 1065353216(0x3f800000, float:1.0)
            int r3 = (r3 > r4 ? 1 : (r3 == r4 ? 0 : -1))
            if (r3 != 0) goto L35
            r3 = r2
            goto L36
        L35:
            r3 = r1
        L36:
            if (r3 != 0) goto L39
            goto L3b
        L39:
            r3 = r1
            goto L3c
        L3b:
            r3 = r2
        L3c:
            vi0.d0.f381966b = r3
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r4 = "#init cfgValue="
            r3.<init>(r4)
            r3.append(r0)
            java.lang.String r0 = r3.toString()
            java.lang.String r3 = "LiveBeautyUtil"
            r4 = 0
            com.tencent.mm.sdk.platformtools.m2.j(r3, r0, r4)
            kotlinx.coroutines.sync.d r0 = kotlinx.coroutines.sync.l.a(r1, r2, r4)
            vi0.d0.f381968d = r0
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            vi0.d0.f381970f = r0
            java.lang.String r0 = ""
            vi0.d0.f381971g = r0
            vi0.d0.f381972h = r0
            vi0.d0.f381973i = r0
            vi0.d0.f381974j = r0
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            vi0.d0.f381975k = r0
            vi0.c0 r0 = vi0.c0.f381960d
            oh5.g r0 = oh5.h.a(r0)
            vi0.d0.f381976l = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vi0.d0.<clinit>():void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0013  */
    /* JADX WARN: Type inference failed for: r10v0, types: [vi0.l] */
    /* JADX WARN: Type inference failed for: r10v1 */
    /* JADX WARN: Type inference failed for: r10v32, types: [java.lang.Boolean, java.lang.Object] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object a(vi0.l r10, kotlin.coroutines.Continuation r11) {
        /*
            Method dump skipped, instructions count: 262
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: vi0.d0.a(vi0.l, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final boolean b() {
        List list;
        k kVar = f381967c;
        boolean z16 = false;
        if (kVar != null) {
            int i16 = xb5.f.f422275a;
            h hVarA = kVar.a(0);
            if (hVarA != null && (list = hVarA.f381996g) != null) {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    if (d.f381963a.c(b.f381950e, ((i) it.next()).f382008f)) {
                        z16 = true;
                    }
                }
            }
        }
        return z16;
    }

    public final void c() {
        k kVar;
        m2.j("LiveBeautyUtil", "#lockDataBucketInstance", null);
        if (f381967c != null) {
            StringBuilder sb6 = new StringBuilder("#lockDataBucketInstance instance is not null. why you call? ");
            Throwable th6 = new Throwable();
            boolean z16 = x8.f182599a;
            sb6.append(c4.c(th6));
            m2.e("LiveBeautyUtil", sb6.toString(), null);
            return;
        }
        if (f381969e) {
            ArrayList arrayList = new ArrayList();
            arrayList.addAll(f381970f);
            String str = f381971g;
            String str2 = f381972h;
            String str3 = f381973i;
            String str4 = f381974j;
            ArrayList arrayList2 = new ArrayList();
            arrayList2.addAll(f381975k);
            kVar = new k(true, arrayList, str, str2, str3, str4, arrayList2);
        } else {
            ph5.p0 p0Var = ph5.p0.f327427d;
            kVar = new k(false, p0Var, "", "", "", "", p0Var);
        }
        f381967c = kVar;
    }

    public final void d(String resUrl, String resMd5) {
        kotlin.jvm.internal.o.g(resUrl, "resUrl");
        kotlin.jvm.internal.o.g(resMd5, "resMd5");
        oh5.g gVar = f381976l;
        ((r4) ((oh5.n) gVar).getValue()).putString("res_url", resUrl);
        ((r4) ((oh5.n) gVar).getValue()).putString("res_md5", resMd5);
        m2.j("LiveBeautyUtil", "#updateResUrl resUrl=" + resUrl + " resMd5=" + resMd5, null);
    }
}
