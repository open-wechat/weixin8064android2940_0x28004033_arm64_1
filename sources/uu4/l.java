package uu4;

import android.content.Context;
import android.database.Cursor;
import android.text.TextUtils;
import android.util.Base64;
import com.tencent.mm.sdk.platformtools.c4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.emotion.EmojiInfo;
import com.tencent.mm.vfs.w6;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import gl.d4;
import ht4.i0;
import ht4.l0;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.parsers.ParserConfigurationException;
import org.w3c.dom.CharacterData;
import org.w3c.dom.Element;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;
import vj.b7;
import wq4.af0;

/* loaded from: classes10.dex */
public class l extends l0 {

    /* renamed from: e */
    public static final String[] f376136e = {l0.getCreateSQLs(EmojiInfo.f183366z2, "EmojiInfo"), "CREATE INDEX IF NOT EXISTS emojiinfogrouptempindex  on EmojiInfo  (  groupId,temp )", "CREATE INDEX IF NOT EXISTS emojiinfogatalogindex  on EmojiInfo  (  catalog )"};

    /* renamed from: d */
    public final i0 f376137d;

    public l(i0 i0Var) {
        super(i0Var, EmojiInfo.f183366z2, "EmojiInfo", null);
        this.f376137d = i0Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:105:0x00dc  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0081 A[PHI: r6
  0x0081: PHI (r6v4 android.database.Cursor) = (r6v3 android.database.Cursor), (r6v9 android.database.Cursor) binds: [B:90:0x007f, B:83:0x0069] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:94:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0090  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean C3(int r13, java.util.List r14) throws java.lang.Throwable {
        /*
            r12 = this;
            java.lang.String r0 = "MicroMsg.emoji.EmojiInfoStorage"
            java.lang.String r1 = "[cpan] begin preparedDeleteCustomEmojiList"
            r2 = 0
            com.tencent.mm.sdk.platformtools.m2.j(r0, r1, r2)
            long r3 = java.lang.System.currentTimeMillis()
            r1 = 0
            if (r14 == 0) goto Le0
            int r5 = r14.size()
            if (r5 > 0) goto L17
            goto Le0
        L17:
            java.util.ArrayList r5 = new java.util.ArrayList
            r5.<init>()
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            java.lang.String r7 = " select md5 from EmojiInfo"
            r6.<init>(r7)
            r7 = 1
            if (r13 != r7) goto L2c
            java.lang.String r8 = " where groupId = \"capture\" and captureStatus = 0"
            r6.append(r8)
            goto L33
        L2c:
            java.lang.String r8 = " where catalog = 81"
            r6.append(r8)
            ht4.e0 r8 = com.tencent.mm.storage.emotion.EmojiInfo.f183366z2
        L33:
            java.lang.String r8 = " and state in (3"
            r6.append(r8)
            java.lang.String r8 = " , 4"
            r6.append(r8)
            java.lang.String r8 = " ) "
            r6.append(r8)
            java.lang.String r6 = r6.toString()
            ht4.i0 r8 = r12.f376137d     // Catch: java.lang.Throwable -> L6c java.lang.Exception -> L6e
            r9 = 2
            android.database.Cursor r6 = r8.a(r6, r2, r9)     // Catch: java.lang.Throwable -> L6c java.lang.Exception -> L6e
            if (r6 == 0) goto L69
            boolean r8 = r6.moveToFirst()     // Catch: java.lang.Throwable -> L63 java.lang.Exception -> L67
            if (r8 == 0) goto L69
        L55:
            java.lang.String r8 = r6.getString(r1)     // Catch: java.lang.Throwable -> L63 java.lang.Exception -> L67
            r5.add(r8)     // Catch: java.lang.Throwable -> L63 java.lang.Exception -> L67
            boolean r8 = r6.moveToNext()     // Catch: java.lang.Throwable -> L63 java.lang.Exception -> L67
            if (r8 != 0) goto L55
            goto L69
        L63:
            r13 = move-exception
            r2 = r6
            goto Lda
        L67:
            r8 = move-exception
            goto L70
        L69:
            if (r6 == 0) goto L84
            goto L81
        L6c:
            r13 = move-exception
            goto Lda
        L6e:
            r8 = move-exception
            r6 = r2
        L70:
            java.lang.String r9 = "get download custom emoji MD5 list failed :%s"
            java.lang.Object[] r10 = new java.lang.Object[r7]     // Catch: java.lang.Throwable -> L63
            boolean r11 = com.tencent.mm.sdk.platformtools.x8.f182599a     // Catch: java.lang.Throwable -> L63
            java.lang.String r8 = com.tencent.mm.sdk.platformtools.c4.c(r8)     // Catch: java.lang.Throwable -> L63
            r10[r1] = r8     // Catch: java.lang.Throwable -> L63
            com.tencent.mm.sdk.platformtools.m2.e(r0, r9, r10)     // Catch: java.lang.Throwable -> L63
            if (r6 == 0) goto L84
        L81:
            r6.close()
        L84:
            int r6 = r5.size()
            if (r6 > 0) goto L90
            java.lang.String r13 = "[cpan] preparedDeleteCustomEmojiList failed. sync list is null"
            com.tencent.mm.sdk.platformtools.m2.j(r0, r13, r2)
            return r1
        L90:
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            java.util.Iterator r2 = r5.iterator()
        L99:
            boolean r5 = r2.hasNext()
            if (r5 == 0) goto Lbc
            java.lang.Object r5 = r2.next()
            java.lang.String r5 = (java.lang.String) r5
            java.lang.String r6 = r5.toLowerCase()
            boolean r6 = r14.contains(r6)
            if (r6 != 0) goto L99
            r1.add(r5)
            java.lang.String r6 = "[cpan] delete:%s"
            java.lang.Object[] r5 = new java.lang.Object[]{r5}
            com.tencent.mm.sdk.platformtools.m2.j(r0, r6, r5)
            goto L99
        Lbc:
            r12.J1(r1, r13)
            long r13 = java.lang.System.currentTimeMillis()
            long r13 = r13 - r3
            java.lang.Long r13 = java.lang.Long.valueOf(r13)
            int r14 = r1.size()
            java.lang.Integer r14 = java.lang.Integer.valueOf(r14)
            java.lang.Object[] r13 = new java.lang.Object[]{r13, r14}
            java.lang.String r14 = "[cpan] end preparedDeleteCustomEmojiList user time:%d succes. size:%d"
            com.tencent.mm.sdk.platformtools.m2.j(r0, r14, r13)
            return r7
        Lda:
            if (r2 == 0) goto Ldf
            r2.close()
        Ldf:
            throw r13
        Le0:
            java.lang.String r13 = "[cpan] preparedDeleteCustomEmojiList failed. list is null"
            com.tencent.mm.sdk.platformtools.m2.j(r0, r13, r2)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: uu4.l.C3(int, java.util.List):boolean");
    }

    public Cursor D2(int i16) {
        return this.f376137d.l("EmojiInfo", null, "catalog=? and temp=?", new String[]{"" + i16, "0"}, null, null, null);
    }

    public boolean F3(EmojiInfo emojiInfo) {
        if (emojiInfo == null || !emojiInfo.G0()) {
            m2.f("MicroMsg.emoji.EmojiInfoStorage", "insert assertion!, invalid emojiInfo", null);
            return false;
        }
        m2.j("MicroMsg.emoji.EmojiInfoStorage", "update %s, temp:%s", emojiInfo.field_md5, Integer.valueOf(emojiInfo.field_temp));
        int iE = this.f376137d.e("EmojiInfo", emojiInfo.convertTo(), "md5=?", new String[]{emojiInfo.getMd5()});
        if (iE > 0) {
            doNotify(emojiInfo.getMd5());
            doNotify("event_update_emoji");
        }
        return iE > 0;
    }

    public int G0(boolean z16) {
        String[] strArr;
        String str;
        if (z16) {
            strArr = new String[]{"capture"};
            str = "select count(*) from EmojiInfo where groupId=? AND captureStatus=0";
        } else {
            strArr = new String[]{"capture"};
            str = "select count(*) from EmojiInfo where groupId=?";
        }
        int i16 = 0;
        Cursor cursorA = null;
        try {
            try {
                cursorA = this.f376137d.a(str, strArr, 2);
                if (cursorA != null && cursorA.moveToFirst()) {
                    i16 = cursorA.getInt(0);
                }
            } catch (Exception e16) {
                boolean z17 = x8.f182599a;
                m2.e("MicroMsg.emoji.EmojiInfoStorage", "exception:%s", c4.c(e16));
                m2.e("MicroMsg.emoji.EmojiInfoStorage", "[countCustomEmoji]Exception:%s", e16.toString());
                if (cursorA != null) {
                }
            }
            return i16;
        } finally {
            if (cursorA != null) {
                cursorA.close();
            }
        }
    }

    public boolean G1(List list) {
        if (list == null || list.size() <= 0) {
            return false;
        }
        StringBuilder sb6 = new StringBuilder("UPDATE EmojiInfo  SET catalog=65,source=0,needupload=0 where md5 IN (");
        ht4.e0 e0Var = EmojiInfo.f183366z2;
        for (int i16 = 0; i16 < list.size(); i16++) {
            sb6.append("'" + ((String) list.get(i16)) + "'");
            if (i16 < list.size() - 1) {
                sb6.append(",");
            }
        }
        sb6.append(")");
        if (this.f376137d.i("EmojiInfo", sb6.toString())) {
            doNotify("delete_emoji_info_notify");
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0040 A[PHI: r2
  0x0040: PHI (r2v7 android.database.Cursor) = (r2v2 android.database.Cursor), (r2v8 android.database.Cursor) binds: [B:57:0x0058, B:50:0x003e] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00ae A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00af A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00b4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.String H2() throws java.lang.Throwable {
        /*
            r9 = this;
            java.lang.String r0 = "MicroMsg.emoji.EmojiInfoStorage"
            java.lang.String r1 = "had key :%s"
            java.lang.String r2 = "SELECT md5 FROM EmojiInfo WHERE catalog =?"
            r3 = 153(0x99, float:2.14E-43)
            java.lang.String r4 = java.lang.String.valueOf(r3)
            java.lang.String[] r4 = new java.lang.String[]{r4}
            r5 = 0
            r6 = 0
            ht4.i0 r7 = r9.f376137d     // Catch: java.lang.Throwable -> L44 java.lang.Exception -> L46
            r8 = 2
            android.database.Cursor r2 = r7.a(r2, r4, r8)     // Catch: java.lang.Throwable -> L44 java.lang.Exception -> L46
            if (r2 == 0) goto L3e
            boolean r4 = r2.moveToFirst()     // Catch: java.lang.Exception -> L3c java.lang.Throwable -> Lb0
            if (r4 == 0) goto L3e
            java.lang.String r4 = r2.getString(r5)     // Catch: java.lang.Exception -> L3c java.lang.Throwable -> Lb0
            java.lang.StringBuilder r7 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> L3c java.lang.Throwable -> Lb0
            r7.<init>(r1)     // Catch: java.lang.Exception -> L3c java.lang.Throwable -> Lb0
            java.lang.String r1 = com.tencent.mm.sdk.platformtools.x8.G1(r4)     // Catch: java.lang.Exception -> L3c java.lang.Throwable -> Lb0
            r7.append(r1)     // Catch: java.lang.Exception -> L3c java.lang.Throwable -> Lb0
            java.lang.String r1 = r7.toString()     // Catch: java.lang.Exception -> L3c java.lang.Throwable -> Lb0
            com.tencent.mm.sdk.platformtools.m2.j(r0, r1, r6)     // Catch: java.lang.Exception -> L3c java.lang.Throwable -> Lb0
            r2.close()
            return r4
        L3c:
            r1 = move-exception
            goto L48
        L3e:
            if (r2 == 0) goto L5b
        L40:
            r2.close()
            goto L5b
        L44:
            r0 = move-exception
            goto Lb2
        L46:
            r1 = move-exception
            r2 = r6
        L48:
            java.lang.String r4 = "createKey :%s"
            r7 = 1
            java.lang.Object[] r7 = new java.lang.Object[r7]     // Catch: java.lang.Throwable -> Lb0
            boolean r8 = com.tencent.mm.sdk.platformtools.x8.f182599a     // Catch: java.lang.Throwable -> Lb0
            java.lang.String r1 = com.tencent.mm.sdk.platformtools.c4.c(r1)     // Catch: java.lang.Throwable -> Lb0
            r7[r5] = r1     // Catch: java.lang.Throwable -> Lb0
            com.tencent.mm.sdk.platformtools.m2.e(r0, r4, r7)     // Catch: java.lang.Throwable -> Lb0
            if (r2 == 0) goto L5b
            goto L40
        L5b:
            rg0.m r1 = rg0.j1.b()
            int r1 = r1.h()
            java.lang.String r1 = rj.v.a(r1)
            java.lang.String r2 = "uin is %s"
            java.lang.Object[] r4 = new java.lang.Object[]{r1}
            com.tencent.mm.sdk.platformtools.m2.j(r0, r2, r4)
            boolean r2 = com.tencent.mm.sdk.platformtools.x8.K0(r1)
            if (r2 != 0) goto L80
            byte[] r1 = r1.getBytes()
            java.lang.String r1 = rj.k.g(r1)
            goto L8a
        L80:
            java.lang.String r1 = "com.tencent.mm.key.MicroMsg.Wechat"
            byte[] r1 = r1.getBytes()
            java.lang.String r1 = rj.k.g(r1)
        L8a:
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r4 = "create key :%s"
            r2.<init>(r4)
            java.lang.String r4 = com.tencent.mm.sdk.platformtools.x8.G1(r1)
            r2.append(r4)
            java.lang.String r2 = r2.toString()
            com.tencent.mm.sdk.platformtools.m2.j(r0, r2, r6)
            com.tencent.mm.storage.emotion.EmojiInfo r0 = new com.tencent.mm.storage.emotion.EmojiInfo
            r0.<init>()
            r0.field_md5 = r1
            r0.field_catalog = r3
            boolean r0 = r9.insert(r0)
            if (r0 == 0) goto Laf
            return r1
        Laf:
            return r6
        Lb0:
            r0 = move-exception
            r6 = r2
        Lb2:
            if (r6 == 0) goto Lb7
            r6.close()
        Lb7:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: uu4.l.H2():java.lang.String");
    }

    public boolean I3(List list) {
        if (list == null || list.isEmpty()) {
            m2.j("MicroMsg.emoji.EmojiInfoStorage", "updateEmojiURL failed. empty list", null);
            return false;
        }
        m2.j("MicroMsg.emoji.EmojiInfoStorage", "updateEmojiURL size:%d", Integer.valueOf(list.size()));
        for (int i16 = 0; i16 < list.size(); i16++) {
            af0 af0Var = (af0) list.get(i16);
            EmojiInfo emojiInfoX1 = X1(af0Var.f394713d);
            if (emojiInfoX1 == null) {
                emojiInfoX1 = new EmojiInfo();
                emojiInfoX1.field_md5 = af0Var.f394713d;
                emojiInfoX1.field_catalog = 65;
                m2.j("MicroMsg.emoji.EmojiInfoStorage", "new emoji as received when updateEmoji url", null);
            }
            ru1.m.a(af0Var, emojiInfoX1);
            P3(emojiInfoX1);
        }
        return true;
    }

    public boolean J1(List list, int i16) {
        return i16 == 1 ? v1(list) : G1(list);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v2, types: [java.io.InputStream] */
    public boolean J2(Context context) {
        InputStream inputStreamOpen;
        long jCurrentTimeMillis;
        ?? r46 = 0;
        m2.j("MicroMsg.emoji.EmojiInfoStorage", "[oneliang]init", null);
        EmojiInfo emojiInfoX1 = X1("86cb157e9c44b2c9934e4e430790776d");
        EmojiInfo emojiInfoX12 = X1("68f9864ca5c0a5d823ed7184e113a4aa");
        ht4.e0 e0Var = EmojiInfo.f183366z2;
        int iX0 = x0(32);
        m2.j("MicroMsg.emoji.EmojiInfoStorage", "[oneliang]init,group art custom catalog count:%d", Integer.valueOf(iX0));
        if (emojiInfoX1 != null || ((emojiInfoX12 != null && emojiInfoX12.j().length() == 0) || iX0 <= 2)) {
            m2.j("MicroMsg.emoji.EmojiInfoStorage", "[oneliang]init,delete all group for very old version", null);
            m1(17);
            m1(50);
            m1(49);
        }
        EmojiInfo emojiInfoX13 = X1("9bd1281af3a31710a45b84d736363691");
        if (emojiInfoX13 != null && emojiInfoX13.field_catalog == 17) {
            m2.j("MicroMsg.emoji.EmojiInfoStorage", "[oneliang]init,delete all group for 5.0", null);
            m1(17);
            m1(50);
            m1(49);
        }
        InputStream inputStreamA = nt1.e.a(context, "icon_002_cover.png");
        if (inputStreamA != null) {
            m2.j("MicroMsg.emoji.EmojiInfoStorage", "[oneliang]init,delete all group for 5.1,update emoji tuzi  for 4.4", null);
            m1(17);
            m1(50);
            m1(49);
        }
        if (inputStreamA != null) {
            try {
                inputStreamA.close();
            } catch (Exception unused) {
            }
        }
        ht4.e0 e0Var2 = EmojiInfo.f183366z2;
        try {
            if (x0(17) != 0) {
                return true;
            }
            try {
                m2.j("MicroMsg.emoji.EmojiInfoStorage", "[oneliang]init,parse xml start.", null);
                jCurrentTimeMillis = System.currentTimeMillis();
                inputStreamOpen = context.getAssets().open("custom_emoji/manifest.xml");
            } catch (IOException e16) {
                e = e16;
                inputStreamOpen = null;
            } catch (Throwable th6) {
                th = th6;
                if (r46 != 0) {
                    try {
                        r46.close();
                    } catch (Exception e17) {
                        m2.e("MicroMsg.emoji.EmojiInfoStorage", "exception:%s", c4.c(e17));
                    }
                }
                throw th;
            }
            try {
                List listP3 = p3(new InputStream[]{inputStreamOpen});
                m2.j("MicroMsg.emoji.EmojiInfoStorage", "[oneliang]parse xml time: %d ms", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
                long jCurrentTimeMillis2 = System.currentTimeMillis();
                if (((ArrayList) listP3).size() > 0) {
                    i3(listP3);
                }
                m2.j("MicroMsg.emoji.EmojiInfoStorage", "insert time: %d ms", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis2));
                if (inputStreamOpen != null) {
                    try {
                        inputStreamOpen.close();
                    } catch (Exception e18) {
                        m2.e("MicroMsg.emoji.EmojiInfoStorage", "exception:%s", c4.c(e18));
                    }
                }
            } catch (IOException e19) {
                e = e19;
                m2.e("MicroMsg.emoji.EmojiInfoStorage", "[oneliang]init, db error. " + e.getMessage(), null);
                if (inputStreamOpen != null) {
                    try {
                        inputStreamOpen.close();
                    } catch (Exception e26) {
                        m2.e("MicroMsg.emoji.EmojiInfoStorage", "exception:%s", c4.c(e26));
                    }
                }
                return true;
            }
            return true;
        } catch (Throwable th7) {
            th = th7;
            r46 = context;
        }
    }

    public List K1(boolean z16) {
        ArrayList arrayList = new ArrayList();
        List listO2 = o2(18, false);
        if (((ArrayList) listO2).size() > 0) {
            bq.v vVar = bq.v.f17352a;
            vVar.a(false);
            vVar.c().putBoolean("game_to_custom", false);
        }
        arrayList.addAll(o2(81, z16));
        arrayList.addAll(listO2);
        return arrayList;
    }

    /* JADX WARN: Removed duplicated region for block: B:73:0x0061  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public com.tencent.mm.storage.emotion.EmojiInfo M1(long r13) throws java.lang.Throwable {
        /*
            r12 = this;
            r0 = 0
            int r0 = (r13 > r0 ? 1 : (r13 == r0 ? 0 : -1))
            r1 = 0
            if (r0 != 0) goto L8
            return r1
        L8:
            r0 = 0
            ht4.i0 r2 = r12.f376137d     // Catch: java.lang.Throwable -> L47 java.lang.Exception -> L49
            java.lang.String r3 = "EmojiInfo"
            r4 = 0
            java.lang.String r5 = "captureEnterTime=?"
            r6 = 1
            java.lang.String[] r6 = new java.lang.String[r6]     // Catch: java.lang.Throwable -> L47 java.lang.Exception -> L49
            java.lang.String r13 = java.lang.String.valueOf(r13)     // Catch: java.lang.Throwable -> L47 java.lang.Exception -> L49
            r6[r0] = r13     // Catch: java.lang.Throwable -> L47 java.lang.Exception -> L49
            r7 = 0
            r8 = 0
            r9 = 0
            r10 = 2
            android.database.Cursor r13 = r2.k(r3, r4, r5, r6, r7, r8, r9, r10)     // Catch: java.lang.Throwable -> L47 java.lang.Exception -> L49
            if (r13 == 0) goto L41
            boolean r14 = r13.moveToFirst()     // Catch: java.lang.Exception -> L3c java.lang.Throwable -> L5d
            if (r14 == 0) goto L41
            com.tencent.mm.storage.emotion.EmojiInfo r14 = new com.tencent.mm.storage.emotion.EmojiInfo     // Catch: java.lang.Exception -> L3c java.lang.Throwable -> L5d
            nt1.b0.b()     // Catch: java.lang.Exception -> L3c java.lang.Throwable -> L5d
            java.lang.String r2 = nt1.b0.a()     // Catch: java.lang.Exception -> L3c java.lang.Throwable -> L5d
            r14.<init>(r2)     // Catch: java.lang.Exception -> L3c java.lang.Throwable -> L5d
            r14.convertFrom(r13)     // Catch: java.lang.Exception -> L3a java.lang.Throwable -> L5d
            r1 = r14
            goto L41
        L3a:
            r1 = move-exception
            goto L4d
        L3c:
            r14 = move-exception
            r11 = r1
            r1 = r14
            r14 = r11
            goto L4d
        L41:
            if (r13 == 0) goto L5c
            r13.close()
            goto L5c
        L47:
            r14 = move-exception
            goto L5f
        L49:
            r13 = move-exception
            r14 = r1
            r1 = r13
            r13 = r14
        L4d:
            java.lang.String r2 = "MicroMsg.emoji.EmojiInfoStorage"
            java.lang.String r3 = ""
            java.lang.Object[] r0 = new java.lang.Object[r0]     // Catch: java.lang.Throwable -> L5d
            com.tencent.mm.sdk.platformtools.m2.n(r2, r1, r3, r0)     // Catch: java.lang.Throwable -> L5d
            if (r13 == 0) goto L5b
            r13.close()
        L5b:
            r1 = r14
        L5c:
            return r1
        L5d:
            r14 = move-exception
            r1 = r13
        L5f:
            if (r1 == 0) goto L64
            r1.close()
        L64:
            throw r14
        */
        throw new UnsupportedOperationException("Method not decompiled: uu4.l.M1(long):com.tencent.mm.storage.emotion.EmojiInfo");
    }

    @Override // ht4.l0, ht4.g0
    /* renamed from: N2 */
    public boolean insert(EmojiInfo emojiInfo) {
        if (emojiInfo == null || !emojiInfo.G0()) {
            m2.f("MicroMsg.emoji.EmojiInfoStorage", "insert assertion!, invalid emojiInfo", null);
            return false;
        }
        m2.j("MicroMsg.emoji.EmojiInfoStorage", "insert: %s", emojiInfo.field_md5);
        long jD = this.f376137d.d("EmojiInfo", "md5", emojiInfo.convertTo());
        m2.j("MicroMsg.emoji.EmojiInfoStorage", "insert: %s, %s", emojiInfo.field_md5, Long.valueOf(jD));
        return jD >= 0;
    }

    public int O0(boolean z16, boolean z17) {
        String[] strArr;
        String str;
        if (z16) {
            if (z17) {
                strArr = new String[]{String.valueOf(18), String.valueOf(81)};
                str = "select count(*) from EmojiInfo where catalog IN (?,?) AND captureStatus=0";
            } else {
                strArr = new String[]{String.valueOf(18), String.valueOf(81)};
                str = "select count(*) from EmojiInfo where catalog IN (?,?)";
            }
        } else if (z17) {
            strArr = new String[]{"81"};
            str = "select count(*) from EmojiInfo where catalog=? AND captureStatus=0";
        } else {
            strArr = new String[]{"81"};
            str = "select count(*) from EmojiInfo where catalog=?";
        }
        int i16 = 0;
        Cursor cursorA = null;
        try {
            try {
                cursorA = this.f376137d.a(str, strArr, 2);
                if (cursorA != null && cursorA.moveToFirst()) {
                    i16 = cursorA.getInt(0);
                }
            } catch (Exception e16) {
                boolean z18 = x8.f182599a;
                m2.e("MicroMsg.emoji.EmojiInfoStorage", "exception:%s", c4.c(e16));
                m2.e("MicroMsg.emoji.EmojiInfoStorage", "[countCustomEmoji]Exception:%s", e16.toString());
                if (cursorA != null) {
                }
            }
            return i16;
        } finally {
            if (cursorA != null) {
                cursorA.close();
            }
        }
    }

    public boolean P3(EmojiInfo emojiInfo) {
        if (emojiInfo == null || !emojiInfo.G0()) {
            m2.f("MicroMsg.emoji.EmojiInfoStorage", "insert assertion!, invalid emojiInfo", null);
            return false;
        }
        m2.j("MicroMsg.emoji.EmojiInfoStorage", "updateNoNotify %s, temp:%s", emojiInfo.field_md5, Integer.valueOf(emojiInfo.field_temp));
        return this.f376137d.e("EmojiInfo", emojiInfo.convertTo(), "md5=?", new String[]{emojiInfo.getMd5()}) > 0;
    }

    public EmojiInfo R0(EmojiInfo emojiInfo) {
        return S0(emojiInfo, true);
    }

    public EmojiInfo S0(EmojiInfo emojiInfo, boolean z16) {
        if (emojiInfo == null || x8.K0(emojiInfo.getMd5()) || emojiInfo.getMd5().length() <= 0) {
            m2.f("MicroMsg.emoji.EmojiInfoStorage", "create assertion!, invalid md5", null);
            return null;
        }
        m2.j("MicroMsg.emoji.EmojiInfoStorage", "create: %s, temp:%s", emojiInfo.field_md5, Integer.valueOf(emojiInfo.field_temp));
        if (!insert(emojiInfo)) {
            return null;
        }
        if (z16) {
            doNotify("create_emoji_info_notify");
        }
        return emojiInfo;
    }

    public boolean W2(List list, String str) {
        long jB;
        xu4.a0 a0Var = null;
        if (list == null || list.size() <= 0) {
            m2.j("MicroMsg.emoji.EmojiInfoStorage", "insert emoji list faild. list is null or size is 0.", null);
            return false;
        }
        m2.j("MicroMsg.emoji.EmojiInfoStorage", "insertEmojiList groupId:%s size:%d", str, Integer.valueOf(list.size()));
        i0 i0Var = this.f376137d;
        if (i0Var instanceof xu4.a0) {
            a0Var = (xu4.a0) i0Var;
            jB = a0Var.b(Thread.currentThread().getId());
        } else {
            jB = -1;
        }
        List listV2 = v2(str);
        HashMap map = new HashMap();
        Iterator it = ((ArrayList) listV2).iterator();
        while (it.hasNext()) {
            EmojiInfo emojiInfo = (EmojiInfo) it.next();
            map.put(emojiInfo.getMd5(), emojiInfo);
        }
        for (int i16 = 0; i16 < list.size(); i16++) {
            EmojiInfo emojiInfo2 = (EmojiInfo) list.get(i16);
            emojiInfo2.field_temp = 0;
            i0Var.d("EmojiInfo", "md5", emojiInfo2.convertTo());
            map.remove(emojiInfo2.getMd5());
        }
        for (Map.Entry entry : map.entrySet()) {
            String str2 = (String) entry.getKey();
            EmojiInfo emojiInfo3 = (EmojiInfo) entry.getValue();
            emojiInfo3.field_temp = 1;
            i0Var.e("EmojiInfo", emojiInfo3.convertTo(), "md5=?", new String[]{str2});
            m2.j("MicroMsg.emoji.EmojiInfoStorage", "insertEmojiList set emoji temp %s", emojiInfo3.field_md5);
        }
        if (a0Var != null) {
            a0Var.h(jB);
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:77:0x006c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public com.tencent.mm.storage.emotion.EmojiInfo X1(java.lang.String r15) {
        /*
            r14 = this;
            boolean r0 = com.tencent.mm.sdk.platformtools.x8.K0(r15)
            java.lang.String r1 = "MicroMsg.emoji.EmojiInfoStorage"
            r2 = 0
            if (r0 != 0) goto L70
            int r0 = r15.length()
            r3 = 32
            if (r0 == r3) goto L13
            goto L70
        L13:
            ht4.i0 r4 = r14.f376137d     // Catch: java.lang.Throwable -> L4c java.lang.Exception -> L4e
            java.lang.String r5 = "EmojiInfo"
            r6 = 0
            java.lang.String r7 = "md5=?"
            java.lang.String[] r8 = new java.lang.String[]{r15}     // Catch: java.lang.Throwable -> L4c java.lang.Exception -> L4e
            r9 = 0
            r10 = 0
            r11 = 0
            r12 = 2
            android.database.Cursor r15 = r4.k(r5, r6, r7, r8, r9, r10, r11, r12)     // Catch: java.lang.Throwable -> L4c java.lang.Exception -> L4e
            if (r15 == 0) goto L46
            boolean r0 = r15.moveToFirst()     // Catch: java.lang.Exception -> L41 java.lang.Throwable -> L68
            if (r0 == 0) goto L46
            com.tencent.mm.storage.emotion.EmojiInfo r0 = new com.tencent.mm.storage.emotion.EmojiInfo     // Catch: java.lang.Exception -> L41 java.lang.Throwable -> L68
            nt1.b0.b()     // Catch: java.lang.Exception -> L41 java.lang.Throwable -> L68
            java.lang.String r3 = nt1.b0.a()     // Catch: java.lang.Exception -> L41 java.lang.Throwable -> L68
            r0.<init>(r3)     // Catch: java.lang.Exception -> L41 java.lang.Throwable -> L68
            r0.convertFrom(r15)     // Catch: java.lang.Exception -> L3f java.lang.Throwable -> L68
            r2 = r0
            goto L46
        L3f:
            r2 = move-exception
            goto L52
        L41:
            r0 = move-exception
            r13 = r2
            r2 = r0
            r0 = r13
            goto L52
        L46:
            if (r15 == 0) goto L67
            r15.close()
            goto L67
        L4c:
            r0 = move-exception
            goto L6a
        L4e:
            r15 = move-exception
            r0 = r2
            r2 = r15
            r15 = r0
        L52:
            java.lang.String r3 = "[getByMd5]Exception:%s"
            r4 = 1
            java.lang.Object[] r4 = new java.lang.Object[r4]     // Catch: java.lang.Throwable -> L68
            java.lang.String r2 = r2.toString()     // Catch: java.lang.Throwable -> L68
            r5 = 0
            r4[r5] = r2     // Catch: java.lang.Throwable -> L68
            com.tencent.mm.sdk.platformtools.m2.e(r1, r3, r4)     // Catch: java.lang.Throwable -> L68
            if (r15 == 0) goto L66
            r15.close()
        L66:
            r2 = r0
        L67:
            return r2
        L68:
            r0 = move-exception
            r2 = r15
        L6a:
            if (r2 == 0) goto L6f
            r2.close()
        L6f:
            throw r0
        L70:
            java.lang.String r0 = "md5 is null or invalue. md5:%s"
            java.lang.Object[] r15 = new java.lang.Object[]{r15}
            com.tencent.mm.sdk.platformtools.m2.j(r1, r0, r15)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: uu4.l.X1(java.lang.String):com.tencent.mm.storage.emotion.EmojiInfo");
    }

    public void X3(Context context, EmojiInfo emojiInfo) {
        int iL;
        int i16 = emojiInfo.field_catalog;
        ht4.e0 e0Var = EmojiInfo.f183366z2;
        if (i16 == 17 || i16 == 50 || i16 == 49) {
            InputStream inputStreamA = null;
            try {
                try {
                    inputStreamA = nt1.e.a(context, emojiInfo.getName());
                    iAvailable = inputStreamA != null ? inputStreamA.available() : 0;
                } catch (IOException e16) {
                    boolean z16 = x8.f182599a;
                    m2.e("MicroMsg.emoji.EmojiInfoStorage", "exception:%s", c4.c(e16));
                    if (inputStreamA != null) {
                        try {
                            inputStreamA.close();
                        } catch (IOException e17) {
                            m2.e("MicroMsg.emoji.EmojiInfoStorage", "exception:%s", c4.c(e17));
                        }
                    }
                }
                iL = iAvailable;
            } finally {
                if (inputStreamA != null) {
                    try {
                        inputStreamA.close();
                    } catch (IOException e18) {
                        boolean z17 = x8.f182599a;
                        m2.e("MicroMsg.emoji.EmojiInfoStorage", "exception:%s", c4.c(e18));
                    }
                }
            }
        } else {
            iL = (int) w6.l(emojiInfo.X0());
        }
        if (iL == 0 || iL == emojiInfo.field_size) {
            return;
        }
        emojiInfo.field_size = iL;
        F3(emojiInfo);
    }

    public int c2() {
        int i16 = 0;
        Cursor cursorA = null;
        try {
            try {
                cursorA = this.f376137d.a("select reserved3 from EmojiInfo where catalog=? order by reserved3 desc limit 1", new String[]{String.valueOf(81)}, 2);
                if (cursorA != null && cursorA.moveToFirst()) {
                    i16 = cursorA.getInt(0);
                }
            } catch (Exception e16) {
                boolean z16 = x8.f182599a;
                m2.e("MicroMsg.emoji.EmojiInfoStorage", "getCustomEmojiMaxIndex :%s", c4.c(e16));
                if (cursorA != null) {
                }
            }
            return i16;
        } finally {
            if (cursorA != null) {
                cursorA.close();
            }
        }
    }

    public EmojiInfo d1(String str, String str2, int i16, int i17, int i18, String str3) {
        return g1(str, str2, i16, i17, i18, null, null, null, str3, 1);
    }

    public EmojiInfo e1(String str, String str2, int i16, int i17, int i18, String str3, String str4, String str5) {
        return g1(str, str2, i16, i17, i18, null, str3, str4, str5, 1);
    }

    public EmojiInfo g1(String str, String str2, int i16, int i17, int i18, String str3, String str4, String str5, String str6, int i19) {
        EmojiInfo emojiInfoX1;
        if (str == null || str.length() <= 0) {
            m2.f("MicroMsg.emoji.EmojiInfoStorage", "create assertion!, invalid md5", null);
            return null;
        }
        if (str.length() <= 0) {
            m2.f("MicroMsg.emoji.EmojiInfoStorage", "create assertion!, invalid md5", null);
            emojiInfoX1 = null;
        } else {
            emojiInfoX1 = X1(str);
            if (emojiInfoX1 == null) {
                nt1.b0.b();
                emojiInfoX1 = new EmojiInfo(nt1.b0.a());
                emojiInfoX1.field_catalog = i16;
            }
            emojiInfoX1.field_md5 = str;
            emojiInfoX1.field_svrid = str2;
            emojiInfoX1.field_type = i17;
            emojiInfoX1.field_size = i18;
            emojiInfoX1.field_state = 0;
            emojiInfoX1.field_reserved1 = str3;
            emojiInfoX1.field_reserved2 = str4;
            emojiInfoX1.field_app_id = str5;
            emojiInfoX1.field_temp = i19;
            emojiInfoX1.field_reserved4 = 0;
            if (!TextUtils.isEmpty(str6)) {
                emojiInfoX1.field_groupId = str6;
            }
        }
        emojiInfoX1.field_state = 3;
        if (!insert(emojiInfoX1)) {
            return null;
        }
        doNotify("create_emoji_info_notify");
        return emojiInfoX1;
    }

    @Override // ht4.l0
    public String getTableName() {
        return "EmojiInfo";
    }

    public List i2(int i16) {
        ArrayList arrayList = new ArrayList();
        StringBuilder sb6 = new StringBuilder(" select md5 from EmojiInfo");
        if (i16 == 1) {
            sb6.append(" where groupId = \"capture\"");
        } else {
            sb6.append(" where catalog = 81");
            ht4.e0 e0Var = EmojiInfo.f183366z2;
        }
        sb6.append(" and state = 4");
        Cursor cursorA = null;
        try {
            try {
                cursorA = this.f376137d.a(sb6.toString(), null, 2);
                if (cursorA != null && cursorA.moveToFirst()) {
                    do {
                        arrayList.add(cursorA.getString(0));
                    } while (cursorA.moveToNext());
                }
            } catch (Exception e16) {
                boolean z16 = x8.f182599a;
                m2.e("MicroMsg.emoji.EmojiInfoStorage", "get need to sync emoji MD5 list failed :%s", c4.c(e16));
                if (cursorA != null) {
                }
            }
            return arrayList;
        } finally {
            if (cursorA != null) {
                cursorA.close();
            }
        }
    }

    public boolean i3(List list) {
        xu4.a0 a0Var;
        long jB;
        if (list == null || list.size() <= 0) {
            return false;
        }
        i0 i0Var = this.f376137d;
        if (i0Var instanceof xu4.a0) {
            a0Var = (xu4.a0) i0Var;
            jB = a0Var.b(Thread.currentThread().getId());
        } else {
            a0Var = null;
            jB = -1;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            if (i0Var.d("EmojiInfo", "md5", ((EmojiInfo) it.next()).convertTo()) < 0) {
                if (a0Var != null) {
                    a0Var.h(jB);
                }
                return false;
            }
        }
        if (a0Var == null) {
            return true;
        }
        a0Var.h(jB);
        return true;
    }

    public boolean k3(int i16, int i17, List list) {
        long jB;
        xu4.a0 a0Var;
        long j16;
        m2.j("MicroMsg.emoji.EmojiInfoStorage", "[cpan] begin moveCustomEmojiByMd5: type=%d, position=%d", Integer.valueOf(i16), Integer.valueOf(i17));
        long jCurrentTimeMillis = System.currentTimeMillis();
        Cursor cursorA = null;
        if (list == null || list.size() == 0) {
            m2.j("MicroMsg.emoji.EmojiInfoStorage", "[cpan] moveCustomEmojiByMd5 failed. list is null", null);
            return false;
        }
        if (i17 < 0) {
            throw new IllegalArgumentException("Invalid position: " + i17);
        }
        i0 i0Var = this.f376137d;
        if (i0Var instanceof xu4.a0) {
            xu4.a0 a0Var2 = (xu4.a0) i0Var;
            jB = a0Var2.b(Thread.currentThread().getId());
            a0Var = a0Var2;
        } else {
            jB = -1;
            a0Var = null;
        }
        ArrayList arrayList = new ArrayList();
        StringBuilder sb6 = new StringBuilder("select md5 from EmojiInfo");
        if (i16 == 1) {
            sb6.append(" where groupId = \"capture\" order by idx asc ");
        } else {
            sb6.append(" where catalog = 81 order by reserved3 asc ");
        }
        try {
            try {
                cursorA = i0Var.a(sb6.toString(), null, 2);
                if (cursorA != null && cursorA.moveToFirst()) {
                    do {
                        arrayList.add(cursorA.getString(0));
                    } while (cursorA.moveToNext());
                }
                j16 = jCurrentTimeMillis;
            } catch (Exception e16) {
                j16 = jCurrentTimeMillis;
                boolean z16 = x8.f182599a;
                m2.e("MicroMsg.emoji.EmojiInfoStorage", "get download custom emoji MD5 list failed :%s", c4.c(e16));
                if (cursorA != null) {
                }
            }
            if (cursorA != null) {
                cursorA.close();
            }
            int size = arrayList.size();
            arrayList.removeAll(list);
            List listSubList = arrayList.subList(0, i17);
            List listSubList2 = arrayList.subList(i17, arrayList.size());
            ArrayList arrayList2 = new ArrayList();
            arrayList2.addAll(listSubList);
            arrayList2.addAll(list);
            arrayList2.addAll(listSubList2);
            m2.j("MicroMsg.emoji.EmojiInfoStorage", "Rearranged list: head.size: %d, md5List.size: %d, foot.size: %d", Integer.valueOf(listSubList.size()), Integer.valueOf(list.size()), Integer.valueOf(listSubList2.size()), Integer.valueOf(arrayList2.size()));
            if (size != arrayList2.size()) {
                throw new IllegalStateException("Whoops, we lost something? old size is " + size + ", new size is " + arrayList2.size());
            }
            Iterator it = arrayList2.iterator();
            int i18 = 1;
            while (it.hasNext()) {
                EmojiInfo emojiInfoX1 = X1((String) it.next());
                if (emojiInfoX1 != null && !x8.K0(emojiInfoX1.getMd5())) {
                    if (i16 != 1) {
                        emojiInfoX1.field_reserved3 = i18;
                    } else if (emojiInfoX1.o1() == b7.STATUS_SUCCESS) {
                        emojiInfoX1.field_idx = i18;
                    } else {
                        emojiInfoX1.field_idx = 0;
                    }
                    i18++;
                    if (i0Var.d("EmojiInfo", "md5", emojiInfoX1.convertTo()) < 0) {
                        if (a0Var != null) {
                            a0Var.h(jB);
                        }
                        m2.j("MicroMsg.emoji.EmojiInfoStorage", "[cpan] end moveCustomEmojiByMd5 user time:%d faild ", Long.valueOf(System.currentTimeMillis() - j16));
                        return false;
                    }
                }
            }
            if (a0Var != null) {
                a0Var.h(jB);
            }
            m2.j("MicroMsg.emoji.EmojiInfoStorage", "[cpan] end moveCustomEmojiByMd5 user time:%d succes. size:%d", Long.valueOf(System.currentTimeMillis() - j16), Integer.valueOf(list.size()));
            doNotify("event_update_emoji");
            return true;
        } catch (Throwable th6) {
            if (cursorA != null) {
                cursorA.close();
            }
            throw th6;
        }
    }

    public boolean m1(int i16) {
        StringBuilder sb6 = new StringBuilder("");
        sb6.append(i16);
        return this.f376137d.delete("EmojiInfo", "catalog=?", new String[]{sb6.toString()}) >= 0;
    }

    public boolean m3(int i16, List list) {
        return k3(i16, 0, list);
    }

    public List o2(int i16, boolean z16) {
        ArrayList arrayList = new ArrayList();
        StringBuilder sb6 = new StringBuilder("select * from EmojiInfo where catalog = ");
        sb6.append(i16);
        if (!z16) {
            sb6.append(" and state != 4");
        }
        sb6.append(" order by reserved3 asc ");
        Cursor cursorJ = this.f376137d.j(sb6.toString(), null);
        if (cursorJ != null) {
            if (cursorJ.moveToFirst()) {
                do {
                    EmojiInfo emojiInfo = new EmojiInfo();
                    emojiInfo.convertFrom(cursorJ);
                    arrayList.add(emojiInfo);
                } while (cursorJ.moveToNext());
            }
            cursorJ.close();
        }
        return arrayList;
    }

    public final List p3(InputStream[] inputStreamArr) throws ParserConfigurationException {
        ArrayList arrayList = new ArrayList();
        try {
            DocumentBuilder documentBuilderNewDocumentBuilder = DocumentBuilderFactory.newInstance().newDocumentBuilder();
            for (InputStream inputStream : inputStreamArr) {
                if (inputStream != null) {
                    NodeList elementsByTagName = documentBuilderNewDocumentBuilder.parse(inputStream).getDocumentElement().getElementsByTagName("catalog");
                    for (int i16 = 0; i16 < elementsByTagName.getLength(); i16++) {
                        Element element = (Element) elementsByTagName.item(i16);
                        int iIntValue = Integer.decode(element.getAttribute(d4.COL_ID)).intValue();
                        NodeList elementsByTagName2 = element.getElementsByTagName("emoji");
                        for (int i17 = 0; i17 < elementsByTagName2.getLength(); i17++) {
                            nt1.b0.b();
                            EmojiInfo emojiInfo = new EmojiInfo(nt1.b0.a());
                            Element element2 = (Element) elementsByTagName2.item(i17);
                            emojiInfo.field_md5 = element2.getAttribute("md5");
                            if (emojiInfo.G0()) {
                                emojiInfo.field_catalog = iIntValue;
                                emojiInfo.field_groupId = iIntValue + "";
                                emojiInfo.field_name = element2.getAttribute(TPReportKeys.PlayerStep.PLAYER_TRACK_NAME);
                                emojiInfo.field_type = Integer.decode(element2.getAttribute("type")).intValue();
                                Node firstChild = element2.getFirstChild();
                                String data = firstChild instanceof CharacterData ? ((CharacterData) firstChild).getData() : "";
                                if (emojiInfo.field_type == 4) {
                                    data = new String(Base64.decode(data, 0));
                                }
                                emojiInfo.field_content = data;
                                arrayList.add(emojiInfo);
                            }
                        }
                    }
                }
            }
        } catch (Exception e16) {
            m2.e("MicroMsg.emoji.EmojiInfoStorage", "parse xml error; " + e16.getMessage(), null);
        }
        return arrayList;
    }

    public boolean r1(String str) {
        if (str == null || str.length() != 32) {
            m2.f("MicroMsg.emoji.EmojiInfoStorage", "delete by md5 assertion", null);
            return false;
        }
        m2.j("MicroMsg.emoji.EmojiInfoStorage", "deleteByMd5: %s", str);
        int iDelete = this.f376137d.delete("EmojiInfo", "md5=?", new String[]{str});
        if (iDelete > 0) {
            doNotify("event_update_emoji");
        }
        return iDelete > 0;
    }

    public boolean v1(List list) {
        if (list == null || list.size() <= 0) {
            return false;
        }
        StringBuilder sb6 = new StringBuilder("UPDATE EmojiInfo  SET groupId=\"\" where md5 IN (");
        for (int i16 = 0; i16 < list.size(); i16++) {
            sb6.append("'" + ((String) list.get(i16)) + "'");
            if (i16 < list.size() - 1) {
                sb6.append(",");
            }
        }
        sb6.append(")");
        if (this.f376137d.i("EmojiInfo", sb6.toString())) {
            doNotify("delete_emoji_info_notify");
        }
        return true;
    }

    public List v2(String str) {
        ArrayList arrayList = new ArrayList();
        Cursor cursorA = null;
        try {
            try {
                cursorA = this.f376137d.a("select * from EmojiInfo where groupId=? and temp=? order by idx asc", new String[]{str, "0"}, 2);
                if (cursorA != null && cursorA.moveToFirst()) {
                    do {
                        nt1.b0.b();
                        EmojiInfo emojiInfo = new EmojiInfo(nt1.b0.a());
                        emojiInfo.convertFrom(cursorA);
                        arrayList.add(emojiInfo);
                    } while (cursorA.moveToNext());
                }
            } catch (Exception e16) {
                m2.s("MicroMsg.emoji.EmojiInfoStorage", "[getEmojiListByGroupId] Exception:%s", e16.toString());
                if (cursorA != null) {
                }
            }
            return arrayList;
        } finally {
            if (cursorA != null) {
                cursorA.close();
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x0034 A[PHI: r3 r9
  0x0034: PHI (r3v5 int) = (r3v2 int), (r3v8 int) binds: [B:49:0x005f, B:42:0x0032] A[DONT_GENERATE, DONT_INLINE]
  0x0034: PHI (r9v6 android.database.Cursor) = (r9v5 android.database.Cursor), (r9v7 android.database.Cursor) binds: [B:49:0x005f, B:42:0x0032] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0067  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public int x0(int r9) throws java.lang.Throwable {
        /*
            r8 = this;
            java.lang.String r0 = "MicroMsg.emoji.EmojiInfoStorage"
            java.lang.String r1 = "[countProductId]Count ProductId fail."
            java.lang.String r2 = "select count(*) from EmojiInfo where groupId= ? and temp=?"
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r4 = ""
            r3.<init>(r4)
            r3.append(r9)
            java.lang.String r9 = r3.toString()
            java.lang.String r3 = "0"
            java.lang.String[] r9 = new java.lang.String[]{r9, r3}
            r3 = 0
            r4 = 0
            ht4.i0 r5 = r8.f376137d     // Catch: java.lang.Throwable -> L38 java.lang.Exception -> L3a
            r6 = 2
            android.database.Cursor r9 = r5.a(r2, r9, r6)     // Catch: java.lang.Throwable -> L38 java.lang.Exception -> L3a
            if (r9 == 0) goto L32
            boolean r2 = r9.moveToFirst()     // Catch: java.lang.Exception -> L30 java.lang.Throwable -> L63
            if (r2 == 0) goto L32
            int r3 = r9.getInt(r3)     // Catch: java.lang.Exception -> L30 java.lang.Throwable -> L63
            goto L32
        L30:
            r2 = move-exception
            goto L3c
        L32:
            if (r9 == 0) goto L62
        L34:
            r9.close()
            goto L62
        L38:
            r0 = move-exception
            goto L65
        L3a:
            r2 = move-exception
            r9 = r4
        L3c:
            java.lang.String r5 = "exception:%s"
            r6 = 1
            java.lang.Object[] r6 = new java.lang.Object[r6]     // Catch: java.lang.Throwable -> L63
            boolean r7 = com.tencent.mm.sdk.platformtools.x8.f182599a     // Catch: java.lang.Throwable -> L63
            java.lang.String r7 = com.tencent.mm.sdk.platformtools.c4.c(r2)     // Catch: java.lang.Throwable -> L63
            r6[r3] = r7     // Catch: java.lang.Throwable -> L63
            com.tencent.mm.sdk.platformtools.m2.e(r0, r5, r6)     // Catch: java.lang.Throwable -> L63
            java.lang.StringBuilder r5 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L63
            r5.<init>(r1)     // Catch: java.lang.Throwable -> L63
            java.lang.String r1 = r2.getMessage()     // Catch: java.lang.Throwable -> L63
            r5.append(r1)     // Catch: java.lang.Throwable -> L63
            java.lang.String r1 = r5.toString()     // Catch: java.lang.Throwable -> L63
            com.tencent.mm.sdk.platformtools.m2.e(r0, r1, r4)     // Catch: java.lang.Throwable -> L63
            if (r9 == 0) goto L62
            goto L34
        L62:
            return r3
        L63:
            r0 = move-exception
            r4 = r9
        L65:
            if (r4 == 0) goto L6a
            r4.close()
        L6a:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: uu4.l.x0(int):int");
    }
}
