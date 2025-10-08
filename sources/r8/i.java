package r8;

import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.metadata.id3.ApicFrame;
import com.google.android.exoplayer2.metadata.id3.ChapterFrame;
import com.google.android.exoplayer2.metadata.id3.ChapterTocFrame;
import com.google.android.exoplayer2.metadata.id3.CommentFrame;
import com.google.android.exoplayer2.metadata.id3.GeobFrame;
import com.google.android.exoplayer2.metadata.id3.Id3Frame;
import com.google.android.exoplayer2.metadata.id3.PrivFrame;
import com.google.android.exoplayer2.metadata.id3.TextInformationFrame;
import com.google.android.exoplayer2.metadata.id3.UrlLinkFrame;
import com.tencent.kinda.framework.app.KindaConfigCacheStg;
import com.tencent.mapsdk.internal.rv;
import io.flutter.embedding.android.KeyboardMap;
import j9.d0;
import j9.p;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Locale;

/* loaded from: classes15.dex */
public final class i implements p8.b {

    /* renamed from: a, reason: collision with root package name */
    public static final int f343102a = d0.f("ID3");

    public i(g gVar) {
    }

    public static ApicFrame c(p pVar, int i16, int i17) {
        int iR;
        String strConcat;
        int iM = pVar.m();
        String strO = o(iM);
        int i18 = i16 - 1;
        byte[] bArr = new byte[i18];
        pVar.b(bArr, 0, i18);
        if (i17 == 2) {
            strConcat = "image/" + d0.k(new String(bArr, 0, 3, KindaConfigCacheStg.SAVE_CHARSET));
            if (strConcat.equals("image/jpg")) {
                strConcat = "image/jpeg";
            }
            iR = 2;
        } else {
            iR = r(bArr, 0);
            String strK = d0.k(new String(bArr, 0, iR, KindaConfigCacheStg.SAVE_CHARSET));
            strConcat = strK.indexOf(47) == -1 ? "image/".concat(strK) : strK;
        }
        int i19 = bArr[iR + 1] & 255;
        int i26 = iR + 2;
        int iQ = q(bArr, i26, iM);
        String str = new String(bArr, i26, iQ - i26, strO);
        int iN = iQ + n(iM);
        return new ApicFrame(strConcat, str, i19, i18 <= iN ? new byte[0] : Arrays.copyOfRange(bArr, iN, i18));
    }

    public static ChapterFrame d(p pVar, int i16, int i17, boolean z16, int i18, g gVar) {
        int i19 = pVar.f278622b;
        int iR = r(pVar.f278621a, i19);
        String str = new String(pVar.f278621a, i19, iR - i19, KindaConfigCacheStg.SAVE_CHARSET);
        pVar.w(iR + 1);
        int iC = pVar.c();
        int iC2 = pVar.c();
        long jN = pVar.n();
        long j16 = jN == KeyboardMap.kValueMask ? -1L : jN;
        long jN2 = pVar.n();
        long j17 = jN2 == KeyboardMap.kValueMask ? -1L : jN2;
        ArrayList arrayList = new ArrayList();
        int i26 = i19 + i16;
        while (pVar.f278622b < i26) {
            Id3Frame id3FrameG = g(i17, pVar, z16, i18, gVar);
            if (id3FrameG != null) {
                arrayList.add(id3FrameG);
            }
        }
        Id3Frame[] id3FrameArr = new Id3Frame[arrayList.size()];
        arrayList.toArray(id3FrameArr);
        return new ChapterFrame(str, iC, iC2, j16, j17, id3FrameArr);
    }

    public static ChapterTocFrame e(p pVar, int i16, int i17, boolean z16, int i18, g gVar) {
        int i19 = pVar.f278622b;
        int iR = r(pVar.f278621a, i19);
        String str = new String(pVar.f278621a, i19, iR - i19, KindaConfigCacheStg.SAVE_CHARSET);
        pVar.w(iR + 1);
        int iM = pVar.m();
        boolean z17 = (iM & 2) != 0;
        boolean z18 = (iM & 1) != 0;
        int iM2 = pVar.m();
        String[] strArr = new String[iM2];
        for (int i26 = 0; i26 < iM2; i26++) {
            int i27 = pVar.f278622b;
            int iR2 = r(pVar.f278621a, i27);
            strArr[i26] = new String(pVar.f278621a, i27, iR2 - i27, KindaConfigCacheStg.SAVE_CHARSET);
            pVar.w(iR2 + 1);
        }
        ArrayList arrayList = new ArrayList();
        int i28 = i19 + i16;
        while (pVar.f278622b < i28) {
            Id3Frame id3FrameG = g(i17, pVar, z16, i18, gVar);
            if (id3FrameG != null) {
                arrayList.add(id3FrameG);
            }
        }
        Id3Frame[] id3FrameArr = new Id3Frame[arrayList.size()];
        arrayList.toArray(id3FrameArr);
        return new ChapterTocFrame(str, z17, z18, strArr, id3FrameArr);
    }

    public static CommentFrame f(p pVar, int i16) {
        if (i16 < 4) {
            return null;
        }
        int iM = pVar.m();
        String strO = o(iM);
        byte[] bArr = new byte[3];
        pVar.b(bArr, 0, 3);
        String str = new String(bArr, 0, 3);
        int i17 = i16 - 4;
        byte[] bArr2 = new byte[i17];
        pVar.b(bArr2, 0, i17);
        int iQ = q(bArr2, 0, iM);
        String str2 = new String(bArr2, 0, iQ, strO);
        int iN = iQ + n(iM);
        return new CommentFrame(str, str2, iN < i17 ? new String(bArr2, iN, q(bArr2, iN, iM) - iN, strO) : "");
    }

    /* JADX WARN: Removed duplicated region for block: B:144:0x0198  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x01b1  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x01c8 A[Catch: all -> 0x0124, UnsupportedEncodingException -> 0x01e5, TryCatch #2 {UnsupportedEncodingException -> 0x01e5, all -> 0x0124, blocks: (B:96:0x0112, B:157:0x01da, B:98:0x011a, B:107:0x0133, B:109:0x013b, B:117:0x0155, B:126:0x016b, B:137:0x0184, B:143:0x0193, B:149:0x01a2, B:154:0x01b9, B:155:0x01c8), top: B:166:0x0108 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static com.google.android.exoplayer2.metadata.id3.Id3Frame g(int r20, j9.p r21, boolean r22, int r23, r8.g r24) {
        /*
            Method dump skipped, instructions count: 495
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: r8.i.g(int, j9.p, boolean, int, r8.g):com.google.android.exoplayer2.metadata.id3.Id3Frame");
    }

    public static GeobFrame h(p pVar, int i16) {
        int iM = pVar.m();
        String strO = o(iM);
        int i17 = i16 - 1;
        byte[] bArr = new byte[i17];
        pVar.b(bArr, 0, i17);
        int iR = r(bArr, 0);
        String str = new String(bArr, 0, iR, KindaConfigCacheStg.SAVE_CHARSET);
        int i18 = iR + 1;
        int iQ = q(bArr, i18, iM);
        String str2 = new String(bArr, i18, iQ - i18, strO);
        int iN = iQ + n(iM);
        int iQ2 = q(bArr, iN, iM);
        String str3 = new String(bArr, iN, iQ2 - iN, strO);
        int iN2 = iQ2 + n(iM);
        return new GeobFrame(str, str2, str3, i17 <= iN2 ? new byte[0] : Arrays.copyOfRange(bArr, iN2, i17));
    }

    public static PrivFrame i(p pVar, int i16) {
        byte[] bArr = new byte[i16];
        pVar.b(bArr, 0, i16);
        int iR = r(bArr, 0);
        String str = new String(bArr, 0, iR, KindaConfigCacheStg.SAVE_CHARSET);
        int i17 = iR + 1;
        return new PrivFrame(str, i16 <= i17 ? new byte[0] : Arrays.copyOfRange(bArr, i17, i16));
    }

    public static TextInformationFrame j(p pVar, int i16, String str) {
        if (i16 < 1) {
            return null;
        }
        int iM = pVar.m();
        String strO = o(iM);
        int i17 = i16 - 1;
        byte[] bArr = new byte[i17];
        pVar.b(bArr, 0, i17);
        return new TextInformationFrame(str, null, new String(bArr, 0, q(bArr, 0, iM), strO));
    }

    public static TextInformationFrame k(p pVar, int i16) {
        if (i16 < 1) {
            return null;
        }
        int iM = pVar.m();
        String strO = o(iM);
        int i17 = i16 - 1;
        byte[] bArr = new byte[i17];
        pVar.b(bArr, 0, i17);
        int iQ = q(bArr, 0, iM);
        String str = new String(bArr, 0, iQ, strO);
        int iN = iQ + n(iM);
        return new TextInformationFrame("TXXX", str, iN < i17 ? new String(bArr, iN, q(bArr, iN, iM) - iN, strO) : "");
    }

    public static UrlLinkFrame l(p pVar, int i16, String str) {
        byte[] bArr = new byte[i16];
        pVar.b(bArr, 0, i16);
        return new UrlLinkFrame(str, null, new String(bArr, 0, r(bArr, 0), KindaConfigCacheStg.SAVE_CHARSET));
    }

    public static UrlLinkFrame m(p pVar, int i16) {
        if (i16 < 1) {
            return null;
        }
        int iM = pVar.m();
        String strO = o(iM);
        int i17 = i16 - 1;
        byte[] bArr = new byte[i17];
        pVar.b(bArr, 0, i17);
        int iQ = q(bArr, 0, iM);
        String str = new String(bArr, 0, iQ, strO);
        int iN = iQ + n(iM);
        return new UrlLinkFrame("WXXX", str, iN < i17 ? new String(bArr, iN, r(bArr, iN) - iN, KindaConfigCacheStg.SAVE_CHARSET) : "");
    }

    public static int n(int i16) {
        return (i16 == 0 || i16 == 3) ? 1 : 2;
    }

    public static String o(int i16) {
        return i16 != 1 ? i16 != 2 ? i16 != 3 ? KindaConfigCacheStg.SAVE_CHARSET : rv.f32703b : "UTF-16BE" : "UTF-16";
    }

    public static String p(int i16, int i17, int i18, int i19, int i26) {
        return i16 == 2 ? String.format(Locale.US, "%c%c%c", Integer.valueOf(i17), Integer.valueOf(i18), Integer.valueOf(i19)) : String.format(Locale.US, "%c%c%c%c", Integer.valueOf(i17), Integer.valueOf(i18), Integer.valueOf(i19), Integer.valueOf(i26));
    }

    public static int q(byte[] bArr, int i16, int i17) {
        int iR = r(bArr, i16);
        if (i17 == 0 || i17 == 3) {
            return iR;
        }
        while (iR < bArr.length - 1) {
            if (iR % 2 == 0 && bArr[iR + 1] == 0) {
                return iR;
            }
            iR = r(bArr, iR + 1);
        }
        return bArr.length;
    }

    public static int r(byte[] bArr, int i16) {
        while (i16 < bArr.length) {
            if (bArr[i16] == 0) {
                return i16;
            }
            i16++;
        }
        return bArr.length;
    }

    public static int s(p pVar, int i16) {
        byte[] bArr = pVar.f278621a;
        int i17 = pVar.f278622b;
        while (true) {
            int i18 = i17 + 1;
            if (i18 >= i16) {
                return i16;
            }
            if ((bArr[i17] & 255) == 255 && bArr[i18] == 0) {
                System.arraycopy(bArr, i17 + 2, bArr, i18, (i16 - i17) - 2);
                i16--;
            }
            i17 = i18;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x0078 A[PHI: r3
  0x0078: PHI (r3v18 int) = (r3v6 int), (r3v21 int) binds: [B:40:0x0085, B:31:0x0075] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static boolean t(j9.p r18, int r19, int r20, boolean r21) {
        /*
            Method dump skipped, instructions count: 181
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: r8.i.t(j9.p, int, int, boolean):boolean");
    }

    @Override // p8.b
    public Metadata a(p8.e eVar) {
        ByteBuffer byteBuffer = eVar.f219617f;
        return b(byteBuffer.array(), byteBuffer.limit());
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0084  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public com.google.android.exoplayer2.metadata.Metadata b(byte[] r12, int r13) {
        /*
            Method dump skipped, instructions count: 197
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: r8.i.b(byte[], int):com.google.android.exoplayer2.metadata.Metadata");
    }
}
