package com.tencent.mm.smiley;

import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.vfs.r6;
import com.tencent.mm.vfs.w6;
import java.io.DataInputStream;
import java.io.IOException;
import java.util.Iterator;
import java.util.LinkedList;

/* loaded from: classes10.dex */
public final class p0 {

    /* renamed from: d */
    public static boolean f182848d;

    /* renamed from: e */
    public static final String f182849e;

    /* renamed from: f */
    public static final String f182850f;

    /* renamed from: g */
    public static final String f182851g;

    /* renamed from: h */
    public static final oh5.g f182852h;

    /* renamed from: a */
    public f0 f182853a = new f0();

    /* renamed from: b */
    public j0 f182854b;

    /* renamed from: c */
    public boolean f182855c;

    static {
        String str = vj0.b.Y() + "app_font";
        f182849e = str;
        f182850f = str + "/color_emoji_new";
        f182851g = str + "/color_emoji";
        f182852h = oh5.h.a(g0.f182775d);
    }

    public p0(kotlin.jvm.internal.i iVar) {
    }

    public static final p0 g() {
        return k0.f182819a;
    }

    public final void a(String str, boolean z16) throws Throwable {
        r6 r6Var = new r6(f182849e);
        if (r6Var.x()) {
            r6Var.l();
        }
        if (!r6Var.m()) {
            r6Var.H();
        }
        String str2 = f182850f;
        w6.c(str, str2);
        m2.j("MicroMsg.EmojiResProcessor", "copyColorEmojiFile from " + str + " to " + str2 + ", tryReCheck=[" + z16 + ']', null);
        if (z16 && a3.q()) {
            m2.j("MicroMsg.EmojiResProcessor", "copyColorEmojiFile: try checkEntireCurrentEmojiFile", null);
            String strMa = ((qw.a) ((rw.r) bv4.n0.c(rw.r.class))).ma(37, 8);
            String strQ = w6.q(str2);
            if (kotlin.jvm.internal.o.b(strMa, strQ)) {
                m2.j("MicroMsg.EmojiResProcessor", "checkEntireCurrentEmojiFile: md5 match success", null);
                return;
            }
            m2.j("MicroMsg.EmojiResProcessor", "checkEntireCurrentEmojiFile: md5 match failed, originMd5:" + strMa + ", currentMd5:" + strQ, null);
            a(((qw.a) ((rw.r) bv4.n0.c(rw.r.class))).fa(37, 8), false);
        }
    }

    public final void b() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        r6 r6Var = new r6(f182849e);
        if (r6Var.x()) {
            r6Var.l();
        }
        if (!r6Var.m()) {
            r6Var.H();
        }
        w6.c("assets:///color_emoji", f182851g);
        this.f182855c = true;
        m2.j("MicroMsg.EmojiResProcessor", "copyOldColorEmojiFileFromAsset from asset. use time:" + (System.currentTimeMillis() - jCurrentTimeMillis) + " ms", null);
    }

    public final j0 c(DataInputStream dis) {
        kotlin.jvm.internal.o.g(dis, "dis");
        return new j0(dis.readInt(), dis.readLong(), dis.readInt());
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:87:0x005b A[PHI: r4
  0x005b: PHI (r4v6 java.io.DataInputStream) = (r4v5 java.io.DataInputStream), (r4v7 java.io.DataInputStream) binds: [B:86:0x0059, B:93:0x006d] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0077  */
    /* JADX WARN: Type inference failed for: r11v0, types: [java.lang.Object, java.lang.String] */
    /* JADX WARN: Type inference failed for: r11v3 */
    /* JADX WARN: Type inference failed for: r11v5 */
    /* JADX WARN: Type inference failed for: r11v6 */
    /* JADX WARN: Type inference failed for: r11v7, types: [java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r11v8, types: [java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r11v9, types: [java.io.InputStream] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final com.tencent.mm.smiley.j0 d(java.lang.String r11) throws java.lang.Throwable {
        /*
            r10 = this;
            java.lang.String r0 = ""
            java.lang.String r1 = "MicroMsg.EmojiResProcessor"
            java.lang.String r2 = "filePath"
            kotlin.jvm.internal.o.g(r11, r2)
            boolean r2 = com.tencent.mm.vfs.w6.k(r11)
            r3 = 0
            if (r2 == 0) goto L7b
            r2 = 0
            java.io.InputStream r11 = com.tencent.mm.vfs.w6.F(r11)     // Catch: java.lang.Throwable -> L48 java.lang.Exception -> L4b java.io.IOException -> L5f
            java.io.DataInputStream r4 = new java.io.DataInputStream     // Catch: java.lang.Throwable -> L3a java.lang.Exception -> L3e java.io.IOException -> L43
            r4.<init>(r11)     // Catch: java.lang.Throwable -> L3a java.lang.Exception -> L3e java.io.IOException -> L43
            int r2 = r4.readInt()     // Catch: java.lang.Throwable -> L34 java.lang.Exception -> L36 java.io.IOException -> L38
            long r5 = r4.readLong()     // Catch: java.lang.Throwable -> L34 java.lang.Exception -> L36 java.io.IOException -> L38
            int r7 = r4.readInt()     // Catch: java.lang.Throwable -> L34 java.lang.Exception -> L36 java.io.IOException -> L38
            com.tencent.mm.smiley.j0 r8 = new com.tencent.mm.smiley.j0     // Catch: java.lang.Throwable -> L34 java.lang.Exception -> L36 java.io.IOException -> L38
            r8.<init>(r2, r5, r7)     // Catch: java.lang.Throwable -> L34 java.lang.Exception -> L36 java.io.IOException -> L38
            if (r11 == 0) goto L30
            r11.close()
        L30:
            r4.close()
            return r8
        L34:
            r0 = move-exception
            goto L3c
        L36:
            r2 = move-exception
            goto L4f
        L38:
            r2 = move-exception
            goto L63
        L3a:
            r0 = move-exception
            r4 = r2
        L3c:
            r2 = r11
            goto L70
        L3e:
            r4 = move-exception
            r9 = r4
            r4 = r2
            r2 = r9
            goto L4f
        L43:
            r4 = move-exception
            r9 = r4
            r4 = r2
            r2 = r9
            goto L63
        L48:
            r0 = move-exception
            r4 = r2
            goto L70
        L4b:
            r11 = move-exception
            r4 = r2
            r2 = r11
            r11 = r4
        L4f:
            java.lang.Object[] r5 = new java.lang.Object[r3]     // Catch: java.lang.Throwable -> L34
            com.tencent.mm.sdk.platformtools.m2.n(r1, r2, r0, r5)     // Catch: java.lang.Throwable -> L34
            if (r11 == 0) goto L59
            r11.close()
        L59:
            if (r4 == 0) goto L7b
        L5b:
            r4.close()
            goto L7b
        L5f:
            r11 = move-exception
            r4 = r2
            r2 = r11
            r11 = r4
        L63:
            java.lang.Object[] r5 = new java.lang.Object[r3]     // Catch: java.lang.Throwable -> L34
            com.tencent.mm.sdk.platformtools.m2.n(r1, r2, r0, r5)     // Catch: java.lang.Throwable -> L34
            if (r11 == 0) goto L6d
            r11.close()
        L6d:
            if (r4 == 0) goto L7b
            goto L5b
        L70:
            if (r2 == 0) goto L75
            r2.close()
        L75:
            if (r4 == 0) goto L7a
            r4.close()
        L7a:
            throw r0
        L7b:
            com.tencent.mm.smiley.j0 r11 = new com.tencent.mm.smiley.j0
            r0 = 0
            r11.<init>(r3, r0, r3)
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.smiley.p0.d(java.lang.String):com.tencent.mm.smiley.j0");
    }

    public final a2 e(int i16) {
        boolean z16 = false;
        if (57345 <= i16 && i16 < 58680) {
            z16 = true;
        }
        if (!z16) {
            return null;
        }
        b1 b1Var = (b1) m.f182826a.f182847e.f182734b.get(i16, null);
        z0 z0Var = b1Var != null ? ((b) b1Var).f182733a : null;
        if (z0Var instanceof a2) {
            return (a2) z0Var;
        }
        return null;
    }

    public final long f() {
        j0 j0Var = this.f182854b;
        if (j0Var != null) {
            return j0Var.f182807b;
        }
        return 0L;
    }

    public final int h(String str, int i16, int i17) {
        if (((Boolean) ((oh5.n) f182852h).getValue()).booleanValue()) {
            if (!f182848d) {
                return i17;
            }
            if ((str == null || str.length() == 0) || i16 < 0 || i17 <= 0) {
                return 0;
            }
            if (str.length() <= i17) {
                return str.length();
            }
            kotlin.jvm.internal.f0 f0Var = new kotlin.jvm.internal.f0();
            f0Var.f292775d = -1;
            m.f182826a.a(str, i16, str.length(), new m0(i17, f0Var));
            if (f0Var.f292775d == -1) {
                f0Var.f292775d = i17;
            }
            return f0Var.f292775d + 1;
        }
        if (!f182848d) {
            return i17;
        }
        if (str != null) {
            if (!(str.length() == 0) && i16 >= 0 && i17 > 0) {
                if (str.length() <= i17) {
                    return str.length();
                }
                kotlin.jvm.internal.f0 f0Var2 = new kotlin.jvm.internal.f0();
                f0Var2.f292775d = i16;
                kotlin.jvm.internal.f0 f0Var3 = new kotlin.jvm.internal.f0();
                f0Var3.f292775d = -1;
                while (true) {
                    int i18 = f0Var2.f292775d;
                    if (i18 >= i17) {
                        break;
                    }
                    p pVar = m.f182826a;
                    if (pVar.f182847e.f182734b.get(str.codePointAt(i18)) != null) {
                        pVar.a(str, f0Var2.f292775d, str.length(), new l0(i17, f0Var3, f0Var2));
                    } else {
                        f0Var3.f292775d = f0Var2.f292775d;
                    }
                    f0Var2.f292775d++;
                }
                if (f0Var3.f292775d == -1) {
                    f0Var3.f292775d = i16 + 1;
                }
                return f0Var3.f292775d + 1;
            }
        }
        return 0;
    }

    public final boolean i(DataInputStream dataInputStream, j0 j0Var, boolean z16) throws IOException {
        int i16 = j0Var != null ? j0Var.f182808c : 0;
        if (j0Var == null || i16 <= 0) {
            return false;
        }
        byte[] bArr = new byte[i16];
        dataInputStream.read(bArr);
        if (this.f182855c) {
            f fVar = new f();
            fVar.parseFrom(bArr);
            LinkedList linkedList = fVar.f182763e;
            LinkedList linkedList2 = new LinkedList();
            LinkedList linkedList3 = new LinkedList();
            LinkedList linkedList4 = new LinkedList();
            Iterator it = linkedList.iterator();
            while (it.hasNext()) {
                k kVar = (k) it.next();
                c cVar = new c();
                int size = linkedList2.size();
                int i17 = kVar.f182812d;
                LinkedList linkedList5 = cVar.f182742d;
                if (i17 != 0) {
                    linkedList5.add(Integer.valueOf(i17));
                }
                int i18 = kVar.f182813e;
                if (i18 != 0) {
                    linkedList5.add(Integer.valueOf(i18));
                }
                f1 f1Var = new f1();
                f1Var.f182767d = kVar.f182817i;
                f1Var.f182768e = kVar.f182818m;
                f1Var.f182769f = 64;
                f1Var.f182770g = 64;
                cVar.f182743e = f1Var;
                if (kVar.f182814f != 0) {
                    z1 z1Var = new z1();
                    z1Var.f182934d = kVar.f182814f;
                    z1Var.f182935e = size;
                    linkedList3.add(z1Var);
                }
                if (kVar.f182815g != -1) {
                    e1 e1Var = new e1();
                    e1Var.f182760d = kVar.f182815g;
                    e1Var.f182761e = size;
                    linkedList4.add(e1Var);
                }
                linkedList2.add(cVar);
            }
            f0 f0Var = new f0();
            f0Var.f182764d = linkedList2;
            f0Var.f182766f = linkedList4;
            f0Var.f182765e = linkedList3;
            this.f182853a = f0Var;
        } else {
            this.f182853a.parseFrom(bArr);
        }
        LinkedList<c> emojiDataItems = this.f182853a.f182764d;
        kotlin.jvm.internal.o.f(emojiDataItems, "emojiDataItems");
        if (emojiDataItems.isEmpty()) {
            m2.j("MicroMsg.EmojiResProcessor", "constructIndex failed , emoji items is empty.", null);
        } else {
            for (c cVar2 : emojiDataItems) {
                LinkedList codePoints = cVar2.f182742d;
                kotlin.jvm.internal.o.f(codePoints, "codePoints");
                f1 picItem = cVar2.f182743e;
                kotlin.jvm.internal.o.f(picItem, "picItem");
                a2 a2Var = new a2(codePoints, picItem, false);
                p pVar = m.f182826a;
                pVar.getClass();
                pVar.f182847e.b(a2Var, 0, n.f182829d);
            }
            LinkedList<z1> softbankEmojiItems = this.f182853a.f182765e;
            kotlin.jvm.internal.o.f(softbankEmojiItems, "softbankEmojiItems");
            for (z1 z1Var2 : softbankEmojiItems) {
                p pVar2 = m.f182826a;
                kotlin.jvm.internal.o.d(z1Var2);
                pVar2.getClass();
                c cVar3 = (c) ph5.n0.Y(emojiDataItems, z1Var2.f182935e);
                if (cVar3 != null) {
                    LinkedList codePoints2 = cVar3.f182742d;
                    kotlin.jvm.internal.o.f(codePoints2, "codePoints");
                    f1 picItem2 = cVar3.f182743e;
                    kotlin.jvm.internal.o.f(picItem2, "picItem");
                    a2 a2Var2 = new a2(codePoints2, picItem2, true);
                    v1 v1Var = pVar2.f182847e;
                    int i19 = z1Var2.f182934d;
                    v1Var.getClass();
                    b bVarA = v1Var.a();
                    bVarA.f182733a = a2Var2;
                    synchronized (v1Var.f182734b) {
                        v1Var.f182734b.put(i19, bVarA);
                    }
                }
            }
        }
        f0 f0Var2 = this.f182853a;
        LinkedList linkedList6 = f0Var2.f182765e;
        LinkedList linkedList7 = f0Var2.f182766f;
        LinkedList linkedList8 = f0Var2.f182764d;
        Iterator it5 = linkedList6.iterator();
        while (it5.hasNext()) {
            z1 z1Var3 = (z1) it5.next();
            p pVar3 = m.f182826a;
            pVar3.f182843a.append(z1Var3.f182934d, z1Var3);
            pVar3.f182844b.append(((c) linkedList8.get(z1Var3.f182935e)).f182743e.f182767d, z1Var3);
        }
        Iterator it6 = linkedList7.iterator();
        while (it6.hasNext()) {
            e1 e1Var2 = (e1) it6.next();
            m.f182826a.f182845c.append(e1Var2.f182760d, e1Var2);
        }
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:289:0x01b6, code lost:
    
        if (com.tencent.mm.sdk.platformtools.a3.q() == false) goto L299;
     */
    /* JADX WARN: Code restructure failed: missing block: B:296:0x01e2, code lost:
    
        if (com.tencent.mm.sdk.platformtools.a3.q() == false) goto L299;
     */
    /* JADX WARN: Code restructure failed: missing block: B:297:0x01e4, code lost:
    
        r7 = java.lang.System.currentTimeMillis() - r5;
        r5 = f();
        r10 = r19.f182853a.f182764d.size();
        r5 = r7;
        r8 = r5;
        r0 = null;
        r12 = 16;
        r11 = false;
        r7 = 1;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 10, insn: 0x018b: MOVE (r14 I:??[OBJECT, ARRAY]) = (r10 I:??[OBJECT, ARRAY]), block:B:273:0x0189 */
    /* JADX WARN: Removed duplicated region for block: B:228:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:266:0x0149  */
    /* JADX WARN: Removed duplicated region for block: B:303:0x021e  */
    /* JADX WARN: Removed duplicated region for block: B:304:0x0225  */
    /* JADX WARN: Removed duplicated region for block: B:307:0x0232  */
    /* JADX WARN: Removed duplicated region for block: B:308:0x0239  */
    /* JADX WARN: Removed duplicated region for block: B:320:0x0268 A[Catch: all -> 0x0262, IOException -> 0x0264, TRY_LEAVE, TryCatch #22 {IOException -> 0x0264, all -> 0x0262, blocks: (B:314:0x025e, B:320:0x0268), top: B:354:0x025e }] */
    /* JADX WARN: Removed duplicated region for block: B:330:0x0285  */
    /* JADX WARN: Removed duplicated region for block: B:334:0x02a9  */
    /* JADX WARN: Removed duplicated region for block: B:354:0x025e A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r7v12, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r7v2 */
    /* JADX WARN: Type inference failed for: r7v20 */
    /* JADX WARN: Type inference failed for: r7v27 */
    /* JADX WARN: Type inference failed for: r7v28 */
    /* JADX WARN: Type inference failed for: r7v3 */
    /* JADX WARN: Type inference failed for: r7v32 */
    /* JADX WARN: Type inference failed for: r7v33 */
    /* JADX WARN: Type inference failed for: r7v36 */
    /* JADX WARN: Type inference failed for: r7v37, types: [int] */
    /* JADX WARN: Type inference failed for: r7v38 */
    /* JADX WARN: Type inference failed for: r7v41 */
    /* JADX WARN: Type inference failed for: r8v1 */
    /* JADX WARN: Type inference failed for: r8v2 */
    /* JADX WARN: Type inference failed for: r8v22, types: [java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r8v26, types: [java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r8v3 */
    /* JADX WARN: Type inference failed for: r8v4 */
    /* JADX WARN: Type inference failed for: r8v5 */
    /* JADX WARN: Type inference failed for: r8v7, types: [java.io.InputStream] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean j() throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 719
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.smiley.p0.j():boolean");
    }
}
