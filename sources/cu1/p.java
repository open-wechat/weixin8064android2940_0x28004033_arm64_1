package cu1;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.vfs.w6;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import lq.s;
import wq4.ga0;
import wq4.zv4;

/* loaded from: classes10.dex */
public final class p {

    /* renamed from: a, reason: collision with root package name */
    public static final p f206136a;

    /* renamed from: b, reason: collision with root package name */
    public static final Map f206137b;

    static {
        p pVar = new p();
        f206136a = pVar;
        f206137b = new LinkedHashMap();
        String strA = pVar.a();
        if (w6.k(strA)) {
            try {
                lf0.g gVar = new lf0.g(w6.N(strA));
                Iterator itKeys = gVar.keys();
                while (itKeys.hasNext()) {
                    String str = (String) itKeys.next();
                    Object obj = gVar.get(str);
                    if (obj instanceof Integer) {
                        Map map = f206137b;
                        kotlin.jvm.internal.o.d(str);
                        map.put(str, obj);
                    }
                }
            } catch (Throwable unused) {
                m2.e("StoreEmotionDesignerInfoMgr", "unable to parse saved designer id to uin map", null);
                w6.h(strA);
            }
        }
    }

    public final String a() {
        String str = s.f299225a.a() + "designerInfo/";
        if (!w6.k(str)) {
            w6.v(str);
        }
        return str + "designerMap";
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x008d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void b(int r14, di5.l r15) {
        /*
            r13 = this;
            java.lang.String r0 = "StoreEmotionDesignerInfoMgr"
            java.lang.String r1 = "callback"
            kotlin.jvm.internal.o.g(r15, r1)
            java.lang.String r1 = r13.c(r14)
            boolean r2 = com.tencent.mm.sdk.platformtools.a3.q()
            boolean r3 = com.tencent.mm.vfs.w6.k(r1)
            r4 = 0
            if (r3 == 0) goto L7d
            r3 = -1
            r5 = 0
            byte[] r3 = com.tencent.mm.vfs.w6.O(r1, r5, r3)
            r6 = 1
            wq4.ga0 r7 = new wq4.ga0     // Catch: java.lang.Throwable -> L5c
            r7.<init>()     // Catch: java.lang.Throwable -> L5c
            com.tencent.mm.protobuf.f r3 = r7.parseFrom(r3)     // Catch: java.lang.Throwable -> L5c
            java.lang.String r7 = "null cannot be cast to non-null type com.tencent.mm.protocal.protobuf.DesignerInfoObj"
            kotlin.jvm.internal.o.e(r3, r7)     // Catch: java.lang.Throwable -> L5c
            wq4.ga0 r3 = (wq4.ga0) r3     // Catch: java.lang.Throwable -> L5c
            wq4.zv4 r7 = r3.f399737d     // Catch: java.lang.Throwable -> L5d
            java.lang.String r8 = "designer"
            kotlin.jvm.internal.o.f(r7, r8)     // Catch: java.lang.Throwable -> L5d
            boolean r7 = r13.d(r7)     // Catch: java.lang.Throwable -> L5d
            if (r7 != 0) goto L45
            java.lang.String r7 = "local designerInfo is invalid, delete it."
            com.tencent.mm.sdk.platformtools.m2.s(r0, r7, r4)     // Catch: java.lang.Throwable -> L5d
            com.tencent.mm.vfs.w6.h(r1)     // Catch: java.lang.Throwable -> L5d
            r8 = r5
            r7 = r6
            goto L47
        L45:
            r7 = r5
            r8 = r6
        L47:
            long r9 = java.lang.System.currentTimeMillis()     // Catch: java.lang.Throwable -> L5d
            long r11 = r3.f399738e     // Catch: java.lang.Throwable -> L5d
            long r9 = r9 - r11
            long r9 = java.lang.Math.abs(r9)     // Catch: java.lang.Throwable -> L5d
            r11 = 86400000(0x5265c00, double:4.2687272E-316)
            int r1 = (r9 > r11 ? 1 : (r9 == r11 ? 0 : -1))
            if (r1 <= 0) goto L5a
            goto L67
        L5a:
            r6 = r7
            goto L67
        L5c:
            r3 = r4
        L5d:
            java.lang.String r7 = "unable to parse DesignerInfoObj"
            com.tencent.mm.sdk.platformtools.m2.e(r0, r7, r4)
            com.tencent.mm.vfs.w6.h(r1)
            r8 = r5
        L67:
            if (r2 != 0) goto L70
            java.lang.String r1 = "current thread is not main process, ignore need fetch"
            com.tencent.mm.sdk.platformtools.m2.j(r0, r1, r4)
            r2 = r5
            goto L71
        L70:
            r2 = r6
        L71:
            if (r2 != 0) goto L7d
            if (r8 == 0) goto L7d
            if (r3 == 0) goto L79
            wq4.zv4 r4 = r3.f399737d
        L79:
            r15.invoke(r4)
            return
        L7d:
            if (r2 == 0) goto L8d
            du1.b0 r0 = new du1.b0
            r0.<init>(r4, r14)
            cu1.o r14 = new cu1.o
            r14.<init>(r15)
            r0.a(r14)
            goto L90
        L8d:
            r15.invoke(r4)
        L90:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: cu1.p.b(int, di5.l):void");
    }

    public final String c(int i16) {
        String str = s.f299225a.a() + "designerInfo/";
        if (!w6.k(str)) {
            w6.v(str);
        }
        return str + i16 + ".designer";
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0013  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0027  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x002a  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x002c  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x003e  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0052  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0055  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x006b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean d(wq4.zv4 r8) {
        /*
            r7 = this;
            java.lang.String r0 = r8.f416410e
            r1 = 1
            r2 = 0
            if (r0 == 0) goto L13
            int r0 = r0.length()
            if (r0 <= 0) goto Le
            r0 = r1
            goto Lf
        Le:
            r0 = r2
        Lf:
            if (r0 != r1) goto L13
            r0 = r1
            goto L14
        L13:
            r0 = r2
        L14:
            if (r0 == 0) goto L2c
            java.lang.String r0 = r8.f416411f
            if (r0 == 0) goto L27
            int r0 = r0.length()
            if (r0 <= 0) goto L22
            r0 = r1
            goto L23
        L22:
            r0 = r2
        L23:
            if (r0 != r1) goto L27
            r0 = r1
            goto L28
        L27:
            r0 = r2
        L28:
            if (r0 == 0) goto L2c
            r0 = r1
            goto L2d
        L2c:
            r0 = r2
        L2d:
            java.lang.String r3 = r8.f416415m
            if (r3 == 0) goto L3e
            int r3 = r3.length()
            if (r3 <= 0) goto L39
            r3 = r1
            goto L3a
        L39:
            r3 = r2
        L3a:
            if (r3 != r1) goto L3e
            r3 = r1
            goto L3f
        L3e:
            r3 = r2
        L3f:
            if (r3 == 0) goto L6b
            java.lang.String r3 = r8.f416412g
            if (r3 == 0) goto L52
            int r3 = r3.length()
            if (r3 <= 0) goto L4d
            r3 = r1
            goto L4e
        L4d:
            r3 = r2
        L4e:
            if (r3 != r1) goto L52
            r3 = r1
            goto L53
        L52:
            r3 = r2
        L53:
            if (r3 == 0) goto L6b
            java.lang.String r3 = r8.f416414i
            if (r3 == 0) goto L66
            int r3 = r3.length()
            if (r3 <= 0) goto L61
            r3 = r1
            goto L62
        L61:
            r3 = r2
        L62:
            if (r3 != r1) goto L66
            r3 = r1
            goto L67
        L66:
            r3 = r2
        L67:
            if (r3 == 0) goto L6b
            r3 = r1
            goto L6c
        L6b:
            r3 = r2
        L6c:
            r4 = 0
            java.lang.String r5 = "StoreEmotionDesignerInfoMgr"
            if (r0 != 0) goto L77
            java.lang.String r6 = "name or headUrl isNullOrEmpty"
            com.tencent.mm.sdk.platformtools.m2.e(r5, r6, r4)
            goto L88
        L77:
            if (r3 != 0) goto L7f
            java.lang.String r6 = "finderNickname or finderUserName or HeadImage isNullOrEmpty"
            com.tencent.mm.sdk.platformtools.m2.e(r5, r6, r4)
            goto L88
        L7f:
            int r6 = r8.f416409d
            if (r6 != 0) goto L88
            java.lang.String r6 = "designerUin is 0"
            com.tencent.mm.sdk.platformtools.m2.e(r5, r6, r4)
        L88:
            int r8 = r8.f416409d
            if (r8 == 0) goto L91
            if (r0 != 0) goto L92
            if (r3 == 0) goto L91
            goto L92
        L91:
            r1 = r2
        L92:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: cu1.p.d(wq4.zv4):boolean");
    }

    public final void e(zv4 designerInfo, String designerId) {
        kotlin.jvm.internal.o.g(designerInfo, "designerInfo");
        kotlin.jvm.internal.o.g(designerId, "designerId");
        int i16 = designerInfo.f416409d;
        if (designerId.length() > 0) {
            Integer numValueOf = Integer.valueOf(i16);
            Map map = f206137b;
            map.put(designerId, numValueOf);
            try {
                String string = new lf0.g(map).toString();
                kotlin.jvm.internal.o.f(string, "toString(...)");
                byte[] bytes = string.getBytes(wk5.c.f393260a);
                kotlin.jvm.internal.o.f(bytes, "getBytes(...)");
                w6.T(a(), bytes, 0, bytes.length);
            } catch (Throwable unused) {
                m2.e("StoreEmotionDesignerInfoMgr", "unable to save designer id to uin map", null);
            }
        }
        if (!d(designerInfo)) {
            m2.s("StoreEmotionDesignerInfoMgr", "designerInfo is not valid!", null);
            return;
        }
        String strC = c(i16);
        if (w6.k(strC)) {
            w6.h(strC);
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        ga0 ga0Var = new ga0();
        ga0Var.f399737d = designerInfo;
        ga0Var.f399738e = jCurrentTimeMillis;
        w6.S(strC, ga0Var.toByteArray());
    }
}
