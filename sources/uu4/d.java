package uu4;

import com.tencent.mm.sdk.platformtools.c4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.emotion.EmojiGroupInfo;
import com.tencent.mm.storage.r4;
import ht4.i0;
import ht4.l0;
import java.util.List;
import rg0.j1;

/* loaded from: classes10.dex */
public class d extends l0 {

    /* renamed from: f */
    public static final String[] f376116f = {l0.getCreateSQLs(EmojiGroupInfo.F1, "EmojiGroupInfo")};

    /* renamed from: d */
    public final i0 f376117d;

    /* renamed from: e */
    public e f376118e;

    public d(i0 i0Var) {
        super(i0Var, EmojiGroupInfo.F1, "EmojiGroupInfo", null);
        this.f376117d = i0Var;
    }

    public static final String d1() {
        return " ( " + i2(2) + " and  ( status = '7' )  ) ";
    }

    public static final String i2(int i16) {
        return " ( type = '" + i16 + "' ) ";
    }

    public boolean G0() {
        return ((Boolean) j1.u().d().l(208912, Boolean.FALSE)).booleanValue();
    }

    /* JADX WARN: Removed duplicated region for block: B:66:0x005b A[PHI: r1
  0x005b: PHI (r1v5 android.database.Cursor) = (r1v4 android.database.Cursor), (r1v7 android.database.Cursor) binds: [B:65:0x0059, B:58:0x0037] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:70:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0082  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.util.ArrayList G1() throws java.lang.Throwable {
        /*
            r7 = this;
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            java.lang.String r1 = "select * from EmojiGroupInfo where  (type=?  and status=?) or (type=? and flag=?)  order by sort ASC,idx ASC,lastUseTime DESC"
            java.lang.String r2 = "2"
            java.lang.String r3 = "7"
            java.lang.String r4 = "1"
            java.lang.String r5 = "0"
            java.lang.String[] r2 = new java.lang.String[]{r2, r3, r4, r5}
            r3 = 0
            ht4.i0 r4 = r7.f376117d     // Catch: java.lang.Throwable -> L3a java.lang.Exception -> L3c
            r5 = 2
            android.database.Cursor r1 = r4.a(r1, r2, r5)     // Catch: java.lang.Throwable -> L3a java.lang.Exception -> L3c
            if (r1 == 0) goto L37
            boolean r2 = r1.moveToFirst()     // Catch: java.lang.Exception -> L35 java.lang.Throwable -> L7e
            if (r2 == 0) goto L37
        L23:
            com.tencent.mm.storage.emotion.EmojiGroupInfo r2 = new com.tencent.mm.storage.emotion.EmojiGroupInfo     // Catch: java.lang.Exception -> L35 java.lang.Throwable -> L7e
            r2.<init>()     // Catch: java.lang.Exception -> L35 java.lang.Throwable -> L7e
            r2.convertFrom(r1)     // Catch: java.lang.Exception -> L35 java.lang.Throwable -> L7e
            r0.add(r2)     // Catch: java.lang.Exception -> L35 java.lang.Throwable -> L7e
            boolean r2 = r1.moveToNext()     // Catch: java.lang.Exception -> L35 java.lang.Throwable -> L7e
            if (r2 != 0) goto L23
            goto L37
        L35:
            r2 = move-exception
            goto L3f
        L37:
            if (r1 == 0) goto L5e
            goto L5b
        L3a:
            r0 = move-exception
            goto L80
        L3c:
            r1 = move-exception
            r2 = r1
            r1 = r3
        L3f:
            java.lang.String r4 = "MicroMsg.emoji.EmojiGroupInfoStorage"
            java.lang.StringBuilder r5 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L7e
            r5.<init>()     // Catch: java.lang.Throwable -> L7e
            java.lang.String r6 = "get Panel EmojiGroupInfo."
            r5.append(r6)     // Catch: java.lang.Throwable -> L7e
            java.lang.String r2 = r2.getMessage()     // Catch: java.lang.Throwable -> L7e
            r5.append(r2)     // Catch: java.lang.Throwable -> L7e
            java.lang.String r2 = r5.toString()     // Catch: java.lang.Throwable -> L7e
            com.tencent.mm.sdk.platformtools.m2.e(r4, r2, r3)     // Catch: java.lang.Throwable -> L7e
            if (r1 == 0) goto L5e
        L5b:
            r1.close()
        L5e:
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            java.util.Iterator r0 = r0.iterator()
        L67:
            boolean r2 = r0.hasNext()
            if (r2 == 0) goto L7d
            java.lang.Object r2 = r0.next()
            com.tencent.mm.storage.emotion.EmojiGroupInfo r2 = (com.tencent.mm.storage.emotion.EmojiGroupInfo) r2
            int r3 = r2.field_type
            r4 = 3
            if (r3 != r4) goto L79
            goto L67
        L79:
            r1.add(r2)
            goto L67
        L7d:
            return r1
        L7e:
            r0 = move-exception
            r3 = r1
        L80:
            if (r3 == 0) goto L85
            r3.close()
        L85:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: uu4.d.G1():java.util.ArrayList");
    }

    /* JADX WARN: Removed duplicated region for block: B:187:0x01b3 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:202:? A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean J1(android.content.Context r18) {
        /*
            Method dump skipped, instructions count: 448
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: uu4.d.J1(android.content.Context):boolean");
    }

    @Override // ht4.l0, ht4.g0
    /* renamed from: K1 */
    public boolean insert(EmojiGroupInfo emojiGroupInfo) {
        if (emojiGroupInfo == null) {
            m2.f("MicroMsg.emoji.EmojiGroupInfoStorage", "insert assertion!,invalid emojigroup info.", null);
            return false;
        }
        emojiGroupInfo.field_lastUseTime = System.currentTimeMillis();
        emojiGroupInfo.field_sort = 1;
        emojiGroupInfo.field_lastUseTime = System.currentTimeMillis();
        emojiGroupInfo.field_flag &= -257;
        boolean zReplace = replace(emojiGroupInfo);
        if (zReplace) {
            boolean z16 = x8.f182599a;
            c2("event_update_group", 0, c4.b(true));
        }
        return zReplace;
    }

    /* JADX WARN: Not initialized variable reg: 12, insn: 0x0302: MOVE (r9 I:??[OBJECT, ARRAY]) = (r12 I:??[OBJECT, ARRAY]), block:B:350:0x0302 */
    /* JADX WARN: Removed duplicated region for block: B:228:0x008e A[PHI: r12
  0x008e: PHI (r12v3 android.database.Cursor) = (r12v2 android.database.Cursor), (r12v6 android.database.Cursor) binds: [B:227:0x008c, B:220:0x006c] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:232:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:253:0x0125  */
    /* JADX WARN: Removed duplicated region for block: B:254:0x012f  */
    /* JADX WARN: Removed duplicated region for block: B:257:0x017a  */
    /* JADX WARN: Removed duplicated region for block: B:258:0x017f  */
    /* JADX WARN: Removed duplicated region for block: B:267:0x01a7  */
    /* JADX WARN: Removed duplicated region for block: B:273:0x01b7  */
    /* JADX WARN: Removed duplicated region for block: B:276:0x01bc  */
    /* JADX WARN: Removed duplicated region for block: B:282:0x01d0  */
    /* JADX WARN: Removed duplicated region for block: B:308:0x022c A[PHI: r7 r9
  0x022c: PHI (r7v22 android.database.Cursor) = (r7v21 android.database.Cursor), (r7v24 android.database.Cursor), (r7v24 android.database.Cursor) binds: [B:307:0x022a, B:293:0x0204, B:289:0x01fe] A[DONT_GENERATE, DONT_INLINE]
  0x022c: PHI (r9v16 com.tencent.mm.storage.emotion.EmojiInfo) = 
  (r9v14 com.tencent.mm.storage.emotion.EmojiInfo)
  (r9v18 com.tencent.mm.storage.emotion.EmojiInfo)
  (r9v19 com.tencent.mm.storage.emotion.EmojiInfo)
 binds: [B:307:0x022a, B:293:0x0204, B:289:0x01fe] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:310:0x0231  */
    /* JADX WARN: Removed duplicated region for block: B:318:0x0255  */
    /* JADX WARN: Removed duplicated region for block: B:320:0x0258  */
    /* JADX WARN: Removed duplicated region for block: B:327:0x0286  */
    /* JADX WARN: Removed duplicated region for block: B:344:0x02e1  */
    /* JADX WARN: Removed duplicated region for block: B:352:0x0305  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void M1(java.util.ArrayList r27) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 856
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: uu4.d.M1(java.util.ArrayList):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:61:0x005d A[PHI: r7
  0x005d: PHI (r7v9 android.database.Cursor) = (r7v8 android.database.Cursor), (r7v10 android.database.Cursor) binds: [B:60:0x005b, B:53:0x0040] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0066  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean O0(java.lang.String r7) throws java.lang.Throwable {
        /*
            r6 = this;
            java.lang.String r0 = "Check GroupId Exist Faild."
            boolean r1 = android.text.TextUtils.isEmpty(r7)
            java.lang.String r2 = "MicroMsg.emoji.EmojiGroupInfoStorage"
            r3 = 0
            if (r1 == 0) goto L10
            java.lang.String r1 = "product id is null."
            com.tencent.mm.sdk.platformtools.m2.e(r2, r1, r3)
        L10:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r4 = "select count(*) from EmojiGroupInfo where productID = '"
            r1.<init>(r4)
            r1.append(r7)
            java.lang.String r7 = "' AND  ( status = '7' )  AND ( ( ( flag & 256 ) = 0 )  or ( flag is null ) ) "
            r1.append(r7)
            java.lang.String r7 = r1.toString()
            r1 = 0
            ht4.i0 r4 = r6.f376117d     // Catch: java.lang.Throwable -> L43 java.lang.Exception -> L45
            r5 = 2
            android.database.Cursor r7 = r4.a(r7, r3, r5)     // Catch: java.lang.Throwable -> L43 java.lang.Exception -> L45
            if (r7 == 0) goto L40
            boolean r4 = r7.moveToFirst()     // Catch: java.lang.Exception -> L3e java.lang.Throwable -> L61
            if (r4 == 0) goto L40
            int r0 = r7.getInt(r1)     // Catch: java.lang.Exception -> L3e java.lang.Throwable -> L61
            if (r0 <= 0) goto L3a
            r1 = 1
        L3a:
            r7.close()
            return r1
        L3e:
            r4 = move-exception
            goto L48
        L40:
            if (r7 == 0) goto L60
            goto L5d
        L43:
            r7 = move-exception
            goto L64
        L45:
            r7 = move-exception
            r4 = r7
            r7 = r3
        L48:
            java.lang.StringBuilder r5 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L61
            r5.<init>(r0)     // Catch: java.lang.Throwable -> L61
            java.lang.String r0 = r4.getMessage()     // Catch: java.lang.Throwable -> L61
            r5.append(r0)     // Catch: java.lang.Throwable -> L61
            java.lang.String r0 = r5.toString()     // Catch: java.lang.Throwable -> L61
            com.tencent.mm.sdk.platformtools.m2.e(r2, r0, r3)     // Catch: java.lang.Throwable -> L61
            if (r7 == 0) goto L60
        L5d:
            r7.close()
        L60:
            return r1
        L61:
            r0 = move-exception
            r3 = r7
            r7 = r0
        L64:
            if (r3 == 0) goto L69
            r3.close()
        L69:
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: uu4.d.O0(java.lang.String):boolean");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0025 A[PHI: r1 r3
  0x0025: PHI (r1v3 android.database.Cursor) = (r1v2 android.database.Cursor), (r1v4 android.database.Cursor) binds: [B:48:0x0042, B:41:0x0023] A[DONT_GENERATE, DONT_INLINE]
  0x0025: PHI (r3v3 int) = (r3v0 int), (r3v6 int) binds: [B:48:0x0042, B:41:0x0023] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:54:0x004a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public int R0() throws java.lang.Throwable {
        /*
            r7 = this;
            java.lang.String r0 = "Check GroupId Exist Faild."
            java.lang.String r1 = "select  count(*) from EmojiInfo where catalog=?"
            r2 = 0
            r3 = 0
            ht4.i0 r4 = r7.f376117d     // Catch: java.lang.Throwable -> L29 java.lang.Exception -> L2b
            r5 = 1
            java.lang.String[] r5 = new java.lang.String[r5]     // Catch: java.lang.Throwable -> L29 java.lang.Exception -> L2b
            java.lang.String r6 = "81"
            r5[r3] = r6     // Catch: java.lang.Throwable -> L29 java.lang.Exception -> L2b
            r6 = 2
            android.database.Cursor r1 = r4.a(r1, r5, r6)     // Catch: java.lang.Throwable -> L29 java.lang.Exception -> L2b
            if (r1 == 0) goto L23
            boolean r4 = r1.moveToFirst()     // Catch: java.lang.Exception -> L21 java.lang.Throwable -> L46
            if (r4 == 0) goto L23
            int r3 = r1.getInt(r3)     // Catch: java.lang.Exception -> L21 java.lang.Throwable -> L46
            goto L23
        L21:
            r4 = move-exception
            goto L2d
        L23:
            if (r1 == 0) goto L45
        L25:
            r1.close()
            goto L45
        L29:
            r0 = move-exception
            goto L48
        L2b:
            r4 = move-exception
            r1 = r2
        L2d:
            java.lang.String r5 = "MicroMsg.emoji.EmojiGroupInfoStorage"
            java.lang.StringBuilder r6 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L46
            r6.<init>(r0)     // Catch: java.lang.Throwable -> L46
            java.lang.String r0 = r4.getMessage()     // Catch: java.lang.Throwable -> L46
            r6.append(r0)     // Catch: java.lang.Throwable -> L46
            java.lang.String r0 = r6.toString()     // Catch: java.lang.Throwable -> L46
            com.tencent.mm.sdk.platformtools.m2.e(r5, r0, r2)     // Catch: java.lang.Throwable -> L46
            if (r1 == 0) goto L45
            goto L25
        L45:
            return r3
        L46:
            r0 = move-exception
            r2 = r1
        L48:
            if (r2 == 0) goto L4d
            r2.close()
        L4d:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: uu4.d.R0():int");
    }

    public boolean S0(String str) {
        boolean z16;
        if (x8.K0(str)) {
            z16 = false;
        } else {
            try {
                if (str.equals("com.tencent.xin.emoticon.tusiji")) {
                    str = "17";
                }
                EmojiGroupInfo emojiGroupInfoR1 = r1(str, true);
                if (emojiGroupInfoR1 != null && emojiGroupInfoR1.field_type != 3) {
                    if (this.f376117d.delete("EmojiGroupInfo", "productID=?", new String[]{emojiGroupInfoR1.field_productID}) > 0) {
                        z16 = true;
                    }
                }
            } catch (Exception e16) {
                m2.e("MicroMsg.emoji.EmojiGroupInfoStorage", "Delete By ProductId fail." + e16.getMessage(), null);
            }
            z16 = false;
        }
        if (z16) {
            c2("event_update_group", 0, c4.b(true));
            e eVar = this.f376118e;
            if (eVar != null) {
                ((r4) eVar).g("delete_group");
            }
            doNotify("delete_group");
            c2("delete_group_v3", 0, str);
        }
        return z16;
    }

    public void X1() {
        m2.j("MicroMsg.emoji.EmojiGroupInfoStorage", "recover heart begin", null);
        EmojiGroupInfo emojiGroupInfoR1 = r1(String.valueOf(18), false);
        if (emojiGroupInfoR1 == null) {
            emojiGroupInfoR1 = new EmojiGroupInfo();
        } else {
            m2.j("MicroMsg.emoji.EmojiGroupInfoStorage", "EmojiGroupInfo:%s", emojiGroupInfoR1.toString());
        }
        emojiGroupInfoR1.field_productID = String.valueOf(18);
        emojiGroupInfoR1.field_packName = "emoji_custom_group";
        emojiGroupInfoR1.field_type = 3;
        emojiGroupInfoR1.field_status = 0;
        emojiGroupInfoR1.field_packStatus = 1;
        emojiGroupInfoR1.field_flag = 0;
        replace(emojiGroupInfoR1);
        m2.j("MicroMsg.emoji.EmojiGroupInfoStorage", "recover heart end", null);
    }

    public final void c2(String str, int i16, Object obj) {
        e eVar = this.f376118e;
        if (eVar != null) {
            ((r4) eVar).g(str);
        }
        doNotify(str, i16, obj);
    }

    /* JADX WARN: Removed duplicated region for block: B:47:0x0042 A[PHI: r1
  0x0042: PHI (r1v5 android.database.Cursor) = (r1v4 android.database.Cursor), (r1v6 android.database.Cursor) binds: [B:53:0x0064, B:46:0x0040] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:59:0x006c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.util.ArrayList e1() throws java.lang.Throwable {
        /*
            r7 = this;
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "select * from EmojiGroupInfo where "
            r1.<init>(r2)
            java.lang.String r2 = d1()
            r1.append(r2)
            java.lang.String r2 = " order by sort ASC,lastUseTime DESC"
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            r2 = 0
            ht4.i0 r3 = r7.f376117d     // Catch: java.lang.Throwable -> L46 java.lang.Exception -> L48
            r4 = 2
            android.database.Cursor r1 = r3.a(r1, r2, r4)     // Catch: java.lang.Throwable -> L46 java.lang.Exception -> L48
            if (r1 == 0) goto L40
            boolean r3 = r1.moveToFirst()     // Catch: java.lang.Exception -> L3e java.lang.Throwable -> L68
            if (r3 == 0) goto L40
        L2c:
            com.tencent.mm.storage.emotion.EmojiGroupInfo r3 = new com.tencent.mm.storage.emotion.EmojiGroupInfo     // Catch: java.lang.Exception -> L3e java.lang.Throwable -> L68
            r3.<init>()     // Catch: java.lang.Exception -> L3e java.lang.Throwable -> L68
            r3.convertFrom(r1)     // Catch: java.lang.Exception -> L3e java.lang.Throwable -> L68
            r0.add(r3)     // Catch: java.lang.Exception -> L3e java.lang.Throwable -> L68
            boolean r3 = r1.moveToNext()     // Catch: java.lang.Exception -> L3e java.lang.Throwable -> L68
            if (r3 != 0) goto L2c
            goto L40
        L3e:
            r3 = move-exception
            goto L4a
        L40:
            if (r1 == 0) goto L67
        L42:
            r1.close()
            goto L67
        L46:
            r0 = move-exception
            goto L6a
        L48:
            r3 = move-exception
            r1 = r2
        L4a:
            java.lang.String r4 = "MicroMsg.emoji.EmojiGroupInfoStorage"
            java.lang.StringBuilder r5 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L68
            r5.<init>()     // Catch: java.lang.Throwable -> L68
            java.lang.String r6 = "get all group fail."
            r5.append(r6)     // Catch: java.lang.Throwable -> L68
            java.lang.String r3 = r3.getMessage()     // Catch: java.lang.Throwable -> L68
            r5.append(r3)     // Catch: java.lang.Throwable -> L68
            java.lang.String r3 = r5.toString()     // Catch: java.lang.Throwable -> L68
            com.tencent.mm.sdk.platformtools.m2.e(r4, r3, r2)     // Catch: java.lang.Throwable -> L68
            if (r1 == 0) goto L67
            goto L42
        L67:
            return r0
        L68:
            r0 = move-exception
            r2 = r1
        L6a:
            if (r2 == 0) goto L6f
            r2.close()
        L6f:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: uu4.d.e1():java.util.ArrayList");
    }

    /* JADX WARN: Removed duplicated region for block: B:49:0x0059 A[PHI: r1
  0x0059: PHI (r1v5 android.database.Cursor) = (r1v4 android.database.Cursor), (r1v6 android.database.Cursor) binds: [B:55:0x007b, B:48:0x0057] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0083  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.util.HashMap g1() throws java.lang.Throwable {
        /*
            r8 = this;
            java.util.HashMap r0 = new java.util.HashMap
            r0.<init>()
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "select * from EmojiGroupInfo where "
            r1.<init>(r2)
            java.lang.String r2 = d1()
            r1.append(r2)
            java.lang.String r2 = " order by sort ASC,lastUseTime DESC"
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            r2 = 0
            ht4.i0 r3 = r8.f376117d     // Catch: java.lang.Throwable -> L5d java.lang.Exception -> L5f
            r4 = 2
            android.database.Cursor r1 = r3.a(r1, r2, r4)     // Catch: java.lang.Throwable -> L5d java.lang.Exception -> L5f
            if (r1 == 0) goto L57
            boolean r3 = r1.moveToFirst()     // Catch: java.lang.Exception -> L55 java.lang.Throwable -> L7f
            if (r3 == 0) goto L57
            com.tencent.mm.storage.j4 r3 = new com.tencent.mm.storage.j4     // Catch: java.lang.Exception -> L55 java.lang.Throwable -> L7f
            r3.<init>()     // Catch: java.lang.Exception -> L55 java.lang.Throwable -> L7f
            java.lang.String r4 = "productID"
            int r4 = r1.getColumnIndex(r4)     // Catch: java.lang.Exception -> L55 java.lang.Throwable -> L7f
            java.lang.String r5 = "packName"
            int r5 = r1.getColumnIndex(r5)     // Catch: java.lang.Exception -> L55 java.lang.Throwable -> L7f
        L3d:
            java.lang.String r6 = r1.getString(r4)     // Catch: java.lang.Exception -> L55 java.lang.Throwable -> L7f
            java.lang.String r7 = r1.getString(r5)     // Catch: java.lang.Exception -> L55 java.lang.Throwable -> L7f
            r3.f183523a = r7     // Catch: java.lang.Exception -> L55 java.lang.Throwable -> L7f
            r7 = 7
            r3.a(r7)     // Catch: java.lang.Exception -> L55 java.lang.Throwable -> L7f
            r0.put(r6, r3)     // Catch: java.lang.Exception -> L55 java.lang.Throwable -> L7f
            boolean r6 = r1.moveToNext()     // Catch: java.lang.Exception -> L55 java.lang.Throwable -> L7f
            if (r6 != 0) goto L3d
            goto L57
        L55:
            r3 = move-exception
            goto L61
        L57:
            if (r1 == 0) goto L7e
        L59:
            r1.close()
            goto L7e
        L5d:
            r0 = move-exception
            goto L81
        L5f:
            r3 = move-exception
            r1 = r2
        L61:
            java.lang.String r4 = "MicroMsg.emoji.EmojiGroupInfoStorage"
            java.lang.StringBuilder r5 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L7f
            r5.<init>()     // Catch: java.lang.Throwable -> L7f
            java.lang.String r6 = "get download group map failed."
            r5.append(r6)     // Catch: java.lang.Throwable -> L7f
            java.lang.String r3 = r3.getMessage()     // Catch: java.lang.Throwable -> L7f
            r5.append(r3)     // Catch: java.lang.Throwable -> L7f
            java.lang.String r3 = r5.toString()     // Catch: java.lang.Throwable -> L7f
            com.tencent.mm.sdk.platformtools.m2.e(r4, r3, r2)     // Catch: java.lang.Throwable -> L7f
            if (r1 == 0) goto L7e
            goto L59
        L7e:
            return r0
        L7f:
            r0 = move-exception
            r2 = r1
        L81:
            if (r2 == 0) goto L86
            r2.close()
        L86:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: uu4.d.g1():java.util.HashMap");
    }

    @Override // ht4.l0
    public String getTableName() {
        return "EmojiGroupInfo";
    }

    public EmojiGroupInfo m1(String str) {
        return r1(str, false);
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0098 A[PHI: r0 r13
  0x0098: PHI (r0v16 int) = (r0v14 int), (r0v23 int) binds: [B:99:0x0096, B:91:0x006c] A[DONT_GENERATE, DONT_INLINE]
  0x0098: PHI (r13v3 android.database.Cursor) = (r13v2 android.database.Cursor), (r13v4 android.database.Cursor) binds: [B:99:0x0096, B:91:0x006c] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:125:0x00a2 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:129:0x002f A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:90:0x006b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean o2() throws java.lang.Throwable {
        /*
            r17 = this;
            r1 = r17
            ht4.i0 r2 = r1.f376117d
            boolean r0 = r2 instanceof xu4.a0
            r3 = 0
            if (r0 == 0) goto L1b
            r0 = r2
            xu4.a0 r0 = (xu4.a0) r0
            java.lang.Thread r4 = java.lang.Thread.currentThread()
            long r4 = r4.getId()
            long r4 = r0.b(r4)
            r5 = r4
            r4 = r0
            goto L1f
        L1b:
            r4 = -1
            r5 = r4
            r4 = r3
        L1f:
            java.util.ArrayList r0 = r17.e1()
            boolean r7 = r0.isEmpty()
            r8 = 1
            r9 = 0
            if (r7 != 0) goto Lbf
            java.util.Iterator r7 = r0.iterator()
        L2f:
            boolean r0 = r7.hasNext()
            if (r0 == 0) goto Lbf
            java.lang.Object r0 = r7.next()
            r10 = r0
            com.tencent.mm.storage.emotion.EmojiGroupInfo r10 = (com.tencent.mm.storage.emotion.EmojiGroupInfo) r10
            if (r10 == 0) goto L2f
            java.lang.String r0 = r10.field_productID
            boolean r0 = com.tencent.mm.sdk.platformtools.x8.K0(r0)
            if (r0 != 0) goto L2f
            java.lang.String r0 = r10.field_productID
            java.lang.String r11 = "MicroMsg.emoji.EmojiGroupInfoStorage"
            java.lang.String r12 = "[countProductId]Count ProductId fail."
            java.lang.System.currentTimeMillis()
            java.lang.String r13 = "select count(*) from EmojiInfo where groupId= ? and temp=?"
            java.lang.String r14 = "0"
            java.lang.String[] r0 = new java.lang.String[]{r0, r14}
            r14 = 2
            android.database.Cursor r13 = r2.a(r13, r0, r14)     // Catch: java.lang.Throwable -> L6f java.lang.Exception -> L71
            if (r13 == 0) goto L6b
            boolean r0 = r13.moveToFirst()     // Catch: java.lang.Exception -> L69 java.lang.Throwable -> Lb7
            if (r0 == 0) goto L6b
            int r0 = r13.getInt(r9)     // Catch: java.lang.Exception -> L69 java.lang.Throwable -> Lb7
            goto L6c
        L69:
            r0 = move-exception
            goto L73
        L6b:
            r0 = r9
        L6c:
            if (r13 == 0) goto L9b
            goto L98
        L6f:
            r0 = move-exception
            goto Lb9
        L71:
            r0 = move-exception
            r13 = r3
        L73:
            java.lang.String r14 = "exception:%s"
            java.lang.Object[] r15 = new java.lang.Object[r8]     // Catch: java.lang.Throwable -> Lb7
            boolean r16 = com.tencent.mm.sdk.platformtools.x8.f182599a     // Catch: java.lang.Throwable -> Lb7
            java.lang.String r16 = com.tencent.mm.sdk.platformtools.c4.c(r0)     // Catch: java.lang.Throwable -> Lb7
            r15[r9] = r16     // Catch: java.lang.Throwable -> Lb7
            com.tencent.mm.sdk.platformtools.m2.e(r11, r14, r15)     // Catch: java.lang.Throwable -> Lb7
            java.lang.StringBuilder r14 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> Lb7
            r14.<init>(r12)     // Catch: java.lang.Throwable -> Lb7
            java.lang.String r0 = r0.getMessage()     // Catch: java.lang.Throwable -> Lb7
            r14.append(r0)     // Catch: java.lang.Throwable -> Lb7
            java.lang.String r0 = r14.toString()     // Catch: java.lang.Throwable -> Lb7
            com.tencent.mm.sdk.platformtools.m2.e(r11, r0, r3)     // Catch: java.lang.Throwable -> Lb7
            r0 = r9
            if (r13 == 0) goto L9b
        L98:
            r13.close()
        L9b:
            java.lang.System.currentTimeMillis()
            int r11 = r10.field_count
            if (r11 == r0) goto L2f
            r10.field_count = r0
            android.content.ContentValues r0 = r10.convertTo()
            java.lang.String r10 = r10.field_productID
            java.lang.String[] r10 = new java.lang.String[]{r10}
            java.lang.String r11 = "EmojiGroupInfo"
            java.lang.String r12 = "productID=?"
            r2.e(r11, r0, r12, r10)
            goto L2f
        Lb7:
            r0 = move-exception
            r3 = r13
        Lb9:
            if (r3 == 0) goto Lbe
            r3.close()
        Lbe:
            throw r0
        Lbf:
            r0 = -1
            if (r4 == 0) goto Lc7
            int r2 = r4.h(r5)
            goto Lc8
        Lc7:
            r2 = r0
        Lc8:
            boolean r3 = com.tencent.mm.sdk.platformtools.x8.f182599a
            java.lang.String r3 = com.tencent.mm.sdk.platformtools.c4.b(r8)
            java.lang.String r4 = "event_update_group"
            r1.c2(r4, r9, r3)
            if (r2 <= r0) goto Ld6
            goto Ld7
        Ld6:
            r8 = r9
        Ld7:
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: uu4.d.o2():boolean");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0062 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0067  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public com.tencent.mm.storage.emotion.EmojiGroupInfo r1(java.lang.String r8, boolean r9) {
        /*
            r7 = this;
            java.lang.String r0 = "get getEmojiGroupInof fail. product id is"
            java.lang.String r1 = "select * from EmojiGroupInfo where productID= ?"
            r2 = 0
            ht4.i0 r3 = r7.f376117d     // Catch: java.lang.Throwable -> L30 java.lang.Exception -> L32
            java.lang.String[] r4 = new java.lang.String[]{r8}     // Catch: java.lang.Throwable -> L30 java.lang.Exception -> L32
            r5 = 2
            android.database.Cursor r1 = r3.a(r1, r4, r5)     // Catch: java.lang.Throwable -> L30 java.lang.Exception -> L32
            if (r1 == 0) goto L29
            boolean r3 = r1.moveToFirst()     // Catch: java.lang.Exception -> L26 java.lang.Throwable -> L63
            if (r3 == 0) goto L29
            com.tencent.mm.storage.emotion.EmojiGroupInfo r3 = new com.tencent.mm.storage.emotion.EmojiGroupInfo     // Catch: java.lang.Exception -> L26 java.lang.Throwable -> L63
            r3.<init>()     // Catch: java.lang.Exception -> L26 java.lang.Throwable -> L63
            r3.convertFrom(r1)     // Catch: java.lang.Exception -> L24 java.lang.Throwable -> L63
            r1.close()
            return r3
        L24:
            r4 = move-exception
            goto L35
        L26:
            r4 = move-exception
            r3 = r2
            goto L35
        L29:
            if (r1 == 0) goto L2e
            r1.close()
        L2e:
            r3 = r2
            goto L57
        L30:
            r8 = move-exception
            goto L65
        L32:
            r4 = move-exception
            r1 = r2
            r3 = r1
        L35:
            java.lang.String r5 = "MicroMsg.emoji.EmojiGroupInfoStorage"
            java.lang.StringBuilder r6 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L63
            r6.<init>(r0)     // Catch: java.lang.Throwable -> L63
            r6.append(r8)     // Catch: java.lang.Throwable -> L63
            java.lang.String r8 = " "
            r6.append(r8)     // Catch: java.lang.Throwable -> L63
            java.lang.String r8 = r4.getMessage()     // Catch: java.lang.Throwable -> L63
            r6.append(r8)     // Catch: java.lang.Throwable -> L63
            java.lang.String r8 = r6.toString()     // Catch: java.lang.Throwable -> L63
            com.tencent.mm.sdk.platformtools.m2.e(r5, r8, r2)     // Catch: java.lang.Throwable -> L63
            if (r1 == 0) goto L57
            r1.close()
        L57:
            if (r3 != 0) goto L62
            if (r9 == 0) goto L5c
            return r2
        L5c:
            com.tencent.mm.storage.emotion.EmojiGroupInfo r8 = new com.tencent.mm.storage.emotion.EmojiGroupInfo
            r8.<init>()
            return r8
        L62:
            return r3
        L63:
            r8 = move-exception
            r2 = r1
        L65:
            if (r2 == 0) goto L6a
            r2.close()
        L6a:
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: uu4.d.r1(java.lang.String, boolean):com.tencent.mm.storage.emotion.EmojiGroupInfo");
    }

    /* JADX WARN: Removed duplicated region for block: B:53:0x0072 A[PHI: r7
  0x0072: PHI (r7v5 android.database.Cursor) = (r7v4 android.database.Cursor), (r7v6 android.database.Cursor) binds: [B:59:0x0094, B:52:0x0070] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:65:0x009c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.util.ArrayList v1(int r7) throws java.lang.Throwable {
        /*
            r6 = this;
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "select * from EmojiGroupInfo where sync > 0  or "
            r1.<init>(r2)
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = " ( "
            r2.<init>(r3)
            r3 = 1
            java.lang.String r3 = i2(r3)
            r2.append(r3)
            java.lang.String r3 = " and ( ( ( flag & 256 ) = 0 )  or ( flag is null ) )  ) "
            r2.append(r3)
            java.lang.String r2 = r2.toString()
            r1.append(r2)
            java.lang.String r2 = " or  ( recommand = '1' )  order by sort ASC,idx ASC,lastUseTime DESC limit "
            r1.append(r2)
            r1.append(r7)
            java.lang.String r7 = r1.toString()
            r1 = 0
            ht4.i0 r2 = r6.f376117d     // Catch: java.lang.Throwable -> L76 java.lang.Exception -> L78
            r3 = 2
            android.database.Cursor r7 = r2.a(r7, r1, r3)     // Catch: java.lang.Throwable -> L76 java.lang.Exception -> L78
            if (r7 == 0) goto L70
            boolean r2 = r7.moveToFirst()     // Catch: java.lang.Exception -> L6e java.lang.Throwable -> L98
            if (r2 == 0) goto L70
        L43:
            com.tencent.mm.storage.emotion.EmojiGroupInfo r2 = new com.tencent.mm.storage.emotion.EmojiGroupInfo     // Catch: java.lang.Exception -> L6e java.lang.Throwable -> L98
            r2.<init>()     // Catch: java.lang.Exception -> L6e java.lang.Throwable -> L98
            r2.convertFrom(r7)     // Catch: java.lang.Exception -> L6e java.lang.Throwable -> L98
            r0.add(r2)     // Catch: java.lang.Exception -> L6e java.lang.Throwable -> L98
            java.lang.String r3 = r2.field_productID     // Catch: java.lang.Exception -> L6e java.lang.Throwable -> L98
            r4 = 17
            java.lang.String r4 = java.lang.String.valueOf(r4)     // Catch: java.lang.Exception -> L6e java.lang.Throwable -> L98
            boolean r3 = com.tencent.mm.sdk.platformtools.x8.D0(r3, r4)     // Catch: java.lang.Exception -> L6e java.lang.Throwable -> L98
            if (r3 == 0) goto L67
            android.content.Context r3 = com.tencent.mm.sdk.platformtools.a3.f181960a     // Catch: java.lang.Exception -> L6e java.lang.Throwable -> L98
            r4 = 2131760493(0x7f10156d, float:1.9152008E38)
            java.lang.String r3 = r3.getString(r4)     // Catch: java.lang.Exception -> L6e java.lang.Throwable -> L98
            r2.field_packName = r3     // Catch: java.lang.Exception -> L6e java.lang.Throwable -> L98
        L67:
            boolean r2 = r7.moveToNext()     // Catch: java.lang.Exception -> L6e java.lang.Throwable -> L98
            if (r2 != 0) goto L43
            goto L70
        L6e:
            r2 = move-exception
            goto L7a
        L70:
            if (r7 == 0) goto L97
        L72:
            r7.close()
            goto L97
        L76:
            r0 = move-exception
            goto L9a
        L78:
            r2 = move-exception
            r7 = r1
        L7a:
            java.lang.String r3 = "MicroMsg.emoji.EmojiGroupInfoStorage"
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L98
            r4.<init>()     // Catch: java.lang.Throwable -> L98
            java.lang.String r5 = "get Panel EmojiGroupInfo."
            r4.append(r5)     // Catch: java.lang.Throwable -> L98
            java.lang.String r2 = r2.getMessage()     // Catch: java.lang.Throwable -> L98
            r4.append(r2)     // Catch: java.lang.Throwable -> L98
            java.lang.String r2 = r4.toString()     // Catch: java.lang.Throwable -> L98
            com.tencent.mm.sdk.platformtools.m2.e(r3, r2, r1)     // Catch: java.lang.Throwable -> L98
            if (r7 == 0) goto L97
            goto L72
        L97:
            return r0
        L98:
            r0 = move-exception
            r1 = r7
        L9a:
            if (r1 == 0) goto L9f
            r1.close()
        L9f:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: uu4.d.v1(int):java.util.ArrayList");
    }

    public boolean v2(List list) {
        long jB;
        xu4.a0 a0Var;
        if (list == null || list.size() <= 0) {
            return false;
        }
        i0 i0Var = this.f376117d;
        if (i0Var instanceof xu4.a0) {
            a0Var = (xu4.a0) i0Var;
            jB = a0Var.b(Thread.currentThread().getId());
            m2.j("MicroMsg.emoji.EmojiGroupInfoStorage", "surround updateList in a transaction, ticket = %d", Long.valueOf(jB));
        } else {
            jB = -1;
            a0Var = null;
        }
        for (int i16 = 0; i16 < list.size(); i16++) {
            EmojiGroupInfo emojiGroupInfo = (EmojiGroupInfo) list.get(i16);
            String str = emojiGroupInfo.field_productID;
            replace(emojiGroupInfo);
        }
        if (a0Var != null) {
            a0Var.h(jB);
            m2.j("MicroMsg.emoji.EmojiGroupInfoStorage", "end updateList transaction", null);
        }
        boolean z16 = x8.f182599a;
        c2("event_update_group", 0, c4.b(true));
        return true;
    }

    public final String x0() {
        return i2(1) + " or " + i2(3) + " or " + i2(2) + " or " + i2(256);
    }
}
