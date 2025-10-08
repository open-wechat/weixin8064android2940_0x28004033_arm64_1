package p64;

import com.tencent.mm.vfs.w6;
import java.nio.charset.Charset;

/* loaded from: classes10.dex */
public final class n {

    /* renamed from: a */
    public static final n f325388a = new n();

    public static String d(n nVar, String namePrefix, int i16, Object obj) {
        if ((i16 & 1) != 0) {
            namePrefix = "";
        }
        nVar.getClass();
        kotlin.jvm.internal.o.g(namePrefix, "namePrefix");
        return nVar.f() + '/' + namePrefix + "iconConfigListPath.cfg";
    }

    public static String e(n nVar, String namePrefix, int i16, Object obj) {
        if ((i16 & 1) != 0) {
            namePrefix = "";
        }
        nVar.getClass();
        kotlin.jvm.internal.o.g(namePrefix, "namePrefix");
        return nVar.f() + '/' + namePrefix + "icon.cfg";
    }

    public static String i(n nVar, String namePrefix, int i16, Object obj) {
        if ((i16 & 1) != 0) {
            namePrefix = "";
        }
        nVar.getClass();
        kotlin.jvm.internal.o.g(namePrefix, "namePrefix");
        return nVar.f() + '/' + namePrefix + "cover.cfg";
    }

    public static String j(n nVar, String namePrefix, int i16, Object obj) {
        if ((i16 & 1) != 0) {
            namePrefix = "";
        }
        nVar.getClass();
        kotlin.jvm.internal.o.g(namePrefix, "namePrefix");
        return nVar.f() + '/' + namePrefix + "kvconfig.cfg";
    }

    public final void a(String statusId, int i16) {
        kotlin.jvm.internal.o.g(statusId, "statusId");
        String str = h() + statusId;
        Iterable iterableT = w6.t(str, false);
        if (iterableT != null) {
            s54.w.a(new m(i16, ph5.n0.Q0(iterableT), str));
        }
    }

    public final String b(String url) {
        kotlin.jvm.internal.o.g(url, "url");
        String strK = rg0.j1.b().k();
        kotlin.jvm.internal.o.f(strK, "getUserName(...)");
        return c(url, strK);
    }

    public final String c(String url, String username) {
        kotlin.jvm.internal.o.g(url, "url");
        kotlin.jvm.internal.o.g(username, "username");
        StringBuilder sb6 = new StringBuilder();
        sb6.append(h());
        sb6.append("history/");
        Charset charset = wk5.c.f393260a;
        byte[] bytes = username.getBytes(charset);
        kotlin.jvm.internal.o.f(bytes, "getBytes(...)");
        sb6.append(rj.k.g(bytes));
        String string = sb6.toString();
        if (!w6.k(string)) {
            w6.v(string);
        }
        StringBuilder sb7 = new StringBuilder();
        sb7.append(string);
        sb7.append('/');
        byte[] bytes2 = url.getBytes(charset);
        kotlin.jvm.internal.o.f(bytes2, "getBytes(...)");
        sb7.append(rj.k.g(bytes2));
        return sb7.toString();
    }

    public final String f() {
        StringBuilder sb6 = new StringBuilder();
        sb6.append(vj0.b.e());
        sb6.append("textstatus/");
        String strK = rg0.j1.b().k();
        kotlin.jvm.internal.o.f(strK, "getUserName(...)");
        byte[] bytes = strK.getBytes(wk5.c.f393260a);
        kotlin.jvm.internal.o.f(bytes, "getBytes(...)");
        sb6.append(rj.k.g(bytes));
        String string = sb6.toString();
        if (!w6.k(string)) {
            w6.v(string);
        }
        return string;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException
     */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0086  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.String g(java.lang.String r6, java.lang.String r7, java.lang.String r8) {
        /*
            r5 = this;
            java.lang.String r0 = "type"
            kotlin.jvm.internal.o.g(r6, r0)
            r0 = 0
            if (r7 != 0) goto La
            return r0
        La:
            if (r8 != 0) goto Ld
            return r0
        Ld:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = r5.h()
            r1.append(r2)
            r1.append(r7)
            java.lang.String r1 = r1.toString()
            r44.f0 r2 = r44.f0.f341985a
            j54.a r2 = r2.H()
            b64.f r7 = r2.r(r7)
            if (r7 == 0) goto L2e
            java.lang.String r0 = r7.field_UserName
        L2e:
            java.lang.String r2 = p64.f1.a()
            boolean r0 = kotlin.jvm.internal.o.b(r0, r2)
            if (r7 == 0) goto L4f
            if (r0 == 0) goto L4f
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = r5.h()
            r1.append(r2)
            java.lang.String r2 = r7.field_UserName
            r1.append(r2)
            java.lang.String r1 = r1.toString()
        L4f:
            boolean r2 = com.tencent.mm.vfs.w6.k(r1)
            if (r2 != 0) goto L58
            com.tencent.mm.vfs.w6.v(r1)
        L58:
            int r2 = r6.hashCode()
            switch(r2) {
                case -253705982: goto L7d;
                case 100313435: goto L74;
                case 110342614: goto L6a;
                case 112202875: goto L60;
                default: goto L5f;
            }
        L5f:
            goto L86
        L60:
            java.lang.String r2 = "video"
            boolean r2 = r6.equals(r2)
            if (r2 == 0) goto L86
            goto L89
        L6a:
            java.lang.String r2 = "thumb"
            boolean r2 = r6.equals(r2)
            if (r2 != 0) goto L89
            goto L86
        L74:
            java.lang.String r2 = "image"
            boolean r2 = r6.equals(r2)
            if (r2 != 0) goto L89
            goto L86
        L7d:
            java.lang.String r2 = "ptmptmb"
            boolean r2 = r6.equals(r2)
            if (r2 != 0) goto L89
        L86:
            java.lang.String r6 = "other"
        L89:
            java.lang.String r2 = "getBytes(...)"
            r3 = 47
            r4 = 95
            if (r7 == 0) goto Ld7
            if (r0 == 0) goto Ld7
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            r8.<init>()
            r8.append(r1)
            r8.append(r3)
            r8.append(r6)
            r8.append(r4)
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            r6.<init>()
            java.lang.String r0 = r7.field_UserName
            r6.append(r0)
            r6.append(r4)
            int r0 = r7.field_CreateTime
            r6.append(r0)
            r6.append(r4)
            long r0 = r7.field_profileSeq
            r6.append(r0)
            java.lang.String r6 = r6.toString()
            java.nio.charset.Charset r7 = wk5.c.f393260a
            byte[] r6 = r6.getBytes(r7)
            kotlin.jvm.internal.o.f(r6, r2)
            java.lang.String r6 = rj.k.g(r6)
            r8.append(r6)
            java.lang.String r6 = r8.toString()
            goto Lfc
        Ld7:
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            r7.<init>()
            r7.append(r1)
            r7.append(r3)
            r7.append(r6)
            r7.append(r4)
            java.nio.charset.Charset r6 = wk5.c.f393260a
            byte[] r6 = r8.getBytes(r6)
            kotlin.jvm.internal.o.f(r6, r2)
            java.lang.String r6 = rj.k.g(r6)
            r7.append(r6)
            java.lang.String r6 = r7.toString()
        Lfc:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: p64.n.g(java.lang.String, java.lang.String, java.lang.String):java.lang.String");
    }

    public final String h() {
        return rg0.j1.u().e() + "textstatus/";
    }
}
