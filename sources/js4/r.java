package js4;

import android.content.Context;
import android.content.res.AssetManager;
import android.util.SparseArray;
import android.util.SparseIntArray;
import com.tencent.mapsdk.internal.rv;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.c4;
import com.tencent.mm.sdk.platformtools.k2;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.sdk.platformtools.y8;
import com.tencent.mm.sdk.platformtools.z;
import java.io.DataInputStream;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import rd5.t0;

/* loaded from: classes11.dex */
public class r {

    /* renamed from: b */
    public static r f284059b;

    /* renamed from: f */
    public static volatile s f284063f;

    /* renamed from: g */
    public static volatile l f284064g;

    /* renamed from: h */
    public static volatile q f284065h;

    /* renamed from: a */
    public static final List f284058a = Arrays.asList("zh_CN", "en");

    /* renamed from: c */
    public static String f284060c = "";

    /* renamed from: d */
    public static boolean f284061d = false;

    /* renamed from: e */
    public static final byte[] f284062e = new byte[0];

    public r(AssetManager assetManager) {
    }

    public static void a() {
        if (f284063f != null) {
            s sVar = f284063f;
            SparseIntArray sparseIntArray = sVar.f284068a;
            if (sparseIntArray != null) {
                sparseIntArray.clear();
            }
            if (sVar.f284069b != null) {
                sVar.f284069b = null;
            }
            f284063f = null;
        }
        if (f284064g != null) {
            l lVar = f284064g;
            SparseArray sparseArray = lVar.f284050a;
            if (sparseArray != null) {
                sparseArray.clear();
            }
            if (lVar.f284051b != null) {
                lVar.f284051b = null;
            }
            f284064g = null;
        }
        if (f284065h != null) {
            q qVar = f284065h;
            SparseArray sparseArray2 = qVar.f284056a;
            if (sparseArray2 != null) {
                sparseArray2.clear();
            }
            if (qVar.f284057b != null) {
                qVar.f284057b = null;
            }
            f284065h = null;
        }
    }

    public static String b(Context context) {
        return y8.a(z.f182623h) ? context.getString(R.string.hx) : "";
    }

    public static r c(AssetManager assetManager) {
        r rVar;
        synchronized (r.class) {
            if (f284059b == null) {
                f284059b = new r(assetManager);
            }
            rVar = f284059b;
        }
        return rVar;
    }

    public static r g(Context context, String str) {
        Locale localeR;
        if (context.getResources() == null) {
            m2.e("MicroMsg.language.StringResouces", "the resource is null! why?", null);
            return null;
        }
        final AssetManager assetManagerA = eo.q.a();
        if (assetManagerA != null) {
            c(assetManagerA).getClass();
            if (x8.K0(str) || str.equalsIgnoreCase("language_default")) {
                Locale locale = Locale.getDefault();
                k2.t(context, locale);
                localeR = locale;
            } else {
                localeR = k2.r(str);
            }
            String string = localeR.toString();
            c(assetManagerA).getClass();
            boolean z16 = !f284058a.contains(string);
            f284061d = z16;
            if (z16) {
                final r rVarC = c(assetManagerA);
                rVarC.getClass();
                if (x8.K0(string)) {
                    m2.s("MicroMsg.language.StringResouces", "local is null.", null);
                } else if (string.equals(f284060c)) {
                    m2.j("MicroMsg.language.StringResouces", "local no change. local is :%s", string);
                } else if (eo.q.b("strings")) {
                    int iIndexOf = string.indexOf("_");
                    if (iIndexOf > 0) {
                        String strSubstring = string.substring(0, iIndexOf);
                        if (!strSubstring.equalsIgnoreCase("zh")) {
                            string = strSubstring;
                        }
                    }
                    a();
                    f284060c = string;
                    ((t0) t0.f344539d).a(new Runnable() { // from class: js4.r$$a
                        @Override // java.lang.Runnable
                        public final void run() {
                            r rVar = this.f284066d;
                            rVar.getClass();
                            m2.j("MicroMsg.language.StringResouces", "Init strings async.", null);
                            rVar.h(assetManagerA, r.f284060c);
                        }
                    });
                } else {
                    m2.s("MicroMsg.language.StringResouces", "expansions is not yet installed, skip", null);
                }
                return c(assetManagerA);
            }
            a();
            f284060c = string;
        }
        return null;
    }

    public final int d(DataInputStream dataInputStream, SparseArray sparseArray, int i16, int i17) throws IOException {
        try {
            int i18 = dataInputStream.readByte();
            if (i18 < 0) {
                return 0;
            }
            int[] iArr = new int[i18];
            int[] iArr2 = new int[i18];
            int i19 = 0;
            for (int i26 = 0; i26 < i18; i26++) {
                iArr[i26] = dataInputStream.readByte();
                iArr2[i26] = i17;
                short s16 = dataInputStream.readShort();
                i19 += s16;
                i17 += s16;
            }
            sparseArray.append(i16, new k(i16, iArr, iArr2));
            return i19;
        } catch (IOException e16) {
            boolean z16 = x8.f182599a;
            m2.e("MicroMsg.language.StringResouces", "exception:%s", c4.c(e16));
            return 0;
        }
    }

    public String e(int i16, int i17) {
        if (f284064g == null) {
            h(eo.q.a(), f284060c);
        }
        if (f284064g == null) {
            return null;
        }
        return f284064g.a(i16, i17, new Object[0]);
    }

    public String f(int i16) {
        if (f284063f == null) {
            h(eo.q.a(), f284060c);
        }
        if (f284063f == null) {
            return null;
        }
        s sVar = f284063f;
        SparseIntArray sparseIntArray = sVar.f284068a;
        try {
            int iIndexOfKey = sparseIntArray.indexOfKey(i16);
            if (iIndexOfKey < 0) {
                return null;
            }
            int iValueAt = sparseIntArray.valueAt(iIndexOfKey);
            return new String(sVar.f284069b, iValueAt, (iIndexOfKey < sparseIntArray.size() + (-1) ? sparseIntArray.valueAt(iIndexOfKey + 1) : sVar.f284069b.length) - iValueAt, rv.f32703b);
        } catch (UnsupportedEncodingException e16) {
            boolean z16 = x8.f182599a;
            m2.e("MicroMsg.language.StringsCollection", "[cpan] getString failed. %s", c4.c(e16));
            return null;
        } catch (Exception e17) {
            boolean z17 = x8.f182599a;
            m2.e("MicroMsg.language.StringsCollection", "[cpan] getString failed. %s", c4.c(e17));
            return null;
        }
    }

    public final void h(AssetManager assetManager, String str) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        synchronized (f284062e) {
            i(assetManager, str);
        }
        m2.j("MicroMsg.language.StringResouces", "lazyInitStringsLocked spent = %s", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
    }

    /* JADX WARN: Removed duplicated region for block: B:206:0x018c A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:208:0x0147 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:212:0x01a1 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:216:0x015c A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:226:? A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void i(android.content.res.AssetManager r19, java.lang.String r20) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 437
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: js4.r.i(android.content.res.AssetManager, java.lang.String):void");
    }
}
