package cu0;

import bu0.x2;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import gl.d4;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import nt0.n9;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import rg0.j1;
import vj.q6;
import wq4.jw2;
import wq4.mi;

/* loaded from: classes7.dex */
public abstract class r {

    /* renamed from: a */
    public static String f206087a;

    /* renamed from: b */
    public static String f206088b;

    /* renamed from: c */
    public static final AtomicInteger f206089c = new AtomicInteger(0);

    /* renamed from: d */
    public static final Object f206090d = new Object();

    public static boolean a(h hVar, String str, String str2, jw2 jw2Var) throws JSONException {
        boolean z16;
        if (hVar != null && str != null && jw2Var != null && !x8.K0(hVar.field_brandUserName)) {
            try {
                JSONArray jSONArray = new JSONArray(str);
                if (jSONArray.length() != 1 || !x8.K0(str2)) {
                    LinkedList linkedList = new LinkedList();
                    if (!x8.K0(str2)) {
                        mi miVar = new mi();
                        miVar.f404916d = str2;
                        linkedList.add(miVar);
                    }
                    for (int i16 = 0; i16 < jSONArray.length(); i16++) {
                        a0 a0Var = new a0();
                        JSONObject jSONObject = jSONArray.getJSONObject(i16);
                        a0Var.field_userId = jSONObject.getString(d4.COL_ID);
                        a0Var.field_userName = jSONObject.getString("nick_name");
                        a0Var.field_brandUserName = hVar.field_brandUserName;
                        a0Var.field_headImageUrl = jSONObject.getString("head_img_url");
                        a0Var.field_profileUrl = jSONObject.getString("profile_url");
                        a0Var.field_UserVersion = jSONObject.getInt("ver");
                        a0Var.field_addMemberUrl = hVar.field_addMemberUrl;
                        if (!x2.Ba().R0(a0Var)) {
                            x2.Ba().insert(a0Var);
                        }
                        mi miVar2 = new mi();
                        miVar2.f404916d = a0Var.field_userId;
                        linkedList.add(miVar2);
                    }
                    jw2Var.f402721e = linkedList;
                    hVar.field_bizChatLocalId = -1L;
                    return true;
                }
                JSONObject jSONObject2 = jSONArray.getJSONObject(0);
                String string = jSONObject2.getString(d4.COL_ID);
                a0 a0VarX0 = x2.Ba().x0(string);
                if (a0VarX0 == null) {
                    a0VarX0 = new a0();
                    z16 = true;
                } else {
                    z16 = false;
                }
                a0VarX0.field_userId = string;
                a0VarX0.field_userName = jSONObject2.getString("nick_name");
                a0VarX0.field_headImageUrl = jSONObject2.getString("head_img_url");
                a0VarX0.field_profileUrl = jSONObject2.getString("profile_url");
                a0VarX0.field_UserVersion = jSONObject2.getInt("ver");
                String str3 = a0VarX0.field_brandUserName;
                if (str3 == null || str3.length() == 0) {
                    a0VarX0.field_brandUserName = hVar.field_brandUserName;
                    z16 = true;
                }
                String str4 = a0VarX0.field_addMemberUrl;
                if (str4 == null || str4.length() == 0) {
                    a0VarX0.field_addMemberUrl = hVar.field_addMemberUrl;
                    z16 = true;
                }
                if (!x2.Ba().R0(a0VarX0)) {
                    x2.Ba().insert(a0VarX0);
                }
                if (z16) {
                    x2.ma().j(a0VarX0.field_userId, a0VarX0.field_brandUserName);
                }
                h hVar2 = new h();
                hVar2.field_bizChatServId = a0VarX0.field_userId;
                hVar2.field_brandUserName = a0VarX0.field_brandUserName;
                hVar2.field_chatName = a0VarX0.field_userName;
                hVar2.field_chatType = 1;
                h hVarM = m(hVar2);
                if (hVarM == null) {
                    return false;
                }
                hVar.field_bizChatLocalId = hVarM.field_bizChatLocalId;
                hVar.field_chatName = a0VarX0.field_userName;
                return true;
            } catch (JSONException e16) {
                m2.j("MicroMsg.BizChatInfoStorageLogic", "parse memberJson Exception:%s", e16.getMessage());
                m2.n("MicroMsg.BizChatInfoStorageLogic", e16, "", new Object[0]);
            }
        }
        return false;
    }

    public static void b(String str, boolean z16, n9 n9Var) {
        if (x8.K0(str)) {
            return;
        }
        j1.e().j(new o(str, z16, n9Var));
    }

    public static String c(String str) {
        return "2" + x8.i1() + str + q.f206083a.nextInt();
    }

    public static a0 d(String str) {
        if (x8.K0(str)) {
            m2.s("MicroMsg.BizChatInfoStorageLogic", "getBizChatMyUserInfo brandUserName==null", null);
            return null;
        }
        s sVarG0 = x2.ga().G0(str);
        if (sVarG0 == null) {
            m2.s("MicroMsg.BizChatInfoStorageLogic", "getBizChatMyUserInfo bizChatMyUserInfo==null", null);
            return null;
        }
        a0 a0VarX0 = x2.Ba().x0(sVarG0.field_userId);
        if (a0VarX0 == null) {
            m2.s("MicroMsg.BizChatInfoStorageLogic", "getBizChatMyUserInfo bizChatUserInfo==null", null);
        }
        return a0VarX0;
    }

    public static String e(String str) {
        a0 a0VarX0 = x2.Ba().x0(str);
        if (a0VarX0 != null) {
            return a0VarX0.field_headImageUrl;
        }
        return null;
    }

    public static String f(String str) {
        if (str == null) {
            m2.s("MicroMsg.BizChatInfoStorageLogic", "getFormatMsgSource msgSource==null", null);
            return null;
        }
        int iIndexOf = str.indexOf("<enterprise_info>") + 17;
        int iIndexOf2 = str.indexOf("</enterprise_info>");
        if (iIndexOf == -1 || iIndexOf2 == -1 || iIndexOf >= iIndexOf2) {
            m2.s("MicroMsg.BizChatInfoStorageLogic", "getFormatMsgSource error start:%s,end:%s", Integer.valueOf(iIndexOf), Integer.valueOf(iIndexOf2));
            return null;
        }
        String strSubstring = str.substring(iIndexOf, iIndexOf2);
        return str.replace(strSubstring, strSubstring.replace("<", "&lt;").replace(">", "&gt;"));
    }

    public static long g(String str) {
        if (x8.K0(str)) {
            m2.s("MicroMsg.BizChatInfoStorageLogic", "chatId == null", null);
            return -1L;
        }
        h hVarO0 = x2.ya().O0(str);
        if (hVarO0 != null) {
            return hVarO0.field_bizChatLocalId;
        }
        m2.s("MicroMsg.BizChatInfoStorageLogic", "bizChatInfo == null", null);
        return -1L;
    }

    public static int h(long j16) {
        List listF0 = x2.ya().G0(j16).F0();
        if (listF0 != null) {
            return listF0.size();
        }
        m2.s("MicroMsg.BizChatInfoStorageLogic", "getMembersCountByBizChatId list == null", null);
        return 0;
    }

    public static String i() {
        String str;
        synchronized (f206090d) {
            str = f206087a;
        }
        return str;
    }

    public static String j(h hVar) {
        a0 a0VarD;
        String str;
        String str2;
        if (hVar == null) {
            m2.s("MicroMsg.BizChatInfoStorageLogic", "getMsgSource bizChatInfo=%s", null);
            return null;
        }
        if (hVar.field_bizChatServId == null || (a0VarD = d(hVar.field_brandUserName)) == null || (str = a0VarD.field_userId) == null) {
            return null;
        }
        f206088b = str;
        synchronized (f206090d) {
            String str3 = a0VarD.field_userId;
            str2 = String.format("<msgsource><enterprise_info><qy_msg_type>%d</qy_msg_type><bizchat_id>%s</bizchat_id><bizchat_ver>%d</bizchat_ver><user_id>%s</user_id><climsgid>%s</climsgid></enterprise_info></msgsource>", 1, hVar.field_bizChatServId, Integer.valueOf(hVar.field_chatVersion), str3, c(str3));
            f206087a = str2;
        }
        return str2;
    }

    public static String k(String str) {
        if (x8.K0(str)) {
            str = "tempUser";
        }
        return py2.a.b() + rj.k.g(str.getBytes()) + "/user/";
    }

    public static String l(String str) {
        if (str == null) {
            m2.s("MicroMsg.BizChatInfoStorageLogic", "getUserName bizChatId == null", null);
            return null;
        }
        a0 a0VarX0 = x2.Ba().x0(str);
        if (a0VarX0 != null) {
            return a0VarX0.field_userName;
        }
        m2.j("MicroMsg.BizChatInfoStorageLogic", "getUserName userInfo == null", null);
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:52:0x0054  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static cu0.h m(cu0.h r4) {
        /*
            if (r4 == 0) goto L74
            java.lang.String r0 = r4.field_bizChatServId
            if (r0 != 0) goto L7
            goto L74
        L7:
            cu0.m r0 = bu0.x2.ya()
            java.lang.String r1 = r4.field_bizChatServId
            cu0.h r0 = r0.O0(r1)
            r1 = 1
            if (r0 == 0) goto L40
            int r2 = r4.field_chatVersion
            int r3 = r0.field_chatVersion
            if (r2 > r3) goto L22
            java.lang.String r2 = r0.field_brandUserName
            boolean r2 = com.tencent.mm.sdk.platformtools.x8.K0(r2)
            if (r2 == 0) goto L4d
        L22:
            java.lang.String r2 = r4.field_chatName
            boolean r2 = com.tencent.mm.sdk.platformtools.x8.K0(r2)
            if (r2 != 0) goto L2e
            java.lang.String r2 = r4.field_chatName
            r0.field_chatName = r2
        L2e:
            java.lang.String r2 = r4.field_brandUserName
            r0.field_brandUserName = r2
            r0.field_needToUpdate = r1
            int r4 = r4.field_chatType
            r0.field_chatType = r4
            cu0.m r4 = bu0.x2.ya()
            r4.d1(r0)
            goto L4d
        L40:
            r4.field_needToUpdate = r1
            cu0.m r1 = bu0.x2.ya()
            boolean r1 = r1.R0(r4)
            if (r1 == 0) goto L4d
            goto L4e
        L4d:
            r4 = r0
        L4e:
            boolean r0 = r4.I0()
            if (r0 == 0) goto L73
            boolean r0 = r4.G0()
            r1 = 5000(0x1388, float:7.006E-42)
            if (r0 == 0) goto L68
            cu0.y r0 = bu0.x2.ma()
            java.lang.String r2 = r4.field_bizChatServId
            java.lang.String r3 = r4.field_brandUserName
            r0.f(r2, r3, r1)
            goto L73
        L68:
            cu0.y r0 = bu0.x2.ma()
            java.lang.String r2 = r4.field_bizChatServId
            java.lang.String r3 = r4.field_brandUserName
            r0.g(r2, r3, r1)
        L73:
            return r4
        L74:
            r4 = 0
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: cu0.r.m(cu0.h):cu0.h");
    }

    public static boolean n(String str) {
        if (str == null) {
            return false;
        }
        return str.endsWith("@qy_u") || str.endsWith("@qy_g");
    }

    public static boolean o(String str) {
        if (str != null) {
            return str.endsWith("@qy_g");
        }
        m2.j("MicroMsg.BizChatInfoStorageLogic", "isGroupChat chatId == null", null);
        return false;
    }

    public static boolean p(h hVar) {
        if (hVar == null) {
            return false;
        }
        List listF0 = hVar.F0();
        q6 q6Var = (q6) bv4.n0.c(q6.class);
        String str = hVar.field_brandUserName;
        ((nt0.b0) q6Var).getClass();
        String strG0 = x2.Ba().G0(str);
        if (strG0 == null) {
            m2.s("MicroMsg.BaseBizChatInfo", "bizchat myUserId is null", null);
            return false;
        }
        Iterator it = listF0.iterator();
        while (it.hasNext()) {
            if (strG0.equals((String) it.next())) {
                return true;
            }
        }
        m2.s("MicroMsg.BaseBizChatInfo", "bizchat not in chatroom myUserId is %s", strG0);
        m2.s("MicroMsg.BaseBizChatInfo", "bizchat not in chatroom memberlist is %s", Arrays.toString(listF0.toArray()));
        return false;
    }

    public static void q(String str, String str2, String str3) {
        m2.j("MicroMsg.BizChatInfoStorageLogic", "qy_chat_update %s, %s, %s", str, str2, str3);
        j1.e().j(new p(str2, str3, str));
    }

    public static void r(h hVar) {
        if (hVar == null) {
            m2.s("MicroMsg.BizChatInfoStorageLogic", "bizChatInfo is null", null);
            return;
        }
        g gVarFa = x2.Fa();
        boolean zR1 = gVarFa.r1(gVarFa.R0(hVar.field_bizChatLocalId));
        boolean zY0 = hVar.y0(16);
        if (zY0 && !zR1) {
            x2.Fa().v1(hVar.field_bizChatLocalId);
        } else {
            if (zY0 || !zR1) {
                return;
            }
            x2.Fa().G1(hVar.field_bizChatLocalId);
        }
    }
}
