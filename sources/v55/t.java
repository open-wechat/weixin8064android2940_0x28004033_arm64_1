package v55;

import com.tencent.mm.sdk.platformtools.c4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.vfs.q7;
import com.tencent.mm.vfs.w6;
import java.nio.charset.Charset;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Arrays;

/* loaded from: classes7.dex */
public final class t {

    /* renamed from: b */
    public static long f378975b;

    /* renamed from: c */
    public static long f378976c;

    /* renamed from: d */
    public static long f378977d;

    /* renamed from: a */
    public static final t f378974a = new t();

    /* renamed from: e */
    public static final ThreadLocal f378978e = new ThreadLocal();

    public static /* synthetic */ String i(t tVar, m mVar, String str, long j16, boolean z16, int i16, Object obj) {
        if ((i16 & 8) != 0) {
            z16 = false;
        }
        return tVar.h(mVar, str, j16, z16);
    }

    public static /* synthetic */ String o(t tVar, m mVar, w wVar, String str, boolean z16, long j16, String str2, boolean z17, boolean z18, int i16, Object obj) {
        return tVar.m(mVar, wVar, str, z16, j16, (i16 & 32) != 0 ? null : str2, (i16 & 64) != 0 ? false : z17, (i16 & 128) != 0 ? false : z18);
    }

    public final String a(byte[] bArr) {
        StringBuilder sb6 = new StringBuilder();
        for (byte b16 : bArr) {
            String str = String.format("%02x", Arrays.copyOf(new Object[]{Byte.valueOf(b16)}, 1));
            kotlin.jvm.internal.o.f(str, "format(...)");
            sb6.append(str);
        }
        String string = sb6.toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        return string;
    }

    public final int b(p fileDescriptor) {
        kotlin.jvm.internal.o.g(fileDescriptor, "fileDescriptor");
        int iC = fileDescriptor.c();
        if (iC != 0) {
            String str = "invalid c2c file descriptor: " + q.g(fileDescriptor);
            String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
            m2.e("MicroMsg.C2CPath", str, null);
        }
        return iC;
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x002a  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x002d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean c(java.lang.String r4, boolean r5) {
        /*
            r3 = this;
            r0 = 0
            if (r4 != 0) goto L4
            return r0
        L4:
            com.tencent.mm.vfs.r6 r1 = new com.tencent.mm.vfs.r6
            com.tencent.mm.vfs.z7 r2 = com.tencent.mm.vfs.z7.a(r4)
            r1.<init>(r2)
            boolean r2 = r1.m()
            if (r2 == 0) goto L50
            boolean r2 = r1.w()
            if (r2 == 0) goto L50
            java.lang.String[] r1 = r1.B()
            r2 = 1
            if (r1 == 0) goto L2a
            int r1 = r1.length
            if (r1 != 0) goto L25
            r1 = r2
            goto L26
        L25:
            r1 = r0
        L26:
            if (r1 != r2) goto L2a
            r1 = r2
            goto L2b
        L2a:
            r1 = r0
        L2b:
            if (r1 == 0) goto L50
            boolean r0 = com.tencent.mm.vfs.w6.g(r4, r0)
            if (r5 == 0) goto L4f
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            java.lang.String r1 = "delete c2c dir: "
            r5.<init>(r1)
            r5.append(r4)
            java.lang.String r4 = ", ret = "
            r5.append(r4)
            r5.append(r0)
            java.lang.String r4 = r5.toString()
            r5 = 0
            java.lang.String r0 = "MicroMsg.C2CPath"
            com.tencent.mm.sdk.platformtools.m2.j(r0, r4, r5)
        L4f:
            return r2
        L50:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: v55.t.c(java.lang.String, boolean):boolean");
    }

    public final w d(boolean z16) {
        return z16 ? w.f378982g : w.f378983h;
    }

    public final String e(m businessType, String chatUsername, boolean z16, boolean z17, boolean z18) throws NoSuchAlgorithmException {
        String strG;
        kotlin.jvm.internal.o.g(businessType, "businessType");
        kotlin.jvm.internal.o.g(chatUsername, "chatUsername");
        String strJ = j(businessType, z16, z18);
        if (wk5.n0.K(chatUsername)) {
            String str = com.tencent.mm.sdk.platformtools.z.f182616a;
            return "";
        }
        if (z17) {
            try {
                ThreadLocal threadLocal = f378978e;
                Object messageDigest = threadLocal.get();
                if (messageDigest == null) {
                    messageDigest = MessageDigest.getInstance("SHA-1");
                    kotlin.jvm.internal.o.f(messageDigest, "getInstance(...)");
                    threadLocal.set(messageDigest);
                }
                MessageDigest messageDigest2 = (MessageDigest) messageDigest;
                Charset charsetForName = Charset.forName("iso-8859-1");
                kotlin.jvm.internal.o.f(charsetForName, "forName(...)");
                byte[] bytes = chatUsername.getBytes(charsetForName);
                kotlin.jvm.internal.o.f(bytes, "getBytes(...)");
                messageDigest2.update(bytes, 0, chatUsername.length());
                byte[] bArrDigest = messageDigest2.digest();
                kotlin.jvm.internal.o.f(bArrDigest, "digest(...)");
                strG = a(bArrDigest);
            } catch (Exception unused) {
                byte[] bytes2 = chatUsername.getBytes(wk5.c.f393260a);
                kotlin.jvm.internal.o.f(bytes2, "getBytes(...)");
                strG = rj.k.g(bytes2);
                kotlin.jvm.internal.o.f(strG, "getMessageDigest(...)");
            }
        } else {
            byte[] bytes3 = chatUsername.getBytes(wk5.c.f393260a);
            kotlin.jvm.internal.o.f(bytes3, "getBytes(...)");
            strG = rj.k.g(bytes3);
        }
        if (strG.length() < 3) {
            String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
            return "";
        }
        String str3 = strJ + '/' + strG;
        if (!w6.k(str3) && z18) {
            w6.v(str3);
            if (System.currentTimeMillis() - f378975b > 3600000) {
                StringBuilder sb6 = new StringBuilder("mkdir c2c path: ");
                sb6.append(str3);
                sb6.append(", stack: ");
                boolean z19 = x8.f182599a;
                sb6.append(new c4());
                m2.j("MicroMsg.C2CPath", sb6.toString(), null);
                f378975b = System.currentTimeMillis();
            }
        }
        return str3;
    }

    public final String f(m businessType, String chatUsername, long j16, boolean z16, boolean z17, boolean z18) throws NoSuchAlgorithmException {
        String strO;
        kotlin.jvm.internal.o.g(businessType, "businessType");
        kotlin.jvm.internal.o.g(chatUsername, "chatUsername");
        String strE = e(businessType, chatUsername, z16, z17, false);
        String strValueOf = String.valueOf(j16);
        if (strValueOf.length() >= 4) {
            strO = wk5.p0.z0(strValueOf, 4);
        } else {
            String strSubstring = strValueOf.substring(Math.max(strValueOf.length() - 4, 0));
            kotlin.jvm.internal.o.f(strSubstring, "substring(...)");
            strO = wk5.n0.O(strSubstring, 4, '0');
        }
        String str = strE + '/' + strO;
        if (!w6.k(str) && z18) {
            w6.v(str);
        }
        return str;
    }

    public final String h(m businessType, String chatUsername, long j16, boolean z16) throws NoSuchAlgorithmException {
        kotlin.jvm.internal.o.g(businessType, "businessType");
        kotlin.jvm.internal.o.g(chatUsername, "chatUsername");
        int iOrdinal = businessType.ordinal();
        String str = q7.b(iOrdinal != 0 ? iOrdinal != 1 ? "c2c_origin_file" : "c2c_origin_video" : "c2c_origin_image") + '/';
        if (!w6.k(str) && z16) {
            w6.v(str);
        }
        String str2 = "";
        if (j16 > 0 && !wk5.n0.K(chatUsername)) {
            byte[] bytes = chatUsername.getBytes(wk5.c.f393260a);
            kotlin.jvm.internal.o.f(bytes, "getBytes(...)");
            String strG = rj.k.g(bytes);
            if ((strG != null ? strG.length() : 0) < 3) {
                String str3 = com.tencent.mm.sdk.platformtools.z.f182616a;
            } else {
                kotlin.jvm.internal.o.d(strG);
                String strSubstring = strG.substring(0, 3);
                kotlin.jvm.internal.o.f(strSubstring, "substring(...)");
                str2 = (str + '/' + strSubstring + '/' + strG) + '/' + ((j16 / 50000) + 1) + '/' + j16;
                if (!w6.k(str2) && z16) {
                    w6.v(str2);
                }
            }
        } else {
            String str4 = com.tencent.mm.sdk.platformtools.z.f182616a;
        }
        return str2;
    }

    public final String j(m businessType, boolean z16, boolean z17) {
        String str;
        kotlin.jvm.internal.o.g(businessType, "businessType");
        String str2 = businessType.f378946d;
        if (z16) {
            String str3 = q7.b("c2c_temp") + '/';
            if (!w6.k(str3) && z17) {
                w6.v(str3);
            }
            str = str3 + str2 + '/';
            if (!w6.k(str) && z17) {
                w6.v(str);
                if (System.currentTimeMillis() - f378977d > 3600000) {
                    StringBuilder sb6 = new StringBuilder("mkdir c2c root temp path: ");
                    sb6.append(str);
                    sb6.append(", stack: ");
                    boolean z18 = x8.f182599a;
                    sb6.append(new c4());
                    m2.j("MicroMsg.C2CPath", sb6.toString(), null);
                    f378977d = System.currentTimeMillis();
                }
            }
        } else {
            String str4 = q7.b("c2c") + '/';
            if (!w6.k(str4) && z17) {
                w6.v(str4);
            }
            str = str4 + str2 + '/';
            if (!w6.k(str) && z17) {
                w6.v(str);
                if (System.currentTimeMillis() - f378976c > 3600000) {
                    StringBuilder sb7 = new StringBuilder("mkdir c2c root path: ");
                    sb7.append(str);
                    sb7.append(", stack: ");
                    boolean z19 = x8.f182599a;
                    sb7.append(new c4());
                    m2.j("MicroMsg.C2CPath", sb7.toString(), null);
                    f378976c = System.currentTimeMillis();
                }
            }
        }
        return str;
    }

    public final String k(long j16, String str) {
        if (str == null || str.length() == 0) {
            return j16 + "_m";
        }
        return j16 + "_m_" + str;
    }

    public final String l(m businessType, w resType, String msgTalker, long j16, long j17, boolean z16) {
        kotlin.jvm.internal.o.g(businessType, "businessType");
        kotlin.jvm.internal.o.g(resType, "resType");
        kotlin.jvm.internal.o.g(msgTalker, "msgTalker");
        boolean z17 = j17 == 0;
        return o(this, businessType, resType, msgTalker, z17, z17 ? j16 : j17, null, false, z16, 96, null);
    }

    public final String m(m businessType, w resType, String str, boolean z16, long j16, String str2, boolean z17, boolean z18) throws NoSuchAlgorithmException {
        StringBuilder sb6;
        StringBuilder sb7;
        StringBuilder sb8;
        String str3;
        StringBuilder sb9;
        StringBuilder sb10;
        kotlin.jvm.internal.o.g(businessType, "businessType");
        kotlin.jvm.internal.o.g(resType, "resType");
        if (j16 > 0) {
            if (!(str == null || wk5.n0.K(str))) {
                String strF = f(businessType, str, j16, z16, z17, z18);
                String str4 = "_hevc";
                switch (resType.ordinal()) {
                    case 0:
                        m2.e("MicroMsg.C2CPath", "unknown res type path, businessType: " + businessType + ", resType: " + resType + ", msgTalker: " + str + ", isTmp: " + z16, null);
                        return "";
                    case 1:
                    case 9:
                        StringBuilder sb11 = new StringBuilder();
                        sb11.append(strF);
                        sb11.append('/');
                        if (str2 == null || str2.length() == 0) {
                            sb6 = new StringBuilder();
                            sb6.append(j16);
                            sb6.append("_l");
                        } else {
                            sb6 = new StringBuilder();
                            sb6.append(j16);
                            sb6.append("_l_");
                            sb6.append(str2);
                        }
                        sb11.append(sb6.toString());
                        return sb11.toString();
                    case 2:
                    case 10:
                        return strF + '/' + k(j16, null);
                    case 3:
                    case 11:
                        StringBuilder sb12 = new StringBuilder();
                        sb12.append(strF);
                        sb12.append('/');
                        if (str2 == null || str2.length() == 0) {
                            sb7 = new StringBuilder();
                            sb7.append(j16);
                            sb7.append("_s");
                        } else {
                            sb7 = new StringBuilder();
                            sb7.append(j16);
                            sb7.append("_s_");
                            sb7.append(str2);
                        }
                        sb12.append(sb7.toString());
                        return sb12.toString();
                    case 4:
                        StringBuilder sb13 = new StringBuilder();
                        sb13.append(strF);
                        sb13.append('/');
                        if (str2 == null || str2.length() == 0) {
                            sb8 = new StringBuilder();
                            sb8.append(j16);
                            str3 = "_shd";
                        } else {
                            sb8 = new StringBuilder();
                            sb8.append(j16);
                            sb8.append("_s_");
                            sb8.append(str2);
                            str3 = "hd";
                        }
                        sb8.append(str3);
                        sb13.append(sb8.toString());
                        return sb13.toString();
                    case 5:
                        StringBuilder sb14 = new StringBuilder();
                        sb14.append(strF);
                        sb14.append('/');
                        if (str2 == null || str2.length() == 0) {
                            sb9 = new StringBuilder();
                            sb9.append(j16);
                            str4 = "_m_hevc";
                        } else {
                            sb9 = new StringBuilder();
                            sb9.append(j16);
                            sb9.append("_m_");
                            sb9.append(str2);
                        }
                        sb9.append(str4);
                        sb14.append(sb9.toString());
                        return sb14.toString();
                    case 6:
                        StringBuilder sb15 = new StringBuilder();
                        sb15.append(strF);
                        sb15.append('/');
                        if (str2 == null || str2.length() == 0) {
                            sb10 = new StringBuilder();
                            sb10.append(j16);
                            str4 = "_l_hevc";
                        } else {
                            sb10 = new StringBuilder();
                            sb10.append(j16);
                            sb10.append("_l_");
                            sb10.append(str2);
                        }
                        sb10.append(str4);
                        sb15.append(sb10.toString());
                        return sb15.toString();
                    case 7:
                        StringBuilder sb16 = new StringBuilder();
                        sb16.append(strF);
                        sb16.append('/');
                        sb16.append(j16 + "_m_lp");
                        return sb16.toString();
                    case 8:
                        StringBuilder sb17 = new StringBuilder();
                        sb17.append(strF);
                        sb17.append('/');
                        sb17.append(j16 + "_l_lp");
                        return sb17.toString();
                    case 12:
                        return strF + '/' + k(j16, str2) + ".amr";
                    case 13:
                        return strF + '/' + k(j16, str2);
                    default:
                        throw new oh5.j();
                }
            }
        }
        m2.e("MicroMsg.C2CPath", "mediaId is null, businessType: " + businessType + ", resType: " + resType + ", msgTalker: " + str + ", isTmp: " + z16, null);
        return "";
    }
}
