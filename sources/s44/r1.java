package s44;

import android.text.TextUtils;
import com.tencent.mm.repairer.config.textstatus.RepairerConfigTextStatusComment;
import com.tencent.mm.repairer.config.textstatus.RepairerConfigTextStatusSquareV3Switch;
import com.tencent.mm.repairer.config.textstatus.RepairerConfigTextStatusUseSelfIconIdCluster;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.y2;
import com.tencent.mm.ui.oj;
import com.tencent.tav.coremedia.TimeUtil;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import nt0.kc;
import org.json.JSONObject;

/* loaded from: classes10.dex */
public abstract class r1 {

    /* renamed from: a */
    public static final SimpleDateFormat f351856a = new SimpleDateFormat(TimeUtil.YYYY2MM2DD_HH1MM1SS);

    /* renamed from: b */
    public static final SimpleDateFormat f351857b = new SimpleDateFormat("HH:mm");

    /* renamed from: c */
    public static final SimpleDateFormat f351858c = new SimpleDateFormat("yyyy-MM-dd");

    public static q1 a(String str) {
        q1 q1Var = new q1();
        if (!TextUtils.isEmpty(str)) {
            try {
                JSONObject jSONObject = new JSONObject(str);
                int iOptInt = jSONObject.optInt("style", 0);
                if (iOptInt >= 1 && iOptInt <= 2) {
                    List listB = p1.b(jSONObject.optJSONArray("durations"));
                    if (((LinkedList) listB).size() > 0) {
                        Calendar calendarB = b(kc.c());
                        if (calendarB != null) {
                            int i16 = (calendarB.get(11) * 60) + calendarB.get(12);
                            Iterator it = listB.iterator();
                            while (true) {
                                if (it.hasNext()) {
                                    p1 p1Var = (p1) it.next();
                                    if (p1Var.a(i16) && !TextUtils.equals(rg0.j1.u().d().v(y2.USERINFO_TEXT_STATUS_FRIENDS_BUTTON_STYLE_CLICK_TAG_STRING, ""), c(String.valueOf(iOptInt), p1Var))) {
                                        q1Var.f351854a = iOptInt;
                                        q1Var.f351855b = p1Var;
                                        break;
                                    }
                                }
                            }
                        }
                    } else if (!TextUtils.equals(rg0.j1.u().d().v(y2.USERINFO_TEXT_STATUS_FRIENDS_BUTTON_STYLE_CLICK_TAG_STRING, ""), c(String.valueOf(iOptInt), null))) {
                        q1Var.f351854a = iOptInt;
                    }
                }
                break;
            } catch (Throwable th6) {
                m2.n("MicroMsg.TextStatus.TextStatusSwitch", th6, "convertBtnStyle", new Object[0]);
            }
        }
        return q1Var;
    }

    public static Calendar b(long j16) {
        try {
            SimpleDateFormat simpleDateFormat = f351856a;
            Date date = simpleDateFormat.parse(simpleDateFormat.format(Long.valueOf(j16)));
            Calendar calendar = Calendar.getInstance();
            if (date == null) {
                return null;
            }
            calendar.setTime(date);
            return calendar;
        } catch (Throwable unused) {
            return null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:49:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x006a A[Catch: all -> 0x0072, TRY_LEAVE, TryCatch #0 {all -> 0x0072, blocks: (B:38:0x002f, B:52:0x0061, B:53:0x006a), top: B:58:0x002d }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.lang.String c(java.lang.String r10, s44.p1 r11) {
        /*
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r1 = ""
            java.lang.String r2 = "_"
            if (r11 == 0) goto L22
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            int r4 = r11.f351848a
            r3.append(r4)
            r3.append(r2)
            int r4 = r11.f351849b
            r3.append(r4)
            java.lang.String r3 = r3.toString()
            goto L23
        L22:
            r3 = r1
        L23:
            long r4 = nt0.kc.a()
            boolean r6 = android.text.TextUtils.isEmpty(r3)
            java.text.SimpleDateFormat r7 = s44.r1.f351858c
            if (r6 == 0) goto L38
            java.lang.Long r11 = java.lang.Long.valueOf(r4)     // Catch: java.lang.Throwable -> L72
            java.lang.String r1 = r7.format(r11)     // Catch: java.lang.Throwable -> L72
            goto L72
        L38:
            if (r11 == 0) goto L6a
            boolean r6 = r11.f351850c
            if (r6 != 0) goto L3f
            goto L5a
        L3f:
            java.util.Calendar r6 = b(r4)
            if (r6 == 0) goto L5a
            r8 = 11
            int r8 = r6.get(r8)
            r9 = 12
            int r6 = r6.get(r9)
            int r8 = r8 * 60
            int r8 = r8 + r6
            int r11 = r11.f351851d
            if (r8 >= r11) goto L5a
            r11 = 1
            goto L5b
        L5a:
            r11 = 0
        L5b:
            if (r11 == 0) goto L6a
            r8 = 86400000(0x5265c00, double:4.2687272E-316)
            long r4 = r4 - r8
            java.lang.Long r11 = java.lang.Long.valueOf(r4)     // Catch: java.lang.Throwable -> L72
            java.lang.String r1 = r7.format(r11)     // Catch: java.lang.Throwable -> L72
            goto L72
        L6a:
            java.lang.Long r11 = java.lang.Long.valueOf(r4)     // Catch: java.lang.Throwable -> L72
            java.lang.String r1 = r7.format(r11)     // Catch: java.lang.Throwable -> L72
        L72:
            r0.append(r10)
            r0.append(r2)
            r0.append(r3)
            r0.append(r2)
            r0.append(r1)
            java.lang.String r10 = r0.toString()
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: s44.r1.c(java.lang.String, s44.p1):java.lang.String");
    }

    public static q1 d() {
        q1 q1VarA;
        long jCurrentTimeMillis = System.currentTimeMillis();
        String strD = ((com.tencent.mm.plugin.zero.a) ((eo4.e) rg0.j1.s(eo4.e.class))).b().d("StatusFriendsButtonStyleConfig");
        if (TextUtils.isEmpty(strD)) {
            q1VarA = a("");
            m2.j("MicroMsg.TextStatus.TextStatusSwitch", "btnStyle convert xConfig src:%s style:%s", "", Integer.valueOf(q1VarA.f351854a));
        } else {
            q1VarA = a(strD);
            m2.j("MicroMsg.TextStatus.TextStatusSwitch", "btnStyle convert dConfig src:%s style:%s", strD, Integer.valueOf(q1VarA.f351854a));
        }
        m2.j("MicroMsg.TextStatus.TextStatusSwitch", "btnStyle final:%s cost:%s", q1VarA, Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
        return q1VarA;
    }

    public static int e(String str, boolean z16) {
        int i16 = com.tencent.mm.sdk.platformtools.z.f182623h;
        if ((i16 == 788529167 || i16 == 788529166) || vs4.c.a()) {
            return 2;
        }
        int iB = ((com.tencent.mm.plugin.zero.a) ((eo4.e) rg0.j1.s(eo4.e.class))).b().b("StatusUseBypassMsg", 2);
        m2.j("MicroMsg.TextStatus.TextStatusSwitch", "getUseByPassMsgSwitchValue result:%s type:%s isFromPassByMsg:%s defValue:%s", Integer.valueOf(iB), str, Boolean.valueOf(z16), 2);
        return iB;
    }

    public static boolean f() {
        return ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).ya(iw1.d0.clicfg_text_state_entry_and, v55.y.RepairerConfig_TextStatus_EntrySwitch_Int, 1) == 1;
    }

    public static boolean g() {
        if (f()) {
            return ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).ya(iw1.d0.clicfg_text_state_icon_timeline_comments_and_like_and, v55.y.RepairerConfig_TextStatus_SnsCommentAndLikeIcon_Int, 0) == 1;
        }
        return false;
    }

    public static boolean h() {
        return qy1.d.g().c(new RepairerConfigTextStatusSquareV3Switch()) == 1;
    }

    public static boolean i() {
        int i16 = com.tencent.mm.sdk.platformtools.z.f182623h;
        if ((i16 == 788529167 || i16 == 788529166) || vs4.c.a()) {
            return true;
        }
        boolean z16 = ((com.tencent.mm.plugin.zero.a) ((eo4.e) rg0.j1.s(eo4.e.class))).b().c(new RepairerConfigTextStatusComment()) == 1;
        m2.j("MicroMsg.TextStatus.TextStatusSwitch", "isOpenTextStatusComment: result:%s", Boolean.valueOf(z16));
        return z16;
    }

    public static boolean j() {
        return (((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).ya(iw1.d0.clicfg_text_state_square_anim_and, v55.y.RepairerConfig_TextStatus_EntrySwitch_Int, 1) != 1 || oj.X() || oj.Y()) ? false : true;
    }

    public static boolean k() {
        boolean z16 = qy1.d.g().c(new RepairerConfigTextStatusUseSelfIconIdCluster()) == 1;
        m2.j("MicroMsg.TextStatus.TextStatusSwitch", "isUseSelfIconIdCluster: result:%s", Boolean.valueOf(z16));
        return z16;
    }
}
