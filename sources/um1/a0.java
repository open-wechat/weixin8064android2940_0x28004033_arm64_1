package um1;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.RoundRectShape;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.text.TextUtils;
import android.widget.ImageView;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.SendMsgEvent;
import com.tencent.mm.plugin.card.model.CardInfo;
import com.tencent.mm.plugin.card.sharecard.model.ShareCardInfo;
import com.tencent.mm.plugin.messenger.foundation.u1;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.d3;
import com.tencent.mm.storage.r2;
import com.tencent.mm.storage.y2;
import com.tencent.mm.ui.gk;
import dl.mt;
import gm1.t0;
import java.text.DecimalFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.GregorianCalendar;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.regex.Pattern;
import nt0.b2;
import nt0.w1;
import nt0.x1;
import org.json.JSONObject;
import p53.u0;
import r53.i3;
import rg0.j1;
import tw4.e1;
import wq4.s20;
import wq4.ts;
import wq4.wr5;
import yy0.w0;

/* loaded from: classes13.dex */
public abstract class a0 {

    /* renamed from: a */
    public static SimpleDateFormat f374287a;

    public static boolean A() {
        Integer num = (Integer) j1.u().d().m(y2.USERINFO_CARD_IS_SHARE_CARD_ENTRANCE_OPEN_INT_SYNC, null);
        return num != null && num.intValue() == 1;
    }

    public static boolean B(int i16) {
        return i16 == 0 || i16 == 20 || i16 == 30 || i16 == 10 || i16 == 11;
    }

    public static boolean C(s20 s20Var, String str) {
        boolean z16;
        if ((s20Var.f409525h & 8) > 0) {
            m2.j("MicroMsg.CardUtil", "shouldShowWarning show the warning!", null);
            z16 = true;
        } else {
            z16 = false;
        }
        if (!z16) {
            m2.j("MicroMsg.CardUtil", "ShowWarning not support show the warning!", null);
            return false;
        }
        if (s(str, s20Var.f409521d)) {
            m2.j("MicroMsg.CardUtil", "ShowWarning has show the warning!", null);
            return false;
        }
        m2.j("MicroMsg.CardUtil", "ShowWarning has not show the warning!", null);
        return true;
    }

    public static String D(Context context, float f16) {
        if (f16 <= 0.0f) {
            return "";
        }
        if (f16 > 0.0f && f16 < 1000.0f) {
            return context.getString(R.string.as_, "" + ((int) f16));
        }
        if (f16 < 1000.0f) {
            return "";
        }
        return context.getString(R.string.as9, "" + new DecimalFormat("0.00").format(f16 / 1000.0f));
    }

    public static boolean E(ShareCardInfo shareCardInfo) {
        ArrayList arrayListE;
        if (shareCardInfo == null) {
            m2.e("MicroMsg.CardUtil", "processShareCardObject fail, card is null", null);
            return false;
        }
        ShareCardInfo shareCardInfoX0 = t0.Sa().x0("" + shareCardInfo.field_card_id);
        if (shareCardInfoX0 != null) {
            shareCardInfo.field_categoryType = shareCardInfoX0.field_categoryType;
            shareCardInfo.field_itemIndex = shareCardInfoX0.field_itemIndex;
            return t0.Sa().update(shareCardInfo, new String[0]);
        }
        boolean zInsert = t0.Sa().insert(shareCardInfo);
        if (zInsert) {
            String str = shareCardInfo.field_card_id;
            String str2 = shareCardInfo.field_card_tp_id;
            m2.j("MicroMsg.ShareCardDataMgr", "addCardIdsListByCardId card_id:" + str + ", card_tp_id:" + str2, null);
            ArrayList arrayListE2 = nm1.f.e(1);
            if ((arrayListE2 == null || !arrayListE2.contains(str)) && ((arrayListE = nm1.f.e(2)) == null || !arrayListE.contains(str))) {
                om1.j jVar = (om1.j) t0.ga().a("key_share_card_layout_data");
                if (jVar == null) {
                    m2.e("MicroMsg.ShareCardDataMgr", "addCardIdsListByCardId data == null", null);
                } else {
                    int iO0 = t0.Sa().O0(str2);
                    int iD = nm1.f.d(str2);
                    m2.e("MicroMsg.ShareCardDataMgr", "addCardIdsListByCardId realCount:" + iO0 + " cacheCount:" + iD, null);
                    LinkedList linkedList = jVar.f320874a;
                    if (linkedList != null && linkedList.size() > 0 && (iD <= 0 || iO0 == 1)) {
                        for (int i16 = 0; i16 < jVar.f320874a.size(); i16++) {
                            om1.k kVar = (om1.k) jVar.f320874a.get(i16);
                            if (str2 != null && str2.contains(kVar.f320884b)) {
                                arrayListE2.add(str);
                                t0.ga().b("key_share_card_local_city_ids", arrayListE2);
                                m2.j("MicroMsg.ShareCardDataMgr", "addCardIdsListByCardId add for local ids, card id is " + str, null);
                                break;
                            }
                        }
                    } else {
                        m2.j("MicroMsg.ShareCardDataMgr", "addCardIdsListByCardId, not add for local_ids", null);
                    }
                    if (arrayListE == null || (iD > 0 && iO0 != 1)) {
                        m2.j("MicroMsg.ShareCardDataMgr", "addCardIdsListByCardId, not add for other_ids", null);
                    } else {
                        arrayListE.add(str);
                        t0.ga().b("key_share_card_other_city_ids", arrayListE);
                        m2.j("MicroMsg.ShareCardDataMgr", "addCardIdsListByCardId add for other ids, card id is " + str, null);
                    }
                }
            }
        } else {
            m2.e("MicroMsg.CardUtil", "processShareCardObject, insert fail", null);
        }
        return zInsert;
    }

    public static void F(Bitmap bitmap) {
        if (bitmap == null || bitmap.isRecycled()) {
            return;
        }
        m2.j("MicroMsg.CardUtil", "bitmap recycle %s", bitmap);
        bitmap.recycle();
    }

    /* JADX WARN: Can't wrap try/catch for region: R(6:114|166|115|(8:159|116|(1:118)(1:119)|(1:121)(1:122)|123|(1:125)|126|(1:128))|164|142) */
    /* JADX WARN: Removed duplicated region for block: B:146:0x01b5  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x01cc  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x01ed  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x01ba A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void G(cm1.j r27, java.lang.String r28, java.lang.String r29, int r30, boolean r31, boolean r32) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 628
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: um1.a0.G(cm1.j, java.lang.String, java.lang.String, int, boolean, boolean):void");
    }

    public static void H(String str, String str2) {
        if (x8.K0(str)) {
            return;
        }
        SendMsgEvent sendMsgEvent = new SendMsgEvent();
        mt mtVar = sendMsgEvent.f52094g;
        mtVar.f213611a = str2;
        mtVar.f213612b = str;
        mtVar.f213613c = b2.A(str2);
        mtVar.f213614d = 0;
        sendMsgEvent.e();
    }

    public static void I(ImageView imageView, String str) {
        ((r20.e) ((s20.f) n0.c(s20.f.class))).aa(new z(str, imageView, false));
        s20.f fVar = (s20.f) n0.c(s20.f.class);
        gm1.q qVar = new gm1.q(str);
        ((r20.e) fVar).getClass();
        Bitmap bitmapD = w0.d(qVar);
        if (bitmapD != null) {
            imageView.setImageBitmap(bitmapD);
        }
    }

    public static void J() {
        Integer num = (Integer) j1.u().d().l(282883, null);
        if (num != null && num.intValue() == 1) {
            m2.j("MicroMsg.CardUtil", "card entrance is open", null);
        } else {
            m2.j("MicroMsg.CardUtil", "open card entrance", null);
            j1.u().d().w(282883, 1);
        }
    }

    public static void K() {
        r2 r2VarD = j1.u().d();
        y2 y2Var = y2.USERINFO_CARD_IS_SHARE_CARD_ENTRANCE_OPEN_INT_SYNC;
        Integer num = (Integer) r2VarD.m(y2Var, 0);
        if (num != null && num.intValue() == 1) {
            m2.j("MicroMsg.CardUtil", "share card entrance is open", null);
        } else {
            m2.j("MicroMsg.CardUtil", "open share card entrance", null);
            j1.u().d().x(y2Var, 1);
        }
    }

    public static void L(String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            m2.e("MicroMsg.CardUtil", "setShowWarningFlag card_id or title is empty!", null);
            return;
        }
        m2.j("MicroMsg.CardUtil", "setShowWarningFlag()", null);
        String str3 = (String) j1.u().d().m(y2.USERINFO_CARD_SHOW_WARNING_CARD_IDS_STRING_SYNC, "");
        if (TextUtils.isEmpty(str3)) {
            m2.e("MicroMsg.CardUtil", "hasShowTheWarning cardIdListStr list is empty!", null);
        } else {
            String[] strArrSplit = str3.split(",");
            if (strArrSplit == null || strArrSplit.length == 0) {
                m2.e("MicroMsg.CardUtil", "hasShowTheWarning cardIds is empty!", null);
                str3 = str;
            }
            boolean z16 = false;
            for (String str4 : strArrSplit) {
                if (str.equals(str4)) {
                    z16 = true;
                }
            }
            str = z16 ? str3 : str3 + "," + str;
        }
        j1.u().d().x(y2.USERINFO_CARD_SHOW_WARNING_CARD_IDS_STRING_SYNC, str);
    }

    public static boolean M(cm1.j jVar) {
        boolean zUpdate = false;
        if (jVar instanceof CardInfo) {
            zUpdate = t0.Ka().update((CardInfo) jVar, new String[0]);
            if (!zUpdate) {
                m2.e("MicroMsg.CardUtil", "update mCardInfo fail, cardId = %s", jVar.g());
            }
        } else if ((jVar instanceof ShareCardInfo) && !(zUpdate = t0.Sa().update((ShareCardInfo) jVar, new String[0]))) {
            m2.e("MicroMsg.CardUtil", "update mCardInfo fail, cardId = %s", jVar.g());
        }
        return zUpdate;
    }

    public static int a(int i16, int i17) {
        return i17 <= 0 ? i16 : gk.a(i16, i17);
    }

    public static int b(String str, int i16) {
        return a(Color.parseColor(str), i16);
    }

    public static List c(List list) {
        if (list == null || list.size() == 0) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (int i16 = 0; i16 < list.size(); i16++) {
            ts tsVar = (ts) list.get(i16);
            gm1.b bVar = new gm1.b();
            bVar.f410998d = tsVar.f410998d;
            bVar.f410999e = tsVar.f410999e;
            bVar.f411000f = tsVar.f411000f;
            bVar.f411001g = tsVar.f411001g;
            bVar.f411002h = tsVar.f411002h;
            bVar.f254381u = false;
            bVar.f411003i = tsVar.f411003i;
            bVar.f411004m = tsVar.f411004m;
            bVar.f411005n = tsVar.f411005n;
            bVar.f411006o = tsVar.f411006o;
            bVar.f411007p = tsVar.f411007p;
            bVar.f411008q = tsVar.f411008q;
            bVar.f411009r = tsVar.f411009r;
            bVar.f411010s = tsVar.f411010s;
            bVar.f254380t = 1;
            arrayList.add(bVar);
        }
        return arrayList;
    }

    public static int d(String str) {
        int iRgb = Color.rgb(66, 66, 66);
        if (str == null || str.length() < 7 || !str.startsWith("#")) {
            m2.e("MicroMsg.CardUtil", "string format error", null);
            return iRgb;
        }
        try {
            String upperCase = str.substring(1).toUpperCase();
            return Color.argb(255, Integer.parseInt(upperCase.substring(0, 2), 16), Integer.parseInt(upperCase.substring(2, 4), 16), Integer.parseInt(upperCase.substring(4, 6), 16));
        } catch (Exception e16) {
            m2.e("MicroMsg.CardUtil", e16.toString(), null);
            return iRgb;
        }
    }

    public static int e(String str, int i16) {
        int iRgb = Color.rgb(66, 66, 66);
        if (str == null || str.length() < 7 || !str.startsWith("#")) {
            m2.e("MicroMsg.CardUtil", "string format error", null);
            return iRgb;
        }
        try {
            String upperCase = str.substring(1).toUpperCase();
            return Color.argb(i16, Integer.parseInt(upperCase.substring(0, 2), 16), Integer.parseInt(upperCase.substring(2, 4), 16), Integer.parseInt(upperCase.substring(4, 6), 16));
        } catch (Exception e16) {
            m2.e("MicroMsg.CardUtil", e16.toString(), null);
            return iRgb;
        }
    }

    public static String f(long j16) {
        long j17 = j16 * 1000;
        new GregorianCalendar().setTimeInMillis(j17);
        if (f374287a == null) {
            f374287a = new SimpleDateFormat("yyyy.MM.dd");
        }
        return f374287a.format(new Date(j17));
    }

    public static String g(int i16) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("EnterScene", i16);
            return jSONObject.toString();
        } catch (Throwable unused) {
            return "";
        }
    }

    public static ArrayList h(List list) {
        if (list == null || list.isEmpty()) {
            m2.e("MicroMsg.CardUtil", "getContactIdsFromLabels labels is empty!", null);
            return null;
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            String strE = ((kz2.b) lz2.a.a()).e((String) it.next());
            if (!TextUtils.isEmpty(strE)) {
                arrayList.add(strE);
            }
        }
        return arrayList;
    }

    public static ArrayList i(List list) {
        if (list == null || list.isEmpty()) {
            m2.e("MicroMsg.CardUtil", "getContactNamesFromLabels labels is empty!", null);
            return null;
        }
        ArrayList arrayList = new ArrayList();
        HashSet hashSet = new HashSet();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            List listJ = ((kz2.b) lz2.a.a()).j(((kz2.b) lz2.a.a()).e(str));
            if (listJ == null || listJ.size() == 0) {
                m2.e("MicroMsg.CardUtil", "getContactNamesFromLabels, namelist get bu label is null", null);
            } else {
                hashSet.addAll(listJ);
            }
        }
        arrayList.addAll(hashSet);
        return arrayList;
    }

    public static String j(String str) {
        List<String> listAsList = Arrays.asList(str.split(","));
        LinkedList linkedList = new LinkedList();
        if (j1.a() && listAsList != null && listAsList.size() != 0) {
            for (String strL2 : listAsList) {
                d3 d3VarN = ((u1) ((i3) j1.s(i3.class))).fa().n(strL2, true);
                if (d3VarN != null && ((int) d3VarN.f61774x2) != 0) {
                    strL2 = d3VarN.l2();
                }
                linkedList.add(strL2);
            }
        }
        return x8.c1(linkedList, ",");
    }

    public static String k(String str, long j16) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        float f16 = t0.Pa().f231677e;
        float f17 = t0.Pa().f231676d;
        if (f16 == -1000.0f || f17 == -85.0f) {
            m2.e("MicroMsg.CardUtil", "getRedirectUrl() location info is empty!", null);
            return str;
        }
        if ((j16 & 16) <= 0) {
            return str;
        }
        String strReplace = str.replace("#", ("&longitude=" + f16 + "&latitude=" + f17) + "#");
        m2.j("MicroMsg.CardUtil", "getRedirectUrl originalUrl:".concat(str), null);
        m2.j("MicroMsg.CardUtil", "getRedirectUrl afterwardsUrl:" + strReplace, null);
        return strReplace;
    }

    public static ShapeDrawable l(Context context, int i16, int i17) {
        float f16 = i17;
        float[] fArr = {f16, f16, f16, f16, f16, f16, f16, f16};
        float dimensionPixelSize = context.getResources().getDimensionPixelSize(R.dimen.ib);
        ShapeDrawable shapeDrawable = new ShapeDrawable(new RoundRectShape(fArr, new RectF(dimensionPixelSize, dimensionPixelSize, dimensionPixelSize, dimensionPixelSize), fArr));
        Paint paint = shapeDrawable.getPaint();
        paint.setColor(i16);
        paint.setStrokeWidth(dimensionPixelSize);
        return shapeDrawable;
    }

    public static ShapeDrawable m(Context context, int i16) {
        return n(context, i16, context.getResources().getDimensionPixelOffset(R.dimen.qa));
    }

    public static ShapeDrawable n(Context context, int i16, int i17) {
        float f16 = i17;
        ShapeDrawable shapeDrawable = new ShapeDrawable(new RoundRectShape(new float[]{f16, f16, f16, f16, f16, f16, f16, f16}, null, null));
        shapeDrawable.getPaint().setColor(i16);
        return shapeDrawable;
    }

    public static wr5 o(int i16, ArrayList arrayList, ArrayList arrayList2) {
        m2.j("MicroMsg.CardUtil", "getShareTag()", null);
        wr5 wr5Var = new wr5();
        if (i16 == 2) {
            if (arrayList != null && arrayList.size() > 0) {
                wr5Var.f413659d.addAll(arrayList);
            }
            if (arrayList2 != null && arrayList2.size() > 0) {
                ArrayList arrayList3 = new ArrayList();
                for (int i17 = 0; i17 < arrayList2.size(); i17++) {
                    String str = (String) arrayList2.get(i17);
                    if (!TextUtils.isEmpty(str) && y(str)) {
                        arrayList3.add(Integer.valueOf(x8.O(str, 0)));
                    }
                }
                wr5Var.f413661f.addAll(arrayList3);
            }
        } else if (i16 == 3) {
            if (arrayList != null && arrayList.size() > 0) {
                wr5Var.f413660e.addAll(arrayList);
            }
            if (arrayList2 != null && arrayList2.size() > 0) {
                ArrayList arrayList4 = new ArrayList();
                for (int i18 = 0; i18 < arrayList2.size(); i18++) {
                    String str2 = (String) arrayList2.get(i18);
                    if (!TextUtils.isEmpty(str2) && y(str2)) {
                        arrayList4.add(Integer.valueOf(x8.O(str2, 0)));
                    }
                }
                wr5Var.f413662g.addAll(arrayList4);
            }
        }
        return wr5Var;
    }

    public static String p(String str) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        ((o53.a) ((u0) n0.c(u0.class))).getClass();
        String strE = x1.e(str);
        ((o53.a) ((u0) n0.c(u0.class))).getClass();
        String strC = x1.c(str);
        return !TextUtils.isEmpty(strE) ? strE : !TextUtils.isEmpty(strC) ? strC : str;
    }

    public static void q(Context context, String str) {
        if (x8.K0(str)) {
            str = context.getString(R.string.aw9);
        }
        e1.E(context, str, "", false);
    }

    public static void r(Context context, String str) {
        if (x8.K0(str)) {
            e1.E(context, context.getString(R.string.aw9), "", false);
        } else {
            co.a.makeText(a3.f181960a, str, 1).show();
        }
    }

    public static boolean s(String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            m2.e("MicroMsg.CardUtil", "hasShowTheWarning card_id or title is empty!", null);
            return true;
        }
        m2.j("MicroMsg.CardUtil", "hasShowWarning()", null);
        String str3 = (String) j1.u().d().m(y2.USERINFO_CARD_SHOW_WARNING_CARD_IDS_STRING_SYNC, "");
        if (TextUtils.isEmpty(str3)) {
            m2.e("MicroMsg.CardUtil", "hasShowTheWarning cardIdListStr list is empty!", null);
            return false;
        }
        String[] strArrSplit = str3.split(",");
        if (strArrSplit == null || strArrSplit.length == 0) {
            m2.e("MicroMsg.CardUtil", "hasShowTheWarning cardIds is empty!", null);
            return false;
        }
        for (String str4 : strArrSplit) {
            if (str.equals(str4)) {
                return true;
            }
        }
        return false;
    }

    public static boolean t() {
        Integer num = (Integer) j1.u().d().l(282883, null);
        return num != null && num.intValue() == 1;
    }

    public static boolean u(int i16) {
        return i16 == 0 || i16 == 1 || i16 == 2 || i16 == 9 || i16 == 12 || i16 == 17 || i16 == 21;
    }

    public static boolean v(int i16) {
        return i16 == 3 || i16 == 4 || i16 == 5 || i16 == 15;
    }

    public static boolean w(int i16) {
        return i16 == 7 || i16 == 8 || i16 == 16 || i16 == 26;
    }

    public static boolean x(Context context) {
        NetworkInfo activeNetworkInfo;
        ConnectivityManager connectivityManager = (ConnectivityManager) a3.f181960a.getSystemService("connectivity");
        return connectivityManager != null && (activeNetworkInfo = connectivityManager.getActiveNetworkInfo()) != null && activeNetworkInfo.isConnected() && activeNetworkInfo.getState() == NetworkInfo.State.CONNECTED;
    }

    public static boolean y(String str) {
        return Pattern.compile("[0-9]*").matcher(str).matches();
    }

    public static int z(String str) {
        return (TextUtils.isEmpty(str) || str.equals(w1.s())) ? 0 : 1;
    }
}
