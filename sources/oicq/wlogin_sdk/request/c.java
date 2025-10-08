package oicq.wlogin_sdk.request;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import com.tencent.kinda.framework.app.KindaConfigCacheStg;
import com.tencent.live.TXLivePluginDef;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.security.SecureRandom;
import java.util.TreeMap;
import oicq.wlogin_sdk.sharemem.WloginSigInfo;
import oicq.wlogin_sdk.tools.util;

/* loaded from: classes11.dex */
public class c {

    /* renamed from: h */
    public static /* synthetic */ int[] f320147h;

    /* renamed from: a */
    public final g f320148a;

    /* renamed from: b */
    public final h f320149b;

    /* renamed from: c */
    public final f f320150c;

    /* renamed from: d */
    public e f320151d;

    /* renamed from: e */
    public final Context f320152e;

    /* renamed from: f */
    public final int f320153f;

    /* renamed from: g */
    public final int f320154g;

    /* JADX WARN: Removed duplicated region for block: B:157:0x018d A[Catch: all -> 0x01ef, TryCatch #8 {, blocks: (B:104:0x0043, B:106:0x004b, B:108:0x0051, B:111:0x0055, B:113:0x0065, B:115:0x0073, B:122:0x009d, B:123:0x00b1, B:131:0x00cb, B:133:0x00d3, B:134:0x00ff, B:135:0x0106, B:137:0x0118, B:140:0x011f, B:141:0x0148, B:144:0x0159, B:155:0x0187, B:157:0x018d, B:160:0x019e, B:165:0x01ad, B:168:0x01ba, B:169:0x01c2, B:172:0x01cd, B:173:0x01ed, B:158:0x0194, B:154:0x0185, B:143:0x0157, B:121:0x009b, B:112:0x0058, B:114:0x006d, B:145:0x0166, B:147:0x0174, B:149:0x0177, B:152:0x017c, B:116:0x0080, B:118:0x008f, B:119:0x0098), top: B:198:0x0043, inners: #1, #3, #5 }] */
    /* JADX WARN: Removed duplicated region for block: B:158:0x0194 A[Catch: all -> 0x01ef, TryCatch #8 {, blocks: (B:104:0x0043, B:106:0x004b, B:108:0x0051, B:111:0x0055, B:113:0x0065, B:115:0x0073, B:122:0x009d, B:123:0x00b1, B:131:0x00cb, B:133:0x00d3, B:134:0x00ff, B:135:0x0106, B:137:0x0118, B:140:0x011f, B:141:0x0148, B:144:0x0159, B:155:0x0187, B:157:0x018d, B:160:0x019e, B:165:0x01ad, B:168:0x01ba, B:169:0x01c2, B:172:0x01cd, B:173:0x01ed, B:158:0x0194, B:154:0x0185, B:143:0x0157, B:121:0x009b, B:112:0x0058, B:114:0x006d, B:145:0x0166, B:147:0x0174, B:149:0x0177, B:152:0x017c, B:116:0x0080, B:118:0x008f, B:119:0x0098), top: B:198:0x0043, inners: #1, #3, #5 }] */
    /* JADX WARN: Removed duplicated region for block: B:164:0x01ab  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x01cb  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public c(android.content.Context r6, int r7) {
        /*
            Method dump skipped, instructions count: 498
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: oicq.wlogin_sdk.request.c.<init>(android.content.Context, int):void");
    }

    public byte[] a(long j16, byte[] bArr) {
        byte[] bArrG;
        if (bArr == null || bArr.length == 0) {
            return null;
        }
        util.c("user:" + j16 + " CheckPicture ...");
        synchronized (this) {
            f fVar = this.f320150c;
            this.f320151d = fVar;
            bArrG = fVar.g(bArr);
        }
        util.c("user:" + j16 + " CheckPicture end");
        return bArrG;
    }

    public void b(long j16) {
        TreeMap treeMapC;
        util.c("user:" + j16 + " ClearUserSigInfo");
        g gVar = this.f320148a;
        Long lValueOf = Long.valueOf(j16);
        synchronized (gVar) {
            d dVar = gVar.f320190z;
            synchronized (dVar) {
                try {
                    dVar.f320156b.remove(lValueOf);
                    Context context = dVar.f320155a;
                    if (context != null && (treeMapC = d.c(context, "tk_file")) != null) {
                        treeMapC.remove(lValueOf);
                        synchronized (dVar) {
                            if ("tk_file" == "tk_file") {
                                dVar.e(treeMapC, "tk_file");
                            }
                        }
                    }
                } finally {
                }
            }
        }
    }

    public byte[] c(long j16, long j17) {
        byte[] bArr;
        WloginSigInfo wloginSigInfoA = this.f320148a.a(j16, j17);
        if (wloginSigInfoA == null || (bArr = wloginSigInfoA._en_A1) == null || bArr.length <= 0) {
            util.c("userAccount:" + j16 + " appid:" + j17 + " GetA1ByAccount return: null");
            return null;
        }
        util.c("userAccount:" + j16 + " appid:" + j17 + " GetA1ByAccount return: not null");
        return (byte[]) wloginSigInfoA._en_A1.clone();
    }

    public byte[] d(long j16) {
        int i16;
        byte[] bArr;
        synchronized (this) {
            nl5.e eVar = this.f320148a.f320169e;
            i16 = eVar.f312689f;
            bArr = new byte[i16];
            if (i16 > 0) {
                System.arraycopy(eVar.f312699d, eVar.f312691h, bArr, 0, i16);
            }
        }
        util.c("user:" + j16 + " GetPicture data len:" + i16);
        return bArr;
    }

    public byte[] e(long j16, long j17, int i16, b bVar, String str) {
        byte[] bytes;
        byte[] bArrF;
        byte[] bArr;
        boolean z16;
        int type;
        byte[] bArrH;
        String strSubstring = str;
        util.c("wtlogin login with GetStWithPasswd:user:" + j16 + " appid:" + j17 + " dwSigMap:" + i16 + " ...");
        if (strSubstring != null && str.length() > 16) {
            strSubstring = strSubstring.substring(0, 16);
        }
        synchronized (this) {
            int[] iArr = f320147h;
            if (iArr == null) {
                iArr = new int[b.valuesCustom().length];
                try {
                    iArr[2] = 3;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[1] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[0] = 1;
                } catch (NoSuchFieldError unused3) {
                }
                f320147h = iArr;
            }
            int i17 = iArr[bVar.ordinal()];
            if (i17 != 1) {
                if (i17 != 2) {
                    if (i17 != 3) {
                        return null;
                    }
                    byte[] bArrC = c(j16, j17);
                    if (bArrC != null && bArrC.length >= 16) {
                        bArr = bArrC;
                        z16 = true;
                    }
                    util.c("USER_WITH_A1 tmp_pwd null");
                    return null;
                }
                if (strSubstring == null || strSubstring.length() == 0) {
                    util.c("USER_WITH_MD5 userPasswd null");
                    return null;
                }
                try {
                    bArrF = (byte[]) strSubstring.getBytes(KindaConfigCacheStg.SAVE_CHARSET).clone();
                    bArr = bArrF;
                    z16 = false;
                } catch (Exception unused4) {
                    return null;
                }
            } else {
                if (strSubstring == null || strSubstring.length() == 0) {
                    util.c("USER_WITH_PWD userPasswd null");
                    return null;
                }
                try {
                    bytes = strSubstring.getBytes("ISO8859_1");
                } catch (UnsupportedEncodingException unused5) {
                    bytes = strSubstring.getBytes();
                }
                bArrF = new ol5.d().f(bytes);
                bArr = bArrF;
                z16 = false;
            }
            g gVar = this.f320148a;
            try {
                type = ((ConnectivityManager) this.f320152e.getSystemService("connectivity")).getActiveNetworkInfo().getType();
            } catch (Exception unused6) {
                type = 0;
            }
            gVar.f320177m = type != 0 ? type == 1 ? 2 : 0 : 1;
            g gVar2 = this.f320148a;
            String str2 = "wifi";
            try {
                NetworkInfo activeNetworkInfo = ((ConnectivityManager) this.f320152e.getSystemService("connectivity")).getActiveNetworkInfo();
                if (activeNetworkInfo.getType() == 0) {
                    String extraInfo = activeNetworkInfo.getExtraInfo();
                    if (extraInfo != null) {
                        str2 = extraInfo;
                    }
                }
            } catch (Exception unused7) {
            }
            gVar2.f320179o = str2.getBytes();
            g gVar3 = this.f320148a;
            gVar3.f320170f = j16;
            gVar3.f320171g = j17;
            gVar3.getClass();
            gVar3.f320168d = new nl5.d();
            h hVar = this.f320149b;
            this.f320151d = hVar;
            if (z16) {
                g gVar4 = this.f320148a;
                bArrH = hVar.g(j17, 1, j16, 0, gVar4.f320189y, bArr, this.f320154g, this.f320153f, null, i16, 1L, 1, 0, 1, 102400, 1, gVar4.f320186v);
            } else {
                byte[] bArr2 = new byte[4];
                util.q(bArr2, 0, System.currentTimeMillis() / 1000);
                h hVar2 = this.f320149b;
                g gVar5 = this.f320148a;
                bArrH = hVar2.h(j17, 1, j16, 0, gVar5.f320189y, bArr2, 0, bArr, this.f320154g, this.f320153f, null, i16, 1L, 1, 0, 1, 102400, 1, gVar5.f320186v);
            }
            util.c("wtlogin login with GetStWithPasswd:user:" + j16 + " appid:" + j17 + " dwSigMap:" + i16 + " end");
            return bArrH;
        }
    }

    public int f(byte[] bArr) throws IOException {
        int iE;
        if (bArr == null || bArr.length == 0 || this.f320151d == null) {
            return -1017;
        }
        StringBuilder sb6 = new StringBuilder("user:");
        g gVar = this.f320148a;
        sb6.append(gVar.f320170f);
        sb6.append(" ResolveSvrData ...");
        util.c(sb6.toString());
        e eVar = this.f320151d;
        int length = bArr.length;
        if (length <= 17) {
            eVar.getClass();
            iE = -1009;
        } else {
            eVar.f320160c = (length - 15) - 2;
            if (length > eVar.f320158a) {
                int i16 = length + 128;
                eVar.f320158a = i16;
                eVar.f320161d = new byte[i16];
            }
            eVar.f320159b = length;
            System.arraycopy(bArr, 0, eVar.f320161d, 0, length);
            byte[] bArrA = ol5.e.a(eVar.f320161d, 16, eVar.f320160c, eVar.f320164g.f320167c);
            if (bArrA == null) {
                iE = TXLivePluginDef.ErrorCode.CODE_PARAMTYPEERROR;
            } else {
                eVar.f320160c = bArrA.length;
                if (bArrA.length + 15 + 2 > eVar.f320158a) {
                    int length2 = bArrA.length + 15 + 2;
                    eVar.f320158a = length2;
                    byte[] bArr2 = new byte[length2];
                    System.arraycopy(eVar.f320161d, 0, bArr2, 0, eVar.f320159b);
                    eVar.f320161d = bArr2;
                }
                eVar.f320159b = 0;
                System.arraycopy(bArrA, 0, eVar.f320161d, 16, bArrA.length);
                eVar.f320159b += bArrA.length + 17;
                iE = 0;
            }
            if (iE >= 0) {
                iE = eVar.e(eVar.f320161d, 16, eVar.f320160c);
            }
        }
        if (iE == 1) {
            b(gVar.f320170f);
        }
        util.c("user:" + gVar.f320170f + " ResolveSvrData ret=" + iE);
        return iE;
    }

    public final void g(byte[] bArr) {
        byte[] bArr2 = new byte[bArr.length];
        g gVar = this.f320148a;
        gVar.f320175k = bArr2;
        System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
        int length = bArr.length + 1;
        byte[] bArr3 = new byte[length];
        bArr3[0] = 35;
        System.arraycopy(bArr, 0, bArr3, 1, bArr.length);
        SecureRandom secureRandom = gVar.f320165a;
        byte[] seed = SecureRandom.getSeed(16);
        byte[] bArr4 = new byte[seed.length + length];
        System.arraycopy(seed, 0, bArr4, 0, seed.length);
        System.arraycopy(bArr3, 0, bArr4, seed.length, length);
        gVar.f320166b = ol5.d.k(bArr4);
    }
}
