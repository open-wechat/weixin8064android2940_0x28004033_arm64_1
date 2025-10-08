package ru1;

import bq.t;
import bq.v;
import com.tencent.mm.api.IEmojiInfo;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.sdk.platformtools.y1;
import com.tencent.mm.smiley.d1;
import com.tencent.mm.smiley.g1;
import com.tencent.mm.smiley.s1;
import com.tencent.mm.storage.emotion.EmojiInfo;
import com.tencent.mm.storage.k4;
import com.tencent.mm.storage.r4;
import com.tencent.mm.vfs.w6;
import ht4.e0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import lq.s;
import rg0.j1;
import wq4.af0;

/* loaded from: classes10.dex */
public abstract class m {

    /* renamed from: a */
    public static final ArrayList f349665a;

    /* renamed from: b */
    public static boolean f349666b;

    static {
        ArrayList arrayList = new ArrayList();
        f349665a = arrayList;
        f349666b = false;
        arrayList.add("9bd1281af3a31710a45b84d736363691");
        arrayList.add("08f223fa83f1ca34e143d1e580252c7c");
    }

    public static void a(af0 af0Var, EmojiInfo emojiInfo) {
        if (x8.K0(emojiInfo.field_md5) || emojiInfo.field_md5.equals(af0Var.f394713d)) {
            emojiInfo.field_md5 = c(af0Var.f394713d, emojiInfo.field_md5);
            emojiInfo.field_cdnUrl = c(af0Var.f394714e, emojiInfo.field_cdnUrl);
            emojiInfo.field_thumbUrl = c(af0Var.f394715f, emojiInfo.field_thumbUrl);
            emojiInfo.field_designerID = c(af0Var.f394716g, emojiInfo.field_designerID);
            emojiInfo.field_encrypturl = c(af0Var.f394717h, emojiInfo.field_encrypturl);
            emojiInfo.field_aeskey = c(af0Var.f394718i, emojiInfo.field_aeskey);
            emojiInfo.field_groupId = c(af0Var.f394719m, emojiInfo.field_groupId);
            emojiInfo.field_externUrl = c(af0Var.f394720n, emojiInfo.field_externUrl);
            emojiInfo.field_externMd5 = c(af0Var.f394721o, emojiInfo.field_externMd5);
            emojiInfo.field_activityid = c(af0Var.f394722p, emojiInfo.field_activityid);
            emojiInfo.field_attachedText = c(af0Var.f394723q, emojiInfo.field_attachedText);
            emojiInfo.field_attachTextColor = c(af0Var.f394724r, emojiInfo.field_attachTextColor);
            emojiInfo.field_lensId = c(af0Var.f394725s, emojiInfo.field_lensId);
            emojiInfo.field_linkId = c(af0Var.f394727u, emojiInfo.field_linkId);
            emojiInfo.field_meanings = b.a(af0Var);
            emojiInfo.field_attr = c(af0Var.f394726t, emojiInfo.field_attr);
            LinkedList linkedList = af0Var.f394730x;
            if (linkedList != null && linkedList.size() > 0) {
                emojiInfo.field_custom_meaning = (String) linkedList.get(0);
            }
            emojiInfo.f183373x2 = c(af0Var.A, emojiInfo.f183373x2);
            emojiInfo.field_emojiFlag = af0Var.f394729w;
        }
    }

    public static void b(k4 k4Var, EmojiInfo emojiInfo) {
        emojiInfo.field_md5 = c(k4Var.f183544d, emojiInfo.field_md5);
        emojiInfo.field_svrid = c(k4Var.f183543c, emojiInfo.field_svrid);
        emojiInfo.field_type = k4Var.f183545e;
        emojiInfo.field_size = k4Var.f183546f;
        emojiInfo.field_groupId = c(k4Var.f183547g, emojiInfo.field_groupId);
        emojiInfo.field_designerID = c(k4Var.f183552l, emojiInfo.field_designerID);
        emojiInfo.field_thumbUrl = c(k4Var.f183553m, emojiInfo.field_thumbUrl);
        emojiInfo.field_width = k4Var.f183562v;
        emojiInfo.field_height = k4Var.f183563w;
        emojiInfo.field_activityid = c(k4Var.f183566z, emojiInfo.field_activityid);
        emojiInfo.field_tpurl = c(k4Var.f183564x, emojiInfo.field_tpurl);
        emojiInfo.field_tpauthkey = c(k4Var.f183565y, emojiInfo.field_tpauthkey);
        boolean z16 = (x8.K0(k4Var.f183556p) && x8.K0(k4Var.f183554n) && x8.K0(k4Var.f183551k)) ? false : true;
        if (!(true ^ x8.K0(k4Var.f183564x))) {
            if (!x8.K0(emojiInfo.field_externUrl) && x8.K0(k4Var.f183556p)) {
                m2.j("MicroMsg.EmojiUtils", "%s, wxam url delete, origin: %s", emojiInfo.getMd5(), emojiInfo.field_externUrl);
                if (w6.k(emojiInfo.X0()) && y1.g(emojiInfo.X0())) {
                    emojiInfo.S();
                    w6.h(emojiInfo.i0());
                }
            }
            emojiInfo.field_cdnUrl = k4Var.f183551k;
            emojiInfo.field_encrypturl = k4Var.f183554n;
            emojiInfo.field_externUrl = k4Var.f183556p;
            emojiInfo.field_externMd5 = k4Var.f183557q;
            emojiInfo.field_aeskey = k4Var.f183555o;
        } else if (!z16) {
            emojiInfo.field_aeskey = k4Var.f183555o;
        }
        emojiInfo.field_attachedText = c(k4Var.B, emojiInfo.field_attachedText);
        emojiInfo.field_lensId = c(k4Var.C, emojiInfo.field_lensId);
        emojiInfo.field_attachTextColor = c(k4Var.D, emojiInfo.field_attachTextColor);
        emojiInfo.field_linkId = c(k4Var.A, emojiInfo.field_linkId);
    }

    public static String c(String str, String str2) {
        return x8.K0(str) ? str2 == null ? "" : str2 : str;
    }

    public static String d(String str) {
        if (x8.K0(str)) {
            return null;
        }
        LinkedList linkedList = new LinkedList();
        for (int i16 = 0; i16 < str.length(); i16++) {
            g1 g1VarD = s1.a().d(str, i16);
            if (g1VarD != null) {
                linkedList.add(g1VarD);
            }
        }
        if (linkedList.size() == 1) {
            return ((g1) linkedList.get(0)).f182777b;
        }
        return null;
    }

    public static int e(IEmojiInfo iEmojiInfo) {
        if (iEmojiInfo == null) {
            return -1;
        }
        return (o(iEmojiInfo) || !x8.K0(iEmojiInfo.j1())) ? 17 : 14;
    }

    public static void f() {
        v vVar = v.f17352a;
        vVar.a(false);
        if (vVar.c().getBoolean("game_to_custom", false)) {
            m2.j("MicroMsg.EmojiUtils", "gameToCustom: done", null);
            return;
        }
        EmojiInfo emojiInfoX1 = r4.f().c().X1("9bd1281af3a31710a45b84d736363691");
        EmojiInfo emojiInfoX12 = r4.f().c().X1("08f223fa83f1ca34e143d1e580252c7c");
        if (emojiInfoX1 == null || emojiInfoX12 == null) {
            m2.j("MicroMsg.EmojiUtils", "gameToCustom: no game emoji!", null);
            return;
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add("9bd1281af3a31710a45b84d736363691");
        arrayList.add("08f223fa83f1ca34e143d1e580252c7c");
        new jq.b(0, 1, arrayList).j().K(new l(emojiInfoX1, emojiInfoX12));
    }

    public static String g() {
        return s.f299225a.c();
    }

    public static int h(byte[] bArr) {
        if (bArr != null && bArr.length >= 4) {
            byte b16 = bArr[1];
            if (b16 == 80 && bArr[2] == 78 && bArr[3] == 71) {
                return 1;
            }
            if (bArr[0] == 71 && b16 == 73 && bArr[2] == 70) {
                return 2;
            }
            if (bArr[6] == 74 && bArr[7] == 70 && bArr[8] == 73 && bArr[9] == 70) {
                return 3;
            }
        }
        return -1;
    }

    public static EmojiInfo i(af0 af0Var) {
        EmojiInfo emojiInfoX1 = r4.f().c().X1(af0Var.f394713d);
        if (emojiInfoX1 != null) {
            return emojiInfoX1;
        }
        EmojiInfo emojiInfo = new EmojiInfo();
        emojiInfo.field_catalog = 84;
        emojiInfo.field_reserved4 |= 1;
        String str = af0Var.f394728v;
        a(af0Var, emojiInfo);
        emojiInfo.f183372w2 = str;
        return emojiInfo;
    }

    public static boolean j(IEmojiInfo iEmojiInfo) {
        return x8.D0(iEmojiInfo.getGroupId(), "capture");
    }

    public static boolean k(IEmojiInfo iEmojiInfo) {
        int group = iEmojiInfo.getGroup();
        e0 e0Var = EmojiInfo.f183366z2;
        if (group == 81) {
            return true;
        }
        Iterator it = t.g().a().iterator();
        while (it.hasNext()) {
            if (x8.D0(((EmojiInfo) it.next()).field_md5, iEmojiInfo.N0())) {
                return true;
            }
        }
        return false;
    }

    public static boolean l(IEmojiInfo iEmojiInfo) {
        if (iEmojiInfo == null) {
            return false;
        }
        String md52 = iEmojiInfo.getMd5();
        if (x8.K0(md52)) {
            return false;
        }
        return x8.D0(md52, "9bd1281af3a31710a45b84d736363691") || x8.D0(md52, "08f223fa83f1ca34e143d1e580252c7c");
    }

    public static boolean m(String str) {
        if (x8.K0(str)) {
            return false;
        }
        return f349665a.contains(str);
    }

    public static String n(String str) {
        if (x8.K0(str)) {
            return null;
        }
        g1 g1VarD = s1.a().d(str, 0);
        if (g1VarD != null && x8.D0(g1VarD.f182778c, str)) {
            return g1VarD.f182777b;
        }
        if (d1.b().a(str)) {
            return str;
        }
        return null;
    }

    public static boolean o(IEmojiInfo iEmojiInfo) {
        return iEmojiInfo != null && p(iEmojiInfo.getGroupId());
    }

    public static boolean p(String str) {
        return (x8.K0(str) || x8.D0(str, "capture") || x8.D0(str, "17")) ? false : true;
    }

    public static boolean q(EmojiInfo emojiInfo) {
        String str;
        if (emojiInfo == null) {
            return false;
        }
        if (((com.tencent.mm.plugin.zero.a) ((eo4.e) j1.s(eo4.e.class))).b().b("ForbiddenEmotionSpringFestivalMsgTail", 0) <= 0) {
            return j(emojiInfo) || ((str = emojiInfo.field_activityid) != null && str.startsWith("Selfie"));
        }
        return false;
    }

    public static void r(EmojiInfo emojiInfo, EmojiInfo emojiInfo2) {
        emojiInfo2.field_cdnUrl = emojiInfo.field_cdnUrl;
        emojiInfo2.field_thumbUrl = emojiInfo.field_thumbUrl;
        emojiInfo2.field_designerID = emojiInfo.field_designerID;
        emojiInfo2.field_encrypturl = emojiInfo.field_encrypturl;
        emojiInfo2.field_aeskey = emojiInfo.field_aeskey;
        emojiInfo2.field_groupId = emojiInfo.field_groupId;
        emojiInfo2.field_externUrl = emojiInfo.field_externUrl;
        emojiInfo2.field_externMd5 = emojiInfo.field_externMd5;
        emojiInfo2.field_activityid = emojiInfo.field_activityid;
        emojiInfo2.field_attachedText = emojiInfo.field_attachedText;
        emojiInfo2.field_attachTextColor = emojiInfo.field_attachTextColor;
        emojiInfo2.field_lensId = emojiInfo.field_lensId;
    }
}
