package cu1;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.database.Cursor;
import android.text.TextUtils;
import bq.z;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.api.IEmojiInfo;
import com.tencent.mm.autogen.events.AppEmojiMsgProgressEvent;
import com.tencent.mm.autogen.events.EmojiUpdatePanelEvent;
import com.tencent.mm.autogen.events.SendAppMsgEvent;
import com.tencent.mm.feature.emoji.api.p6;
import com.tencent.mm.feature.emoji.b0;
import com.tencent.mm.feature.emoji.t3;
import com.tencent.mm.opensdk.modelmsg.WXEmojiObject;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import com.tencent.mm.plugin.emoji.model.EmojiLogic;
import com.tencent.mm.plugin.emoji.ui.EmojiAddCustomDialogUI;
import com.tencent.mm.plugin.gif.MMWXGFJNI;
import com.tencent.mm.sdk.platformtools.c4;
import com.tencent.mm.sdk.platformtools.da;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.w9;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.sdk.platformtools.y1;
import com.tencent.mm.storage.d3;
import com.tencent.mm.storage.d4;
import com.tencent.mm.storage.emotion.EmojiIPSetInfo;
import com.tencent.mm.storage.emotion.EmojiInfo;
import com.tencent.mm.storage.g4;
import com.tencent.mm.storage.i8;
import com.tencent.mm.storage.k4;
import com.tencent.mm.storage.r4;
import com.tencent.mm.storage.y2;
import com.tencent.mm.ui.tools.q3;
import com.tencent.mm.vfs.w6;
import dl.a0;
import dl.jt;
import ht4.e0;
import ht4.o0;
import iw1.d0;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kq.x;
import nt0.g9;
import org.json.JSONArray;
import qt1.s;
import rg0.j1;
import rn0.q;
import uu4.f0;
import vj.u;
import wq4.hu5;
import wq4.iu5;

/* loaded from: classes10.dex */
public class h implements uo4.a {
    public static void G(long j16, q qVar) {
        ((b0) n0.c(b0.class)).getClass();
        EmojiInfo emojiInfoX1 = r4.f().c().X1(qVar.f347463p);
        if (emojiInfoX1 == null) {
            String str = qVar.f347463p;
            if (x8.K0(str)) {
                m2.e("MicroMsg.emoji.EmojiMgrImpl", "md5 is null.", null);
                return;
            }
            EmojiInfo emojiInfo = new EmojiInfo();
            emojiInfo.field_md5 = str;
            emojiInfo.field_app_id = qVar.f347415d;
            emojiInfo.field_catalog = 65;
            emojiInfo.field_size = (int) qVar.f347447l;
            emojiInfo.field_temp = 1;
            emojiInfo.field_state = 8;
            ((b0) n0.c(b0.class)).getClass();
            r4.f().c().insert(emojiInfo);
            emojiInfoX1 = emojiInfo;
        }
        U(emojiInfoX1.field_md5, 0, 0);
        up.h.f374649a.f(emojiInfoX1, true, new g(emojiInfoX1.field_md5));
    }

    public static void U(String str, int i16, int i17) {
        AppEmojiMsgProgressEvent appEmojiMsgProgressEvent = new AppEmojiMsgProgressEvent();
        a0 a0Var = appEmojiMsgProgressEvent.f51333g;
        a0Var.f212265a = str;
        a0Var.f212267c = i17;
        a0Var.f212266b = i16;
        appEmojiMsgProgressEvent.e();
    }

    public static void Y(Context context, String str, String str2, String str3, long j16, String str4, String str5, String str6) {
        if (str.equals("-1")) {
            m2.e("MicroMsg.emoji.EmojiMgrImpl", "showEmoji fail cause md5 is no valid", null);
            return;
        }
        ((b0) n0.c(b0.class)).getClass();
        EmojiInfo emojiInfoX1 = r4.f().c().X1(str);
        if (emojiInfoX1 == null) {
            m2.e("MicroMsg.emoji.EmojiMgrImpl", "showEmoji fail cause md5 is no valid", null);
            return;
        }
        u uVar = new u(str, emojiInfoX1);
        if (str2 != null) {
            uVar.f383005f = str2;
        } else {
            String str7 = emojiInfoX1.field_app_id;
            if (str7 == null) {
                str7 = "";
            }
            uVar.f383005f = str7;
        }
        if (str3 == null) {
            str3 = "";
        }
        uVar.f383006g = str3;
        uVar.f383008i = x8.r1(Long.valueOf(j16));
        uVar.f383009j = str5 == null ? "" : str5;
        if (str4 == null) {
            str4 = "";
        }
        if (d3.E4(str4)) {
            str4 = g9.s(str5);
            if (str6 == null) {
                str6 = "";
            }
            uVar.f383011l = str6;
        }
        uVar.f383007h = str4 != null ? str4 : "";
        p6 p6Var = (p6) n0.c(p6.class);
        if (p6Var == null) {
            m2.e("MicroMsg.emoji.EmojiMgrImpl", "emoticon liteapp service not found", null);
        } else {
            ((t3) p6Var).aa(context, uVar);
        }
    }

    @Override // uo4.b
    public String A() {
        j.e().getClass();
        String strD = ((com.tencent.mm.plugin.zero.a) ((eo4.e) j1.s(eo4.e.class))).b().d("EmotionPanelConfigName");
        return x8.K0(strD) ? (String) j1.u().d().m(y2.USERINFO_EMOJI_NEW_PANEL_NAME_STRING, "emojipanel-config.xml") : strD;
    }

    public ArrayList B(String str) {
        d4 d4VarFa = ((b0) n0.c(b0.class)).fa();
        if (!d4VarFa.f183317a) {
            d4VarFa.g();
        }
        System.currentTimeMillis();
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        if (!d4VarFa.f183317a) {
            d4VarFa.g();
        }
        if (q3.f(str) > 32) {
            m2.j("MicroMsg.emoji.EmojiDescNewMgr", "input text over checkout limit.", null);
        } else if (!x8.K0(str) && d4VarFa.f183322f != null) {
            String strI = d4VarFa.i(str);
            HashMap map = d4VarFa.f183321e;
            if (map.containsKey(strI)) {
                List list = (List) d4VarFa.f183320d.get((String) map.get(strI));
                if (list != null) {
                    arrayList3.addAll(list);
                }
            } else {
                arrayList3.add(strI);
            }
        }
        Iterator it = arrayList3.iterator();
        while (it.hasNext()) {
            ArrayList arrayList4 = (ArrayList) d4VarFa.f183322f.get((String) it.next());
            if (arrayList4 != null && !arrayList4.isEmpty()) {
                arrayList.addAll(arrayList4);
            }
        }
        String strI2 = d4VarFa.i(str);
        if (d4VarFa.f(strI2)) {
            synchronized (d4VarFa) {
                for (Map.Entry entry : d4VarFa.f183323g.entrySet()) {
                    if (((String) entry.getKey()).contains(strI2)) {
                        arrayList.addAll((Collection) entry.getValue());
                    }
                }
            }
        }
        m2.j("MicroMsg.emoji.EmojiDescNewMgr", "changeText: %s, %s", Integer.valueOf(arrayList3.size()), Integer.valueOf(arrayList.size()));
        if (!arrayList.isEmpty()) {
            try {
                Collections.sort(arrayList, d4VarFa.f183325i);
            } catch (IllegalArgumentException e16) {
                m2.n("MicroMsg.emoji.EmojiDescNewMgr", e16, "failed to sort emojis", new Object[0]);
            }
            for (int i16 = 0; i16 < arrayList.size(); i16++) {
                arrayList2.add(((g4) arrayList.get(i16)).f183405a);
            }
        }
        System.currentTimeMillis();
        return arrayList2;
    }

    /* JADX WARN: Removed duplicated region for block: B:249:0x01d0 A[PHI: r9
  0x01d0: PHI (r9v8 android.database.Cursor) = (r9v7 android.database.Cursor), (r9v13 android.database.Cursor) binds: [B:248:0x01ce, B:241:0x01ac] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:252:0x01d9  */
    /* JADX WARN: Removed duplicated region for block: B:272:0x0243 A[PHI: r8
  0x0243: PHI (r8v12 android.database.Cursor) = (r8v11 android.database.Cursor), (r8v13 android.database.Cursor) binds: [B:271:0x0241, B:264:0x0236] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:277:0x0251  */
    /* JADX WARN: Removed duplicated region for block: B:296:0x02ea  */
    /* JADX WARN: Removed duplicated region for block: B:386:0x0211 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:400:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void C(java.lang.String r26) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 1940
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: cu1.h.C(java.lang.String):void");
    }

    public EmojiInfo D(String str, String str2, int i16, int i17, int i18, String str3, String str4, String str5, String str6) {
        ((b0) n0.c(b0.class)).getClass();
        return r4.f().c().g1(str, str2, i16, i17, i18, str3, str4, str5, str6, 1);
    }

    public byte[] E(EmojiInfo emojiInfo) {
        EmojiInfo emojiInfoN;
        int i16;
        if (emojiInfo != null && (emojiInfoN = N(emojiInfo.field_md5)) != null && (i16 = emojiInfoN.field_reserved4) != emojiInfo.field_reserved4) {
            emojiInfo.field_reserved4 = i16;
        }
        byte[] bArrC = rp.a.f().c(emojiInfo);
        if (!y1.h(bArrC)) {
            return bArrC;
        }
        byte[] bArrNativeWxamToGif = MMWXGFJNI.nativeWxamToGif(bArrC);
        if (x8.M0(bArrNativeWxamToGif)) {
            m2.s("MicroMsg.emoji.EmojiMgrImpl", "decodeAsGif: wxam to gif error", null);
        } else {
            m2.j("MicroMsg.emoji.EmojiMgrImpl", "decodeAsGif: %s, %s", Integer.valueOf(bArrC.length), Integer.valueOf(bArrNativeWxamToGif.length));
        }
        return bArrNativeWxamToGif;
    }

    public void F(String str) {
        if (x8.K0(str)) {
            return;
        }
        m2.j("MicroMsg.emoji.EmojiMgrImpl", "deleteCaptureEmoji md: " + str, null);
        ((b0) n0.c(b0.class)).getClass();
        r4.f().c().r1(str);
        ((b0) n0.c(b0.class)).getClass();
        r4.f().c().doNotify("delete_emoji_info_notify");
    }

    public boolean H(EmojiInfo emojiInfo) {
        if (vs4.c.a()) {
            return true;
        }
        return (((com.tencent.mm.plugin.zero.a) ((eo4.e) j1.s(eo4.e.class))).b().b("ShowEmoticonCameraEntrance", 3) & 2) > 0;
    }

    public String I(Context context, String str) throws Throwable {
        int iL;
        int i16 = EmojiLogic.f92145a;
        if (x8.K0(str) || (iL = (int) w6.l(str)) <= 0) {
            return null;
        }
        byte[] bArrO = w6.O(str, 0, iL);
        String strG = rj.k.g(bArrO);
        if (strG == null && bArrO == null) {
            return strG;
        }
        w6.T(ru1.m.g() + strG, bArrO, 0, bArrO.length);
        if (y1.d(bArrO)) {
            uu4.l lVarC = ((gz.g) ((s) n0.c(s.class))).da().c();
            e0 e0Var = EmojiInfo.f183366z2;
            lVarC.e1(strG, "", 65, 2, bArrO.length, null, "", "");
            return strG;
        }
        uu4.l lVarC2 = ((gz.g) ((s) n0.c(s.class))).da().c();
        e0 e0Var2 = EmojiInfo.f183366z2;
        lVarC2.e1(strG, "", 65, 1, bArrO.length, null, "", "");
        return strG;
    }

    public String J(Context context, WXMediaMessage wXMediaMessage, String str) throws Throwable {
        int iL;
        int i16 = EmojiLogic.f92145a;
        if (wXMediaMessage.getType() != 8) {
            return null;
        }
        WXEmojiObject wXEmojiObject = (WXEmojiObject) wXMediaMessage.mediaObject;
        if (!x8.M0(wXEmojiObject.emojiData)) {
            byte[] bArr = wXEmojiObject.emojiData;
            int length = bArr.length;
            String strG = rj.k.g(bArr);
            EmojiLogic.s(context, wXMediaMessage.thumbData, strG, wXEmojiObject.emojiData, str);
            return strG;
        }
        if (x8.K0(wXEmojiObject.emojiPath) || (iL = (int) w6.l(wXEmojiObject.emojiPath)) <= 0) {
            return null;
        }
        byte[] bArrO = w6.O(wXEmojiObject.emojiPath, 0, iL);
        String strG2 = rj.k.g(bArrO);
        EmojiLogic.s(context, wXMediaMessage.thumbData, strG2, bArrO, str);
        return strG2;
    }

    public mv0.g K() {
        return j.e().d();
    }

    public int L(EmojiInfo emojiInfo, boolean z16) {
        String str;
        return z16 || (emojiInfo != null && (str = emojiInfo.field_activityid) != null && str.startsWith("Selfie:")) ? ho.c.a() : ho.c.b();
    }

    public EmojiInfo M(i8 i8Var) {
        ((b0) n0.c(b0.class)).getClass();
        return r4.f().c().X1(i8Var.I0());
    }

    public EmojiInfo N(String str) {
        ((b0) n0.c(b0.class)).getClass();
        return r4.f().c().X1(str);
    }

    public List O(String str) {
        if (!j1.u().l()) {
            return new ArrayList();
        }
        ((b0) n0.c(b0.class)).getClass();
        return (ArrayList) r4.f().c().v2(str);
    }

    public k4 P(String str, String str2) {
        Map mapC = da.c(str, "msg", null);
        if (mapC == null) {
            m2.s("MicroMsg.emoji.EmojiMgrImpl", "get from xml, but attrs is null", null);
            return null;
        }
        k4 k4VarA = k4.a(mapC, str2, str, "");
        if (k4VarA != null) {
            return k4VarA;
        }
        m2.s("MicroMsg.emoji.EmojiMgrImpl", "parserEmojiXml error " + str, null);
        return null;
    }

    public String Q(String str) {
        int i16 = EmojiLogic.f92145a;
        if (!TextUtils.isEmpty(str)) {
            if (str.startsWith("http://" + w9.a(R.string.fyt) + "/emoticonstore/")) {
                return str.substring(str.lastIndexOf("/") + 1);
            }
        }
        return "";
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0068 A[PHI: r0
  0x0068: PHI (r0v12 android.database.Cursor) = (r0v11 android.database.Cursor), (r0v13 android.database.Cursor) binds: [B:65:0x0066, B:58:0x0053] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0071  */
    /* JADX WARN: Type inference failed for: r11v0 */
    /* JADX WARN: Type inference failed for: r11v1, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r11v2 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.util.ArrayList R() throws java.lang.Throwable {
        /*
            r12 = this;
            java.lang.Class<com.tencent.mm.feature.emoji.b0> r0 = com.tencent.mm.feature.emoji.b0.class
            bv4.m r0 = bv4.n0.c(r0)
            com.tencent.mm.feature.emoji.b0 r0 = (com.tencent.mm.feature.emoji.b0) r0
            r0.getClass()
            com.tencent.mm.storage.r4 r0 = com.tencent.mm.storage.r4.f()
            boolean[] r1 = r0.f183736a
            monitor-enter(r1)
            uu4.b0 r0 = r0.f183746k     // Catch: java.lang.Throwable -> L75
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L75
            r0.getClass()
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            java.lang.String r5 = "flag=?"
            java.lang.String r2 = "0"
            java.lang.String[] r6 = new java.lang.String[]{r2}
            r11 = 0
            ht4.i0 r2 = r0.f376115d     // Catch: java.lang.Throwable -> L56 java.lang.Exception -> L58
            java.lang.String r3 = "SmileyInfo"
            java.lang.String[] r4 = uu4.b0.f376114f     // Catch: java.lang.Throwable -> L56 java.lang.Exception -> L58
            r7 = 0
            r8 = 0
            r9 = 0
            r10 = 2
            android.database.Cursor r0 = r2.k(r3, r4, r5, r6, r7, r8, r9, r10)     // Catch: java.lang.Throwable -> L56 java.lang.Exception -> L58
            if (r0 == 0) goto L53
            boolean r2 = r0.moveToFirst()     // Catch: java.lang.Exception -> L51 java.lang.Throwable -> L6c
            if (r2 == 0) goto L53
        L3c:
            com.tencent.mm.storage.emotion.SmileyInfo r2 = new com.tencent.mm.storage.emotion.SmileyInfo     // Catch: java.lang.Exception -> L51 java.lang.Throwable -> L6c
            r2.<init>()     // Catch: java.lang.Exception -> L51 java.lang.Throwable -> L6c
            r2.convertFrom(r0)     // Catch: java.lang.Exception -> L51 java.lang.Throwable -> L6c
            r3 = -1
            r2.field_position = r3     // Catch: java.lang.Exception -> L51 java.lang.Throwable -> L6c
            r1.add(r2)     // Catch: java.lang.Exception -> L51 java.lang.Throwable -> L6c
            boolean r2 = r0.moveToNext()     // Catch: java.lang.Exception -> L51 java.lang.Throwable -> L6c
            if (r2 != 0) goto L3c
            goto L53
        L51:
            r2 = move-exception
            goto L5b
        L53:
            if (r0 == 0) goto L6b
            goto L68
        L56:
            r0 = move-exception
            goto L6f
        L58:
            r0 = move-exception
            r2 = r0
            r0 = r11
        L5b:
            java.lang.String r3 = "MicroMsg.emoji.NewSmileyInfoStorage"
            boolean r4 = com.tencent.mm.sdk.platformtools.x8.f182599a     // Catch: java.lang.Throwable -> L6c
            java.lang.String r2 = com.tencent.mm.sdk.platformtools.c4.c(r2)     // Catch: java.lang.Throwable -> L6c
            com.tencent.mm.sdk.platformtools.m2.e(r3, r2, r11)     // Catch: java.lang.Throwable -> L6c
            if (r0 == 0) goto L6b
        L68:
            r0.close()
        L6b:
            return r1
        L6c:
            r1 = move-exception
            r11 = r0
            r0 = r1
        L6f:
            if (r11 == 0) goto L74
            r11.close()
        L74:
            throw r0
        L75:
            r0 = move-exception
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L75
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: cu1.h.R():java.util.ArrayList");
    }

    public String S() {
        return "https://" + w9.a(R.string.fyn) + "/cgi-bin/readtemplate?t=page/common_page__upgrade&text=text000&btn_text=btn_text_0&title=title_0";
    }

    public boolean T(String str) {
        if (str != null && str.equals("capture")) {
            return true;
        }
        ((b0) n0.c(b0.class)).getClass();
        return r4.f().b().O0(str);
    }

    public boolean V(Context context, IEmojiInfo iEmojiInfo, int i16, String str) {
        return W(context, iEmojiInfo, i16, str, -1, true, false, false, null, null, null, false);
    }

    public boolean W(Context context, IEmojiInfo iEmojiInfo, int i16, String str, int i17, boolean z16, boolean z17, boolean z18, String str2, ArrayList arrayList, String str3, boolean z19) {
        if (context == null) {
            m2.e("MicroMsg.emoji.EmojiMgrImpl", "[cpan] save emoji failed. context is null", null);
            return false;
        }
        if (iEmojiInfo == null) {
            m2.e("MicroMsg.emoji.EmojiMgrImpl", "[cpan] save emoji failed. emoji is null", null);
            return false;
        }
        Intent intent = new Intent();
        intent.setClass(context, EmojiAddCustomDialogUI.class);
        intent.putExtra("extra_id", iEmojiInfo.getMd5());
        intent.putExtra("extra_scence", i16);
        intent.putExtra("extra_move_to_top", z16);
        intent.putExtra("extra_username", str);
        intent.putExtra("extra_current", z17);
        intent.putExtra("key_is_selfie", z18);
        intent.putExtra("key_attached_text", str2);
        intent.putExtra("key_attached_emoji_md5", arrayList);
        intent.putExtra("key_imitate_md5", str3);
        intent.putExtra("hide_added_toast", z19);
        intent.addFlags(65536);
        if (i17 <= 0 || !(context instanceof Activity)) {
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(intent);
            Collections.reverse(arrayList2);
            ie0.a.d(context, arrayList2.toArray(), "com/tencent/mm/plugin/emoji/mgr/EmojiMgrImpl", "saveCustomEmoji", "(Landroid/content/Context;Lcom/tencent/mm/api/IEmojiInfo;ILjava/lang/String;IZZZLjava/lang/String;Ljava/util/ArrayList;Ljava/lang/String;Z)Z", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            context.startActivity((Intent) arrayList2.get(0));
            ie0.a.f(context, "com/tencent/mm/plugin/emoji/mgr/EmojiMgrImpl", "saveCustomEmoji", "(Landroid/content/Context;Lcom/tencent/mm/api/IEmojiInfo;ILjava/lang/String;IZZZLjava/lang/String;Ljava/util/ArrayList;Ljava/lang/String;Z)Z", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            return true;
        }
        Activity activity = (Activity) context;
        ArrayList arrayList3 = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList3.add(Integer.valueOf(i17));
        arrayList3.add(intent);
        Collections.reverse(arrayList3);
        ie0.a.k(activity, arrayList3.toArray(), "com/tencent/mm/plugin/emoji/mgr/EmojiMgrImpl", "saveCustomEmoji", "(Landroid/content/Context;Lcom/tencent/mm/api/IEmojiInfo;ILjava/lang/String;IZZZLjava/lang/String;Ljava/util/ArrayList;Ljava/lang/String;Z)Z", "android/app/Activity", "startActivityForResult", "(Landroid/content/Intent;I)V");
        return true;
    }

    public boolean X(Context context, String str, String str2, long j16) throws IOException {
        Cursor cursorD2 = null;
        if (context == null) {
            m2.s("MicroMsg.emoji.EmojiMgrImpl", "sendEmoji: context is null", null);
            return false;
        }
        if (x8.K0(str) || x8.K0(str2)) {
            m2.s("MicroMsg.emoji.EmojiMgrImpl", "sendEmoji: userName or imgPath is null", null);
            return false;
        }
        ((b0) n0.c(b0.class)).getClass();
        EmojiInfo emojiInfoX1 = r4.f().c().X1(str2);
        if (emojiInfoX1 == null) {
            m2.s("MicroMsg.emoji.EmojiMgrImpl", "sendEmoji: emoji not found, imgPath %s", str2);
            return false;
        }
        int i16 = emojiInfoX1.field_type;
        if (i16 == 10 || i16 == 11) {
            WXMediaMessage wXMediaMessage = new WXMediaMessage();
            String strX0 = emojiInfoX1.X0();
            if (w6.k(emojiInfoX1.i0())) {
                wXMediaMessage.thumbData = w6.O(emojiInfoX1.i0(), 0, -1);
            } else {
                wXMediaMessage.setThumbImage(emojiInfoX1.c0(context));
            }
            wXMediaMessage.mediaObject = new WXEmojiObject(strX0);
            SendAppMsgEvent sendAppMsgEvent = new SendAppMsgEvent();
            jt jtVar = sendAppMsgEvent.f52091g;
            jtVar.f213309a = wXMediaMessage;
            jtVar.f213310b = emojiInfoX1.field_app_id;
            jtVar.f213311c = null;
            jtVar.f213312d = str;
            jtVar.f213313e = 0;
            jtVar.f213316h = emojiInfoX1.getMd5();
            sendAppMsgEvent.e();
        } else {
            if (i16 == 1) {
                if (EmojiInfo.F0(emojiInfoX1.field_catalog)) {
                    ((b0) n0.c(b0.class)).getClass();
                    cursorD2 = r4.f().c().D2(emojiInfoX1.field_catalog);
                } else if (emojiInfoX1.field_catalog == 17 && emojiInfoX1.j().length() > 0 && EmojiInfo.F0(x8.O(emojiInfoX1.j(), 0))) {
                    ((b0) n0.c(b0.class)).getClass();
                    cursorD2 = r4.f().c().D2(x8.O(emojiInfoX1.j(), 0));
                }
                if (cursorD2 != null) {
                    int iQ = x8.Q(cursorD2.getCount() - 1, 0);
                    emojiInfoX1 = new EmojiInfo();
                    cursorD2.moveToPosition(iQ);
                    emojiInfoX1.convertFrom(cursorD2);
                    cursorD2.close();
                }
            }
            EmojiInfo emojiInfo = emojiInfoX1;
            if (d3.F3(str)) {
                ((gz.d) n0.c(gz.d.class)).da(str, emojiInfo, null, j16);
            } else {
                ((b0) n0.c(b0.class)).Pa(str, emojiInfo, null, j16, null);
            }
        }
        return true;
    }

    public void Z(String str, EmojiInfo emojiInfo, i8 i8Var, wn4.b bVar) {
        if (emojiInfo == null && i8Var == null) {
            return;
        }
        if (emojiInfo == null) {
            ((b0) n0.c(b0.class)).getClass();
            emojiInfo = r4.f().c().X1(i8Var.I0());
        }
        EmojiInfo emojiInfo2 = emojiInfo;
        if (d3.F3(str)) {
            ((gz.d) n0.c(gz.d.class)).da(str, emojiInfo2, i8Var, -1L);
        } else {
            ((b0) n0.c(b0.class)).Pa(str, emojiInfo2, i8Var, -1L, bVar);
        }
    }

    @Override // uo4.b
    public void a() {
        f0 f0Var;
        ((b0) n0.c(b0.class)).getClass();
        r4 r4VarF = r4.f();
        synchronized (r4VarF.f183736a) {
            f0Var = r4VarF.f183749n;
        }
        List listE0 = f0Var.e0();
        JSONArray jSONArray = new JSONArray();
        Iterator it = ((ArrayList) listE0).iterator();
        while (it.hasNext()) {
            uu4.e0 e0Var = (uu4.e0) it.next();
            if (e0Var.a() != null) {
                jSONArray.put(e0Var.a());
                if (jSONArray.length() >= 9) {
                    break;
                }
            }
        }
        j1.u().d().x(y2.USERINFO_RECENT_SMILEY_STRING, jSONArray.toString());
    }

    @Override // uo4.b
    public void b(String str) {
        EmojiInfo emojiInfoN = N(str);
        if (emojiInfoN != null) {
            x.f293541a.a(emojiInfoN);
        } else {
            m2.s("MicroMsg.emoji.EmojiMgrImpl", "addCaptureEmojiUploadTask: emojiInfo null by md5 %s", str);
        }
    }

    @Override // uo4.b
    public EmojiInfo c(EmojiInfo emojiInfo) {
        if (ru1.m.l(emojiInfo)) {
            ((b0) n0.c(b0.class)).getClass();
            Cursor cursorD2 = r4.f().c().D2(x8.O(emojiInfo.j(), 0));
            if (cursorD2 != null && cursorD2.getCount() > 1) {
                int iQ = x8.Q(cursorD2.getCount() - 1, 0);
                EmojiInfo emojiInfo2 = new EmojiInfo();
                cursorD2.moveToPosition(iQ);
                emojiInfo2.convertFrom(cursorD2);
                emojiInfo = emojiInfo2;
            }
            if (cursorD2 != null) {
                cursorD2.close();
            }
        }
        return emojiInfo;
    }

    @Override // uo4.b
    public void d(o0 o0Var) {
        if (((vg0.c) j1.p().a()).a()) {
            ((b0) n0.c(b0.class)).getClass();
            r4.f().b().add(o0Var);
        }
    }

    @Override // uo4.b
    public boolean e() {
        return z.b();
    }

    @Override // uo4.b
    public void f(String str) {
        f0 f0Var;
        uu4.e0 e0Var;
        ((b0) n0.c(b0.class)).getClass();
        r4 r4VarF = r4.f();
        synchronized (r4VarF.f183736a) {
            f0Var = r4VarF.f183749n;
        }
        f0Var.getClass();
        if (x8.K0(str)) {
            return;
        }
        synchronized (f0Var.f376125d) {
            int i16 = 0;
            while (true) {
                if (i16 >= f0Var.f376125d.size()) {
                    e0Var = null;
                    i16 = -1;
                    break;
                } else {
                    if (x8.D0(((uu4.e0) f0Var.f376125d.get(i16)).f376122a, str)) {
                        e0Var = (uu4.e0) f0Var.f376125d.get(i16);
                        break;
                    }
                    i16++;
                }
            }
            if (e0Var == null) {
                e0Var = new uu4.e0();
                e0Var.f376122a = str;
            } else {
                f0Var.f376125d.remove(i16);
            }
            e0Var.f376123b++;
            e0Var.f376124c = System.currentTimeMillis();
            f0Var.f376125d.add(0, e0Var);
            if (f0Var.f376125d.size() > 9) {
                f0Var.f376125d.remove(r9.size() - 1);
            }
        }
        f0Var.doNotify("event_update_recent", 0, Integer.valueOf(f0Var.f376125d.size()));
    }

    @Override // uo4.b
    public void g(o0 o0Var) {
        ((b0) n0.c(b0.class)).getClass();
        r4.f().c().remove(o0Var);
    }

    @Override // uo4.b
    public boolean h() {
        return z.c();
    }

    @Override // uo4.b
    public void i(EmojiInfo emojiInfo) {
        emojiInfo.field_groupId = "capture";
        ArrayList arrayList = new ArrayList();
        arrayList.add(emojiInfo.getMd5());
        ((gz.g) ((s) n0.c(s.class))).da().c().m3(1, arrayList);
        ((gz.g) ((s) n0.c(s.class))).da().c().F3(emojiInfo);
        EmojiUpdatePanelEvent emojiUpdatePanelEvent = new EmojiUpdatePanelEvent();
        emojiUpdatePanelEvent.f51452g.f214072a = 2;
        emojiUpdatePanelEvent.e();
        if (emojiUpdatePanelEvent.f51453h.f214143a) {
            return;
        }
        hu5 hu5VarG0 = ((gz.g) ((s) n0.c(s.class))).da().e().G0();
        if (hu5VarG0 != null) {
            Iterator it = hu5VarG0.f401075d.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                iu5 iu5Var = (iu5) it.next();
                if (iu5Var.f401884d.equals("capture")) {
                    iu5Var.f401885e = 0;
                    break;
                }
            }
        }
        ((gz.g) ((s) n0.c(s.class))).da().e().R0(hu5VarG0);
        hs4.c.f264708b.a(-29414086, "capture");
    }

    @Override // uo4.b
    public List j() {
        f0 f0Var;
        ((b0) n0.c(b0.class)).getClass();
        r4 r4VarF = r4.f();
        synchronized (r4VarF.f183736a) {
            f0Var = r4VarF.f183749n;
        }
        return f0Var.e0();
    }

    @Override // uo4.b
    public EmojiIPSetInfo k(String str) {
        return r4.f().f183752q.x0(str);
    }

    @Override // uo4.b
    public Object l(y2 y2Var, Object obj) {
        return j1.u().d().m(y2Var, obj);
    }

    @Override // uo4.b
    public void m(EmojiInfo emojiInfo) {
        ((b0) n0.c(b0.class)).getClass();
        r4.f().c().F3(emojiInfo);
    }

    @Override // uo4.b
    public boolean n(String str) {
        try {
            int[] iArr = new com.tencent.mm.plugin.gif.o(str).f133713a;
            int iL = (int) w6.l(str);
            if ((iL == 0 || iL <= ho.c.a()) && iArr[0] <= ho.c.c()) {
                return iArr[1] <= ho.c.c();
            }
            return false;
        } catch (Exception e16) {
            boolean z16 = x8.f182599a;
            m2.e("MicroMsg.emoji.EmojiMgrImpl", c4.c(e16), null);
            return false;
        }
    }

    @Override // uo4.b
    public EmojiInfo o(String str, int i16, int i17, int i18) {
        return D(str, "", i16, i17, i18, null, null, null, "");
    }

    @Override // uo4.b
    public void onDestroy() {
    }

    @Override // uo4.b
    public boolean p() {
        if (vs4.c.a()) {
            return true;
        }
        return (((com.tencent.mm.plugin.zero.a) ((eo4.e) j1.s(eo4.e.class))).b().b("ShowEmoticonCameraEntrance", 3) & 1) > 0;
    }

    @Override // uo4.b
    public void q(o0 o0Var) {
        ((b0) n0.c(b0.class)).getClass();
        r4.f().c().add(o0Var);
    }

    @Override // uo4.b
    public boolean r(Context context, EmojiInfo emojiInfo, int i16, int i17, boolean z16, boolean z17, String str, ArrayList arrayList, String str2) {
        return W(context, emojiInfo, i16, null, i17, z16, true, z17, str, arrayList, str2, false);
    }

    @Override // uo4.b
    public boolean s(String str) {
        try {
            int[] iArr = new com.tencent.mm.plugin.gif.o(str).f133713a;
            int iL = (int) w6.l(str);
            if ((iL == 0 || iL <= ho.c.e()) && iArr[0] <= ho.c.c()) {
                return iArr[1] <= ho.c.c();
            }
            return false;
        } catch (Throwable th6) {
            boolean z16 = x8.f182599a;
            m2.e("MicroMsg.emoji.EmojiMgrImpl", c4.c(th6), null);
            return false;
        }
    }

    @Override // uo4.b
    public void t(y2 y2Var, Object obj) {
        j1.u().d().x(y2Var, obj);
    }

    @Override // uo4.b
    public String u(String str) {
        return ((b0) n0.c(b0.class)).fa().c(str);
    }

    @Override // uo4.b
    public String v() {
        return j1.u().e();
    }

    @Override // uo4.b
    public boolean w() {
        boolean z16 = !j1.u().d().o(y2.USERINFO_EMOJI_CAPTURE_TAB_RED_DOT_BOOLEAN, true);
        ((oy1.e) ((iw1.e0) n0.c(iw1.e0.class))).sa(d0.clicfg_emoji_spring_festival, 0);
        ((com.tencent.mm.plugin.zero.a) ((eo4.e) j1.s(eo4.e.class))).b().b("EmotionSpringFestivalPendantSwitch", 0);
        return z16;
    }

    @Override // uo4.b
    public void x(o0 o0Var) {
        ((b0) n0.c(b0.class)).getClass();
        r4.f().b().remove(o0Var);
    }

    @Override // uo4.b
    public EmojiInfo y(String str) {
        return N(str);
    }

    @Override // uo4.b
    public byte[] z(EmojiInfo emojiInfo) {
        EmojiInfo emojiInfoN;
        int i16;
        if (emojiInfo != null && (emojiInfoN = N(emojiInfo.field_md5)) != null && (i16 = emojiInfoN.field_reserved4) != emojiInfo.field_reserved4) {
            emojiInfo.field_reserved4 = i16;
        }
        return rp.a.f().c(emojiInfo);
    }
}
