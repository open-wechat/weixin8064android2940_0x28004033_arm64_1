package mr4;

import android.view.View;
import com.tencent.mm.sdk.platformtools.m2;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import ph5.c0;
import ph5.o1;

/* loaded from: classes9.dex */
public final class q {

    /* renamed from: a */
    public static final q f306458a = new q();

    /* renamed from: b */
    public static final List f306459b;

    /* renamed from: c */
    public static final Set f306460c;

    /* renamed from: d */
    public static final oh5.g f306461d;

    static {
        List listK = c0.k("find_friends_by_finder", "find_friends_by_finder_live", "find_friends_by_finder_live_above_look", "find_friends_by_look", "find_friends_by_search", "find_friends_by_ting", "find_friends_by_ting_play_state", "find_friends_by_near_v3", "find_live_friends_by_near", "more_tab_game_recommend");
        f306459b = listK;
        List listK2 = c0.k("find_friends_by_qrcode", "jd_market_entrance", "app_brand_entrance", "find_friends_by_shake", "album_dyna_photo_ui_title", "ip_call_entrance", "my_life_around", "find_friends_by_near");
        f306460c = o1.a("album_dyna_photo_ui_title");
        ir4.e eVar = ir4.e.f272221a;
        List list = ir4.e.f272224d;
        ((ArrayList) list).addAll(listK);
        ((ArrayList) list).addAll(listK2);
        f306461d = oh5.h.a(p.f306457d);
    }

    /* JADX WARN: Removed duplicated region for block: B:50:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:63:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean a(long r15, android.view.View r17, java.lang.String r18, java.lang.String r19) {
        /*
            r14 = this;
            jr4.e[] r0 = jr4.e.f283253d
            ir4.e r0 = ir4.e.f272221a
            r1 = 2
            r2 = r18
            r3 = r19
            java.lang.String r0 = r0.k(r1, r2, r3)
            mr4.q r2 = mr4.q.f306458a
            java.util.Map r2 = r2.c()
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            java.lang.Object r1 = r2.get(r1)
            mr4.b r1 = (mr4.b) r1
            r2 = 0
            if (r1 == 0) goto Lbf
            java.lang.String r3 = "view"
            r4 = r17
            kotlin.jvm.internal.o.g(r4, r3)
            java.lang.String r3 = "newReportKey"
            kotlin.jvm.internal.o.g(r0, r3)
            int r3 = r17.hashCode()
            java.util.Map r4 = r1.f306411h
            java.lang.Integer r5 = java.lang.Integer.valueOf(r3)
            r6 = r4
            java.util.LinkedHashMap r6 = (java.util.LinkedHashMap) r6
            java.lang.Object r5 = r6.get(r5)
            java.lang.String r5 = (java.lang.String) r5
            r12 = 1
            if (r5 == 0) goto Lb7
            boolean r6 = kotlin.jvm.internal.o.b(r0, r5)
            java.util.Map r13 = r1.f306412i
            if (r6 == 0) goto L81
            r6 = r13
            java.util.LinkedHashMap r6 = (java.util.LinkedHashMap) r6
            java.lang.Object r6 = r6.get(r5)
            kr4.j r6 = (kr4.j) r6
            if (r6 == 0) goto L7d
            java.util.Map r6 = r6.f293810a
            java.lang.Integer r7 = java.lang.Integer.valueOf(r3)
            r8 = r6
            java.util.LinkedHashMap r8 = (java.util.LinkedHashMap) r8
            java.lang.Object r7 = r8.get(r7)
            java.lang.ref.WeakReference r7 = (java.lang.ref.WeakReference) r7
            if (r7 == 0) goto L78
            java.lang.Object r7 = r7.get()
            if (r7 != 0) goto L76
            java.lang.Integer r7 = java.lang.Integer.valueOf(r3)
            r6.remove(r7)
            goto L78
        L76:
            r6 = r2
            goto L79
        L78:
            r6 = r12
        L79:
            if (r6 != 0) goto L7d
            r6 = r12
            goto L7e
        L7d:
            r6 = r2
        L7e:
            if (r6 == 0) goto L81
            goto Lbf
        L81:
            boolean r2 = r13.containsKey(r5)
            if (r2 == 0) goto Lae
            ir4.n r6 = ir4.n.f272236a
            int r9 = r1.f306407d
            r11 = 0
            r7 = r15
            r10 = r5
            r6.B(r7, r9, r10, r11)
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "onRedDotDisappear  old reportKey = "
            r1.<init>(r2)
            r1.append(r5)
            java.lang.String r2 = " new reportKey = "
            r1.append(r2)
            r1.append(r0)
            java.lang.String r1 = r1.toString()
            r2 = 0
            java.lang.String r6 = "MicroMsg.BaseRedDotExposureMonitorLogic"
            com.tencent.mm.sdk.platformtools.m2.j(r6, r1, r2)
        Lae:
            boolean r0 = kotlin.jvm.internal.o.b(r0, r5)
            if (r0 != 0) goto Lb7
            r13.remove(r5)
        Lb7:
            java.lang.Integer r0 = java.lang.Integer.valueOf(r3)
            r4.remove(r0)
            r2 = r12
        Lbf:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: mr4.q.a(long, android.view.View, java.lang.String, java.lang.String):boolean");
    }

    public final void b(long j16, View view, String str, String str2, Map map, int i16) {
        jr4.e[] eVarArr = jr4.e.f283253d;
        String reportKey = ir4.e.f272221a.k(2, str, str2);
        b bVar = (b) f306458a.c().get(2);
        if (bVar != null) {
            kotlin.jvm.internal.o.g(view, "view");
            kotlin.jvm.internal.o.g(reportKey, "reportKey");
            int iHashCode = view.hashCode();
            Map map2 = bVar.f306411h;
            if (map2.containsKey(Integer.valueOf(iHashCode))) {
                m2.e("MicroMsg.BaseRedDotExposureMonitorLogic", "last red dot not Disappear err", null);
            } else {
                view.addOnLayoutChangeListener(bVar.f306414n);
            }
            map2.put(Integer.valueOf(iHashCode), reportKey);
            Map map3 = bVar.f306412i;
            if (!map3.containsKey(reportKey)) {
                map3.put(reportKey, new kr4.j(reportKey, str2, i16));
            }
            kr4.j jVar = (kr4.j) ((LinkedHashMap) map3).get(reportKey);
            if (jVar != null) {
                int iHashCode2 = view.hashCode();
                Map map4 = jVar.f293810a;
                if (!map4.containsKey(Integer.valueOf(iHashCode2))) {
                    map4.put(Integer.valueOf(iHashCode2), new WeakReference(view));
                }
                if (map != null) {
                    jVar.f293817h.putAll(map);
                }
                if (!bVar.f306408e || jVar.f293815f) {
                    return;
                }
                b.c(bVar, "checkAndAddRedDotView", j16, view, false, 8, null);
            }
        }
    }

    public final Map c() {
        return (Map) ((oh5.n) f306461d).getValue();
    }

    public final void d(int i16, long j16) {
        b bVar = (b) c().get(Integer.valueOf(i16));
        if (bVar != null) {
            h hVar = (h) bVar;
            hVar.f306408e = false;
            b.c(hVar, "onPagePause", j16, null, false, 12, null);
            m2.j("MicroMsg.BaseRedDotExposureMonitorLogic", "on pause", null);
        }
    }

    public final void e(int i16, long j16) {
        b bVar = (b) c().get(Integer.valueOf(i16));
        if (bVar != null) {
            h hVar = (h) bVar;
            hVar.a("onPageResume");
            hVar.f306410g = j16;
            hVar.f306408e = true;
            hVar.f306409f = "";
            m2.j("MicroMsg.BaseRedDotExposureMonitorLogic", "on resume", null);
            b.c(hVar, "onPageResume", j16, null, false, 12, null);
        }
    }
}
