package tl3;

import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.k2;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.i8;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

/* loaded from: classes9.dex */
public final class b0 {

    /* renamed from: b */
    public static boolean f365482b;

    /* renamed from: a */
    public static final b0 f365481a = new b0();

    /* renamed from: c */
    public static final Set f365483c = new LinkedHashSet();

    /* renamed from: d */
    public static final List f365484d = new ArrayList();

    /* renamed from: e */
    public static final oh5.g f365485e = oh5.h.a(y.f365583d);

    /* renamed from: f */
    public static final oh5.g f365486f = oh5.h.a(z.f365584d);

    /* renamed from: g */
    public static final HashMap f365487g = new HashMap();

    public static Set b(b0 b0Var, String str, boolean z16, Set set, int i16, Object obj) {
        if ((i16 & 4) != 0) {
            set = null;
        }
        oh5.g gVar = f365485e;
        if (z16) {
            b0Var.getClass();
            return ((r4) ((oh5.n) gVar).getValue()).getStringSet(str + "called", set);
        }
        b0Var.getClass();
        return ((r4) ((oh5.n) gVar).getValue()).getStringSet(str + "calling", set);
    }

    public static final void g(String username, String ringtoneInfo) {
        kotlin.jvm.internal.o.g(username, "username");
        kotlin.jvm.internal.o.g(ringtoneInfo, "ringtoneInfo");
        f365487g.put(username, ringtoneInfo);
        ((r4) ((oh5.n) f365486f).getValue()).putString(username, ringtoneInfo);
    }

    public final String a(Set set) {
        String str = null;
        if (set == null) {
            return null;
        }
        Iterator it = set.iterator();
        long j16 = 0;
        while (it.hasNext()) {
            String str2 = (String) it.next();
            long j17 = f365481a.f(str2).f365581b;
            if (j16 <= j17) {
                str = str2;
                j16 = j17;
            }
        }
        return str;
    }

    public final String[] c() {
        Character chValueOf;
        String strFa = ((oy1.e) ((iw1.e0) n0.c(iw1.e0.class))).Fa(iw1.d0.clicfg_remind_reveicer_update_ringtone_wording, "", true);
        if (!x8.K0(strFa)) {
            try {
                lf0.g gVar = new lf0.g(strFa);
                String strD = k2.d();
                m2.j("MicroMsg.QuickRingtoneHelper", "getXSettingCallingRingtoneString, langCode:%s", strD);
                String strOptString = gVar.optString(strD);
                kotlin.jvm.internal.o.d(strOptString);
                int i16 = 0;
                while (true) {
                    if (i16 >= strOptString.length()) {
                        chValueOf = null;
                        break;
                    }
                    char cCharAt = strOptString.charAt(i16);
                    if (cCharAt == '\uffe5') {
                        chValueOf = Character.valueOf(cCharAt);
                        break;
                    }
                    i16++;
                }
                if (chValueOf == null) {
                    return null;
                }
                chValueOf.charValue();
                return new String[]{strOptString.subSequence(0, wk5.n0.H(strOptString, '\uffe5', 0, false, 6, null)).toString(), strOptString.subSequence(wk5.n0.H(strOptString, '\uffe5', 0, false, 6, null) + 1, strOptString.length()).toString()};
            } catch (Exception e16) {
                m2.n("MicroMsg.QuickRingtoneHelper", e16, "getMultitalkNavpopWording error", new Object[0]);
            }
        }
        String string = a3.f181960a.getString(R.string.kd1);
        kotlin.jvm.internal.o.f(string, "getString(...)");
        String string2 = a3.f181960a.getString(R.string.kd0);
        kotlin.jvm.internal.o.f(string2, "getString(...)");
        return new String[]{string, string2};
    }

    public final String[] d() {
        Character chValueOf;
        String strFa = ((oy1.e) ((iw1.e0) n0.c(iw1.e0.class))).Fa(iw1.d0.clicfg_remind_caller_set_ringtone_wording, "", true);
        if (!x8.K0(strFa)) {
            try {
                lf0.g gVar = new lf0.g(strFa);
                String strD = k2.d();
                m2.j("MicroMsg.QuickRingtoneHelper", "getXSettingCallingRingtoneString, langCode:%s", strD);
                String strOptString = gVar.optString(strD);
                kotlin.jvm.internal.o.d(strOptString);
                int i16 = 0;
                while (true) {
                    if (i16 >= strOptString.length()) {
                        chValueOf = null;
                        break;
                    }
                    char cCharAt = strOptString.charAt(i16);
                    if (cCharAt == '\uffe5') {
                        chValueOf = Character.valueOf(cCharAt);
                        break;
                    }
                    i16++;
                }
                if (chValueOf == null) {
                    return null;
                }
                chValueOf.charValue();
                return new String[]{strOptString.subSequence(0, wk5.n0.H(strOptString, '\uffe5', 0, false, 6, null)).toString(), strOptString.subSequence(wk5.n0.H(strOptString, '\uffe5', 0, false, 6, null) + 1, strOptString.length()).toString()};
            } catch (Exception e16) {
                m2.n("MicroMsg.QuickRingtoneHelper", e16, "getMultitalkNavpopWording error", new Object[0]);
            }
        }
        String string = a3.f181960a.getString(R.string.kd2);
        kotlin.jvm.internal.o.f(string, "getString(...)");
        String string2 = a3.f181960a.getString(R.string.kcz);
        kotlin.jvm.internal.o.f(string2, "getString(...)");
        return new String[]{string, string2};
    }

    public final void e(i8 msgInfo, String userName, String feedId) {
        kotlin.jvm.internal.o.g(msgInfo, "msgInfo");
        kotlin.jvm.internal.o.g(userName, "userName");
        kotlin.jvm.internal.o.g(feedId, "feedId");
        if (f365482b) {
            Set set = f365483c;
            if (set.contains(Long.valueOf(msgInfo.getMsgId()))) {
                return;
            }
            set.add(Long.valueOf(msgInfo.getMsgId()));
            ((ArrayList) f365484d).add(msgInfo);
        }
    }

    public final x f(String str) {
        x xVar = new x();
        lf0.g gVar = new lf0.g(str);
        xVar.f365580a = gVar.getString("ringtoneId");
        xVar.f365581b = gVar.getLong("tick");
        xVar.f365582c = gVar.getBoolean("linkToSetting");
        return xVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:62:0x008f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void h(boolean r10, java.lang.String r11, boolean r12, boolean r13) {
        /*
            r9 = this;
            java.lang.String r0 = "username"
            kotlin.jvm.internal.o.g(r11, r0)
            if (r10 == 0) goto La7
            java.util.HashMap r10 = tl3.b0.f365487g
            java.lang.Object r10 = r10.get(r11)
            java.lang.String r10 = (java.lang.String) r10
            r0 = 1
            r1 = 0
            if (r10 != 0) goto L16
            goto L8f
        L16:
            boolean r2 = wk5.n0.K(r10)
            if (r2 == 0) goto L1e
            goto L8f
        L1e:
            r5 = 1
            r6 = 0
            r7 = 4
            r8 = 0
            r3 = r9
            r4 = r11
            java.util.Set r2 = b(r3, r4, r5, r6, r7, r8)
            java.lang.String r2 = r9.a(r2)
            if (r2 == 0) goto L3d
            tl3.x r2 = r9.f(r2)
            java.lang.String r2 = r2.f365580a
            boolean r2 = kotlin.jvm.internal.o.b(r2, r10)
            if (r2 != 0) goto L3b
            goto L3d
        L3b:
            r2 = r1
            goto L3e
        L3d:
            r2 = r0
        L3e:
            boolean r3 = com.tencent.mm.sdk.platformtools.x8.f182599a
            long r3 = java.lang.System.currentTimeMillis()
            lf0.g r5 = new lf0.g
            r5.<init>()
            java.lang.String r6 = "ringtoneId"
            r5.h(r6, r10)
            java.lang.String r10 = "tick"
            r5.p(r10, r3)
            java.lang.String r10 = "linkToSetting"
            r5.r(r10, r1)
            java.lang.String r10 = r5.toString()
            java.lang.String r3 = "toString(...)"
            kotlin.jvm.internal.o.f(r10, r3)
            java.lang.String[] r10 = new java.lang.String[]{r10}
            java.util.Set r10 = ph5.p1.c(r10)
            r9.i(r11, r0, r10)
            tl3.i0 r10 = tl3.i0.f365530a
            com.tencent.mm.sdk.platformtools.r4 r10 = tl3.i0.f365535f
            r3 = 0
            java.lang.String r10 = r10.getString(r11, r3)
            cm3.k r3 = cm3.l.E
            if (r10 != 0) goto L81
            cm3.i r10 = r3.b()
            goto L85
        L81:
            cm3.i r10 = r3.f(r10)
        L85:
            if (r2 == 0) goto L8f
            boolean r10 = r10.j()
            if (r10 == 0) goto L8f
            r10 = r0
            goto L90
        L8f:
            r10 = r1
        L90:
            if (r13 == 0) goto L93
            goto L98
        L93:
            if (r10 != 0) goto L99
            if (r12 == 0) goto L98
            goto L99
        L98:
            r0 = r1
        L99:
            if (r0 == 0) goto La7
            rd5.u0 r10 = rd5.t0.f344539d
            tl3.a0 r12 = new tl3.a0
            r12.<init>(r11)
            rd5.t0 r10 = (rd5.t0) r10
            r10.g(r12)
        La7:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: tl3.b0.h(boolean, java.lang.String, boolean, boolean):void");
    }

    public final void i(String str, boolean z16, Set set) {
        oh5.g gVar = f365485e;
        if (z16) {
            ((r4) ((oh5.n) gVar).getValue()).putStringSet(str + "called", set);
            return;
        }
        ((r4) ((oh5.n) gVar).getValue()).putStringSet(str + "calling", set);
    }
}
