package com.tencent.mm.modelimage;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.NinePatchDrawable;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.tencent.mm.autogen.mmdata.rpt.MsgRefactorReportStruct;
import com.tencent.mm.pointers.PInt;
import com.tencent.mm.pointers.PString;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.f4;
import com.tencent.mm.sdk.platformtools.r3;
import com.tencent.mm.sdk.platformtools.r4;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.i8;
import com.tencent.mm.vfs.w6;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import com.tencent.wcdb.support.CancellationSignal;
import gl.d4;
import java.io.IOException;
import java.lang.ref.SoftReference;
import java.lang.ref.WeakReference;
import java.lang.reflect.InvocationTargetException;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.WeakHashMap;
import java.util.concurrent.atomic.AtomicLong;

/* loaded from: classes7.dex */
public class o0 extends ht4.q0 implements d30.e0 {

    /* renamed from: r */
    public static final String[] f67006r = {"CREATE TABLE IF NOT EXISTS ImgInfo ( id INTEGER PRIMARY KEY, msgSvrId LONG, offset INT, totalLen INT, bigImgPath TEXT, thumbImgPath TEXT )", "CREATE TABLE IF NOT EXISTS ImgInfo2 ( id INTEGER PRIMARY KEY, msgSvrId LONG, offset INT, totalLen INT, bigImgPath TEXT, thumbImgPath TEXT, createtime INT, msglocalid INT, status INT, nettimes INT, reserved1 int  , reserved2 int  , reserved3 text  , reserved4 text, hashdthumb int DEFAULT 0, iscomplete INT DEFAULT 1, origImgMD5 TEXT, compressType INT DEFAULT 0, midImgPath TEXT, forwardType INT DEFAULT 0, hevcPath TEXT, sendImgType INT DEFAULT 0, originSourceMd5 TEXT, msgTalker TEXT )", "CREATE INDEX IF NOT EXISTS  serverImgInfoIndex ON ImgInfo2 ( msgSvrId ) ", "CREATE INDEX IF NOT EXISTS  serverImgInfoHdIndex ON ImgInfo2 ( reserved1 ) ", "CREATE INDEX IF NOT EXISTS  msgLocalIdIndex ON ImgInfo2 ( msglocalid ) ", "insert into imginfo2 (id,msgSvrId , offset , totalLen , bigImgPath , thumbImgPath) select id, msgSvrId, offset ,totallen , bigimgpath , thumbimgpath from imginfo; ", "delete from ImgInfo ; ", "CREATE INDEX IF NOT EXISTS iscomplete_index ON ImgInfo2 ( iscomplete ) ", "CREATE INDEX IF NOT EXISTS origImgMD5_index ON ImgInfo2 ( origImgMD5 ) "};

    /* renamed from: s */
    public static final String[] f67007s = {"CREATE TABLE IF NOT EXISTS ImgInfo ( id INTEGER PRIMARY KEY, msgSvrId LONG, offset INT, totalLen INT, bigImgPath TEXT, thumbImgPath TEXT )", "CREATE TABLE IF NOT EXISTS ImgInfo2 ( id INTEGER PRIMARY KEY, msgSvrId LONG, offset INT, totalLen INT, bigImgPath TEXT, thumbImgPath TEXT, createtime INT, msglocalid INT, status INT, nettimes INT, reserved1 int  , reserved2 int  , reserved3 text  , reserved4 text, hashdthumb int DEFAULT 0, iscomplete INT DEFAULT 1, origImgMD5 TEXT, compressType INT DEFAULT 0, midImgPath TEXT, forwardType INT DEFAULT 0, hevcPath TEXT, sendImgType INT DEFAULT 0, originSourceMd5 TEXT, msgTalker TEXT )", "CREATE INDEX IF NOT EXISTS  serverImgInfoIndex ON ImgInfo2 ( msgSvrId ) ", "CREATE INDEX IF NOT EXISTS  serverImgInfoHdIndex ON ImgInfo2 ( reserved1 ) ", "CREATE INDEX IF NOT EXISTS  msgLocalIdIndex ON ImgInfo2 ( msglocalid ) ", "CREATE INDEX IF NOT EXISTS  msgLocalIdTalkerIndex ON ImgInfo2 ( msglocalid,msgTalker ) ", "insert into imginfo2 (id,msgSvrId , offset , totalLen , bigImgPath , thumbImgPath) select id, msgSvrId, offset ,totallen , bigimgpath , thumbimgpath from imginfo; ", "delete from ImgInfo ; ", "CREATE INDEX IF NOT EXISTS iscomplete_index ON ImgInfo2 ( iscomplete ) ", "CREATE INDEX IF NOT EXISTS origImgMD5_index ON ImgInfo2 ( origImgMD5 ) "};

    /* renamed from: t */
    public static int f67008t = 0;

    /* renamed from: u */
    public static int f67009u = -1;

    /* renamed from: v */
    public static int f67010v = -1;

    /* renamed from: w */
    public static long f67011w = 0;

    /* renamed from: o */
    public final xu4.a0 f67020o;

    /* renamed from: q */
    public SoftReference f67022q;

    /* renamed from: d */
    public final rj.j f67012d = new mn0.h(40, new g0(this), o0.class);

    /* renamed from: e */
    public final List f67013e = new ArrayList();

    /* renamed from: f */
    public final Map f67014f = new HashMap();

    /* renamed from: g */
    public final Map f67015g = new HashMap();

    /* renamed from: h */
    public final Map f67016h = new HashMap();

    /* renamed from: i */
    public final Set f67017i = new HashSet();

    /* renamed from: m */
    public final r3 f67018m = f4.f182064b.f182065a;

    /* renamed from: n */
    public final Map f67019n = new HashMap();

    /* renamed from: p */
    public final FrameLayout.LayoutParams f67021p = new FrameLayout.LayoutParams(-2, -2);

    public o0(xu4.a0 a0Var) {
        String[] strArr = null;
        this.f67020o = null;
        Iterator it = n0.f66995a.iterator();
        while (it.hasNext()) {
            String str = ((m0) it.next()).f66984a;
            Cursor cursorA = a0Var.a("PRAGMA table_info(" + str + ")", strArr, 2);
            int columnIndex = cursorA.getColumnIndex(TPReportKeys.PlayerStep.PLAYER_TRACK_NAME);
            boolean z16 = false;
            boolean z17 = false;
            boolean z18 = false;
            boolean z19 = false;
            boolean z26 = false;
            boolean z27 = false;
            boolean z28 = false;
            boolean z29 = false;
            boolean z36 = false;
            while (cursorA.moveToNext()) {
                if (columnIndex >= 0) {
                    String string = cursorA.getString(columnIndex);
                    Iterator it5 = it;
                    z16 = "hashdthumb".equals(string) ? true : z16;
                    z17 = "iscomplete".equals(string) ? true : z17;
                    z18 = "origImgMD5".equals(string) ? true : z18;
                    z19 = "compressType".equals(string) ? true : z19;
                    z26 = "midImgPath".equals(string) ? true : z26;
                    z27 = "forwardType".equals(string) ? true : z27;
                    z28 = "hevcPath".equals(string) ? true : z28;
                    z29 = "originSourceMd5".equals(string) ? true : z29;
                    it = it5;
                    z36 = "msgTalker".equals(string) ? true : z36;
                }
            }
            Iterator it6 = it;
            cursorA.close();
            long jB = rg0.j1.u().f345459f.b(Thread.currentThread().getId());
            if (!z16) {
                a0Var.i(str, "Alter table " + str + " add hashdthumb INT DEFAULT 0");
            }
            if (!z17) {
                a0Var.i(str, "Alter table " + str + " add iscomplete INT DEFAULT 1");
            }
            if (!z18) {
                a0Var.i(str, "Alter table " + str + " add origImgMD5 TEXT");
            }
            if (!z19) {
                a0Var.i(str, "Alter table " + str + " add compressType INT DEFAULT 0");
            }
            if (!z26) {
                a0Var.i(str, "Alter table " + str + " add midImgPath TEXT");
            }
            if (!z27) {
                a0Var.i(str, "Alter table " + str + " add forwardType INT DEFAULT 0");
            }
            if (!z28) {
                a0Var.i(str, "Alter table " + str + " add hevcPath TEXT");
            }
            a0Var.i(str, "Alter table " + str + " add sendImgType INT DEFAULT 0");
            if (!z29) {
                a0Var.i(str, "Alter table " + str + " add originSourceMd5 TEXT");
            }
            if (!z36) {
                a0Var.i(str, "Alter table " + str + " add msgTalker TEXT");
            }
            if (jB > 0) {
                rg0.j1.u().f345459f.h(jB);
            }
            it = it6;
            strArr = null;
        }
        this.f67020o = a0Var;
        c7();
    }

    public static String[] X1(String str) {
        if (!sn0.p.T0.a("ImgInfo2")) {
            return new String[]{"CREATE TABLE IF NOT EXISTS " + str + " ( id INTEGER PRIMARY KEY, msgSvrId LONG, offset INT, totalLen INT, bigImgPath TEXT, thumbImgPath TEXT, createtime INT, msglocalid INT, status INT, nettimes INT, reserved1 int  , reserved2 int  , reserved3 text  , reserved4 text, hashdthumb int DEFAULT 0, iscomplete INT DEFAULT 1, origImgMD5 TEXT, compressType INT DEFAULT 0, midImgPath TEXT, forwardType INT DEFAULT 0, hevcPath TEXT, sendImgType INT DEFAULT 0, msgTalker TEXT )", "CREATE INDEX IF NOT EXISTS " + str + "serverImgInfoIndex ON " + str + " ( msgSvrId ) ", "CREATE INDEX IF NOT EXISTS " + str + "serverImgInfoHdIndex ON " + str + " ( reserved1 ) ", "CREATE INDEX IF NOT EXISTS " + str + "msgLocalIdIndex ON " + str + " ( msglocalid ) ", "CREATE INDEX IF NOT EXISTS " + str + "iscomplete_index ON " + str + " ( iscomplete ) ", "CREATE INDEX IF NOT EXISTS " + str + "origImgMD5_index ON " + str + " ( origImgMD5 ) "};
        }
        return new String[]{"CREATE TABLE IF NOT EXISTS " + str + " ( id INTEGER PRIMARY KEY, msgSvrId LONG, offset INT, totalLen INT, bigImgPath TEXT, thumbImgPath TEXT, createtime INT, msglocalid INT, status INT, nettimes INT, reserved1 int  , reserved2 int  , reserved3 text  , reserved4 text, hashdthumb int DEFAULT 0, iscomplete INT DEFAULT 1, origImgMD5 TEXT, compressType INT DEFAULT 0, midImgPath TEXT, forwardType INT DEFAULT 0, hevcPath TEXT, sendImgType INT DEFAULT 0, msgTalker TEXT )", "CREATE INDEX IF NOT EXISTS " + str + "serverImgInfoIndex ON " + str + " ( msgSvrId ) ", "CREATE INDEX IF NOT EXISTS " + str + "serverImgInfoHdIndex ON " + str + " ( reserved1 ) ", "CREATE INDEX IF NOT EXISTS " + str + "msgLocalIdIndex ON " + str + " ( msglocalid ) ", "CREATE INDEX IF NOT EXISTS " + str + "iscomplete_index ON " + str + " ( iscomplete ) ", "CREATE INDEX IF NOT EXISTS " + str + "origImgMD5_index ON " + str + " ( origImgMD5 ) ", "CREATE INDEX IF NOT EXISTS " + str + "msgLocalIdTalkerIndex ON " + str + " ( msglocalid,msgTalker ) "};
    }

    public static synchronized String e1() {
        return g1("");
    }

    public static synchronized String g1(String str) {
        String strG;
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (f67011w == jCurrentTimeMillis) {
            try {
                Thread.sleep(1L);
            } catch (InterruptedException unused) {
            }
            jCurrentTimeMillis = System.currentTimeMillis();
        }
        f67011w = jCurrentTimeMillis;
        strG = rj.k.g((str + jCurrentTimeMillis).getBytes());
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ImgInfoStorage", "generateMd5: %s, %s", strG, Long.valueOf(jCurrentTimeMillis));
        return strG;
    }

    public final void A5(i8 i8Var, ImageView imageView, ImageView imageView2, View view, String str, String str2, float f16, boolean z16, int i16) {
        Set set;
        int iHashCode;
        l0 l0Var;
        int i17;
        int iHashCode2 = str.hashCode();
        int iHashCode3 = imageView.hashCode();
        ArrayList arrayList = (ArrayList) this.f67013e;
        Iterator it = arrayList.iterator();
        do {
            boolean zHasNext = it.hasNext();
            set = this.f67017i;
            if (!zHasNext) {
                ((HashMap) this.f67014f).put(Integer.valueOf(iHashCode3), new WeakReference(imageView));
                int iHashCode4 = 0;
                if (imageView2 != null) {
                    iHashCode = imageView2.hashCode();
                    ((HashMap) this.f67015g).put(Integer.valueOf(iHashCode), new WeakReference(imageView2));
                } else {
                    iHashCode = 0;
                }
                if (view != null) {
                    iHashCode4 = view.hashCode();
                    ((HashMap) this.f67016h).put(Integer.valueOf(iHashCode4), new WeakReference(view));
                }
                arrayList.add(new l0(iHashCode3, str, iHashCode, iHashCode4));
                HashSet hashSet = (HashSet) set;
                if (hashSet.contains(Integer.valueOf(iHashCode2))) {
                    return;
                }
                hashSet.add(Integer.valueOf(iHashCode2));
                rg0.j1.i();
                rg0.j1.e().j(new i0(this, i8Var, str, f16, z16, i16, str2));
                return;
            }
            l0Var = (l0) it.next();
            i17 = l0Var.f66966a;
        } while (iHashCode3 != i17);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ImgInfoStorage", "setbitmapFromUri  [%d, %s] ", Integer.valueOf(i17), l0Var.f66967b);
        l0Var.f66967b = str;
        HashSet hashSet2 = (HashSet) set;
        if (hashSet2.contains(Integer.valueOf(iHashCode2))) {
            return;
        }
        hashSet2.add(Integer.valueOf(iHashCode2));
        rg0.j1.i();
        rg0.j1.e().j(new i0(this, i8Var, str, f16, z16, i16, str2));
    }

    public boolean A6(i8 i8Var, ImageView imageView, String str, float f16, int i16, int i17, boolean z16, int i18, ImageView imageView2, int i19, int i26, boolean z17, View view) {
        return G6(i8Var, imageView, str, false, f16, i16, i17, z16, i18, imageView2, i19, i26, z17, view);
    }

    public String C3(i8 i8Var, String str, boolean z16, boolean z17, boolean z18) {
        String strG = (!TextUtils.isEmpty(str) || i8Var == null) ? str : v55.q.g(v55.p.a(i8Var, v55.w.f378984i));
        Map map = this.f67019n;
        if (strG != null && ((HashMap) map).containsKey(strG)) {
            return (String) ((HashMap) map).get(strG);
        }
        String strPa = z16 ? strG : ((y40.b) ((p53.t0) bv4.n0.c(p53.t0.class))).Pa(i8Var, str, z17);
        if (x8.K0(strPa)) {
            return strPa;
        }
        ((HashMap) map).put(strG, strPa);
        return strPa;
    }

    public final Cursor C5(String str, String[] strArr, String str2, String[] strArr2, String str3, String str4, String str5) {
        return this.f67020o.l(str, strArr, str2, strArr2, str3, str4, str5);
    }

    public e0 D2(String str, long j16) {
        ArrayList arrayList = new ArrayList();
        if (sn0.p.X2(n0.b(str))) {
            Cursor cursorC5 = C5(n0.b(str), null, "msglocalid=? AND msgTalker=?", new String[]{"" + j16, str}, null, null, null);
            if (cursorC5.moveToLast()) {
                e0 e0Var = new e0();
                e0Var.b(cursorC5);
                arrayList.add(e0Var);
            }
            cursorC5.close();
        } else {
            Cursor cursorC52 = C5(n0.b(str), null, "msglocalid=?", new String[]{"" + j16}, null, null, null);
            if (cursorC52.moveToLast()) {
                e0 e0Var2 = new e0();
                e0Var2.b(cursorC52);
                arrayList.add(e0Var2);
            }
            cursorC52.close();
        }
        return arrayList.isEmpty() ? new e0() : (e0) arrayList.get(0);
    }

    public String F3(String str, e0 e0Var) {
        if (e0Var == null) {
            return null;
        }
        if (e0Var.j()) {
            Cursor cursorC5 = C5(n0.b(str), new String[]{"bigImgPath"}, "id=? and totalLen = offset", new String[]{"" + e0Var.f66894s}, null, null, null);
            string = cursorC5.moveToFirst() ? cursorC5.getString(0) : null;
            cursorC5.close();
        }
        return string;
    }

    public long F4(i8 i8Var, String str, byte[] bArr, int i16, long j16, boolean z16, String str2, PString pString, PInt pInt, PInt pInt2) {
        return z4(i8Var, str, bArr, i16, j16, z16, "", 0, str2, pString, pInt, pInt2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v3, types: [java.lang.String] */
    public boolean G0(i8 i8Var, String str, String str2, int i16, int i17, int i18, int i19, int i26, boolean z16) throws IllegalAccessException, NoSuchMethodException, IOException, SecurityException, IllegalArgumentException, InvocationTargetException {
        String strConcat;
        String strSubstring;
        int i27;
        boolean z17 = x8.f182599a;
        long jCurrentTimeMillis = System.currentTimeMillis();
        String strC3 = C3(i8Var, str2, false, true, z16);
        boolean z18 = 0;
        if (x8.K0(strC3)) {
            return false;
        }
        if (strC3.endsWith("hd")) {
            strConcat = strC3;
            strSubstring = strC3.substring(0, strC3.length() - 2);
        } else {
            strSubstring = strC3;
            strConcat = strC3.concat("hd");
        }
        if (w6.l(strConcat) > 0) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ImgInfoStorage", "hdThumbPath exists, return true", null);
            synchronized (this.f67019n) {
                String strG = (!TextUtils.isEmpty(str2) || i8Var == null) ? str2 : v55.q.g(v55.p.a(i8Var, v55.w.f378984i));
                if (((HashMap) this.f67019n).containsKey(strG) && !((String) ((HashMap) this.f67019n).get(strG)).endsWith("hd")) {
                    ((HashMap) this.f67019n).put(strG, strConcat);
                }
            }
            return true;
        }
        float fG = is4.a.g(a3.f181960a);
        BitmapFactory.Options optionsJ0 = com.tencent.mm.sdk.platformtools.x.j0(strSubstring);
        if (optionsJ0 == null || optionsJ0.outWidth <= 0 || optionsJ0.outHeight <= 0) {
            com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
            g0Var.idkeyStat(111L, 185L, 1L, false);
            if (w6.l(strSubstring) > 0) {
                return false;
            }
            BitmapFactory.Options options = new BitmapFactory.Options();
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ImgInfoStorage", "createHDThumbNail old op is invaild but len is 0 need recreate[%s, %d, %d]", options, Integer.valueOf(options.outWidth), Integer.valueOf(options.outHeight));
            g0Var.idkeyStat(111L, 183L, 1L, false);
            optionsJ0 = options;
        }
        if (x8.K0(str)) {
            return false;
        }
        if (optionsJ0.outWidth == 0) {
            optionsJ0.outWidth = i18;
        }
        if (optionsJ0.outHeight == 0) {
            optionsJ0.outHeight = i19;
        }
        int i28 = (int) (optionsJ0.outWidth * fG * 1.25f);
        int i29 = (int) (optionsJ0.outHeight * fG * 1.25f);
        float f16 = i28;
        float f17 = fG * 160.0f;
        if (f16 >= f17 || i29 >= f17) {
            float f18 = i29 > i28 ? f17 / i29 : f17 / f16;
            i28 = (int) (f16 * f18);
            i27 = (int) (i29 * f18);
        } else {
            i27 = i29;
        }
        int i36 = i28;
        try {
            boolean zV = i17 == 0 ? com.tencent.mm.sdk.platformtools.x.v(str, i27, i36, Bitmap.CompressFormat.JPEG, 80, strConcat, true, new PInt(), new PInt(), true, i26) : com.tencent.mm.sdk.platformtools.x.w(str, i27, i36, Bitmap.CompressFormat.JPEG, 80, strConcat, true, new PInt(), new PInt(), true, true, i26);
            StringBuilder sb6 = new StringBuilder();
            sb6.append(System.currentTimeMillis() - jCurrentTimeMillis);
            sb6.append("");
            z18 = strSubstring;
            String str3 = strConcat;
            t0(i8Var, z18, true, is4.a.g(a3.f181960a), true, false, true, i16, false);
            if (zV) {
                synchronized (this.f67019n) {
                    String strG2 = (!TextUtils.isEmpty(str2) || i8Var == null) ? str2 : v55.q.g(v55.p.a(i8Var, v55.w.f378984i));
                    if (((HashMap) this.f67019n).containsKey(strG2) && !((String) ((HashMap) this.f67019n).get(strG2)).endsWith("hd")) {
                        ((HashMap) this.f67019n).put(strG2, str3);
                    }
                }
                lx.b bVarIa = ((at1.a) ((mx.e) bv4.n0.c(mx.e.class))).Ia(str3, 3, null, null);
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ImgInfoStorage", "check dup, ret:%s, hit:%s, copyRes:%s, replaceRes:%s", Integer.valueOf(bVarIa.f301238a), Boolean.valueOf(bVarIa.f301239b), Boolean.valueOf(bVarIa.f301240c), Long.valueOf(bVarIa.f301241d));
            } else {
                com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(111L, 184L, 1L, false);
            }
            return zV;
        } catch (Exception e16) {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(111L, 184L, 1L, false);
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ImgInfoStorage", "create hd thumbnail failed. %s", e16.toString());
            return z18;
        }
    }

    public String G1() {
        return qd3.p.da() + "thumb/";
    }

    public final long G4(d30.n0 n0Var) throws Throwable {
        int i16 = n0Var.f207666e;
        if (i16 == 0) {
            e0 e0VarM1 = m1(n0Var, true, -1L);
            if (e0VarM1 == null) {
                return -1L;
            }
            n0Var.f207669h.value = e0VarM1.f66882g;
            if (w6.k(n0Var.f207665d)) {
                String strFa = ((nt1.z) ((qt1.u) bv4.n0.c(qt1.u.class))).fa(e0VarM1.f66880e);
                w6.c(n0Var.f207665d, ((y40.b) ((p53.t0) bv4.n0.c(p53.t0.class))).Ca(n0Var.f207662a, v55.w.f378987o, strFa, "", "", true, true));
                e0VarM1.s(strFa);
            }
            long jS5 = n0Var.f207675n ? s5(n0Var.f207663b, d4.COL_ID, e0VarM1) : Q4(n0Var.f207663b, d4.COL_ID, e0VarM1);
            if (jS5 != -1) {
                doNotify();
            }
            ((d80.t1) ((e80.t0) bv4.n0.c(e80.t0.class))).da(n0Var.f207664c);
            return jS5;
        }
        if (i16 != 1) {
            return 0L;
        }
        e0 e0VarM12 = m1(n0Var, true, -1L);
        if (e0VarM12 == null) {
            return -1L;
        }
        d30.n0 n0Var2 = new d30.n0();
        n0Var2.f207663b = n0Var.f207663b;
        n0Var2.f207664c = n0Var.f207664c;
        n0Var2.f207665d = n0Var.f207665d;
        n0Var2.f207667f = n0Var.f207667f;
        n0Var2.f207668g = n0Var.f207668g;
        PString pString = n0Var.f207669h;
        n0Var2.f207669h = pString;
        n0Var2.f207670i = n0Var.f207670i;
        n0Var2.f207671j = n0Var.f207671j;
        n0Var2.f207672k = n0Var.f207672k;
        n0Var2.f207673l = n0Var.f207673l;
        n0Var2.f207674m = n0Var.f207674m;
        n0Var2.f207675n = n0Var.f207675n;
        n0Var2.f207676o = n0Var.f207676o;
        n0Var2.f207677p = n0Var.f207677p;
        n0Var2.f207678q = n0Var.f207678q;
        n0Var2.f207666e = 0;
        pString.value = e0VarM12.f66882g;
        e0VarM12.w(0L);
        e0VarM12.x(0L);
        e0VarM12.D((int) w6.l(((y40.b) ((p53.t0) bv4.n0.c(p53.t0.class))).Ba(n0Var.f207662a, v55.w.f378982g, e0VarM12.f66880e, "", "")));
        e0 e0VarM13 = m1(n0Var2, false, -1L);
        if (e0VarM13 == null) {
            return 0L;
        }
        e0VarM13.m(e0VarM12.f66880e);
        e0VarM13.C(e0VarM12.f66882g);
        e0VarM13.v(e0VarM12.f66881f);
        e0VarM13.D(0);
        long jB = this.f67020o.b(Thread.currentThread().getId());
        e0VarM13.r(Q4(n0Var.f207663b, d4.COL_ID, e0VarM12));
        long jS52 = n0Var.f207675n ? s5(n0Var.f207663b, d4.COL_ID, e0VarM13) : Q4(n0Var.f207663b, d4.COL_ID, e0VarM13);
        if (jB > 0) {
            rg0.j1.u().f345459f.h(jB);
        }
        if (jS52 != -1) {
            doNotify();
        }
        ((d80.t1) ((e80.t0) bv4.n0.c(e80.t0.class))).da(n0Var.f207664c);
        return jS52;
    }

    /* JADX WARN: Removed duplicated region for block: B:261:0x0298  */
    /* JADX WARN: Removed duplicated region for block: B:263:0x029d  */
    /* JADX WARN: Removed duplicated region for block: B:264:0x02b4 A[ORIG_RETURN, RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean G6(com.tencent.mm.storage.i8 r24, android.widget.ImageView r25, java.lang.String r26, boolean r27, float r28, int r29, int r30, boolean r31, int r32, android.widget.ImageView r33, int r34, int r35, boolean r36, android.view.View r37) {
        /*
            Method dump skipped, instructions count: 696
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.modelimage.o0.G6(com.tencent.mm.storage.i8, android.widget.ImageView, java.lang.String, boolean, float, int, int, boolean, int, android.widget.ImageView, int, int, boolean, android.view.View):boolean");
    }

    public HashMap H2(String str, Long... lArr) {
        Object objValueOf;
        int length = lArr.length;
        String string = "(";
        boolean z16 = true;
        int i16 = 0;
        while (i16 < length) {
            long jLongValue = lArr[i16].longValue();
            StringBuilder sb6 = new StringBuilder();
            sb6.append(string);
            if (z16) {
                objValueOf = Long.valueOf(jLongValue);
            } else {
                objValueOf = "," + jLongValue;
            }
            sb6.append(objValueOf);
            string = sb6.toString();
            i16++;
            z16 = false;
        }
        String str2 = string + ")";
        HashMap map = new HashMap();
        if (sn0.p.T0.a("ImgInfo2")) {
            Cursor cursorC5 = C5("ImgInfo2", null, "msglocalid in " + str2 + " AND msgTalker=?", new String[]{"" + str}, null, null, null);
            while (cursorC5.moveToNext()) {
                e0 e0Var = new e0();
                e0Var.b(cursorC5);
                map.put(Long.valueOf(e0Var.f66877b), e0Var);
            }
            cursorC5.close();
        } else {
            Cursor cursorC52 = C5("ImgInfo2", null, "msglocalid in " + str2, null, null, null, null);
            while (cursorC52.moveToNext()) {
                e0 e0Var2 = new e0();
                e0Var2.b(cursorC52);
                map.put(Long.valueOf(e0Var2.f66877b), e0Var2);
            }
            cursorC52.close();
        }
        return map;
    }

    public Bitmap I3(int i16, int i17, int i18, int i19, boolean z16) throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        String str = z16 ? "location_backgroup_key_from" : "location_backgroup_key_tor";
        rj.j jVar = this.f67012d;
        Bitmap bitmapN = (Bitmap) ((mn0.h) jVar).i(str);
        if (bitmapN == null || bitmapN.isRecycled()) {
            boolean z17 = com.tencent.mm.sdk.platformtools.x.f182570a;
            if (i16 < 0 || i17 < 0 || i18 < 0 || i19 < 0) {
                com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.BitmapUtil", "createLocation fail. srcResId or maskResId is null,or width/height <0", null);
                bitmapN = null;
            } else {
                System.currentTimeMillis();
                Bitmap bitmapK = com.tencent.mm.sdk.platformtools.x.k(i18, i19, Bitmap.Config.ARGB_8888, false);
                WeakHashMap weakHashMap = com.tencent.mm.sdk.platformtools.t.f182494a;
                com.tencent.mm.sdk.platformtools.x.D0(bitmapK);
                NinePatchDrawable ninePatchDrawable = (NinePatchDrawable) a3.f181960a.getResources().getDrawable(i16);
                ninePatchDrawable.setBounds(0, 0, i18, i19);
                ninePatchDrawable.draw(new Canvas(bitmapK));
                System.currentTimeMillis();
                bitmapN = com.tencent.mm.sdk.platformtools.x.n(bitmapK, i17);
            }
            ((mn0.h) jVar).j(str, bitmapN);
        }
        return bitmapN;
    }

    public long J1(String str) {
        m0 m0VarC = n0.c(str);
        long jIncrementAndGet = m0VarC.f66988e.incrementAndGet();
        n0.f66996b.putLong("img." + m0VarC.f66984a, jIncrementAndGet);
        return jIncrementAndGet;
    }

    public e0 J2(long j16) {
        e0 e0Var = new e0();
        Cursor cursorC5 = C5("ImgInfo2", null, "msgSvrId=?", new String[]{"" + j16}, null, null, null);
        if (cursorC5.moveToFirst()) {
            e0Var.b(cursorC5);
        }
        cursorC5.close();
        return e0Var;
    }

    public String K1(String str) {
        StringBuilder sb6 = new StringBuilder("THUMBNAIL_APPMSG_DIR://msgth_");
        if (x8.K0(str)) {
            str = e1();
        }
        sb6.append(str);
        return sb6.toString();
    }

    /* JADX WARN: Code restructure failed: missing block: B:84:0x00ce, code lost:
    
        if (com.tencent.mm.vfs.w6.k(r14) != false) goto L98;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.String M1(com.tencent.mm.storage.i8 r14) {
        /*
            Method dump skipped, instructions count: 306
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.modelimage.o0.M1(com.tencent.mm.storage.i8):java.lang.String");
    }

    public e0 N2(String str, long j16) {
        e0 e0Var = new e0();
        Cursor cursorC5 = C5(n0.b(str), null, "msgSvrId=?", new String[]{"" + j16}, null, null, null);
        if (cursorC5.moveToFirst()) {
            e0Var.b(cursorC5);
        }
        cursorC5.close();
        return e0Var;
    }

    public void O0(long j16) {
        e0 e0VarI2 = i2(Long.valueOf(j16));
        if (e0VarI2.f66876a != j16) {
            return;
        }
        i8 i8VarCh = sn0.g0.ch(e0VarI2.f66889n, e0VarI2.f66891p);
        w6.h(((y40.b) ((p53.t0) bv4.n0.c(p53.t0.class))).Ba(i8VarCh, v55.t.f378974a.d(e0VarI2.l()), e0VarI2.f66880e, "", ""));
        p53.t0 t0Var = (p53.t0) bv4.n0.c(p53.t0.class);
        v55.w wVar = v55.w.f378983h;
        w6.h(((y40.b) t0Var).Ba(i8VarCh, wVar, e0VarI2.f66881f, "", ""));
        w6.h(((y40.b) ((p53.t0) bv4.n0.c(p53.t0.class))).Ba(i8VarCh, v55.w.f378986n, e0VarI2.f66885j, "", ""));
        p53.t0 t0Var2 = (p53.t0) bv4.n0.c(p53.t0.class);
        v55.w wVar2 = v55.w.f378984i;
        w6.h(((y40.b) t0Var2).Ba(i8VarCh, wVar2, e0VarI2.f66882g, "", ""));
        p53.t0 t0Var3 = (p53.t0) bv4.n0.c(p53.t0.class);
        v55.w wVar3 = v55.w.f378985m;
        w6.h(((y40.b) t0Var3).Ba(i8VarCh, wVar3, e0VarI2.f66882g, "", ""));
        if (i8VarCh != null) {
            w6.h(((y40.b) ((p53.t0) bv4.n0.c(p53.t0.class))).Ba(i8VarCh, v55.w.f378988p, e0VarI2.f66880e, "", ""));
        }
        xu4.a0 a0Var = this.f67020o;
        a0Var.delete(n0.a(j16), "id=?", new String[]{"" + j16});
        if (e0VarI2.j()) {
            e0 e0VarI22 = i2(Long.valueOf(e0VarI2.f66894s));
            String strKa = ((y40.b) ((p53.t0) bv4.n0.c(p53.t0.class))).Ka(e0VarI22.f66880e, "", "", false);
            String strCa = ((y40.b) ((p53.t0) bv4.n0.c(p53.t0.class))).Ca(i8VarCh, v55.w.f378982g, e0VarI22.f66880e, "", "", false, false);
            w6.h(strKa);
            w6.h(strCa);
            w6.h(((y40.b) ((p53.t0) bv4.n0.c(p53.t0.class))).Ba(i8VarCh, wVar, e0VarI22.f66881f, "", ""));
            w6.h(((y40.b) ((p53.t0) bv4.n0.c(p53.t0.class))).Ba(i8VarCh, v55.w.f378987o, e0VarI22.f66885j, "", ""));
            w6.h(((y40.b) ((p53.t0) bv4.n0.c(p53.t0.class))).Ba(i8VarCh, wVar2, e0VarI22.f66882g, "", ""));
            w6.h(((y40.b) ((p53.t0) bv4.n0.c(p53.t0.class))).Ba(i8VarCh, wVar3, e0VarI22.f66882g, "", ""));
            if (i8VarCh != null) {
                w6.h(((y40.b) ((p53.t0) bv4.n0.c(p53.t0.class))).Ba(i8VarCh, v55.w.f378989q, e0VarI22.f66880e, "", ""));
            }
            a0Var.delete(n0.a(j16), "id=?", new String[]{"" + e0VarI22.f66876a});
            k43.d dVar = k43.d.f286250a;
            long msgId = i8VarCh.getMsgId();
            String strV0 = i8VarCh.V0();
            v40.a[] aVarArr = v40.a.f378199d;
            dVar.a(msgId, strV0, 1);
            long msgId2 = i8VarCh.getMsgId();
            String strV02 = i8VarCh.V0();
            v40.a[] aVarArr2 = v40.a.f378199d;
            dVar.a(msgId2, strV02, 4);
        }
    }

    public Bitmap P3(long j16, String str, int i16, int i17, int i18, boolean z16) throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        String str2;
        if (z16) {
            str2 = "location_backgroup_key_from" + j16;
        } else {
            str2 = "location_backgroup_key_tor" + j16;
        }
        rj.j jVar = this.f67012d;
        Bitmap bitmapN = (Bitmap) ((mn0.h) jVar).i(str2);
        if (bitmapN == null || bitmapN.isRecycled()) {
            boolean z17 = com.tencent.mm.sdk.platformtools.x.f182570a;
            bitmapN = null;
            if (str == null || str.equals("") || i16 < 0 || i17 < 0 || i18 < 0) {
                com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.BitmapUtil", "createLocation fail. srcResId or maskResId is null,or width/height <0", null);
            } else {
                Bitmap bitmapC = com.tencent.mm.sdk.platformtools.x.C(w6.O(str, 0, -1));
                WeakHashMap weakHashMap = com.tencent.mm.sdk.platformtools.t.f182494a;
                if (bitmapC != null && !bitmapC.isRecycled()) {
                    System.currentTimeMillis();
                    Bitmap bitmapK = com.tencent.mm.sdk.platformtools.x.k(i17, i18, Bitmap.Config.ARGB_8888, false);
                    com.tencent.mm.sdk.platformtools.x.D0(bitmapK);
                    Canvas canvas = new Canvas(bitmapK);
                    bitmapC.getWidth();
                    bitmapC.getHeight();
                    canvas.drawBitmap(bitmapC, (Rect) null, new Rect(0, 0, i17, i18), new Paint());
                    System.currentTimeMillis();
                    bitmapN = com.tencent.mm.sdk.platformtools.x.n(bitmapK, i16);
                }
            }
            ((mn0.h) jVar).j(str2, bitmapN);
        }
        return bitmapN;
    }

    public long Q4(String str, String str2, e0 e0Var) {
        String strB = n0.b(str);
        if (TextUtils.isEmpty(e0Var.f66889n)) {
            e0Var.y("");
        }
        ContentValues contentValuesC = e0Var.c();
        sn0.f0 f0Var = sn0.g0.U0;
        if (f0Var.d() && contentValuesC.containsKey("msglocalid") && contentValuesC.containsKey("msgSvrId") && e0Var.f66891p <= 0 && e0Var.f66877b != 0) {
            String strP = f0Var.p(new Throwable());
            MsgRefactorReportStruct msgRefactorReportStruct = new MsgRefactorReportStruct();
            msgRefactorReportStruct.p("imgInfo_check_id");
            msgRefactorReportStruct.s(strP);
            msgRefactorReportStruct.q(com.tencent.mm.sdk.platformtools.z.f182620e);
            msgRefactorReportStruct.f56377j = e0Var.f66877b;
            msgRefactorReportStruct.f56376i = e0Var.f66891p;
            msgRefactorReportStruct.k();
        }
        long jY = this.f67020o.y(strB, str2, contentValuesC, false);
        if (jY != -1) {
            e0Var.a();
        }
        if (!vs4.c.f385908d) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ImgInfoStorage", "insert img,table:%s result:%d, localId:%d, msgLocalId:%d, msgSvrId:%d, hdID:%d", strB, Long.valueOf(jY), Long.valueOf(e0Var.f66876a), Long.valueOf(e0Var.f66891p), Long.valueOf(e0Var.f66877b), Long.valueOf(e0Var.f66894s));
        }
        sn0.p.a6(e0Var.f66891p, str);
        return jY;
    }

    public String R0(i8 i8Var, byte[] bArr) {
        if (x8.M0(bArr)) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ImgInfoStorage", "save dir thumb error, thumbBuf is null", null);
            return null;
        }
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = true;
        com.tencent.mm.graphics.e.b(bArr, 0, bArr.length, options);
        if (options.outWidth < 0 || options.outHeight < 0) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ImgInfoStorage", "Bad thumbBuf, perhaps it's not complete or damaged ??", null);
            return null;
        }
        String strE1 = e1();
        String strCa = ((y40.b) ((p53.t0) bv4.n0.c(p53.t0.class))).Ca(i8Var, v55.w.f378984i, strE1, "th_", "", true, true);
        w6.h(strCa);
        w6.T(strCa, bArr, 0, bArr.length);
        return "THUMBNAIL_DIRPATH://th_" + strE1;
    }

    public String S0(i8 i8Var, v55.w wVar, byte[] bArr) {
        if (x8.M0(bArr)) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ImgInfoStorage", "directSaveThumbBufForAppMsg save dir thumb error, thumbBuf is null", null);
            return null;
        }
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = true;
        com.tencent.mm.graphics.e.b(bArr, 0, bArr.length, options);
        if (options.outWidth < 0 || options.outHeight < 0) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ImgInfoStorage", "directSaveThumbBufForAppMsg Bad thumbBuf, perhaps it's not complete or damaged ??", null);
            return null;
        }
        String strE1 = e1();
        String strCa = ((y40.b) ((p53.t0) bv4.n0.c(p53.t0.class))).Ca(i8Var, wVar, strE1, "msgth_", "", true, true);
        w6.h(strCa);
        w6.T(strCa, bArr, 0, bArr.length);
        return K1(strE1);
    }

    public e0 W2(String str, String str2, int i16) {
        e0 e0Var = new e0();
        Cursor cursorL = this.f67020o.l(n0.b(str), null, "origImgMD5=? AND compressType=?", new String[]{"" + str2, i16 + ""}, null, null, null);
        if (cursorL.moveToFirst()) {
            e0Var.b(cursorL);
        }
        cursorL.close();
        return e0Var;
    }

    public List X3(int i16, CancellationSignal cancellationSignal) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        ArrayList arrayList = new ArrayList();
        Iterator it = n0.f66995a.iterator();
        while (it.hasNext()) {
            com.tencent.wcdb.Cursor cursorQuery = this.f67020o.r().query(false, ((m0) it.next()).f66984a, new String[]{d4.COL_ID, "msgSvrId", "msglocalid"}, "msgTalker IS NULL", new String[0], null, null, null, i16 + "", cancellationSignal);
            while (cursorQuery.moveToNext()) {
                e0 e0Var = new e0();
                long j16 = cursorQuery.getLong(1);
                long j17 = cursorQuery.getLong(2);
                e0Var.u(cursorQuery.getLong(0));
                if (j16 != 0) {
                    e0Var.x(j16);
                }
                if (j17 > 0) {
                    e0Var.w(j17);
                }
                arrayList.add(e0Var);
            }
            cursorQuery.close();
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ImgInfoStorage", "getNonTalkers, duration = " + (System.currentTimeMillis() - jCurrentTimeMillis) + ", size = " + arrayList.size(), null);
        return arrayList;
    }

    public int a7(Long l16, e0 e0Var) {
        int iE;
        Long lValueOf = Long.valueOf(System.currentTimeMillis());
        if (TextUtils.isEmpty(e0Var.f66889n)) {
            e0Var.y("");
        }
        ContentValues contentValuesC = e0Var.c();
        if (contentValuesC.size() == 0) {
            iE = 1;
        } else {
            iE = this.f67020o.e(n0.a(l16.longValue()), contentValuesC, "id=?", new String[]{"" + l16});
        }
        sn0.f0 f0Var = sn0.g0.U0;
        if (f0Var.d() && contentValuesC.containsKey("msglocalid") && contentValuesC.containsKey("msgSvrId") && e0Var.f66891p <= 0 && e0Var.f66877b != 0) {
            String strP = f0Var.p(new Throwable());
            MsgRefactorReportStruct msgRefactorReportStruct = new MsgRefactorReportStruct();
            msgRefactorReportStruct.p("imgInfo_check_id");
            msgRefactorReportStruct.s(strP);
            msgRefactorReportStruct.q(com.tencent.mm.sdk.platformtools.z.f182620e);
            msgRefactorReportStruct.f56377j = e0Var.f66877b;
            msgRefactorReportStruct.f56376i = e0Var.f66891p;
            msgRefactorReportStruct.k();
        }
        sn0.p.a6(e0Var.f66891p, e0Var.f66889n);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ImgInfoStorage", "update last :%d values : %s %s", Long.valueOf(System.currentTimeMillis() - lValueOf.longValue()), contentValuesC.toString(), Integer.valueOf(iE));
        if (iE != -1) {
            e0Var.a();
            doNotify();
        }
        return iE;
    }

    public Bitmap b6(i8 i8Var, String str) {
        return com.tencent.mm.sdk.platformtools.x.e0(p3(i8Var, str, true), 0, 0, is4.a.g(a3.f181960a));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0066  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public com.tencent.mm.modelimage.e0 c2(long r13) throws java.lang.Throwable {
        /*
            r12 = this;
            r0 = 0
            r1 = 1
            r2 = 0
            java.lang.String r4 = com.tencent.mm.modelimage.n0.a(r13)     // Catch: java.lang.Throwable -> L46 java.lang.Exception -> L48
            r5 = 0
            java.lang.String r6 = "reserved1=?"
            java.lang.String[] r7 = new java.lang.String[r1]     // Catch: java.lang.Throwable -> L46 java.lang.Exception -> L48
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L46 java.lang.Exception -> L48
            r3.<init>()     // Catch: java.lang.Throwable -> L46 java.lang.Exception -> L48
            r3.append(r13)     // Catch: java.lang.Throwable -> L46 java.lang.Exception -> L48
            java.lang.String r13 = ""
            r3.append(r13)     // Catch: java.lang.Throwable -> L46 java.lang.Exception -> L48
            java.lang.String r13 = r3.toString()     // Catch: java.lang.Throwable -> L46 java.lang.Exception -> L48
            r7[r0] = r13     // Catch: java.lang.Throwable -> L46 java.lang.Exception -> L48
            r8 = 0
            r9 = 0
            r10 = 0
            r3 = r12
            android.database.Cursor r13 = r3.C5(r4, r5, r6, r7, r8, r9, r10)     // Catch: java.lang.Throwable -> L46 java.lang.Exception -> L48
            if (r13 == 0) goto L40
            boolean r14 = r13.moveToFirst()     // Catch: java.lang.Exception -> L3b java.lang.Throwable -> L62
            if (r14 == 0) goto L40
            com.tencent.mm.modelimage.e0 r14 = new com.tencent.mm.modelimage.e0     // Catch: java.lang.Exception -> L3b java.lang.Throwable -> L62
            r14.<init>()     // Catch: java.lang.Exception -> L3b java.lang.Throwable -> L62
            r14.b(r13)     // Catch: java.lang.Exception -> L39 java.lang.Throwable -> L62
            r2 = r14
            goto L40
        L39:
            r2 = move-exception
            goto L4c
        L3b:
            r14 = move-exception
            r11 = r2
            r2 = r14
            r14 = r11
            goto L4c
        L40:
            if (r13 == 0) goto L61
            r13.close()
            goto L61
        L46:
            r14 = move-exception
            goto L64
        L48:
            r13 = move-exception
            r14 = r2
            r2 = r13
            r13 = r14
        L4c:
            java.lang.String r3 = "MicroMsg.ImgInfoStorage"
            java.lang.String r4 = "Exception :%s"
            java.lang.Object[] r1 = new java.lang.Object[r1]     // Catch: java.lang.Throwable -> L62
            java.lang.String r2 = r2.toString()     // Catch: java.lang.Throwable -> L62
            r1[r0] = r2     // Catch: java.lang.Throwable -> L62
            com.tencent.mm.sdk.platformtools.m2.s(r3, r4, r1)     // Catch: java.lang.Throwable -> L62
            if (r13 == 0) goto L60
            r13.close()
        L60:
            r2 = r14
        L61:
            return r2
        L62:
            r14 = move-exception
            r2 = r13
        L64:
            if (r2 == 0) goto L69
            r2.close()
        L69:
            throw r14
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.modelimage.o0.c2(long):com.tencent.mm.modelimage.e0");
    }

    public void c7() {
        r4 r4Var;
        r4 r4Var2 = n0.f66996b;
        Iterator it = n0.f66995a.iterator();
        while (it.hasNext()) {
            m0 m0Var = (m0) it.next();
            AtomicLong atomicLong = m0Var.f66988e;
            Cursor cursorA = this.f67020o.a("SELECT max(id) FROM " + m0Var.f66984a, null, 2);
            long j16 = cursorA.moveToFirst() ? cursorA.getLong(0) : 0L;
            cursorA.close();
            long j17 = r4Var2.getLong("img." + m0Var.f66984a, -1L);
            if (!m0Var.f66984a.equals("ImgInfo2") || (j17 <= j16 + 100000000 && j16 <= 100000000 + j17 && j17 <= 2147483647L)) {
                r4Var = r4Var2;
            } else {
                r4Var = r4Var2;
                ((rd5.t0) rd5.t0.f344539d).h(new j0(this, j16, j17), "report_error_img_id");
            }
            long jMax = Math.max(j17, j16);
            synchronized (this) {
                if (jMax > atomicLong.get()) {
                    atomicLong.set(jMax);
                }
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ImgInfoStorage", "[updateLatestImgID] table=%s, loading new img id=%s", m0Var.f66984a, Long.valueOf(atomicLong.get()));
            r4Var2 = r4Var;
        }
    }

    public String d1(String str) {
        return ((nt1.z) ((qt1.u) bv4.n0.c(qt1.u.class))).da(str, 1);
    }

    public String d6(i8 i8Var, byte[] bArr, int i16, Bitmap.CompressFormat compressFormat) {
        if (x8.M0(bArr)) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ImgInfoStorage", "save dir thumb error, thumbBuf is null", null);
            return null;
        }
        String strE1 = e1();
        String strBa = ((y40.b) ((p53.t0) bv4.n0.c(p53.t0.class))).Ba(i8Var, v55.w.f378984i, strE1, "th_", "");
        try {
            int length = bArr.length;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(Integer.valueOf(length));
            arrayList.add(0);
            arrayList.add(bArr);
            Object obj = new Object();
            Collections.reverse(arrayList);
            ie0.a.d(obj, arrayList.toArray(), "com/tencent/mm/modelimage/ImgInfoStorage", "saveDirThumb", "(Lcom/tencent/mm/storage/MsgInfo;[BILandroid/graphics/Bitmap$CompressFormat;)Ljava/lang/String;", "android/graphics/BitmapFactory_EXEC_", "decodeByteArray", "([BII)Landroid/graphics/Bitmap;");
            Bitmap bitmapDecodeByteArray = BitmapFactory.decodeByteArray((byte[]) arrayList.get(0), ((Integer) arrayList.get(1)).intValue(), ((Integer) arrayList.get(2)).intValue());
            ie0.a.e(obj, bitmapDecodeByteArray, "com/tencent/mm/modelimage/ImgInfoStorage", "saveDirThumb", "(Lcom/tencent/mm/storage/MsgInfo;[BILandroid/graphics/Bitmap$CompressFormat;)Ljava/lang/String;", "android/graphics/BitmapFactory_EXEC_", "decodeByteArray", "([BII)Landroid/graphics/Bitmap;");
            com.tencent.mm.sdk.platformtools.x.z0(bitmapDecodeByteArray, i16, compressFormat, strBa, true);
            return "THUMBNAIL_DIRPATH://th_" + strE1;
        } catch (IOException e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ImgInfoStorage", "save bitmap to image error, %s", e16);
            return e6(i8Var, bArr, true, compressFormat);
        } catch (Exception e17) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ImgInfoStorage", "save bitmap to image error, %s", e17);
            return e6(i8Var, bArr, true, compressFormat);
        }
    }

    public Bitmap e0(i8 i8Var, String str, float f16, boolean z16) {
        return s0(i8Var, str, false, f16, z16, false, false, -1);
    }

    public final String e4(String str, String str2, int i16) {
        e0 e0VarW2 = W2(str, f0.a(str2), i16);
        if (x8.K0(e0VarW2.f66882g)) {
            return null;
        }
        i8 i8VarCh = sn0.g0.ch(str, e0VarW2.f66891p);
        String strPa = ((y40.b) ((p53.t0) bv4.n0.c(p53.t0.class))).Pa(i8VarCh, e0VarW2.f66882g, true);
        if (w6.k(strPa)) {
            return strPa;
        }
        return null;
    }

    public String e6(i8 i8Var, byte[] bArr, boolean z16, Bitmap.CompressFormat compressFormat) {
        return z6(i8Var, bArr, compressFormat, false, z16 ? 128 : 120, z16 ? 128 : 120);
    }

    public FrameLayout.LayoutParams e7(float f16, int i16, int i17, int i18) {
        int i19;
        float f17;
        if (i16 >= 160 || i17 >= 160) {
            float f18 = 160.0f / (i17 > i16 ? i17 : i16);
            i19 = (int) ((((int) (i16 * f18)) > 0 ? r6 : 120) * f16);
            f17 = (((int) (i17 * f18)) > 0 ? r7 : 75) * f16;
        } else {
            if (i16 <= 0) {
                i16 = 120;
            }
            i19 = (int) (i16 * f16 * 1.25f);
            if (i17 <= 0) {
                i17 = 75;
            }
            f17 = i17 * f16 * 1.25f;
        }
        int i26 = (int) f17;
        float f19 = f16 * 60.0f;
        if (i19 < f19) {
            i19 = (int) f19;
        }
        if (i26 < f19) {
            i26 = (int) f19;
        }
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(i19, i26);
        if (i18 == 0) {
            layoutParams.gravity = 5;
        } else if (i18 == 1) {
            layoutParams.gravity = 3;
        }
        return layoutParams;
    }

    public e0 i2(Long l16) {
        e0 e0Var = new e0();
        Cursor cursorL = this.f67020o.l(n0.a(l16.longValue()), null, "id=?", new String[]{"" + l16}, null, null, null);
        if (cursorL != null && cursorL.moveToFirst()) {
            e0Var.b(cursorL);
        }
        cursorL.close();
        return e0Var;
    }

    public e0 i3(g73.f fVar) {
        String string = fVar.getString(fVar.f236587d + 3);
        int i16 = fVar.f236587d;
        e0 e0VarD2 = D2(string, fVar.getLong(i16 + 0));
        if (e0VarD2 == null || e0VarD2.f66876a == 0) {
            e0VarD2 = N2(fVar.getString(i16 + 3), fVar.getLong(i16 + 1));
            if (e0VarD2.f66876a == 0) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ImgInfoStorage", "deleteByMsg can't find correspond imgInfo", null);
                return null;
            }
        }
        return e0VarD2;
    }

    public final String k3(i8 i8Var, v55.w wVar, String str) {
        if (str == null || str.isEmpty()) {
            return ((y40.b) ((p53.t0) bv4.n0.c(p53.t0.class))).Ba(i8Var, wVar, str, "", "");
        }
        String strTrim = str.trim();
        String str2 = "";
        if (strTrim.startsWith("THUMBNAIL://")) {
            try {
                strTrim = i2(Long.valueOf(strTrim.substring(12))).f66882g;
            } catch (NumberFormatException e16) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ImgInfoStorage", "read img buf failed: " + e16.getMessage(), null);
                return null;
            }
        } else if (strTrim.startsWith("THUMBNAIL_DIRPATH://")) {
            strTrim = strTrim.substring(23);
            str2 = "th_";
        }
        return ((y40.b) ((p53.t0) bv4.n0.c(p53.t0.class))).Ba(i8Var, wVar, strTrim, str2, "");
    }

    /* JADX WARN: Removed duplicated region for block: B:164:0x0182  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x0190  */
    /* JADX WARN: Removed duplicated region for block: B:170:0x01a0  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x01cd  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final com.tencent.mm.modelimage.e0 m1(d30.n0 r38, boolean r39, long r40) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 1062
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.modelimage.o0.m1(d30.n0, boolean, long):com.tencent.mm.modelimage.e0");
    }

    public String m3(i8 i8Var, v55.w wVar, String str, String str2, String str3) {
        String strCa = ((y40.b) ((p53.t0) bv4.n0.c(p53.t0.class))).Ca(i8Var, wVar, str, str2, str3, true, false);
        if (x8.K0(strCa)) {
            return null;
        }
        return com.tencent.mm.sdk.platformtools.y1.g(strCa) ? d1(strCa) : strCa;
    }

    public e0 o2(Long l16) {
        e0 e0VarI2 = i2(l16);
        if (e0VarI2.f66876a != l16.longValue()) {
            return null;
        }
        return e0VarI2;
    }

    public String p3(i8 i8Var, String str, boolean z16) {
        return C3(i8Var, str, false, z16, false);
    }

    public Bitmap q0(i8 i8Var, String str, boolean z16, float f16, boolean z17, boolean z18) {
        return s0(i8Var, str, z16, f16, z17, z18, false, 0);
    }

    /* JADX WARN: Can't wrap try/catch for region: R(12:293|184|185|(3:274|186|(2:191|187))|277|198|199|200|(1:202)(1:203)|204|(1:206)(1:207)|208) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:202:0x02a2  */
    /* JADX WARN: Removed duplicated region for block: B:203:0x02a5  */
    /* JADX WARN: Removed duplicated region for block: B:206:0x02b2  */
    /* JADX WARN: Removed duplicated region for block: B:207:0x02b4  */
    /* JADX WARN: Removed duplicated region for block: B:217:0x031c  */
    /* JADX WARN: Removed duplicated region for block: B:245:0x0375  */
    /* JADX WARN: Removed duplicated region for block: B:256:0x039d  */
    /* JADX WARN: Removed duplicated region for block: B:263:0x03ad  */
    /* JADX WARN: Removed duplicated region for block: B:279:0x0312 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:281:0x03b2 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:285:0x037a A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:287:0x03a2 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r13v10 */
    /* JADX WARN: Type inference failed for: r13v12 */
    /* JADX WARN: Type inference failed for: r13v22 */
    /* JADX WARN: Type inference failed for: r13v23 */
    /* JADX WARN: Type inference failed for: r13v3, types: [android.graphics.BitmapFactory$Options] */
    /* JADX WARN: Type inference failed for: r13v4 */
    /* JADX WARN: Type inference failed for: r13v5 */
    /* JADX WARN: Type inference failed for: r13v7, types: [java.io.OutputStream] */
    /* JADX WARN: Type inference failed for: r13v8, types: [java.io.OutputStream] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.String q6(com.tencent.mm.storage.i8 r30, byte[] r31, int r32, android.graphics.Bitmap.CompressFormat r33, int r34, float r35, int r36, java.lang.String r37, boolean r38) {
        /*
            Method dump skipped, instructions count: 950
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.modelimage.o0.q6(com.tencent.mm.storage.i8, byte[], int, android.graphics.Bitmap$CompressFormat, int, float, int, java.lang.String, boolean):java.lang.String");
    }

    /* JADX WARN: Can't wrap try/catch for region: R(34:360|362|(1:367)(1:366)|368|(4:370|(1:375)(1:374)|(1:377)|378)(1:379)|380|(1:382)(1:383)|384|(1:386)(1:387)|388|(1:390)(1:391)|392|(1:394)(1:395)|396|(1:400)(1:399)|401|(1:403)|404|(1:434)(16:409|(2:411|(3:(2:414|(1:416)(2:417|(1:419)(2:420|(1:427))))|428|(2:430|431)(1:432))(1:433))|436|700|437|(1:439)(1:440)|441|442|702|443|450|(1:452)|453|(1:457)|458|(6:460|(1:691)(2:464|(1:466)(12:467|(1:480)(1:479)|481|(7:537|(8:539|(1:541)(1:542)|543|(1:552)(1:551)|553|(2:555|(1:557))|558|(2:708|560))(2:566|(1:568)(2:569|(2:571|572)(1:(1:575))))|576|(15:704|578|706|581|584|(1:588)|589|(1:592)|(1:594)(1:595)|(1:597)(1:598)|(1:602)(1:601)|(1:613)(2:606|(1:611)(1:610))|612|614|(3:616|(3:618|(1:620)(1:621)|622)(1:623)|(3:625|(2:627|(6:632|(1:634)|635|(1:637)|638|(1:641)))|646)(1:642))(0))(1:644)|643|645|646)(10:485|(1:490)(1:489)|(1:492)(1:493)|494|(1:496)(1:497)|498|(1:500)(9:501|(1:511)(1:510)|512|(1:514)(1:515)|(1:(2:518|(1:520)(1:521))(1:522))|524|(1:532)(3:528|(1:530)|531)|533|(2:535|710)(1:536))|523|524|(4:526|532|533|(0)(0))(0))|647|(1:649)(1:650)|(1:652)(1:653)|654|(1:656)(1:657)|658|(1:660)(1:661)|(1:715)(2:669|(1:717)(8:673|(3:675|(1:677)(1:678)|679)(1:680)|681|(1:683)|684|(1:686)(1:687)|688|(2:690|719)(1:718)))))|692|(1:694)(1:695)|696|697)(1:698))|435|436|700|437|(0)(0)|441|442|702|443|450|(0)|453|(2:455|457)(0)|458|(0)(0)) */
    /* JADX WARN: Code restructure failed: missing block: B:445:0x02be, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:447:0x02c0, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:448:0x02c1, code lost:
    
        r1 = 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:449:0x02c2, code lost:
    
        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ImgInfoStorage", "get useopt :%s", com.tencent.mm.sdk.platformtools.c4.c(r0));
        r5 = false;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:439:0x027a  */
    /* JADX WARN: Removed duplicated region for block: B:440:0x027c  */
    /* JADX WARN: Removed duplicated region for block: B:452:0x02d6  */
    /* JADX WARN: Removed duplicated region for block: B:455:0x0302  */
    /* JADX WARN: Removed duplicated region for block: B:457:0x0306  */
    /* JADX WARN: Removed duplicated region for block: B:460:0x030d  */
    /* JADX WARN: Removed duplicated region for block: B:532:0x048e  */
    /* JADX WARN: Removed duplicated region for block: B:535:0x0498  */
    /* JADX WARN: Removed duplicated region for block: B:536:0x04b0  */
    /* JADX WARN: Removed duplicated region for block: B:623:0x06a7  */
    /* JADX WARN: Removed duplicated region for block: B:698:0x09bb A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Type inference failed for: r3v44 */
    /* JADX WARN: Type inference failed for: r3v45, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r3v48 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.String r1(d30.n0 r59, java.lang.String r60, boolean r61, com.tencent.mm.pointers.PString r62, com.tencent.mm.pointers.PString r63, com.tencent.mm.pointers.PString r64, com.tencent.mm.pointers.PString r65, java.lang.String r66, rj.c r67) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 2493
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.modelimage.o0.r1(d30.n0, java.lang.String, boolean, com.tencent.mm.pointers.PString, com.tencent.mm.pointers.PString, com.tencent.mm.pointers.PString, com.tencent.mm.pointers.PString, java.lang.String, rj.c):java.lang.String");
    }

    public final Bitmap s0(i8 i8Var, String str, boolean z16, float f16, boolean z17, boolean z18, boolean z19, int i16) {
        return t0(i8Var, str, z16, f16, z17, z18, z19, i16, true);
    }

    public List s4() throws Throwable {
        boolean zL = qy1.d.g().l("clicfg_get_imginfo_unfinish_optimize", true, true, true);
        String[] strArr = null;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ImgInfoStorage", "getUnfinish, useOpt = " + zL, null);
        xu4.a0 a0Var = this.f67020o;
        int i16 = 0;
        if (zL) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            ArrayList arrayList = new ArrayList();
            Iterator it = n0.f66995a.iterator();
            while (it.hasNext()) {
                String str = ("select id,msgSvrId,msgLocalId,offset,totalLen,status,createTime,msgTalker FROM " + ((m0) it.next()).f66984a) + " WHERE msgSvrId IS NULL AND totalLen != 0 AND iscomplete=0 AND forwardType!=0";
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ImgInfoStorage", "getUnfinishOpt, sql = " + str, null);
                Cursor cursorA = a0Var.a(str, null, 0);
                while (cursorA.moveToNext()) {
                    e0 e0Var = new e0();
                    e0Var.u(cursorA.getLong(0));
                    e0Var.x(cursorA.getLong(1));
                    e0Var.w(cursorA.getLong(2));
                    e0Var.z(cursorA.getInt(3));
                    e0Var.D(cursorA.getInt(4));
                    e0Var.B(cursorA.getInt(5));
                    e0Var.p(cursorA.getInt(6));
                    e0Var.y(cursorA.getString(7));
                    arrayList.add(e0Var);
                }
                cursorA.close();
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ImgInfoStorage", "getUnfinishOpt, duration = " + (System.currentTimeMillis() - jCurrentTimeMillis) + ", size = " + arrayList.size(), null);
            return arrayList;
        }
        long jCurrentTimeMillis2 = System.currentTimeMillis();
        ArrayList arrayList2 = new ArrayList();
        Iterator it5 = n0.f66995a.iterator();
        while (it5.hasNext()) {
            String str2 = ("select *  FROM " + ((m0) it5.next()).f66984a) + " WHERE iscomplete= 0 AND totalLen != 0 ";
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ImgInfoStorage", "getUnfinishOld, sql = " + str2, strArr);
            Cursor cursorA2 = a0Var.a(str2, strArr, i16);
            if (cursorA2.moveToFirst()) {
                do {
                    e0 e0Var2 = new e0();
                    e0Var2.b(cursorA2);
                    e0 e0VarC2 = c2(e0Var2.f66876a);
                    if (e0VarC2 != null) {
                        if (e0VarC2.f66877b != 0 || e0VarC2.f66891p != 0) {
                            arrayList2.add(e0Var2);
                        }
                    } else if (e0Var2.f66877b != 0 || e0Var2.f66891p != 0) {
                        arrayList2.add(e0Var2);
                    }
                } while (cursorA2.moveToNext());
                cursorA2.close();
                strArr = null;
                i16 = 0;
            } else {
                cursorA2.close();
            }
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ImgInfoStorage", "getUnfinishOld, duration = " + (System.currentTimeMillis() - jCurrentTimeMillis2) + ", size = " + arrayList2.size(), null);
        return arrayList2;
    }

    public final long s5(String str, String str2, e0 e0Var) {
        String strB = n0.b(str);
        ContentValues contentValuesC = e0Var.c();
        sn0.f0 f0Var = sn0.g0.U0;
        if (f0Var.d() && contentValuesC.containsKey("msglocalid") && contentValuesC.containsKey("msgSvrId") && e0Var.f66891p <= 0 && e0Var.f66877b != 0) {
            String strP = f0Var.p(new Throwable());
            MsgRefactorReportStruct msgRefactorReportStruct = new MsgRefactorReportStruct();
            msgRefactorReportStruct.p("imgInfo_check_id");
            msgRefactorReportStruct.s(strP);
            msgRefactorReportStruct.q(com.tencent.mm.sdk.platformtools.z.f182620e);
            msgRefactorReportStruct.f56377j = e0Var.f66877b;
            msgRefactorReportStruct.f56376i = e0Var.f66891p;
            msgRefactorReportStruct.k();
        }
        long jInsertOrThrow = this.f67020o.r().insertOrThrow(strB, d4.COL_ID, contentValuesC);
        if (jInsertOrThrow != -1) {
            e0Var.a();
        }
        if (!vs4.c.f385908d) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ImgInfoStorage", "insert img, table:%s result:%d, localId:%d, msgLocalId:%d, msgSvrId:%d, hdID:%d", strB, Long.valueOf(jInsertOrThrow), Long.valueOf(e0Var.f66876a), Long.valueOf(e0Var.f66891p), Long.valueOf(e0Var.f66877b), Long.valueOf(e0Var.f66894s));
        }
        sn0.p.a6(e0Var.f66891p, str);
        return jInsertOrThrow;
    }

    /* JADX WARN: Removed duplicated region for block: B:169:0x0140  */
    /* JADX WARN: Removed duplicated region for block: B:170:0x015c  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x0179  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public android.graphics.Bitmap t0(com.tencent.mm.storage.i8 r15, java.lang.String r16, boolean r17, float r18, boolean r19, boolean r20, boolean r21, int r22, boolean r23) throws java.lang.IllegalAccessException, java.lang.NoSuchMethodException, java.lang.SecurityException, java.lang.IllegalArgumentException, java.lang.reflect.InvocationTargetException {
        /*
            Method dump skipped, instructions count: 402
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.modelimage.o0.t0(com.tencent.mm.storage.i8, java.lang.String, boolean, float, boolean, boolean, boolean, int, boolean):android.graphics.Bitmap");
    }

    public Bitmap t4(String str, float f16, Context context, int i16) {
        int i17;
        int iRound;
        Bitmap bitmapCreateScaledBitmap = null;
        if (str == null || str.length() <= 0) {
            return null;
        }
        String strTrim = str.trim();
        rj.j jVar = this.f67012d;
        Bitmap bitmap = (Bitmap) ((mn0.h) jVar).i(strTrim);
        if (bitmap != null && !bitmap.isRecycled()) {
            return bitmap;
        }
        Bitmap bitmapA = com.tencent.mm.sdk.platformtools.j.a(strTrim, f16);
        if (bitmapA == null) {
            return bitmapA;
        }
        int width = bitmapA.getWidth();
        int height = bitmapA.getHeight();
        if (width >= height) {
            iRound = Math.round(f16 * 150);
            i17 = (int) ((height / width) * iRound);
        } else {
            int iRound2 = Math.round(f16 * 150);
            int i18 = (int) ((width / height) * iRound2);
            i17 = iRound2;
            iRound = i18;
        }
        if (iRound <= 0 || i17 <= 0 || iRound > 2048 || i17 > 2048) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ImgInfoStorage", "getVideoThumb, error Scale Size %d*%d", Integer.valueOf(iRound), Integer.valueOf(i17));
            com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(111L, 188L, 1L, false);
        } else {
            try {
                bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(bitmapA, iRound, i17, true);
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ImgInfoStorage", "getVideoThumb, Bitmap.createScaledBitmap Exception:%s", e16.getMessage());
                com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(111L, 188L, 1L, false);
            }
        }
        Bitmap bitmapN = i16 != -1 ? com.tencent.mm.sdk.platformtools.x.n(bitmapCreateScaledBitmap, i16) : bitmapCreateScaledBitmap;
        if (bitmapA != bitmapN) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ImgInfoStorage", "[getVideoThumb] bitmap:%s", bitmapA.toString());
            bitmapA.recycle();
        }
        ((mn0.h) jVar).j(strTrim, bitmapN);
        return bitmapN;
    }

    /* JADX WARN: Removed duplicated region for block: B:115:0x00e0  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x00e5 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:134:? A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.String u6(com.tencent.mm.storage.i8 r22, byte[] r23, android.graphics.Bitmap.CompressFormat r24, boolean r25, int r26, int r27) {
        /*
            Method dump skipped, instructions count: 243
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.modelimage.o0.u6(com.tencent.mm.storage.i8, byte[], android.graphics.Bitmap$CompressFormat, boolean, int, int):java.lang.String");
    }

    public boolean v1(i8 i8Var, long j16, byte[] bArr, PString pString, PInt pInt, PInt pInt2) throws NoSuchAlgorithmException {
        String strG = rj.k.g(("SERVERID://" + j16).getBytes());
        String strCa = ((y40.b) ((p53.t0) bv4.n0.c(p53.t0.class))).Ca(i8Var, v55.w.f378984i, strG, "th_", "", true, true);
        if (bArr != null) {
            Bitmap bitmapC = com.tencent.mm.sdk.platformtools.x.C(bArr);
            if (bitmapC == null) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ImgInfoStorage", "create decodeByteArray failed: ".concat(new String(bArr)), null);
                return false;
            }
            try {
                Bitmap bitmapQ = com.tencent.mm.sdk.platformtools.x.Q(bitmapC, 120, 120, false);
                pInt.value = bitmapQ.getWidth();
                pInt2.value = bitmapQ.getHeight();
                pString.value = "THUMBNAIL_DIRPATH://th_" + strG;
                com.tencent.mm.sdk.platformtools.x.z0(bitmapQ, 90, Bitmap.CompressFormat.JPEG, strCa, true);
            } catch (IOException unused) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ImgInfoStorage", "create thumbnail from byte failed: " + strG + " " + new String(bArr), null);
                return false;
            }
        }
        return true;
    }

    public e0 v2(i8 i8Var) {
        e0 e0VarD2 = D2(i8Var.V0(), i8Var.getMsgId());
        if (e0VarD2 == null || e0VarD2.f66876a == 0) {
            e0VarD2 = N2(i8Var.V0(), i8Var.P0());
            if (e0VarD2.f66876a == 0) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ImgInfoStorage", "deleteByMsg can't find correspond imgInfo", null);
                return null;
            }
        }
        return e0VarD2;
    }

    public long v5(String str, String str2, long j16, int i16, boolean z16, String str3, int i17) throws NoSuchAlgorithmException {
        String str4 = "SERVERID://" + j16;
        String strG = rj.k.g(str4.getBytes());
        e0 e0Var = new e0();
        if (x8.K0(str2)) {
            str2 = str4;
        } else {
            e0Var.z(i16);
            e0Var.D(i16);
        }
        e0Var.u(J1(str));
        e0Var.m(str2);
        e0Var.C("THUMBNAIL_DIRPATH://th_" + strG);
        if (z16) {
            e0Var.x(0L);
            e0Var.o(1);
        } else {
            e0Var.x(j16);
            e0Var.o(0);
        }
        e0Var.n(str3);
        e0Var.p((int) x8.i1());
        e0Var.y(str);
        if (i17 > 0) {
            e0Var.r(i17);
        }
        return Q4(str, d4.COL_ID, e0Var);
    }

    public boolean x0(i8 i8Var, int i16, int i17, int i18) {
        String strM1 = M1(i8Var);
        if (i8Var != null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ImgInfoStorage", "createHDThumbNail %s %s %s", Long.valueOf(i8Var.getMsgId()), i8Var.I0(), strM1);
        }
        if (x8.K0(strM1)) {
            return false;
        }
        return G0(i8Var, strM1, i8Var.I0(), i16, i17, 0, 0, i18, false);
    }

    public long y4(i8 i8Var, String str, String str2, int i16, int i17, int i18, PString pString, PInt pInt, PInt pInt2) {
        d30.n0 n0Var = new d30.n0();
        n0Var.f207662a = i8Var;
        n0Var.f207663b = str;
        n0Var.f207664c = str2;
        n0Var.f207666e = i16;
        n0Var.f207667f = i17;
        n0Var.f207668g = i18;
        n0Var.f207669h = pString;
        n0Var.f207670i = pInt;
        n0Var.f207671j = pInt2;
        n0Var.f207672k = "";
        n0Var.f207673l = "";
        n0Var.f207674m = -1L;
        n0Var.f207675n = false;
        n0Var.f207676o = 0;
        return G4(n0Var);
    }

    public long z4(i8 i8Var, String str, byte[] bArr, int i16, long j16, boolean z16, String str2, int i17, String str3, PString pString, PInt pInt, PInt pInt2) throws NoSuchAlgorithmException {
        String str4 = "SERVERID://" + j16;
        String strG = rj.k.g(str4.getBytes());
        String strCa = ((y40.b) ((p53.t0) bv4.n0.c(p53.t0.class))).Ca(i8Var, v55.w.f378984i, strG, "th_", "", true, false);
        if (bArr != null && bArr.length >= 0) {
            Bitmap bitmapC = com.tencent.mm.sdk.platformtools.x.C(bArr);
            if (bitmapC == null) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ImgInfoStorage", "create decodeByteArray failed: ".concat(new String(bArr)), null);
            }
            if (!z16 && bitmapC != null) {
                try {
                    Bitmap bitmapQ = com.tencent.mm.sdk.platformtools.x.Q(bitmapC, 120, 120, false);
                    pInt.value = bitmapQ.getWidth();
                    pInt2.value = bitmapQ.getHeight();
                    com.tencent.mm.sdk.platformtools.x.z0(bitmapQ, 90, Bitmap.CompressFormat.JPEG, strCa, true);
                } catch (IOException unused) {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ImgInfoStorage", "create thumbnail from byte failed: " + strG + " " + new String(bArr), null);
                }
            }
        }
        e0 e0Var = new e0();
        if (!x8.K0(str2)) {
            e0Var.z(i17);
            e0Var.D(i17);
            str4 = str2;
        }
        e0Var.u(J1(str));
        e0Var.m(str4);
        e0Var.C("THUMBNAIL_DIRPATH://th_" + strG);
        pString.value = e0Var.f66882g;
        if (z16) {
            e0Var.x(0L);
            e0Var.o(1);
        } else {
            e0Var.x(j16);
            e0Var.o(0);
        }
        e0Var.n(str3);
        e0Var.p((int) x8.i1());
        e0Var.y(str);
        long jQ4 = Q4(str, d4.COL_ID, e0Var);
        if (jQ4 != -1) {
            doNotify();
        }
        return jQ4;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:100:0x00cd A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:93:0x00c8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.String z6(com.tencent.mm.storage.i8 r22, byte[] r23, android.graphics.Bitmap.CompressFormat r24, boolean r25, int r26, int r27) throws java.lang.Throwable {
        /*
            r21 = this;
            java.lang.String r1 = "create thumbnail from byte failed: th_"
            boolean r0 = com.tencent.mm.sdk.platformtools.x8.M0(r23)
            java.lang.String r2 = "MicroMsg.ImgInfoStorage"
            r3 = 0
            if (r0 == 0) goto L11
            java.lang.String r0 = "save dir thumb error, thumbBuf is null"
            com.tencent.mm.sdk.platformtools.m2.e(r2, r0, r3)
            return r3
        L11:
            java.lang.String r12 = e1()
            java.lang.Class<p53.t0> r0 = p53.t0.class
            bv4.m r0 = bv4.n0.c(r0)
            p53.t0 r0 = (p53.t0) r0
            v55.w r6 = v55.w.f378984i
            java.lang.String r8 = "th_"
            java.lang.String r9 = ""
            r10 = 1
            r11 = 1
            r4 = r0
            y40.b r4 = (y40.b) r4
            r5 = r22
            r7 = r12
            java.lang.String r0 = r4.Ca(r5, r6, r7, r8, r9, r10, r11)
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            r4.append(r0)
            java.lang.String r5 = ".tmp"
            r4.append(r5)
            java.lang.String r4 = r4.toString()
            r5 = 0
            java.io.OutputStream r6 = com.tencent.mm.vfs.w6.L(r4, r5)     // Catch: java.lang.Throwable -> L87 java.lang.Exception -> L89
            r7 = r23
            r6.write(r7)     // Catch: java.lang.Throwable -> L82 java.lang.Exception -> L85
            r6.flush()     // Catch: java.lang.Throwable -> L82 java.lang.Exception -> L85
            if (r25 == 0) goto L55
            android.graphics.Bitmap r5 = com.tencent.mm.sdk.platformtools.x.F(r4, r3)     // Catch: java.lang.Throwable -> L82 java.lang.Exception -> L85
            goto L5d
        L55:
            r7 = r26
            r8 = r27
            android.graphics.Bitmap r5 = com.tencent.mm.sdk.platformtools.x.O(r4, r8, r7, r5)     // Catch: java.lang.Throwable -> L82 java.lang.Exception -> L85
        L5d:
            if (r5 == 0) goto L67
            r7 = 90
            r8 = 1
            r9 = r24
            com.tencent.mm.sdk.platformtools.x.z0(r5, r7, r9, r0, r8)     // Catch: java.lang.Throwable -> L82 java.lang.Exception -> L85
        L67:
            boolean r0 = com.tencent.mm.vfs.w6.k(r4)
            if (r0 == 0) goto L70
            com.tencent.mm.vfs.w6.h(r4)
        L70:
            r6.close()     // Catch: java.lang.Exception -> L73
        L73:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "THUMBNAIL_DIRPATH://th_"
            r0.<init>(r1)
            r0.append(r12)
            java.lang.String r0 = r0.toString()
            return r0
        L82:
            r0 = move-exception
            r3 = r6
            goto Lc2
        L85:
            r0 = move-exception
            goto L8b
        L87:
            r0 = move-exception
            goto Lc2
        L89:
            r0 = move-exception
            r6 = r3
        L8b:
            com.tencent.mm.plugin.report.service.g0 r13 = com.tencent.mm.plugin.report.service.g0.INSTANCE     // Catch: java.lang.Throwable -> L82
            r14 = 111(0x6f, double:5.5E-322)
            r16 = 189(0xbd, double:9.34E-322)
            r18 = 1
            r20 = 0
            r13.idkeyStat(r14, r16, r18, r20)     // Catch: java.lang.Throwable -> L82
            java.lang.StringBuilder r5 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L82
            r5.<init>(r1)     // Catch: java.lang.Throwable -> L82
            r5.append(r12)     // Catch: java.lang.Throwable -> L82
            java.lang.String r1 = ", ex = "
            r5.append(r1)     // Catch: java.lang.Throwable -> L82
            java.lang.String r0 = r0.getMessage()     // Catch: java.lang.Throwable -> L82
            r5.append(r0)     // Catch: java.lang.Throwable -> L82
            java.lang.String r0 = r5.toString()     // Catch: java.lang.Throwable -> L82
            com.tencent.mm.sdk.platformtools.m2.e(r2, r0, r3)     // Catch: java.lang.Throwable -> L82
            boolean r0 = com.tencent.mm.vfs.w6.k(r4)
            if (r0 == 0) goto Lbc
            com.tencent.mm.vfs.w6.h(r4)
        Lbc:
            if (r6 == 0) goto Lc1
            r6.close()     // Catch: java.lang.Exception -> Lc1
        Lc1:
            return r3
        Lc2:
            boolean r1 = com.tencent.mm.vfs.w6.k(r4)
            if (r1 == 0) goto Lcb
            com.tencent.mm.vfs.w6.h(r4)
        Lcb:
            if (r3 == 0) goto Ld0
            r3.close()     // Catch: java.lang.Exception -> Ld0
        Ld0:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.modelimage.o0.z6(com.tencent.mm.storage.i8, byte[], android.graphics.Bitmap$CompressFormat, boolean, int, int):java.lang.String");
    }
}
