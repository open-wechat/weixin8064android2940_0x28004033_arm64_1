package com.tencent.mm.plugin.emoji.model;

import android.content.Context;
import android.graphics.Bitmap;
import android.text.TextUtils;
import com.tencent.mm.autogen.mmdata.rpt.EmoticonStoreActionStruct;
import com.tencent.mm.pointers.PByteArray;
import com.tencent.mm.repairer.config.emoji.RepairerConfigEmojiStoreV3;
import com.tencent.mm.sdk.platformtools.da;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.u9;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.sdk.platformtools.y1;
import com.tencent.mm.storage.emotion.EmojiInfo;
import com.tencent.mm.vfs.r6;
import com.tencent.mm.vfs.w6;
import rg0.j1;
import v55.c1;
import wq4.ag0;

/* loaded from: classes10.dex */
public class EmojiLogic {

    /* renamed from: a */
    public static final /* synthetic */ int f92145a = 0;

    static {
        u9.a();
    }

    public static boolean a() {
        if (TextUtils.isEmpty((String) j1.u().d().l(274436, null)) ? false : !"CN".equalsIgnoreCase(r0)) {
            return false;
        }
        return (((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.d0.clicfg_new_emoji_store_ui, 0) == 1 || c1.f378898a.g(new RepairerConfigEmojiStoreV3()) == 1) && t().booleanValue();
    }

    public static EmoticonStoreActionStruct b() {
        EmoticonStoreActionStruct emoticonStoreActionStruct = new EmoticonStoreActionStruct();
        emoticonStoreActionStruct.f53317q = u().booleanValue() ? 1 : 0;
        return emoticonStoreActionStruct;
    }

    public static String c(int i16, String str, String str2, String str3, String str4, int i17, String str5) {
        if (i16 <= 0 && x8.K0(str5)) {
            return null;
        }
        StringBuilder sb6 = new StringBuilder("<xml>");
        sb6.append("<tid>" + i16 + "</tid>");
        sb6.append("<title>" + ym5.k.c(str) + "</title>");
        sb6.append("<desc>" + ym5.k.c(str2) + "</desc>");
        sb6.append("<iconUrl>" + ym5.k.c(str3) + "</iconUrl>");
        sb6.append("<secondUrl>" + ym5.k.c(str4) + "</secondUrl>");
        sb6.append("<pageType>" + i17 + "</pageType>");
        sb6.append("<setKey>" + str5 + "</setKey>");
        sb6.append("</xml>");
        String string = sb6.toString();
        m2.j("MicroMsg.emoji.EmojiLogic", "sns object data:%s", string);
        return string;
    }

    public static int d(String str) {
        try {
            return rj.v.b((String) da.c(str, "xml", null).get(".xml.designeruin"));
        } catch (Exception e16) {
            m2.e("MicroMsg.emoji.EmojiLogic", "getDesignerUINBySnsObjData exception. %s", e16.toString());
            return 0;
        }
    }

    public static EmojiInfo e(String str, int i16, String str2, float f16, boolean z16) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        EmojiInfo emojiInfo = new EmojiInfo();
        if (z16) {
            String strO = o(ru1.m.g(), str, str2);
            boolean z17 = false;
            if (w6.k(strO)) {
                r6 r6Var = new r6(strO);
                if (r6Var.m()) {
                    if (r6Var.z() < 1) {
                        r6Var.l();
                    } else {
                        emojiInfo.field_type = ru1.m.h(w6.O(strO, 0, 10));
                        z17 = true;
                    }
                }
            }
            if (!z17) {
                return null;
            }
        } else if (!w6.k(o(ru1.m.g(), str, str2))) {
            return null;
        }
        emojiInfo.field_md5 = q(str, str2);
        emojiInfo.field_catalog = i16 != 2 ? i16 != 4 ? i16 != 8 ? 17 : 84 : 83 : 82;
        emojiInfo.field_groupId = str;
        emojiInfo.field_temp = 1;
        return emojiInfo;
    }

    public static native boolean extractForeground(int[] iArr, int i16, int i17);

    public static String f(String str) {
        try {
            return (String) da.c(str, "xml", null).get(".xml.desc");
        } catch (Exception e16) {
            m2.e("MicroMsg.emoji.EmojiLogic", "getEmojiPageDesc exception. %s", e16.toString());
            return "";
        }
    }

    public static String g(String str) {
        try {
            return (String) da.c(str, "xml", null).get(".xml.iconUrl");
        } catch (Exception e16) {
            m2.e("MicroMsg.emoji.EmojiLogic", "getEmojiPageIconUrl exception. %s", e16.toString());
            return "";
        }
    }

    public static native boolean gifToMMAni(byte[] bArr, PByteArray pByteArray, int i16);

    public static String h(String str) {
        try {
            String str2 = (String) da.c(str, "xml", null).get(".xml.secondUrl");
            boolean z16 = x8.f182599a;
            return str2 == null ? "" : str2;
        } catch (Exception e16) {
            m2.e("MicroMsg.emoji.EmojiLogic", "getEmojiPageSecondUrl exception. %s", e16.toString());
            return "";
        }
    }

    public static int i(String str) {
        try {
            return x8.D1((String) da.c(str, "xml", null).get(".xml.tid"), 0);
        } catch (Exception e16) {
            m2.e("MicroMsg.emoji.EmojiLogic", "getEmojiPageTid exception. %s", e16.toString());
            return 0;
        }
    }

    public static String j(String str) {
        try {
            return (String) da.c(str, "xml", null).get(".xml.title");
        } catch (Exception e16) {
            m2.e("MicroMsg.emoji.EmojiLogic", "getEmojiPageTitle exception. %s", e16.toString());
            return "";
        }
    }

    public static int k(String str) {
        try {
            return x8.D1((String) da.c(str, "xml", null).get(".xml.pageType"), 0);
        } catch (Exception e16) {
            m2.e("MicroMsg.emoji.EmojiLogic", "getEmojiPageType exception. %s", e16.toString());
            return 0;
        }
    }

    public static int l(ag0 ag0Var) {
        if (ag0Var == null) {
            return 0;
        }
        return ag0Var.f394757n;
    }

    public static String m(ag0 ag0Var) {
        String str;
        return (ag0Var == null || (str = ag0Var.f394756m) == null) ? "" : str.replace(",", ";");
    }

    public static int n(ag0 ag0Var) {
        if (ag0Var == null || x8.K0(ag0Var.f394752f)) {
            return 0;
        }
        return ag0Var.f394750d == 0 ? 2 : 1;
    }

    public static String o(String str, String str2, String str3) {
        if (x8.K0(str2) && x8.K0(str3)) {
            m2.s("MicroMsg.emoji.EmojiLogic", "[cpan] get icon path failed. productid and url are null.", null);
            return null;
        }
        String strQ = q(str2, str3);
        if (x8.K0(strQ)) {
            return null;
        }
        if (x8.K0(str2)) {
            return str + strQ;
        }
        return str + str2 + "/" + strQ;
    }

    public static String p(String str, String str2, String str3) {
        if (x8.K0(str2) && x8.K0(str3)) {
            m2.s("MicroMsg.emoji.EmojiLogic", "[cpan] get icon path failed. productid and md5 are null.", null);
            return null;
        }
        if (x8.K0(str3)) {
            return null;
        }
        if (x8.K0(str2)) {
            return str + str3;
        }
        return str + str2 + "/" + str3;
    }

    public static String q(String str, String str2) {
        if (!x8.K0(str) || !x8.K0(str2)) {
            return x8.K0(str2) ? rj.k.g(str.getBytes()) : rj.k.g(str2.getBytes());
        }
        m2.e("MicroMsg.emoji.EmojiLogic", "[cpan] product id and url are null.", null);
        return null;
    }

    public static String r(String str) {
        try {
            return (String) da.c(str, "xml", null).get(".xml.productid");
        } catch (Exception e16) {
            m2.e("MicroMsg.emoji.EmojiLogic", "getProductIdBySnsObjData exception. %s", e16.toString());
            return "";
        }
    }

    public static void s(Context context, byte[] bArr, String str, byte[] bArr2, String str2) {
        EmojiInfo emojiInfoE1;
        Bitmap bitmapC;
        int i16;
        if (str == null && bArr2 == null) {
            return;
        }
        String strG = ru1.m.g();
        w6.T(strG + str, bArr2, 0, bArr2.length);
        if (y1.d(bArr2)) {
            uu4.l lVarC = ((gz.g) ((qt1.s) bv4.n0.c(qt1.s.class))).da().c();
            ht4.e0 e0Var = EmojiInfo.f183366z2;
            emojiInfoE1 = lVarC.e1(str, "", 65, 10, bArr2.length, null, str2, "");
        } else {
            uu4.l lVarC2 = ((gz.g) ((qt1.s) bv4.n0.c(qt1.s.class))).da().c();
            ht4.e0 e0Var2 = EmojiInfo.f183366z2;
            emojiInfoE1 = lVarC2.e1(str, "", 65, 11, bArr2.length, null, str2, "");
        }
        if (bArr != null) {
            bitmapC = com.tencent.mm.sdk.platformtools.x.C(bArr);
        } else if (emojiInfoE1 == null) {
            return;
        } else {
            bitmapC = emojiInfoE1.c0(context);
        }
        if (bitmapC != null) {
            int i17 = 300;
            if (bitmapC.getWidth() > 300 || bitmapC.getHeight() > 300) {
                int width = bitmapC.getWidth();
                int height = bitmapC.getHeight();
                m2.j("MicroMsg.emoji.EmojiLogic", "cpan app msg width:%d height:%d", Integer.valueOf(width), Integer.valueOf(height));
                if (width > height) {
                    i16 = (int) ((height / width) * 300.0f);
                } else {
                    i17 = (int) ((width / height) * 300.0f);
                    i16 = 300;
                }
                m2.j("MicroMsg.emoji.EmojiLogic", "cpan app msg new width:%d new height:%d", Integer.valueOf(i17), Integer.valueOf(i16));
                bitmapC = com.tencent.mm.sdk.platformtools.x.N(bitmapC, i16, i17, false, true);
            }
        }
        if (bitmapC != null) {
            try {
                if (bitmapC.getByteCount() > 65536) {
                    com.tencent.mm.sdk.platformtools.x.z0(bitmapC, 80, Bitmap.CompressFormat.JPEG, strG + str + "_thumb", true);
                    m2.j("MicroMsg.emoji.EmojiLogic", "cpan app msg bitmap is over size. save as jpg. size :%d", Integer.valueOf(bitmapC.getByteCount()));
                } else {
                    com.tencent.mm.sdk.platformtools.x.z0(bitmapC, 100, Bitmap.CompressFormat.PNG, strG + str + "_thumb", true);
                    m2.j("MicroMsg.emoji.EmojiLogic", "cpan app msg bitmap is in normal size. sav as png. size :%d", Integer.valueOf(bitmapC.getByteCount()));
                }
            } catch (Exception e16) {
                m2.n("MicroMsg.emoji.EmojiLogic", e16, "insertEmoji Error", new Object[0]);
            }
        }
    }

    public static Boolean t() {
        return Boolean.valueOf(((l44.a0) bv4.n0.c(l44.a0.class)).De() == 1);
    }

    public static Boolean u() {
        return Boolean.valueOf(((l44.a0) bv4.n0.c(l44.a0.class)).De() == 0);
    }

    public static boolean v(ag0 ag0Var) {
        return (ag0Var == null || x8.K0(ag0Var.f394752f) || x8.K0(ag0Var.f394751e)) ? false : true;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(11:589|(3:799|590|591)|(11:593|805|594|(5:596|597|781|598|599)|807|610|611|(9:613|614|(2:616|617)(1:620)|621|622|803|623|(2:759|628)|629)(0)|(0)|(0)|(0)(0))(1:608)|609|807|610|611|(0)(0)|(0)|(0)|(0)(0)) */
    /* JADX WARN: Code restructure failed: missing block: B:635:0x0503, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:636:0x0504, code lost:
    
        r9 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:637:0x0506, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:638:0x0507, code lost:
    
        r9 = null;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:486:0x01af  */
    /* JADX WARN: Removed duplicated region for block: B:541:0x0300 A[Catch: all -> 0x019f, Exception -> 0x01a1, TRY_ENTER, TRY_LEAVE, TryCatch #33 {Exception -> 0x01a1, all -> 0x019f, blocks: (B:473:0x0184, B:487:0x01b3, B:491:0x01ce, B:493:0x01d8, B:494:0x01f2, B:498:0x01ff, B:500:0x0215, B:501:0x021e, B:508:0x0246, B:510:0x0269, B:513:0x0270, B:514:0x027b, B:541:0x0300, B:504:0x0236, B:507:0x0241, B:521:0x0298, B:523:0x02a4), top: B:811:0x0184 }] */
    /* JADX WARN: Removed duplicated region for block: B:613:0x04a8  */
    /* JADX WARN: Removed duplicated region for block: B:620:0x04d4  */
    /* JADX WARN: Removed duplicated region for block: B:741:0x06f1  */
    /* JADX WARN: Removed duplicated region for block: B:743:0x06f6  */
    /* JADX WARN: Removed duplicated region for block: B:745:0x06fb  */
    /* JADX WARN: Removed duplicated region for block: B:751:0x0704  */
    /* JADX WARN: Removed duplicated region for block: B:753:0x0709  */
    /* JADX WARN: Removed duplicated region for block: B:755:0x070e  */
    /* JADX WARN: Removed duplicated region for block: B:765:0x056f A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:823:0x0581 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:828:? A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:829:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r10v18, types: [java.io.OutputStream] */
    /* JADX WARN: Type inference failed for: r12v0 */
    /* JADX WARN: Type inference failed for: r12v1 */
    /* JADX WARN: Type inference failed for: r12v10 */
    /* JADX WARN: Type inference failed for: r12v11 */
    /* JADX WARN: Type inference failed for: r12v12 */
    /* JADX WARN: Type inference failed for: r12v13, types: [java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r12v14 */
    /* JADX WARN: Type inference failed for: r12v15 */
    /* JADX WARN: Type inference failed for: r12v16 */
    /* JADX WARN: Type inference failed for: r12v17 */
    /* JADX WARN: Type inference failed for: r12v19 */
    /* JADX WARN: Type inference failed for: r12v2, types: [java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r12v20 */
    /* JADX WARN: Type inference failed for: r12v21, types: [java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r12v22 */
    /* JADX WARN: Type inference failed for: r12v25, types: [java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r12v26 */
    /* JADX WARN: Type inference failed for: r12v27 */
    /* JADX WARN: Type inference failed for: r12v28 */
    /* JADX WARN: Type inference failed for: r12v29 */
    /* JADX WARN: Type inference failed for: r12v3, types: [java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r12v30 */
    /* JADX WARN: Type inference failed for: r12v31 */
    /* JADX WARN: Type inference failed for: r12v32 */
    /* JADX WARN: Type inference failed for: r12v37 */
    /* JADX WARN: Type inference failed for: r12v38 */
    /* JADX WARN: Type inference failed for: r12v39 */
    /* JADX WARN: Type inference failed for: r12v4 */
    /* JADX WARN: Type inference failed for: r12v40 */
    /* JADX WARN: Type inference failed for: r12v41 */
    /* JADX WARN: Type inference failed for: r12v42 */
    /* JADX WARN: Type inference failed for: r12v43 */
    /* JADX WARN: Type inference failed for: r12v44, types: [java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r12v45 */
    /* JADX WARN: Type inference failed for: r12v46 */
    /* JADX WARN: Type inference failed for: r12v47, types: [java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r12v5 */
    /* JADX WARN: Type inference failed for: r12v6 */
    /* JADX WARN: Type inference failed for: r12v7 */
    /* JADX WARN: Type inference failed for: r12v8 */
    /* JADX WARN: Type inference failed for: r12v9 */
    /* JADX WARN: Type inference failed for: r8v11 */
    /* JADX WARN: Type inference failed for: r8v18 */
    /* JADX WARN: Type inference failed for: r8v19 */
    /* JADX WARN: Type inference failed for: r8v2, types: [java.io.OutputStream] */
    /* JADX WARN: Type inference failed for: r8v22 */
    /* JADX WARN: Type inference failed for: r8v23 */
    /* JADX WARN: Type inference failed for: r8v26 */
    /* JADX WARN: Type inference failed for: r8v3, types: [java.io.OutputStream] */
    /* JADX WARN: Type inference failed for: r8v4 */
    /* JADX WARN: Type inference failed for: r8v41 */
    /* JADX WARN: Type inference failed for: r8v43 */
    /* JADX WARN: Type inference failed for: r8v44 */
    /* JADX WARN: Type inference failed for: r8v45 */
    /* JADX WARN: Type inference failed for: r8v46 */
    /* JADX WARN: Type inference failed for: r8v47 */
    /* JADX WARN: Type inference failed for: r8v5 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static boolean w(java.lang.String r31, java.lang.String r32, java.lang.String r33, java.lang.String r34, com.tencent.mm.storage.emotion.EmojiGroupInfo r35) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 1810
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.emoji.model.EmojiLogic.w(java.lang.String, java.lang.String, java.lang.String, java.lang.String, com.tencent.mm.storage.emotion.EmojiGroupInfo):boolean");
    }
}
