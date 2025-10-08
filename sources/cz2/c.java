package cz2;

import android.content.Context;
import android.database.Cursor;
import android.graphics.Bitmap;
import android.provider.ContactsContract;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.c4;
import com.tencent.mm.sdk.platformtools.g5;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.e9;
import h70.j;
import java.io.IOException;
import java.io.InputStream;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Locale;
import nz0.k;
import pp4.u;

/* loaded from: classes10.dex */
public abstract class c {

    /* renamed from: a */
    public static final g5 f207027a = new g5();

    /* renamed from: b */
    public static final HashMap f207028b = new HashMap();

    /* renamed from: c */
    public static final HashMap f207029c = new HashMap();

    /* renamed from: d */
    public static final HashMap f207030d = new HashMap();

    /* renamed from: e */
    public static final HashMap f207031e = new HashMap();

    /* renamed from: f */
    public static final HashMap f207032f = new HashMap();

    public static String a(String str) throws IOException {
        HashMap map = f207029c;
        if (map.size() == 0) {
            k();
        }
        if (m(str)) {
            String strI = f.i(o(str));
            ArrayList arrayList = new ArrayList(map.keySet());
            Collections.sort(arrayList, Collections.reverseOrder(new b(null)));
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                String str2 = (String) it.next();
                if (strI.startsWith(str2)) {
                    return str2;
                }
            }
        }
        return null;
    }

    public static String b(String str) throws IOException {
        HashMap map = f207029c;
        if (map.size() == 0) {
            k();
        }
        if (!m(str)) {
            return str;
        }
        String strI = f.i(o(str));
        ArrayList arrayList = new ArrayList(map.keySet());
        Collections.sort(arrayList, Collections.reverseOrder(new b(null)));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            String str2 = (String) it.next();
            if (strI.startsWith(str2)) {
                return strI.substring(str2.length());
            }
        }
        return strI;
    }

    public static String c(String str) {
        String strE;
        String strI = f.i(str);
        String strI2 = f.i(strI);
        String strA = m(strI2) ? a(strI2) : null;
        if (x8.K0(strA)) {
            strE = g5.e(strI);
        } else {
            String strSubstring = o(strI2).substring(strA.length());
            String strF = f207027a.f(strA, strSubstring);
            if (!x8.K0(strF)) {
                strSubstring = strF;
            }
            if (strSubstring.startsWith("+")) {
                strE = "+" + strA + " " + strSubstring.replace("+", "");
            } else {
                strE = "+" + strA + " " + strSubstring;
            }
        }
        if (strE.length() <= 25) {
            return strE;
        }
        return strE.substring(0, 25) + "...";
    }

    public static Bitmap d(Context context, String str, boolean z16) {
        if (x8.K0(str)) {
            return null;
        }
        return qo4.b.b(str, context, z16);
    }

    /* JADX WARN: Code restructure failed: missing block: B:46:0x0050, code lost:
    
        r2 = r9.getString(0);
     */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0061 A[DONT_GENERATE, PHI: r2
  0x0061: PHI (r2v3 java.lang.String) = (r2v1 java.lang.String), (r2v5 java.lang.String) binds: [B:52:0x005e, B:56:0x0069] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.lang.String e(android.content.Context r9, java.lang.String r10) {
        /*
            java.lang.Class<h70.j> r0 = h70.j.class
            bv4.m r0 = bv4.n0.c(r0)
            h70.j r0 = (h70.j) r0
            g70.f r0 = (g70.f) r0
            r0.getClass()
            java.lang.String r0 = "android.permission.READ_CONTACTS"
            r1 = 1
            boolean r0 = pp4.u.d(r9, r0, r1)
            r2 = 0
            if (r0 != 0) goto L1f
            java.lang.String r9 = "MicroMsg.IPCallAddressUtil"
            java.lang.String r10 = "no contact permission"
            com.tencent.mm.sdk.platformtools.m2.e(r9, r10, r2)
            return r2
        L1f:
            android.content.ContentResolver r3 = r9.getContentResolver()
            android.net.Uri r4 = android.provider.ContactsContract.CommonDataKinds.Phone.CONTENT_URI
            java.lang.String r9 = "contact_id"
            java.lang.String r0 = "data1"
            java.lang.String[] r5 = new java.lang.String[]{r9, r0}
            r6 = 0
            r7 = 0
            r8 = 0
            android.database.Cursor r9 = r3.query(r4, r5, r6, r7, r8)
            if (r9 == 0) goto L69
            boolean r0 = r9.moveToFirst()     // Catch: java.lang.Throwable -> L5b java.lang.Exception -> L5d
            if (r0 == 0) goto L69
        L3c:
            boolean r0 = r9.isAfterLast()     // Catch: java.lang.Throwable -> L5b java.lang.Exception -> L5d
            if (r0 != 0) goto L69
            java.lang.String r0 = qo4.b.a(r10)     // Catch: java.lang.Throwable -> L5b java.lang.Exception -> L5d
            java.lang.String r3 = r9.getString(r1)     // Catch: java.lang.Throwable -> L5b java.lang.Exception -> L5d
            boolean r0 = android.telephony.PhoneNumberUtils.compare(r0, r3)     // Catch: java.lang.Throwable -> L5b java.lang.Exception -> L5d
            if (r0 == 0) goto L57
            r10 = 0
            java.lang.String r10 = r9.getString(r10)     // Catch: java.lang.Throwable -> L5b java.lang.Exception -> L5d
            r2 = r10
            goto L69
        L57:
            r9.moveToNext()     // Catch: java.lang.Throwable -> L5b java.lang.Exception -> L5d
            goto L3c
        L5b:
            r10 = move-exception
            goto L65
        L5d:
            r10 = move-exception
            r10.getMessage()     // Catch: java.lang.Throwable -> L5b
        L61:
            r9.close()
            goto L6c
        L65:
            r9.close()
            throw r10
        L69:
            if (r9 == 0) goto L6c
            goto L61
        L6c:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: cz2.c.e(android.content.Context, java.lang.String):java.lang.String");
    }

    public static String f(String str) throws IOException {
        HashMap map = f207029c;
        if (map.size() == 0) {
            k();
        }
        if (x8.K0(str)) {
            return null;
        }
        return (String) map.get(str);
    }

    public static String g(String str) throws IOException {
        HashMap map = f207031e;
        if (map.size() == 0) {
            k();
        }
        if (x8.K0(str)) {
            return null;
        }
        return (String) map.get(str);
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x0041  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.lang.String h() throws java.io.IOException {
        /*
            java.util.HashMap r0 = cz2.c.f207030d
            int r0 = r0.size()
            if (r0 != 0) goto Lb
            k()
        Lb:
            android.content.Context r0 = com.tencent.mm.sdk.platformtools.a3.f181960a
            java.lang.String r0 = com.tencent.mm.sdk.platformtools.x8.c0(r0)
            boolean r1 = com.tencent.mm.sdk.platformtools.x8.K0(r0)
            java.lang.String r2 = "final sim countryCode: %s"
            java.util.HashMap r3 = cz2.c.f207032f
            java.lang.String r4 = ""
            java.lang.String r5 = "MicroMsg.IPCallAddressUtil"
            if (r1 != 0) goto L41
            java.lang.String r1 = "simCountryCode: %s"
            java.lang.Object[] r6 = new java.lang.Object[]{r0}
            com.tencent.mm.sdk.platformtools.m2.j(r5, r1, r6)
            java.lang.String r0 = r0.toUpperCase()
            java.lang.Object r0 = r3.get(r0)
            java.lang.String r0 = (java.lang.String) r0
            boolean r1 = com.tencent.mm.sdk.platformtools.x8.K0(r0)
            if (r1 != 0) goto L41
            java.lang.Object[] r1 = new java.lang.Object[]{r0}
            com.tencent.mm.sdk.platformtools.m2.j(r5, r2, r1)
            goto L42
        L41:
            r0 = r4
        L42:
            boolean r1 = com.tencent.mm.sdk.platformtools.x8.K0(r0)
            if (r1 != 0) goto L49
            return r0
        L49:
            nt0.na r0 = nt0.na.a()
            java.lang.String r0 = r0.f314354g
            java.lang.String r1 = "personalInfoCountryCode: %s"
            java.lang.Object[] r6 = new java.lang.Object[]{r0}
            com.tencent.mm.sdk.platformtools.m2.j(r5, r1, r6)
            boolean r1 = com.tencent.mm.sdk.platformtools.x8.K0(r0)
            if (r1 != 0) goto L72
            java.lang.Object r0 = r3.get(r0)
            java.lang.String r0 = (java.lang.String) r0
            boolean r1 = com.tencent.mm.sdk.platformtools.x8.K0(r0)
            if (r1 != 0) goto L72
            java.lang.Object[] r1 = new java.lang.Object[]{r0}
            com.tencent.mm.sdk.platformtools.m2.j(r5, r2, r1)
            return r0
        L72:
            android.content.Context r0 = com.tencent.mm.sdk.platformtools.a3.f181960a
            r1 = 2131759708(0x7f10125c, float:1.9150416E38)
            java.lang.String r0 = r0.getString(r1)
            java.lang.String r1 = "fallbackCountryCode: %s"
            java.lang.Object[] r2 = new java.lang.Object[]{r0}
            com.tencent.mm.sdk.platformtools.m2.j(r5, r1, r2)
            java.lang.String r1 = "+"
            java.lang.String r0 = r0.replace(r1, r4)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: cz2.c.h():java.lang.String");
    }

    public static int i(String str, String str2) {
        j jVar = (j) n0.c(j.class);
        Context context = a3.f181960a;
        ((g70.f) jVar).getClass();
        if (!u.d(context, "android.permission.READ_CONTACTS", true)) {
            m2.e("MicroMsg.IPCallAddressUtil", "no contact permission", null);
            return -1;
        }
        Cursor cursorQuery = a3.f181960a.getContentResolver().query(ContactsContract.CommonDataKinds.Phone.CONTENT_URI, null, "contact_id=?", new String[]{str}, null);
        String strI = f.i(str2);
        try {
            try {
                if (cursorQuery.moveToFirst()) {
                    while (!cursorQuery.isAfterLast()) {
                        int i16 = cursorQuery.getInt(cursorQuery.getColumnIndex("data2"));
                        if (f.i(cursorQuery.getString(cursorQuery.getColumnIndex("data1"))).equals(strI)) {
                            return i16;
                        }
                        cursorQuery.moveToNext();
                    }
                }
            } catch (Exception e16) {
                m2.e("MicroMsg.IPCallAddressUtil", "getPhoneTypeByContactIdAndPhoneNumber error: %s", e16.getMessage());
            }
            return -1;
        } finally {
            cursorQuery.close();
        }
    }

    public static String j(String str) throws NoSuchAlgorithmException {
        if (x8.K0(str)) {
            return null;
        }
        rz0.a aVarH = k.aa().h(rj.k.g(f.i(str).getBytes()));
        if (aVarH != null) {
            return aVarH.i();
        }
        return null;
    }

    public static void k() throws IOException {
        String str;
        f207029c.clear();
        f207030d.clear();
        f207031e.clear();
        f207032f.clear();
        f207028b.clear();
        InputStream inputStreamOpen = null;
        try {
            try {
                inputStreamOpen = a3.f181960a.getAssets().open("ipcall_country_code.txt");
                byte[] bArr = new byte[inputStreamOpen.available()];
                inputStreamOpen.read(bArr);
                str = new String(bArr);
                try {
                    inputStreamOpen.close();
                } catch (IOException e16) {
                    boolean z16 = x8.f182599a;
                    m2.e("MicroMsg.IPCallAddressUtil", "exception:%s", c4.c(e16));
                }
            } catch (Throwable th6) {
                if (inputStreamOpen != null) {
                    try {
                        inputStreamOpen.close();
                    } catch (IOException e17) {
                        boolean z17 = x8.f182599a;
                        m2.e("MicroMsg.IPCallAddressUtil", "exception:%s", c4.c(e17));
                    }
                }
                throw th6;
            }
        } catch (IOException e18) {
            boolean z18 = x8.f182599a;
            m2.e("MicroMsg.IPCallAddressUtil", "exception:%s", c4.c(e18));
            if (inputStreamOpen != null) {
                try {
                    inputStreamOpen.close();
                } catch (IOException e19) {
                    boolean z19 = x8.f182599a;
                    m2.e("MicroMsg.IPCallAddressUtil", "exception:%s", c4.c(e19));
                }
            }
            str = "";
        }
        String[] strArrSplit = str.trim().split("\n");
        for (int i16 = 0; i16 < strArrSplit.length; i16++) {
            String[] strArrSplit2 = strArrSplit[i16].trim().split(" ");
            if (strArrSplit2.length < 2) {
                m2.e("MicroMsg.IPCallAddressUtil", "this country item has problem %s", strArrSplit[i16]);
            } else {
                d dVar = new d();
                dVar.f207033a = strArrSplit2[0];
                dVar.f207034b = strArrSplit2[1];
                String strL = e9.k().l(strArrSplit2[0]);
                if (x8.K0(strL)) {
                    strL = new Locale("", strArrSplit2[0]).getDisplayCountry(a3.f181964e.getConfiguration().locale);
                }
                dVar.f207035c = strL;
                f207031e.put(dVar.f207034b, dVar.f207033a);
                f207032f.put(dVar.f207033a, dVar.f207034b);
                f207029c.put(dVar.f207034b, dVar.f207035c);
                f207030d.put(dVar.f207035c, dVar.f207034b);
                f207028b.put(dVar.f207033a, dVar);
            }
        }
    }

    public static boolean l(String str) throws IOException {
        HashMap map = f207029c;
        if (map.size() == 0) {
            k();
        }
        return map.containsKey(str);
    }

    public static boolean m(String str) {
        if (x8.K0(str)) {
            return false;
        }
        return str.startsWith("+") || str.startsWith("00");
    }

    public static String n(int i16) {
        Context context = a3.f181960a;
        return i16 != 1 ? i16 != 2 ? i16 != 4 ? i16 != 5 ? i16 != 10 ? context.getString(R.string.hi2) : context.getString(R.string.hhx) : context.getString(R.string.hi0) : context.getString(R.string.hhy) : context.getString(R.string.hi1) : context.getString(R.string.hhz);
    }

    public static String o(String str) {
        return !x8.K0(str) ? str.startsWith("+") ? str.substring(1) : str.startsWith("00") ? str.substring(2) : str : str;
    }
}
