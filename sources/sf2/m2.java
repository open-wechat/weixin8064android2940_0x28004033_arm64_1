package sf2;

import android.view.View;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes2.dex */
public final class m2 {

    /* renamed from: f, reason: collision with root package name */
    public static final i2 f355463f = new i2(null);

    /* renamed from: g, reason: collision with root package name */
    public static final oh5.g f355464g = oh5.h.a(h2.f355384d);

    /* renamed from: a, reason: collision with root package name */
    public final ConcurrentHashMap f355465a = new ConcurrentHashMap();

    /* renamed from: b, reason: collision with root package name */
    public final ConcurrentHashMap f355466b = new ConcurrentHashMap();

    /* renamed from: c, reason: collision with root package name */
    public final ConcurrentHashMap f355467c = new ConcurrentHashMap();

    /* renamed from: d, reason: collision with root package name */
    public final ConcurrentHashMap f355468d = new ConcurrentHashMap();

    /* renamed from: e, reason: collision with root package name */
    public final ConcurrentHashMap f355469e = new ConcurrentHashMap();

    public m2(kotlin.jvm.internal.i iVar) {
    }

    public final String a(long j16) {
        String str = (String) this.f355465a.get(Long.valueOf(j16));
        return str == null ? "" : str;
    }

    public final g2 b(long j16, String commentScene) {
        kotlin.jvm.internal.o.g(commentScene, "commentScene");
        g2 g2Var = (g2) this.f355466b.get(j16 + '#' + commentScene);
        StringBuilder sb6 = new StringBuilder("[getComReportData] feedId: ");
        sb6.append(j16);
        sb6.append(", commentScene: ");
        sb6.append(commentScene);
        sb6.append(", iconType: ");
        sb6.append(g2Var != null ? g2Var.f355367a : null);
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveJumpReportManager", sb6.toString(), null);
        return g2Var;
    }

    public final String c(long j16, int i16) {
        StringBuilder sb6 = new StringBuilder();
        sb6.append(j16);
        sb6.append('#');
        sb6.append(i16);
        return sb6.toString();
    }

    /* JADX WARN: Removed duplicated region for block: B:127:0x01cf  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void d(com.tencent.mm.protocal.protobuf.FinderObject r14, com.tencent.mm.protocal.protobuf.FinderJumpInfo r15) {
        /*
            Method dump skipped, instructions count: 579
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: sf2.m2.d(com.tencent.mm.protocal.protobuf.FinderObject, com.tencent.mm.protocal.protobuf.FinderJumpInfo):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x003e  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0042  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0045  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x004b  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0064  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.String e(long r11, java.lang.String r13) {
        /*
            r10 = this;
            java.lang.String r0 = r10.a(r11)
            int r1 = r0.length()
            r2 = 0
            r3 = 1
            if (r1 <= 0) goto Le
            r1 = r3
            goto Lf
        Le:
            r1 = r2
        Lf:
            if (r1 == 0) goto La6
            java.lang.Long r11 = java.lang.Long.valueOf(r11)
            long r4 = r11.longValue()
            r6 = 0
            int r12 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r12 == 0) goto L21
            r12 = r3
            goto L22
        L21:
            r12 = r2
        L22:
            r1 = 0
            if (r12 == 0) goto L26
            goto L27
        L26:
            r11 = r1
        L27:
            java.lang.String r12 = "{}"
            if (r11 == 0) goto L6f
            long r4 = r11.longValue()
            if (r13 == 0) goto L3e
            int r11 = r13.length()
            if (r11 <= 0) goto L39
            r11 = r3
            goto L3a
        L39:
            r11 = r2
        L3a:
            if (r11 != r3) goto L3e
            r11 = r3
            goto L3f
        L3e:
            r11 = r2
        L3f:
            if (r11 == 0) goto L42
            goto L43
        L42:
            r13 = r1
        L43:
            if (r13 == 0) goto L4b
            org.json.JSONObject r11 = new org.json.JSONObject
            r11.<init>(r13)
            goto L50
        L4b:
            org.json.JSONObject r11 = new org.json.JSONObject
            r11.<init>(r12)
        L50:
            java.lang.String r13 = "from_feed_id"
            boolean r8 = r11.isNull(r13)
            if (r8 != 0) goto L64
            java.lang.String r8 = r11.optString(r13)
            long r8 = com.tencent.mm.sdk.platformtools.x8.p0(r8, r6)
            int r6 = (r8 > r6 ? 1 : (r8 == r6 ? 0 : -1))
            if (r6 != 0) goto L6b
        L64:
            java.lang.String r4 = ah0.v.t(r4)
            r11.put(r13, r4)
        L6b:
            java.lang.String r13 = r11.toString()
        L6f:
            int r11 = r0.length()
            if (r11 != 0) goto L77
            r11 = r3
            goto L78
        L77:
            r11 = r2
        L78:
            r11 = r11 ^ r3
            if (r11 == 0) goto L7c
            goto L7d
        L7c:
            r0 = r1
        L7d:
            if (r0 == 0) goto La6
            if (r13 == 0) goto L8d
            int r11 = r13.length()
            if (r11 <= 0) goto L89
            r11 = r3
            goto L8a
        L89:
            r11 = r2
        L8a:
            if (r11 != r3) goto L8d
            r2 = r3
        L8d:
            if (r2 == 0) goto L90
            r1 = r13
        L90:
            if (r1 == 0) goto L98
            org.json.JSONObject r11 = new org.json.JSONObject
            r11.<init>(r1)
            goto L9d
        L98:
            org.json.JSONObject r11 = new org.json.JSONObject
            r11.<init>(r12)
        L9d:
            java.lang.String r12 = "feed_ad_report_info"
            r11.put(r12, r0)
            java.lang.String r13 = r11.toString()
        La6:
            return r13
        */
        throw new UnsupportedOperationException("Method not decompiled: sf2.m2.e(long, java.lang.String):java.lang.String");
    }

    public final String f(int i16, String str) throws JSONException {
        boolean z16 = false;
        if (str != null) {
            if (str.length() > 0) {
                z16 = true;
            }
        }
        if (!z16) {
            str = null;
        }
        JSONObject jSONObject = str != null ? new JSONObject(str) : new JSONObject("{}");
        jSONObject.put("icon_type", i16);
        String string = jSONObject.toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        return string;
    }

    public final void g(long j16, int i16, f2 iconType) {
        kotlin.jvm.internal.o.g(iconType, "iconType");
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveJumpReportManager", "[putIconType] feedId: " + j16 + ", commentScene: " + i16 + ", iconType: " + iconType, null);
        String strC = c(j16, i16);
        ConcurrentHashMap concurrentHashMap = this.f355466b;
        g2 g2Var = (g2) concurrentHashMap.get(strC);
        if (g2Var == null) {
            g2Var = new g2();
        }
        g2Var.f355367a = iconType;
        concurrentHashMap.put(strC, g2Var);
    }

    public final void h(int i16, String key, k2 k2Var, j2 j2Var, View view) {
        kotlin.jvm.internal.o.g(key, "key");
        if (i16 == 0) {
            if (view != null) {
                view.post(new l2(this, key));
                return;
            }
            return;
        }
        ConcurrentHashMap concurrentHashMap = this.f355469e;
        if (i16 == 1) {
            com.tencent.mm.sdk.platformtools.m2.j("FinderLiveJumpReportManager", "[tryCheckExposeReport] resume, key: " + key + '}', null);
            this.f355467c.put(key, k2Var);
            concurrentHashMap.put(key, 1);
            return;
        }
        if (i16 != 2) {
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveJumpReportManager", "[tryCheckExposeReport] pageSelected, key: " + key + '}', null);
        this.f355468d.put(key, j2Var);
        concurrentHashMap.put(key, 2);
    }
}
