package vz1;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.os.Looper;
import android.os.SystemClock;
import com.tencent.mm.autogen.events.DeleteFavItemEvent;
import com.tencent.mm.autogen.events.FavDeleteEvent;
import com.tencent.mm.autogen.events.FavoriteOperationEvent;
import com.tencent.mm.autogen.events.NotifyWNNoteOperationEvent;
import com.tencent.mm.autogen.events.ResendSnsByUpdateXmlEvent;
import com.tencent.mm.sdk.platformtools.da;
import com.tencent.mm.sdk.platformtools.r4;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.vfs.e8;
import com.tencent.mm.vfs.r6;
import com.tencent.mm.vfs.w6;
import com.tencent.mm.vfs.z7;
import dl.ba;
import dl.ca;
import dl.zl;
import f74.b6;
import f74.w4;
import gf5.d10;
import gf5.fz;
import gf5.jx;
import gf5.kb0;
import gf5.vc0;
import gf5.vz;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicInteger;
import nt0.kc;
import vj.g9;
import vj.j8;
import vj.k9;
import vj.o6;
import wq4.a96;
import wq4.al0;
import wq4.bm0;
import wq4.cd4;
import wq4.dl0;
import wq4.em0;
import wq4.fd4;
import wq4.il0;
import wq4.ll0;
import wq4.lm0;
import wq4.rh4;
import wq4.sl0;
import wq4.tl0;
import wq4.um2;
import wq4.xl0;
import wq4.zk0;

/* loaded from: classes13.dex */
public abstract class o1 {

    /* renamed from: a */
    public static final r4 f387406a = r4.H("fav_api_params");

    /* renamed from: b */
    public static final HashMap f387407b = new HashMap();

    /* renamed from: c */
    public static long f387408c = 0;

    /* renamed from: d */
    public static final int f387409d = 12;

    /* renamed from: e */
    public static final int f387410e = 13;

    /* renamed from: f */
    public static final int f387411f = -1;

    public static d2 A(String str, int i16) {
        d2 d2Var = new d2();
        d2Var.field_localId = -1L;
        d2Var.field_id = -1;
        d2Var.field_xml = str;
        d2Var.field_type = i16;
        d2Var.Z0(str);
        return d2Var;
    }

    public static void A0(String str, Context context, String str2) {
        if (x8.K0(str)) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.Fav.FavApiLogic", "share image to friend fail, imgPath is null", null);
            return;
        }
        Intent intent = new Intent();
        intent.putExtra("Retr_File_Name", str);
        intent.putExtra("Retr_Compress_Type", 0);
        intent.putExtra("Retr_Msg_Type", 0);
        intent.putExtra("msg_uuid", str2);
        oq4.l.u(context, ".ui.transmit.MsgRetransmitUI", intent, null);
    }

    public static String B() {
        return rg0.j1.u().e() + "favorite/music/";
    }

    public static void B0(String str, Context context) {
        if (x8.K0(str)) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.Fav.FavApiLogic", "share image to timeline fail, filePath is null", null);
            return;
        }
        Intent intent = new Intent();
        String str2 = "fav_" + nt0.w1.s() + "_0";
        String strA = nt0.k2.a(str2);
        nt0.k2.d().c(strA, true).i("prePublishId", str2);
        intent.putExtra("reportSessionId", strA);
        intent.putExtra("Ksnsupload_type", 0);
        intent.putExtra("sns_kemdia_path", str);
        oq4.l.j(context, "sns", ".ui.SnsUploadUI", intent, null);
    }

    public static int C(d2 d2Var) {
        LinkedList linkedList;
        zk0 zk0Var;
        al0 al0Var;
        rh4 rh4Var;
        tl0 tl0Var = d2Var.field_favProto;
        int i16 = f387411f;
        return (tl0Var == null || (linkedList = tl0Var.f410838f) == null || linkedList.size() <= 0 || (zk0Var = (zk0) d2Var.field_favProto.f410838f.get(0)) == null || (al0Var = zk0Var.A1) == null || (rh4Var = al0Var.C) == null) ? i16 : x74.l.g(rh4Var.getInteger(18)) ? f387410e : f387409d;
    }

    public static void C0(Context context, String str, Intent intent, Bundle bundle) throws ClassNotFoundException {
        if (intent == null) {
            try {
                intent = new Intent();
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.Fav.FavApiLogic", "Class Not Found when startActivity %s", e16);
                return;
            }
        }
        if (str.startsWith(".")) {
            str = "com.tencent.mm.plugin.fav".concat(str);
        }
        intent.setClassName(com.tencent.mm.sdk.platformtools.a3.f181961b, str);
        if (context == null) {
            return;
        }
        Class.forName(str, false, context.getClassLoader());
        if (context instanceof Activity) {
            ArrayList arrayList = new ArrayList();
            arrayList.add(bundle);
            arrayList.add(intent);
            Collections.reverse(arrayList);
            ie0.a.d(context, arrayList.toArray(), "com/tencent/mm/plugin/fav/api/FavApiLogic", "startFavActivity", "(Landroid/content/Context;Ljava/lang/String;Landroid/content/Intent;Landroid/os/Bundle;)V", "Undefined", "startActivity", "(Landroid/content/Intent;Landroid/os/Bundle;)V");
            context.startActivity((Intent) arrayList.get(0), (Bundle) arrayList.get(1));
            ie0.a.f(context, "com/tencent/mm/plugin/fav/api/FavApiLogic", "startFavActivity", "(Landroid/content/Context;Ljava/lang/String;Landroid/content/Intent;Landroid/os/Bundle;)V", "Undefined", "startActivity", "(Landroid/content/Intent;Landroid/os/Bundle;)V");
            return;
        }
        intent.addFlags(268435456);
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(bundle);
        arrayList2.add(intent);
        Collections.reverse(arrayList2);
        ie0.a.d(context, arrayList2.toArray(), "com/tencent/mm/plugin/fav/api/FavApiLogic", "startFavActivity", "(Landroid/content/Context;Ljava/lang/String;Landroid/content/Intent;Landroid/os/Bundle;)V", "Undefined", "startActivity", "(Landroid/content/Intent;Landroid/os/Bundle;)V");
        context.startActivity((Intent) arrayList2.get(0), (Bundle) arrayList2.get(1));
        ie0.a.f(context, "com/tencent/mm/plugin/fav/api/FavApiLogic", "startFavActivity", "(Landroid/content/Context;Ljava/lang/String;Landroid/content/Intent;Landroid/os/Bundle;)V", "Undefined", "startActivity", "(Landroid/content/Intent;Landroid/os/Bundle;)V");
    }

    public static boolean D() {
        boolean z16 = f387406a.getBoolean("fav_api_music", false);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Fav.FavApiLogic", "[getFavUseMusicList] result = " + z16, null);
        return z16;
    }

    public static void D0(Context context, String str, Intent intent, int i16, Bundle bundle) throws ClassNotFoundException {
        if (intent == null) {
            try {
                intent = new Intent();
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.Fav.FavApiLogic", "Class Not Found when startActivity %s", e16);
                return;
            }
        }
        if (str.startsWith(".")) {
            str = "com.tencent.mm.plugin.fav".concat(str);
        }
        intent.setClassName(com.tencent.mm.sdk.platformtools.a3.f181961b, str);
        Class.forName(str, false, context.getClassLoader());
        if (context instanceof Activity) {
            ((Activity) context).startActivityForResult(intent, i16, bundle);
        }
    }

    public static boolean E() {
        n2 n2Var = n2.f387400a;
        boolean z16 = n2.f387402c;
        boolean z17 = false;
        boolean z18 = f387406a.getBoolean("fav_api_tag", false);
        if (z18 && z16) {
            z17 = true;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Fav.FavApiLogic", "[getFavUseNewTag] result = " + z18 + ", xSwitch = " + z16 + ", open = " + z17, null);
        return z17;
    }

    public static void E0(long j16, d2 d2Var, il0 il0Var, String str, String str2, ArrayList arrayList, Context context, boolean z16, boolean z17) {
        d2 d2Var2;
        if (il0Var == null || context == null) {
            return;
        }
        Intent intent = new Intent();
        intent.putExtra("KFavLocSigleView", true);
        intent.putExtra("map_view_type", 2);
        intent.putExtra("map_indoor_support", 1);
        intent.putExtra("kFavInfoLocalId", j16);
        intent.putExtra("kwebmap_slat", il0Var.f401689f);
        intent.putExtra("kwebmap_lng", il0Var.f401687d);
        intent.putExtra("kPoiName", il0Var.f401695o);
        intent.putExtra("Kwebmap_locaion", il0Var.f401693m);
        int i16 = il0Var.f401691h;
        if (i16 >= 0) {
            intent.putExtra("kwebmap_scale", i16);
        }
        intent.putExtra("kPoiid", il0Var.f401697q);
        intent.putExtra("KIsFromPoiList", il0Var.A);
        intent.putExtra("KPoiCategoryTips", il0Var.f401699s);
        intent.putExtra("kPoiBusinessHour", il0Var.f401701u);
        intent.putExtra("KPoiPhone", il0Var.f401703w);
        intent.putExtra("KPoiPriceTips", il0Var.f401705y);
        intent.putExtra("kBuildingID", il0Var.C);
        intent.putExtra("kFloorName", il0Var.E);
        intent.putExtra("kisUsername", str);
        intent.putExtra("kwebmap_from_to", true);
        intent.putExtra("kRemark", str2);
        intent.putExtra("kTags", arrayList);
        intent.putExtra("kFavCanDel", z16);
        intent.putExtra("kFavCanRemark", z17);
        intent.putExtra("key_drawer_allow_no_poiid", true);
        if (d2Var.f387299u1 && (d2Var2 = d2Var.f387300v1) != null) {
            int i17 = d2Var2.field_type;
            int i18 = i17 != 18 ? i17 == 14 ? 2 : 0 : 1;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Fav.FavApiLogic", "[startRedirectUI] icon type = " + i18, null);
            intent.putExtra("kFavShowIconType", i18);
            intent.putExtra("kFavOriginFavInfoLocalId", d2Var.f387300v1.field_localId);
            intent.putExtra("KFavOriginDataId", d2Var.f387302x1);
        }
        xl0 xl0Var = (xl0) ((y80.e) ((z80.e) bv4.n0.c(z80.e.class))).ya(context, 17, xl0.class);
        if (xl0Var != null) {
            try {
                intent.putExtra("key_fav_search_report_obj", xl0Var.toByteArray());
            } catch (Exception unused) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Fav.FavApiLogic", "fav report search obj to byte array error", null);
            }
        }
        oq4.l.j(context, oa.b.LOCATION, ".ui.RedirectUI", intent, null);
    }

    public static String F() {
        StringBuilder sb6 = new StringBuilder();
        rg0.j1.i();
        sb6.append(rg0.j1.u().e());
        sb6.append("favorite/web/");
        return sb6.toString();
    }

    public static long F0(long j16, int i16, int i17) {
        LinkedList linkedListM9;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Fav.FavApiLogic", "tryStartBatchGet...", null);
        long jF0 = ((com.tencent.mm.plugin.fav.o) ((g4) bv4.n0.c(g4.class))).Ta().f0(j16, i17, i16);
        long jG = ((com.tencent.mm.plugin.fav.o) ((g4) bv4.n0.c(g4.class))).Ta().G(j16, i17, i16);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Fav.FavApiLogic", "klem, tryStartBatchGet, minBatGetTime:%d, itemMinTime:%d, updateTime:%d, mayReturnTime:%s", Long.valueOf(jF0), Long.valueOf(jG), Long.valueOf(j16), Long.valueOf(Math.min(jF0, jG)));
        if (jF0 != 0 && (linkedListM9 = ((com.tencent.mm.plugin.fav.o) ((g4) bv4.n0.c(g4.class))).Ta().m9(jF0, i16)) != null && linkedListM9.size() > 0) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Fav.FavApiLogic", "klem, tryStartBatchGet, batchGetTime:%d, itemTiem:%d, updateTime:%d", Long.valueOf(jF0), Long.valueOf(jG), Long.valueOf(j16));
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Fav.FavApiLogic", "klem, tryStartBatchGet, need batch get idList size:%d", Integer.valueOf(linkedListM9.size()));
            AtomicInteger atomicInteger = k4.f387368m;
            if (atomicInteger.get() > 0) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Fav.FavApiLogic", "now %d batch-get scene is doing", Integer.valueOf(atomicInteger.get()));
                rg0.j1.n().f345592b.c(402);
            }
            if (!rg0.j1.d().h(new k4(linkedListM9), 0)) {
                com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.Fav.FavApiLogic", "do scene BatchGetFav fail", null);
                k4.K();
            }
        }
        return jG;
    }

    public static zk0 G(zz.v vVar) {
        d2 d2Var;
        tl0 tl0Var;
        return (vVar == null || (tl0Var = (d2Var = (d2) vVar).field_favProto) == null) ? new zk0() : tl0Var.f410838f.size() == 0 ? new zk0() : (zk0) d2Var.field_favProto.f410838f.get(0);
    }

    public static void G0(s1 s1Var) {
        if (((com.tencent.mm.plugin.fav.o) ((g4) bv4.n0.c(g4.class))).Ma() == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.Fav.FavApiLogic", "klem updateDownloadStatus, getFavCdnStorage null", null);
            return;
        }
        int iH7 = ((com.tencent.mm.plugin.fav.o) ((g4) bv4.n0.c(g4.class))).Ma().h7(s1Var.field_favLocalId, 1);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Fav.FavApiLogic", "klem updateDownloadStatus, download data status:%d, favlocalId:%d", Integer.valueOf(iH7), Long.valueOf(s1Var.field_favLocalId));
        if (((com.tencent.mm.plugin.fav.o) ((g4) bv4.n0.c(g4.class))).Ta() == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.Fav.FavApiLogic", "klem updateDownloadStatus getFavItemInfoStorage null", null);
            return;
        }
        d2 d2VarV = ((com.tencent.mm.plugin.fav.o) ((g4) bv4.n0.c(g4.class))).Ta().v(s1Var.field_favLocalId);
        if (d2VarV == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.Fav.FavApiLogic", "klem updateDownloadStatus iteminfo null", null);
            return;
        }
        if (d2VarV.W0() || d2VarV.V0() || d2VarV.S0()) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Fav.FavApiLogic", "klem updateDownloadStatus, status upload, skip. isWaitServerUpload:%b  isUploadding:%b  isUploadFailed:%b", Boolean.valueOf(d2VarV.W0()), Boolean.valueOf(d2VarV.V0()), Boolean.valueOf(d2VarV.S0()));
            return;
        }
        if (iH7 == 0) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Fav.FavApiLogic", "klem updateDownloadStatus init, favLocalId:%d, favId:%d", Long.valueOf(s1Var.field_favLocalId), Integer.valueOf(d2VarV.field_id));
            ((com.tencent.mm.plugin.fav.o) ((g4) bv4.n0.c(g4.class))).Ta().F2(10, s1Var.field_favLocalId);
            return;
        }
        if (iH7 == 1) {
            long j16 = d2VarV.field_localId;
            HashMap map = (HashMap) f2.f387330b;
            if (!map.containsKey(Long.valueOf(j16))) {
                map.put(Long.valueOf(j16), Long.valueOf(System.currentTimeMillis()));
            }
            ((com.tencent.mm.plugin.fav.o) ((g4) bv4.n0.c(g4.class))).Ta().F2(7, s1Var.field_favLocalId);
            return;
        }
        if (iH7 == 2) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Fav.FavApiLogic", "klem updateUploadStatus pause, favLocalId:%d, favId:%d", Long.valueOf(s1Var.field_favLocalId), Integer.valueOf(d2VarV.field_id));
            ((com.tencent.mm.plugin.fav.o) ((g4) bv4.n0.c(g4.class))).Ta().F2(8, s1Var.field_favLocalId);
        } else if (iH7 == 3) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Fav.FavApiLogic", "klem updateDownloadStatus finish, favLocalId:%d, favId:%d", Long.valueOf(s1Var.field_favLocalId), Integer.valueOf(d2VarV.field_id));
            com.tencent.mm.plugin.report.service.g0.INSTANCE.c(10659, 1, Integer.valueOf(d2VarV.field_type), 0, Long.valueOf(K(d2VarV)), Long.valueOf(f2.a(d2VarV.field_localId)));
            ((com.tencent.mm.plugin.fav.o) ((g4) bv4.n0.c(g4.class))).Ta().F2(10, s1Var.field_favLocalId);
        } else {
            if (iH7 != 4) {
                return;
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Fav.FavApiLogic", "klem updateDownloadStatus, error, favLocalId:%d, favId:%d, itemStatus:%d", Long.valueOf(s1Var.field_favLocalId), Integer.valueOf(d2VarV.field_id), Integer.valueOf(d2VarV.field_itemStatus));
            com.tencent.mm.plugin.report.service.g0.INSTANCE.c(10659, 1, Integer.valueOf(d2VarV.field_type), -5, Long.valueOf(K(d2VarV)), Long.valueOf(f2.a(d2VarV.field_localId)));
            ((com.tencent.mm.plugin.fav.o) ((g4) bv4.n0.c(g4.class))).Ta().F2(8, s1Var.field_favLocalId);
        }
    }

    public static long H() {
        long jX = X() - ((Long) rg0.j1.u().d().m(com.tencent.mm.storage.y2.USERFINO_FAV_USED_CAPACITY_LONG, 0L)).longValue();
        if (jX < 0) {
            return 1024L;
        }
        return jX;
    }

    public static void H0(d2 d2Var) {
        boolean z16;
        k2 k2Var = (k2) ((com.tencent.mm.plugin.fav.o) ((g4) bv4.n0.c(g4.class))).cb().v(d2Var.field_localId);
        if (k2Var == null) {
            k2Var = new k2();
            k2Var.field_localId = d2Var.field_localId;
            z16 = true;
        } else {
            z16 = false;
        }
        StringBuffer stringBuffer = new StringBuffer();
        String str = d2Var.field_favProto.f410846q;
        if (str != null) {
            stringBuffer.append(str);
        }
        String str2 = d2Var.field_favProto.f410848s;
        if (str2 != null) {
            stringBuffer.append(str2);
        }
        bm0 bm0Var = d2Var.field_favProto.f410836d;
        if (bm0Var != null && !x8.K0(bm0Var.f395705f)) {
            stringBuffer.append(bm0Var.f395705f);
            com.tencent.mm.storage.d3 d3VarN = ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).fa().n(bm0Var.f395705f, true);
            if (d3VarN != null) {
                stringBuffer.append(d3VarN.S0());
                stringBuffer.append(d3VarN.F0());
            }
            com.tencent.mm.storage.d3 d3VarN2 = ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).fa().n(bm0Var.f395707h, true);
            if (d3VarN2 != null) {
                stringBuffer.append(d3VarN2.S0());
                stringBuffer.append(d3VarN2.F0());
            }
            stringBuffer.append(bm0Var.f395711o);
        }
        LinkedList linkedList = d2Var.field_favProto.f410838f;
        k2Var.field_subtype = 0;
        Iterator it = linkedList.iterator();
        while (it.hasNext()) {
            zk0 zk0Var = (zk0) it.next();
            String str3 = zk0Var.f416081f;
            if (str3 != null) {
                stringBuffer.append(str3);
            }
            String str4 = zk0Var.f416077d;
            if (str4 != null) {
                stringBuffer.append(str4);
            }
            k2Var.field_subtype = (1 << zk0Var.I) | k2Var.field_subtype;
        }
        lm0 lm0Var = d2Var.field_favProto.f410842m;
        if (lm0Var != null) {
            String str5 = lm0Var.f404220f;
            if (str5 != null) {
                stringBuffer.append(str5);
            }
            String str6 = d2Var.field_favProto.f410842m.f404218d;
            if (str6 != null) {
                stringBuffer.append(str6);
            }
        }
        sl0 sl0Var = d2Var.field_favProto.f410854y;
        if (sl0Var != null) {
            String str7 = sl0Var.f409985f;
            if (str7 != null) {
                stringBuffer.append(str7);
            }
            String str8 = d2Var.field_favProto.f410854y.f409983d;
            if (str8 != null) {
                stringBuffer.append(str8);
            }
        }
        um2 um2Var = d2Var.field_favProto.M;
        if (um2Var != null) {
            if (um2Var.getString(2) != null) {
                String string = d2Var.field_favProto.M.getString(2);
                if (d2Var.field_favProto.M.getString(15) != null && !d2Var.field_favProto.M.getString(15).isEmpty()) {
                    string = d2Var.field_favProto.M.getString(15);
                }
                stringBuffer.append(string);
            }
            if (d2Var.field_favProto.M.getString(4) != null) {
                stringBuffer.append(d2Var.field_favProto.M.getString(4));
            }
        }
        k2Var.field_tagContent = "";
        for (String str9 : d2Var.field_tagProto.f402529d) {
            k2Var.field_tagContent += " " + str9;
            stringBuffer.append(str9);
        }
        for (String str10 : d2Var.field_tagProto.f402530e) {
            k2Var.field_tagContent += " " + str10;
            stringBuffer.append(str10);
            ((com.tencent.mm.plugin.fav.o) ((g4) bv4.n0.c(g4.class))).sb().a(str10);
        }
        k2Var.field_content = stringBuffer.toString();
        k2Var.field_time = d2Var.field_updateTime;
        k2Var.field_type = d2Var.field_type;
        if (z16) {
            ((com.tencent.mm.plugin.fav.o) ((g4) bv4.n0.c(g4.class))).cb().K5(k2Var);
        } else {
            ((com.tencent.mm.plugin.fav.o) ((g4) bv4.n0.c(g4.class))).cb().P1(k2Var, gl.d4.COL_LOCALID);
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:189:0x010e A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static wq4.el0 I(int r6, wq4.tl0 r7, wq4.jm0 r8) {
        /*
            Method dump skipped, instructions count: 468
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: vz1.o1.I(int, wq4.tl0, wq4.jm0):wq4.el0");
    }

    public static void I0(d2 d2Var) {
        boolean z16;
        k2 k2Var = (k2) ((com.tencent.mm.plugin.fav.o) ((g4) bv4.n0.c(g4.class))).cb().v(d2Var.field_localId);
        if (k2Var == null) {
            k2Var = new k2();
            k2Var.field_localId = d2Var.field_localId;
            z16 = true;
        } else {
            z16 = false;
        }
        k2Var.field_tagContent = "";
        Iterator it = d2Var.field_tagProto.f402529d.iterator();
        while (it.hasNext()) {
            k2Var.field_tagContent += " " + ((String) it.next());
        }
        for (String str : d2Var.field_tagProto.f402530e) {
            k2Var.field_tagContent += " " + str;
            ((com.tencent.mm.plugin.fav.o) ((g4) bv4.n0.c(g4.class))).sb().a(str);
        }
        k2Var.field_time = d2Var.field_updateTime;
        k2Var.field_type = d2Var.field_type;
        if (z16) {
            ((com.tencent.mm.plugin.fav.o) ((g4) bv4.n0.c(g4.class))).cb().K5(k2Var);
        } else {
            ((com.tencent.mm.plugin.fav.o) ((g4) bv4.n0.c(g4.class))).cb().P1(k2Var, gl.d4.COL_LOCALID);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:93:0x0024, code lost:
    
        if (r1 != 18) goto L125;
     */
    /* JADX WARN: Removed duplicated region for block: B:114:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x0094  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.String J(vz1.d2 r9) {
        /*
            java.lang.StringBuffer r0 = new java.lang.StringBuffer
            r0.<init>()
            int r1 = r9.field_type
            r2 = 1
            if (r1 == r2) goto Lb4
            r3 = 2
            if (r1 == r3) goto L94
            r4 = 3
            if (r1 == r4) goto L8a
            r4 = 4
            if (r1 == r4) goto L8a
            r5 = 5
            if (r1 == r5) goto L7d
            r5 = 8
            if (r1 == r5) goto L94
            r5 = 14
            if (r1 == r5) goto L28
            r5 = 16
            if (r1 == r5) goto L8a
            r5 = 18
            if (r1 == r5) goto L28
            goto Lca
        L28:
            wq4.tl0 r9 = r9.field_favProto
            java.util.LinkedList r9 = r9.f410838f
            java.util.Iterator r9 = r9.iterator()
            r0 = 0
            r1 = r0
            r5 = r1
            r6 = r5
        L34:
            boolean r7 = r9.hasNext()
            if (r7 == 0) goto L62
            java.lang.Object r7 = r9.next()
            wq4.zk0 r7 = (wq4.zk0) r7
            int r8 = r7.I
            if (r8 == r2) goto L51
            if (r8 == r3) goto L4e
            if (r8 == r4) goto L4b
            int r6 = r6 + 1
            goto L34
        L4b:
            int r5 = r5 + 1
            goto L34
        L4e:
            int r1 = r1 + 1
            goto L34
        L51:
            java.lang.String r8 = r7.f416081f
            boolean r8 = com.tencent.mm.sdk.platformtools.x8.K0(r8)
            if (r8 != 0) goto L34
            java.lang.String r7 = r7.f416081f
            byte[] r7 = r7.getBytes()
            int r7 = r7.length
            int r0 = r0 + r7
            goto L34
        L62:
            java.lang.Integer r9 = java.lang.Integer.valueOf(r0)
            java.lang.Integer r0 = java.lang.Integer.valueOf(r1)
            java.lang.Integer r1 = java.lang.Integer.valueOf(r5)
            java.lang.Integer r2 = java.lang.Integer.valueOf(r6)
            java.lang.Object[] r9 = new java.lang.Object[]{r9, r0, r1, r2}
            java.lang.String r0 = "%d:%d:%d:%d"
            java.lang.String r9 = java.lang.String.format(r0, r9)
            return r9
        L7d:
            wq4.tl0 r9 = r9.field_favProto     // Catch: java.lang.Exception -> L84
            wq4.lm0 r9 = r9.f410842m     // Catch: java.lang.Exception -> L84
            java.lang.String r9 = r9.f404222h     // Catch: java.lang.Exception -> L84
            goto L86
        L84:
            java.lang.String r9 = ""
        L86:
            r0.append(r9)
            goto Lca
        L8a:
            wq4.zk0 r9 = G(r9)
            int r9 = r9.f416120y
            r0.append(r9)
            goto Lca
        L94:
            wq4.tl0 r9 = r9.field_favProto
            java.util.LinkedList r9 = r9.f410838f
            java.util.Iterator r9 = r9.iterator()
            r1 = 0
        L9e:
            boolean r3 = r9.hasNext()
            if (r3 == 0) goto Lb0
            java.lang.Object r3 = r9.next()
            wq4.zk0 r3 = (wq4.zk0) r3
            if (r3 == 0) goto L9e
            long r3 = r3.R
            long r1 = r1 + r3
            goto L9e
        Lb0:
            r0.append(r1)
            goto Lca
        Lb4:
            wq4.tl0 r1 = r9.field_favProto
            java.lang.String r1 = r1.f410848s
            boolean r1 = com.tencent.mm.sdk.platformtools.x8.K0(r1)
            if (r1 != 0) goto Lca
            wq4.tl0 r9 = r9.field_favProto
            java.lang.String r9 = r9.f410848s
            byte[] r9 = r9.getBytes()
            int r9 = r9.length
            r0.append(r9)
        Lca:
            java.lang.String r9 = r0.toString()
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: vz1.o1.J(vz1.d2):java.lang.String");
    }

    public static void J0(s1 s1Var) {
        s1 s1VarB8;
        int iH7 = ((com.tencent.mm.plugin.fav.o) ((g4) bv4.n0.c(g4.class))).Ma().h7(s1Var.field_favLocalId, 0);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Fav.FavApiLogic", "klem updateUploadStatus, upload data status:%d, favlocalId:%d", Integer.valueOf(iH7), Long.valueOf(s1Var.field_favLocalId));
        d2 d2VarV = ((com.tencent.mm.plugin.fav.o) ((g4) bv4.n0.c(g4.class))).Ta().v(s1Var.field_favLocalId);
        if (d2VarV == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.Fav.FavApiLogic", "klem updateDownloadStatus iteminfo null", null);
            return;
        }
        if (d2VarV.W0()) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Fav.FavApiLogic", "klem updateUploadStatus waiting server upload skip.", null);
            return;
        }
        int i16 = s1Var.field_status;
        if (i16 == 3 && iH7 != i16 && d2VarV.field_type == 18 && (s1VarB8 = ((com.tencent.mm.plugin.fav.o) ((g4) bv4.n0.c(g4.class))).Ma().B8(s1Var.field_dataId)) != null && s1VarB8.field_status == 3) {
            g(s1Var, d2VarV);
            return;
        }
        if (iH7 == 1) {
            if (d2VarV.R0()) {
                ((com.tencent.mm.plugin.fav.o) ((g4) bv4.n0.c(g4.class))).Ta().F2(15, s1Var.field_favLocalId);
            } else {
                ((com.tencent.mm.plugin.fav.o) ((g4) bv4.n0.c(g4.class))).Ta().F2(4, s1Var.field_favLocalId);
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Fav.FavApiLogic", "klem updateUploadStatus, continue upload data, favlocalId:%d, favId:%d, itemStatus:%d", Long.valueOf(s1Var.field_favLocalId), Integer.valueOf(d2VarV.field_id), Integer.valueOf(d2VarV.field_itemStatus));
            return;
        }
        if (iH7 == 2) {
            ((com.tencent.mm.plugin.fav.o) ((g4) bv4.n0.c(g4.class))).Ta().F2(6, s1Var.field_favLocalId);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Fav.FavApiLogic", "klem updateUploadStatus pause, favLocalId:%d, favId:%d, itemStatus:%d", Long.valueOf(s1Var.field_favLocalId), Integer.valueOf(d2VarV.field_id), Integer.valueOf(d2VarV.field_itemStatus));
            return;
        }
        if (iH7 != 3) {
            if (iH7 != 4) {
                return;
            }
            if (d2VarV.R0()) {
                ((com.tencent.mm.plugin.fav.o) ((g4) bv4.n0.c(g4.class))).Ta().F2(16, s1Var.field_favLocalId);
            } else {
                ((com.tencent.mm.plugin.fav.o) ((g4) bv4.n0.c(g4.class))).Ta().F2(6, s1Var.field_favLocalId);
            }
            com.tencent.mm.plugin.report.service.g0.INSTANCE.c(10659, 0, Integer.valueOf(d2VarV.field_type), -5, Long.valueOf(K(d2VarV)), Long.valueOf(f2.a(d2VarV.field_localId)));
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Fav.FavApiLogic", "klem updateUploadStatus, error, favLocalId:%d, favId:%d, itemStatus:%d", Long.valueOf(s1Var.field_favLocalId), Integer.valueOf(d2VarV.field_id), Integer.valueOf(d2VarV.field_itemStatus));
            return;
        }
        if (d2VarV.field_type == 18) {
            g(s1Var, d2VarV);
            return;
        }
        if (d2VarV.R0()) {
            ((com.tencent.mm.plugin.fav.o) ((g4) bv4.n0.c(g4.class))).Ta().F2(17, s1Var.field_favLocalId);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Fav.FavApiLogic", "klem updateUploadStatus start mod faviteminfo, favLocalId:%d, favId:%d, itemStatus:%d", Long.valueOf(s1Var.field_favLocalId), Integer.valueOf(d2VarV.field_id), Integer.valueOf(d2VarV.field_itemStatus));
            ((com.tencent.mm.plugin.fav.o) ((g4) bv4.n0.c(g4.class))).Jb().c();
        } else {
            ((com.tencent.mm.plugin.fav.o) ((g4) bv4.n0.c(g4.class))).Ta().F2(9, s1Var.field_favLocalId);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Fav.FavApiLogic", "klem updateUploadStatus start send faviteminfo, favLocalId:%d, favId:%d, itemStatus:%d", Long.valueOf(s1Var.field_favLocalId), Integer.valueOf(d2VarV.field_id), Integer.valueOf(d2VarV.field_itemStatus));
            ((g02.x0) ((com.tencent.mm.plugin.fav.o) ((g4) bv4.n0.c(g4.class))).Mb()).c();
        }
    }

    public static long K(d2 d2Var) {
        if (d2Var == null) {
            return 0L;
        }
        Iterator it = d2Var.field_favProto.f410838f.iterator();
        int i16 = 0;
        while (it.hasNext()) {
            i16 = (int) (i16 + ((zk0) it.next()).R);
        }
        return i16;
    }

    public static String L(float f16) {
        return f16 < 1024.0f ? String.format("%.1fB", Float.valueOf(f16)) : f16 < 1048576.0f ? String.format("%.1fKB", Float.valueOf(f16 / 1024.0f)) : f16 < 1.0737418E9f ? String.format("%.1fMB", Float.valueOf((f16 / 1024.0f) / 1024.0f)) : String.format("%.1fGB", Float.valueOf(((f16 / 1024.0f) / 1024.0f) / 1024.0f));
    }

    public static int M(String str) {
        if (x8.K0(str) || !str.equals("speex")) {
            return (x8.K0(str) || !str.equals("silk")) ? -2 : -4;
        }
        return -3;
    }

    public static Set N() {
        String[] strArrSplit;
        String str = (String) rg0.j1.u().d().l(225282, "");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Fav.FavApiLogic", "get need del IDs: %s", str);
        HashSet hashSet = new HashSet();
        if (!x8.K0(str) && (strArrSplit = str.split(",")) != null && strArrSplit.length != 0) {
            for (String str2 : strArrSplit) {
                hashSet.add(str2);
            }
        }
        return hashSet;
    }

    public static ArrayList O(List list, List list2, int i16, List list3, Set set, p3 p3Var) {
        LinkedList linkedList;
        zk0 zk0Var;
        al0 al0Var;
        a96 a96Var;
        LinkedList linkedList2;
        zk0 zk0Var2;
        al0 al0Var2;
        rh4 rh4Var;
        LinkedList linkedList3;
        zk0 zk0Var3;
        al0 al0Var3;
        a96 a96Var2;
        LinkedList linkedList4;
        zk0 zk0Var4;
        al0 al0Var4;
        rh4 rh4Var2;
        ArrayList arrayList = new ArrayList(1);
        arrayList.add(Integer.valueOf(i16));
        List listV3 = ((com.tencent.mm.plugin.fav.o) ((g4) bv4.n0.c(g4.class))).cb().V3(list, list2, arrayList);
        ArrayList arrayList2 = new ArrayList();
        if (listV3 == null || listV3.size() == 0) {
            return arrayList2;
        }
        int i17 = 0;
        while (true) {
            int size = i17 + 20;
            if (size >= listV3.size()) {
                size = listV3.size();
            }
            listV3.size();
            ArrayList arrayListZ7 = ((com.tencent.mm.plugin.fav.o) ((g4) bv4.n0.c(g4.class))).Ta().Z7(listV3.subList(i17, size), list3, set, p3Var, qo4.v.a(arrayList));
            if (arrayListZ7 != null && arrayListZ7.size() > 0) {
                if (i16 == 8) {
                    arrayList2.addAll(t(list, arrayListZ7, 8, 8));
                } else if (i16 == 5) {
                    arrayList2.addAll(t(list, arrayListZ7, 5, 5));
                } else if (i16 == 7) {
                    ArrayList arrayListT = t(list, arrayListZ7, 7, 7);
                    for (int i18 = 0; i18 < arrayListT.size(); i18++) {
                        d2 d2Var = (d2) arrayListT.get(i18);
                        if (d2Var != null) {
                            int i19 = d2Var.field_type;
                            if (i19 == 32) {
                                tl0 tl0Var = d2Var.field_favProto;
                                if (tl0Var != null && (linkedList4 = tl0Var.f410838f) != null && linkedList4.size() > 0 && (zk0Var4 = (zk0) d2Var.field_favProto.f410838f.get(0)) != null && (al0Var4 = zk0Var4.A1) != null && (rh4Var2 = al0Var4.C) != null && !x74.l.g(rh4Var2.getInteger(18))) {
                                    arrayList2.add(d2Var);
                                }
                            } else if (i19 == 33) {
                                tl0 tl0Var2 = d2Var.field_favProto;
                                if (tl0Var2 != null && (linkedList3 = tl0Var2.f410838f) != null && linkedList3.size() > 0 && (zk0Var3 = (zk0) d2Var.field_favProto.f410838f.get(0)) != null && (al0Var3 = zk0Var3.A1) != null && (a96Var2 = al0Var3.G) != null && !x74.d.r(a96Var2.f394557d)) {
                                    arrayList2.add(d2Var);
                                }
                            } else {
                                arrayList2.add(d2Var);
                            }
                        }
                    }
                } else if (i16 == 23) {
                    ArrayList arrayListT2 = t(list, arrayListZ7, 7, 7);
                    for (int i26 = 0; i26 < arrayListT2.size(); i26++) {
                        d2 d2Var2 = (d2) arrayListT2.get(i26);
                        if (d2Var2 != null) {
                            int i27 = d2Var2.field_type;
                            if (i27 == 32) {
                                tl0 tl0Var3 = d2Var2.field_favProto;
                                if (tl0Var3 != null && (linkedList2 = tl0Var3.f410838f) != null && linkedList2.size() > 0 && (zk0Var2 = (zk0) d2Var2.field_favProto.f410838f.get(0)) != null && (al0Var2 = zk0Var2.A1) != null && (rh4Var = al0Var2.C) != null && x74.l.g(rh4Var.getInteger(18))) {
                                    arrayList2.add(d2Var2);
                                }
                            } else if (i27 == 33) {
                                tl0 tl0Var4 = d2Var2.field_favProto;
                                if (tl0Var4 != null && (linkedList = tl0Var4.f410838f) != null && linkedList.size() > 0 && (zk0Var = (zk0) d2Var2.field_favProto.f410838f.get(0)) != null && (al0Var = zk0Var.A1) != null && (a96Var = al0Var.G) != null && x74.d.r(a96Var.f394557d)) {
                                    arrayList2.add(d2Var2);
                                }
                            } else {
                                arrayList2.add(d2Var2);
                            }
                        }
                    }
                } else if (i16 == 6) {
                    arrayList2.addAll(t(list, arrayListZ7, 6, 6));
                } else if (i16 == 3) {
                    arrayList2.addAll(t(list, arrayListZ7, 3, 3));
                } else {
                    arrayList2.addAll(arrayListZ7);
                }
            }
            if (size >= listV3.size()) {
                return arrayList2;
            }
            i17 = size;
        }
    }

    public static ArrayList P(List list, List list2, List list3, List list4, Set set, p3 p3Var) {
        boolean z16;
        List listV3 = ((com.tencent.mm.plugin.fav.o) ((g4) bv4.n0.c(g4.class))).cb().V3(list, list2, list3);
        ArrayList arrayList = new ArrayList();
        if (listV3 == null || listV3.size() == 0) {
            return arrayList;
        }
        int i16 = 0;
        while (true) {
            int size = i16 + 20;
            if (size >= listV3.size()) {
                size = listV3.size();
            }
            listV3.size();
            ArrayList arrayListZ7 = ((com.tencent.mm.plugin.fav.o) ((g4) bv4.n0.c(g4.class))).Ta().Z7(listV3.subList(i16, size), list4, set, p3Var, qo4.v.a(list3));
            if (arrayListZ7 != null && arrayListZ7.size() > 0) {
                if (list3.contains(8)) {
                    Iterator it = arrayListZ7.iterator();
                    while (it.hasNext()) {
                        d2 d2Var = (d2) it.next();
                        if (d2Var.field_type == 18) {
                            try {
                                LinkedList linkedList = d2Var.field_favProto.f410838f;
                                z16 = true;
                                for (int i17 = 1; i17 < linkedList.size(); i17++) {
                                    if (((zk0) linkedList.get(i17)).I == 8) {
                                        break;
                                    }
                                }
                            } catch (Exception unused) {
                            }
                            z16 = false;
                            if (z16) {
                                arrayList.add(d2Var);
                            }
                        } else {
                            arrayList.add(d2Var);
                        }
                    }
                } else {
                    arrayList.addAll(arrayListZ7);
                }
            }
            if (size >= listV3.size()) {
                return arrayList;
            }
            i16 = size;
        }
    }

    public static ArrayList Q(List list, int i16) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        ArrayList arrayList4 = new ArrayList(1);
        arrayList4.add(Integer.valueOf(i16));
        ArrayList arrayListZ7 = ((com.tencent.mm.plugin.fav.o) ((g4) bv4.n0.c(g4.class))).Ta().Z7(list, arrayList2, null, null, qo4.v.a(arrayList4));
        if (arrayListZ7 != null && arrayListZ7.size() > 0) {
            if (i16 == 8) {
                arrayList.addAll(t(arrayList3, arrayListZ7, 8, 8));
            } else if (i16 == 5) {
                arrayList.addAll(t(arrayList3, arrayListZ7, 5, 5));
            } else if (i16 == 7) {
                arrayList.addAll(t(arrayList3, arrayListZ7, 7, 7));
            } else if (i16 == 6) {
                arrayList.addAll(t(arrayList3, arrayListZ7, 6, 6));
            } else if (i16 == 3) {
                arrayList.addAll(t(arrayList3, arrayListZ7, 3, 3));
            } else {
                arrayList.addAll(arrayListZ7);
            }
        }
        return arrayList;
    }

    public static String R(long j16) {
        tl0 tl0Var;
        String str;
        StringBuilder sb6 = new StringBuilder("<noteinfo><noteauthor>");
        d2 d2VarV = ((com.tencent.mm.plugin.fav.o) ((g4) bv4.n0.c(g4.class))).Ta().v(j16);
        String str2 = "";
        if (d2VarV == null || (tl0Var = d2VarV.field_favProto) == null || tl0Var.f410838f.size() <= 1) {
            return "";
        }
        ll0 ll0Var = d2VarV.field_favProto.G;
        if (ll0Var != null) {
            String str3 = ll0Var.f404200e;
            String str4 = ll0Var.f404199d;
            str = str3;
            str2 = str4;
        } else {
            str = "";
        }
        n2 n2Var = n2.f387400a;
        if (!n2.f387401b) {
            sb6.append(str2);
            sb6.append("</noteauthor><noteeditor>");
            sb6.append(str);
            sb6.append("</noteeditor><edittime>");
            sb6.append(d2VarV.field_favProto.A);
            sb6.append("</edittime><editusr>");
            sb6.append(str2);
            sb6.append("</editusr><favlocalid>");
            sb6.append(d2VarV.field_localId);
            sb6.append("</favlocalid>");
            sb6.append(xz1.a.d(d2VarV.field_favProto.f410838f).replace("cdn_dataurl", "cdndataurl").replace("cdn_datakey", "cdndatakey").replace("cdn_thumburl", "cdnthumburl").replace("cdn_thumbkey", "cdnthumbkey").replace("thumbfullsize", "thumbsize").replace("fullsize", "datasize").replace("datasrcname", "sourcename").replace("datasrctime", "sourcetime").replace("stream_lowbandurl", "streamlowbandurl").replace("stream_dataurl", "streamdataurl").replace("stream_weburl", "streamweburl"));
            sb6.append("</noteinfo>");
            return sb6.toString();
        }
        yz1.z zVar = new yz1.z();
        zVar.w(str2);
        zVar.x(str);
        zVar.s(d2VarV.field_favProto.A);
        zVar.t(str2);
        zVar.u(String.valueOf(d2VarV.field_localId));
        LinkedList favDataList = d2VarV.field_favProto.f410838f;
        kotlin.jvm.internal.o.g(favDataList, "favDataList");
        zVar.k().clear();
        Iterator it = favDataList.iterator();
        while (it.hasNext()) {
            zVar.k().add(yz1.e.b((zk0) it.next()));
        }
        String processXml = zVar.toXml();
        kotlin.jvm.internal.o.g(processXml, "processXml");
        return wk5.i0.r(wk5.i0.r(wk5.i0.r(wk5.i0.r(wk5.i0.r(wk5.i0.r(wk5.i0.r(wk5.i0.r(wk5.i0.r(wk5.i0.r(wk5.i0.r(wk5.i0.r(processXml, "cdn_dataurl", "cdndataurl", false), "cdn_datakey", "cdndatakey", false), "cdn_thumburl", "cdnthumburl", false), "cdn_thumbkey", "cdnthumbkey", false), "fullsize", "datasize", false), "thumbfullsize", "thumbsize", false), "datasrcname", "sourcename", false), "datasrctime", "sourcetime", false), "stream_lowbandurl", "streamlowbandurl", false), "stream_dataurl", "streamdataurl", false), "stream_weburl", "streamweburl", false), "datasrcheadurl", "sourceheadurl", false);
    }

    public static String S(long j16) {
        if (j16 == 0) {
            return "0KB";
        }
        double d16 = j16 * 1.0d;
        double d17 = d16 / 1048576.0d;
        if (d17 >= 1.0d) {
            return String.format("%dMB", Integer.valueOf((int) d17));
        }
        double d18 = d16 / 1024.0d;
        return d18 >= 1.0d ? String.format("%dKB", Integer.valueOf((int) d18)) : "1KB";
    }

    public static String T(String str) {
        return str + "_t";
    }

    public static String U(zk0 zk0Var) {
        if (zk0Var == null || x8.K0(zk0Var.T)) {
            return "";
        }
        String strT = T(zk0Var.T);
        return new r6(r(strT), strT).o();
    }

    public static float V(long j16) {
        float f16 = j16 / 1000.0f;
        if (f16 < 1.0f) {
            f16 = 1.0f;
        }
        return Math.round(f16);
    }

    public static kb0 W(zk0 zk0Var, String str, Boolean bool) {
        al0 al0Var = zk0Var.A1;
        rh4 rh4Var = al0Var != null ? al0Var.C : null;
        kb0 kb0Var = new kb0();
        kb0Var.g(zk0Var.T);
        if (rh4Var == null || rh4Var.getInteger(18) <= 0) {
            fz fzVar = new fz();
            fzVar.A(1);
            d10 d10Var = new d10();
            String str2 = zk0Var.f416077d;
            boolean z16 = x8.f182599a;
            if (str2 == null) {
                str2 = "";
            }
            d10Var.D(str2);
            String str3 = zk0Var.f416081f;
            if (str3 == null) {
                str3 = "";
            }
            d10Var.C(str3);
            String str4 = zk0Var.A;
            if (str4 == null) {
                str4 = "";
            }
            d10Var.B(str4);
            String str5 = zk0Var.C;
            if (str5 == null) {
                str5 = "";
            }
            d10Var.z(str5);
            if (str == null) {
                str = "";
            }
            d10Var.y(str);
            String str6 = zk0Var.f416078d2;
            String str7 = zk0Var.G;
            if (str7 == null) {
                str7 = "";
            }
            if (str6 == null) {
                str6 = str7;
            }
            d10Var.t(str6);
            String str8 = zk0Var.f416082f2;
            if (str8 == null) {
                str8 = "";
            }
            d10Var.x(str8);
            if (rh4Var != null) {
                if (!x8.K0(rh4Var.getString(16))) {
                    d10Var.t(rh4Var.getString(16));
                }
                if (!x8.K0(rh4Var.getString(15))) {
                    d10Var.x(rh4Var.getString(15));
                }
                if (!x8.K0(rh4Var.getString(4))) {
                    d10Var.C(rh4Var.getString(4));
                }
                String string = rh4Var.getString(11);
                if (string == null) {
                    string = "";
                }
                d10Var.A(string);
                String string2 = rh4Var.getString(9);
                if (string2 == null) {
                    string2 = "";
                }
                d10Var.w(string2);
                String string3 = rh4Var.getString(6);
                if (string3 == null) {
                    string3 = "";
                }
                d10Var.f239165s = string3;
                boolean[] zArr = d10Var.f239162p0;
                zArr[13] = true;
                String string4 = rh4Var.getString(5);
                if (string4 == null) {
                    string4 = "";
                }
                d10Var.s(string4);
                d10Var.u(rh4Var.getInteger(10));
                String string5 = rh4Var.getString(7);
                if (string5 == null) {
                    string5 = "";
                }
                d10Var.f239161p = string5;
                zArr[10] = true;
            }
            String strP = d10Var.p();
            if (strP == null) {
                strP = "";
            }
            fzVar.r(strP);
            String strM = d10Var.m();
            if (strM == null) {
                strM = "";
            }
            fzVar.z(strM);
            String strC = d10Var.c();
            fzVar.s(strC != null ? strC : "");
            fzVar.y(d10Var);
            kb0Var.j(fzVar);
        } else {
            fz fzVarB = w4.b(rh4Var.getString(19));
            if (fzVarB != null) {
                kb0Var.j(fzVarB);
            }
        }
        return kb0Var;
    }

    public static long X() {
        return ((Long) rg0.j1.u().d().m(com.tencent.mm.storage.y2.USERFINO_FAV_TOTAL_CAPACITY_LONG, 0L)).longValue();
    }

    public static int Y(String str) {
        if (x8.K0(str) || !str.equals("speex")) {
            return (x8.K0(str) || !str.equals("silk")) ? 0 : 2;
        }
        return 1;
    }

    /* JADX WARN: Removed duplicated region for block: B:111:0x0117  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x011f  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x018b  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x0193  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void Z(wq4.zk0 r12, vz1.d2 r13, int r14, boolean r15) {
        /*
            Method dump skipped, instructions count: 435
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: vz1.o1.Z(wq4.zk0, vz1.d2, int, boolean):void");
    }

    public static void a(Context context) throws ClassNotFoundException {
        if (0 >= f387408c) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Fav.FavApiLogic", "addTagWhenAddToFav,try to add tag ,but favLocalId is null, return", null);
            return;
        }
        d2 d2VarV = ((com.tencent.mm.plugin.fav.o) ((g4) bv4.n0.c(g4.class))).Ta().v(f387408c);
        f387408c = 0L;
        if (d2VarV == null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Fav.FavApiLogic", "addTagWhenAddToFav,try to add tag ,but iteminfo is null, return", null);
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Fav.FavApiLogic", "addTagWhenAddToFav ,go on", null);
        if (context == null) {
            context = com.tencent.mm.sdk.platformtools.a3.f181960a;
        }
        Intent intent = new Intent();
        intent.putExtra("key_fav_scene", 5);
        intent.putExtra("key_fav_item_id", d2VarV.field_localId);
        C0(context, ".ui.FavTagEditUI", intent, null);
    }

    public static void a0(zk0 zk0Var, d2 d2Var, int i16) {
        if (i16 == 1 && (zk0Var.f416118x0 <= 0 || x8.K0(zk0Var.f416093m) || x8.K0(zk0Var.f416085h))) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.Fav.FavApiLogic", "insertCdnThumbInfo, type recv, cdndataurl must not be null!", null);
            return;
        }
        if (i16 == 0 && x8.K0(U(zk0Var))) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.Fav.FavApiLogic", "insertCdnThumbInfo, type send, path must not be null!", null);
            return;
        }
        String strT = T(zk0Var.T);
        if (((com.tencent.mm.plugin.fav.o) ((g4) bv4.n0.c(g4.class))).Ma().B8(strT) != null) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.Fav.FavApiLogic", "cdn info exist, id[%s], return", strT);
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Fav.FavApiLogic", "insert cdn thumb info, fav local id[%d] fav id[%d] dataId:[%s]", Long.valueOf(d2Var.field_localId), Integer.valueOf(d2Var.field_id), zk0Var.T);
        s1 s1Var = new s1();
        s1Var.field_cdnKey = zk0Var.f416093m;
        s1Var.field_cdnUrl = zk0Var.f416085h;
        s1Var.field_dataId = strT;
        s1Var.field_favLocalId = d2Var.field_localId;
        s1Var.field_totalLen = (int) zk0Var.f416118x0;
        s1Var.field_type = i16;
        s1Var.field_status = 1;
        s1Var.field_path = U(zk0Var);
        s1Var.field_modifyTime = kc.c();
        s1Var.field_attrFlag |= 1;
        ((com.tencent.mm.plugin.fav.o) ((g4) bv4.n0.c(g4.class))).Ma().insert(s1Var);
        if (i16 == 1) {
            G0(s1Var);
        } else {
            J0(s1Var);
        }
    }

    public static String b(String str, String str2) {
        if (x8.K0(str)) {
            return str2;
        }
        if (x8.K0(str2)) {
            return str;
        }
        return str + "\u200b" + str2;
    }

    public static boolean b0(d2 d2Var) {
        if (d2Var == null) {
            return false;
        }
        Iterator it = d2Var.field_favProto.f410838f.iterator();
        while (it.hasNext()) {
            zk0 zk0Var = (zk0) it.next();
            int i16 = zk0Var.I;
            if (i16 == 8 || i16 == 4 || i16 == 2 || i16 == 3) {
                if (x8.K0(zk0Var.f416107s) || x8.K0(zk0Var.f416111u)) {
                    return false;
                }
            }
        }
        return true;
    }

    public static long c(d2 d2Var) {
        int[] iArr = a.f387279a;
        int i16 = 0;
        while (true) {
            long j16 = 0;
            if (i16 >= 7) {
                return 0L;
            }
            if (iArr[i16] == d2Var.field_type) {
                tl0 tl0Var = d2Var.field_favProto;
                if (tl0Var != null) {
                    Iterator it = tl0Var.f410838f.iterator();
                    while (it.hasNext()) {
                        j16 += ((zk0) it.next()).R;
                    }
                }
                d2Var.field_datatotalsize = j16;
                return j16;
            }
            i16++;
        }
    }

    public static boolean c0(int i16) {
        return i16 == 17 || i16 == 35;
    }

    public static boolean d(d2 d2Var) {
        return ((com.tencent.mm.plugin.fav.o) ((g4) bv4.n0.c(g4.class))).Ta().v(d2Var.field_localId) != null;
    }

    public static boolean d0(zk0 zk0Var) {
        z7 z7VarA = z7.a(x(zk0Var));
        String str = z7VarA.f199965f;
        if (str != null) {
            String strK = e8.k(str, false, false);
            if (!str.equals(strK)) {
                z7VarA = new z7(z7VarA.f199963d, z7VarA.f199964e, strK, z7VarA.f199966g, z7VarA.f199967h);
            }
        }
        com.tencent.mm.vfs.z2 z2VarO = com.tencent.mm.vfs.a3.f199467a.o(z7VarA, null);
        if (z2VarO.a()) {
            return z2VarO.f199952a.B(z2VarO.f199953b);
        }
        return false;
    }

    public static void e(d2 d2Var) {
        if (d2Var == null) {
            return;
        }
        ll0 ll0Var = d2Var.field_favProto.G;
        if ((ll0Var == null || x8.K0(ll0Var.f404200e)) && d2Var.field_type == 18) {
            if (d2Var.field_favProto.f410836d.f395703d == 6) {
                x0(d2Var, false);
            } else {
                x0(d2Var, true);
            }
            ((com.tencent.mm.plugin.fav.o) ((g4) bv4.n0.c(g4.class))).Ta().update(d2Var, gl.d4.COL_LOCALID);
        }
    }

    public static boolean e0() {
        if (((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.d0.clicfg_finder_entry, 0) != 1) {
            if (((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.d0.clicfg_finder_no_support_share_switch, 0) == 1) {
                return true;
            }
        }
        return false;
    }

    public static synchronized void f(d2 d2Var) {
        if (d2Var != null) {
            if (d2Var.field_type == 18) {
                HashMap map = f387407b;
                if (map.containsKey(Long.valueOf(d2Var.field_localId))) {
                    if (map.get(Long.valueOf(d2Var.field_localId)) != null && ((ArrayList) map.get(Long.valueOf(d2Var.field_localId))).size() != 0) {
                        String strR = R(d2Var.field_localId);
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Fav.FavApiLogic", "checkUpdateSnsNotePostXml, resend favlocal id:%d,xml:%s", Long.valueOf(d2Var.field_localId), strR);
                        ResendSnsByUpdateXmlEvent resendSnsByUpdateXmlEvent = new ResendSnsByUpdateXmlEvent();
                        resendSnsByUpdateXmlEvent.f52052g.f214397a = (ArrayList) map.get(Long.valueOf(d2Var.field_localId));
                        resendSnsByUpdateXmlEvent.f52052g.f214398b = strR;
                        resendSnsByUpdateXmlEvent.e();
                        map.remove(Long.valueOf(d2Var.field_localId));
                    }
                }
            }
        }
    }

    public static boolean f0(zk0 zk0Var) {
        String str = zk0Var.T;
        boolean z16 = x8.f182599a;
        if (str == null) {
            str = "";
        }
        kb0 kb0VarW = W(zk0Var, "", Boolean.TRUE);
        return str.equals(((f74.a) ((o6) bv4.n0.c(o6.class))).sa(6, null, kb0VarW.d().getListenId(), null, null));
    }

    public static void g(s1 s1Var, d2 d2Var) {
        Iterator it = d2Var.field_favProto.f410838f.iterator();
        int i16 = 0;
        while (it.hasNext()) {
            zk0 zk0Var = (zk0) it.next();
            int i17 = zk0Var.I;
            if (i17 != 1 && i17 != 6 && x8.K0(zk0Var.f416107s)) {
                i16++;
            }
        }
        if (i16 == 0) {
            if (d2Var.field_id > 0) {
                ((com.tencent.mm.plugin.fav.o) ((g4) bv4.n0.c(g4.class))).Ta().F2(17, s1Var.field_favLocalId);
                ((com.tencent.mm.plugin.fav.o) ((g4) bv4.n0.c(g4.class))).Jb().c();
            } else {
                ((com.tencent.mm.plugin.fav.o) ((g4) bv4.n0.c(g4.class))).Ta().F2(9, s1Var.field_favLocalId);
                ((g02.x0) ((com.tencent.mm.plugin.fav.o) ((g4) bv4.n0.c(g4.class))).Mb()).c();
            }
        }
    }

    public static boolean g0(d2 d2Var) {
        if (d2Var == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.Fav.FavApiLogic", "[isReceiveStatus] item == null, isReceiveStatus = false", null);
            return false;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Fav.FavApiLogic", "[isReceiveStatus] item.field_itemStatus = " + d2Var.field_itemStatus, null);
        int i16 = d2Var.field_itemStatus;
        return i16 == 8 || i16 == 10 || i16 == 7;
    }

    public static String h(String str) {
        if (x8.K0(str)) {
            return null;
        }
        r6 r6Var = new r6(F() + rj.k.g(str.getBytes()));
        if (r6Var.m()) {
            return r6Var.o();
        }
        return null;
    }

    public static void h0(d2 d2Var, int i16) {
        if (d2Var == null) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.Fav.FavApiLogic", "modeTag, item info is null", null);
            return;
        }
        LinkedList linkedList = new LinkedList();
        cd4 cd4Var = new cd4();
        cd4Var.f396337d = 4;
        cd4Var.f396338e = 0;
        linkedList.add(cd4Var);
        LinkedList linkedList2 = new LinkedList();
        fd4 fd4Var = new fd4();
        fd4Var.f398986d = "favitem.taglist";
        boolean z16 = true;
        fd4Var.f398989g = 1;
        StringBuffer stringBuffer = new StringBuffer();
        int size = d2Var.field_tagProto.f402530e.size();
        for (int i17 = 0; i17 < size; i17++) {
            stringBuffer.append("<tag>");
            stringBuffer.append(x8.p((String) d2Var.field_tagProto.f402530e.get(i17)));
            stringBuffer.append("</tag>");
        }
        fd4Var.f398988f = stringBuffer.toString();
        linkedList2.add(fd4Var);
        int i18 = d2Var.field_id;
        if (i18 > 0) {
            rg0.j1.d().g(new m4(i18, linkedList, linkedList2, 0));
            f2.e(d2Var.field_id, size, i16);
            return;
        }
        g02.o0 o0VarIa = ((com.tencent.mm.plugin.fav.o) ((g4) bv4.n0.c(g4.class))).Ia();
        long j16 = d2Var.field_localId;
        o0VarIa.getClass();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Fav.FavEditService", "addTag %d", Long.valueOf(j16));
        y1 y1VarN0 = ((com.tencent.mm.plugin.fav.o) ((g4) bv4.n0.c(g4.class))).Sa().n0(j16, 0);
        if (y1VarN0 == null) {
            y1VarN0 = new y1();
        } else {
            z16 = false;
        }
        y1VarN0.field_localId = j16;
        dl0 dl0Var = new dl0();
        dl0Var.f397414d = linkedList;
        dl0Var.f397415e = linkedList2;
        y1VarN0.field_modItem = dl0Var;
        boolean z17 = x8.f182599a;
        y1VarN0.field_time = System.currentTimeMillis();
        y1VarN0.field_type = 0;
        y1VarN0.field_scene = i16;
        if (z16) {
            ((com.tencent.mm.plugin.fav.o) ((g4) bv4.n0.c(g4.class))).Sa().A9(y1VarN0);
        } else {
            ((com.tencent.mm.plugin.fav.o) ((g4) bv4.n0.c(g4.class))).Sa().N3(y1VarN0, gl.d4.COL_LOCALID);
        }
        rg0.j1.e().j(new g02.l0(o0VarIa));
    }

    public static void i(FavoriteOperationEvent favoriteOperationEvent) throws NoSuchAlgorithmException {
        LinkedList linkedList;
        tl0 tl0Var;
        ba baVar = favoriteOperationEvent.f51591g;
        int i16 = baVar.f212402m;
        String strU = "";
        ba baVar2 = favoriteOperationEvent.f51591g;
        ca caVar = favoriteOperationEvent.f51592h;
        if (i16 == 1) {
            caVar.f212474c = R(baVar.f212394e);
            d2 d2VarV = ((com.tencent.mm.plugin.fav.o) ((g4) bv4.n0.c(g4.class))).Ta().v(baVar2.f212394e);
            if (d2VarV != null && (tl0Var = d2VarV.field_favProto) != null && (d2VarV.field_type != 18 || tl0Var.f410838f.size() > 1)) {
                Iterator it = d2VarV.field_favProto.f410838f.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    zk0 zk0Var = (zk0) it.next();
                    if (zk0Var.I == 2) {
                        String strU2 = U(zk0Var);
                        if (w6.k(strU2)) {
                            strU = strU2;
                        } else {
                            String strX = x(zk0Var);
                            if (w6.k(strX)) {
                                com.tencent.mm.sdk.platformtools.x.u(strX, 150, 150, Bitmap.CompressFormat.JPEG, 90, strU2, true);
                                strU = U(zk0Var);
                            } else if (zk0Var.f416087i) {
                                r0(d2VarV, zk0Var, true);
                                strU = strU2;
                            } else if (zk0Var.f416109t) {
                                p0(d2VarV, zk0Var, true);
                                strU = strX;
                            }
                        }
                    }
                }
            }
            caVar.f212475d = strU;
            return;
        }
        if (i16 == 2) {
            d2 d2Var = new d2();
            d2Var.field_type = 2;
            zk0 zk0Var2 = new zk0();
            zk0Var2.h0(r1.d(zk0Var2.toString(), 2));
            String strX2 = x(zk0Var2);
            zk0Var2.V = strX2;
            zk0Var2.k0(2);
            d2Var.field_favProto.f410838f.add(zk0Var2);
            caVar.f212474c = d2.O0(d2Var);
            caVar.f212475d = strX2;
            return;
        }
        if (i16 == 3) {
            d2 d2VarV2 = ((com.tencent.mm.plugin.fav.o) ((g4) bv4.n0.c(g4.class))).Ta().v(baVar2.f212394e);
            if (d2VarV2 != null) {
                caVar.f212474c = nt0.w1.s() + ";" + d2VarV2.field_fromUser + ";" + d2VarV2.field_updateTime;
                return;
            }
            return;
        }
        if (i16 == 4) {
            d2 d2VarJ0 = j0(baVar.f212392c);
            if (d2VarJ0 == null) {
                return;
            }
            tl0 tl0Var2 = d2VarJ0.field_favProto;
            if (tl0Var2 != null && (linkedList = tl0Var2.f410838f) != null) {
                Iterator it5 = linkedList.iterator();
                while (it5.hasNext()) {
                    zk0 zk0Var3 = (zk0) it5.next();
                    if (zk0Var3.I == 20) {
                        zk0Var3.B0(true);
                        zk0Var3.A0(true);
                        zk0Var3.V = "";
                        zk0Var3.e0("");
                        zk0Var3.d0("");
                        zk0Var3.g0("");
                        zk0Var3.f0("");
                    }
                }
            }
            baVar2.f212393d = d2VarJ0.field_favProto;
            return;
        }
        if (i16 != 5) {
            if (i16 != 6) {
                d2 d2Var2 = new d2();
                d2Var2.field_type = 18;
                d2Var2.field_favProto = baVar2.f212393d;
                caVar.f212474c = d2.O0(d2Var2);
                return;
            }
            d2 d2VarV3 = ((com.tencent.mm.plugin.fav.o) ((g4) bv4.n0.c(g4.class))).Ta().v(baVar2.f212394e);
            if (d2VarV3 == null) {
                caVar.f212472a = 0;
                return;
            } else {
                caVar.f212472a = d2VarV3.field_id <= 0 ? 0 : 1;
                return;
            }
        }
        if (x8.K0(baVar.f212392c)) {
            caVar.f212472a = -1;
            return;
        }
        d2 d2VarJ02 = j0(baVar2.f212392c);
        if (d2VarJ02 == null || d2VarJ02.field_localId <= 0) {
            caVar.f212472a = -1;
            return;
        }
        boolean zB0 = b0(d2VarJ02);
        String str = baVar2.f212401l;
        HashMap map = f387407b;
        if (zB0) {
            caVar.f212472a = 1;
            ArrayList arrayList = (ArrayList) map.get(Long.valueOf(d2VarJ02.field_localId));
            if (arrayList != null) {
                if (arrayList.contains(str)) {
                    arrayList.remove(str);
                }
                if (arrayList.size() == 0) {
                    map.remove(Long.valueOf(d2VarJ02.field_localId));
                    return;
                }
                return;
            }
            return;
        }
        if (x8.K0(str)) {
            caVar.f212472a = -1;
            return;
        }
        long j16 = d2VarJ02.field_localId;
        ArrayList arrayList2 = (ArrayList) map.get(Long.valueOf(j16));
        if (arrayList2 == null) {
            arrayList2 = new ArrayList();
        }
        arrayList2.add(str);
        map.put(Long.valueOf(j16), arrayList2);
        d2 d2VarV4 = ((com.tencent.mm.plugin.fav.o) ((g4) bv4.n0.c(g4.class))).Ta().v(j16);
        if (d2VarV4 == null || d2VarV4.field_localId <= 0) {
            caVar.f212472a = -1;
        } else if (!b0(d2VarV4) && d2VarV4.field_itemStatus != 10) {
            caVar.f212472a = -1;
        } else {
            caVar.f212472a = -1;
            rg0.j1.e().k(new l1(d2VarV4), 500L);
        }
    }

    public static void i0(Context context, String str, String str2, String str3, Intent intent) {
        d2 d2VarJ0 = j0(str);
        if (d2VarJ0 == null) {
            return;
        }
        NotifyWNNoteOperationEvent notifyWNNoteOperationEvent = new NotifyWNNoteOperationEvent();
        zl zlVar = notifyWNNoteOperationEvent.f51900g;
        zlVar.f214749a = 2;
        zlVar.field_localId = -1L;
        zlVar.f214752d = context;
        zlVar.f214759k = 4;
        zlVar.f214760l = true;
        Bundle bundle = new Bundle();
        bundle.putString("noteauthor", d2VarJ0.field_favProto.G.f404199d);
        bundle.putString("noteeditor", d2VarJ0.field_favProto.G.f404200e);
        bundle.putLong("edittime", d2VarJ0.field_favProto.A);
        bundle.putString("notexml", d2.O0(d2VarJ0));
        bundle.putString("snslocalid", str2);
        bundle.putString("snsthumbpath", str3);
        bundle.putString("snsnotelinkxml", str);
        if (intent != null) {
            bundle.putString("serverMsgID", intent.getStringExtra("serverMsgID"));
            bundle.putString("geta8key_username", intent.getStringExtra("geta8key_username"));
        }
        zl zlVar2 = notifyWNNoteOperationEvent.f51900g;
        zlVar2.f214756h = bundle;
        zlVar2.field_favProto = d2VarJ0.field_favProto;
        notifyWNNoteOperationEvent.e();
    }

    public static void j(gl.j3 j3Var) throws NoSuchAlgorithmException {
        Set set = p4.f387424b;
        LinkedList linkedList = j3Var.field_favProto.f410838f;
        for (int i16 = 0; i16 < linkedList.size(); i16++) {
            String strU = U((zk0) linkedList.get(i16));
            if (set == null || !((HashSet) set).contains(strU)) {
                w6.h(strU);
            }
            String strX = x((zk0) linkedList.get(i16));
            if (set == null || !((HashSet) set).contains(strX)) {
                w6.h(strX);
            }
            zk0 zk0Var = (zk0) linkedList.get(i16);
            al0 al0Var = zk0Var.A1;
            if (al0Var != null && al0Var.f394877x != null) {
                hb0.v0 v0Var = (hb0.v0) bv4.n0.c(hb0.v0.class);
                String str = zk0Var.T;
                ((gb0.i1) v0Var).getClass();
                aw0.b3.d(str);
            }
        }
    }

    public static d2 j0(String str) {
        LinkedList linkedList;
        n2 n2Var = n2.f387400a;
        d2 d2Var = null;
        if (!n2.f387401b) {
            if (str == null || str.equals("")) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.Fav.FavApiLogic", "parseSnsNoteInfoXml but xml is null", null);
                return null;
            }
            String strReplace = str.replace("cdndataurl", "cdn_dataurl").replace("cdndatakey", "cdn_datakey").replace("cdnthumburl", "cdn_thumburl").replace("cdnthumbkey", "cdn_thumbkey").replace("datasize", "fullsize").replace("thumbsize", "thumbfullsize").replace("sourcename", "datasrcname").replace("sourcetime", "datasrctime").replace("streamlowbandurl", "stream_lowbandurl").replace("streamdataurl", "stream_dataurl").replace("streamweburl", "stream_weburl");
            if (!strReplace.startsWith("<noteinfo>")) {
                strReplace = "<noteinfo>" + strReplace + "</noteinfo>";
            }
            Map mapC = da.c(strReplace, "noteinfo", null);
            if (mapC == null) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.Fav.FavApiLogic", "parseSnsNoteInfoXml, FavItemInfo maps null", null);
                return null;
            }
            d2 d2Var2 = new d2();
            try {
                d2Var2.field_favProto = new tl0();
                d2Var2.field_type = 18;
                d2Var2.field_favProto.f(x8.U((String) mapC.get(".noteinfo.edittime"), 0L));
                ll0 ll0Var = new ll0();
                ll0Var.f404200e = (String) mapC.get(".noteinfo.noteeditor");
                ll0Var.f404199d = (String) mapC.get(".noteinfo.noteauthor");
                d2Var2.field_favProto.k(ll0Var);
                d2Var2.field_localId = x8.U((String) mapC.get(".noteinfo.favlocalid"), System.currentTimeMillis());
                xz1.c.b(strReplace, d2Var2.field_favProto);
                return d2Var2;
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.Fav.FavApiLogic", e16, "", new Object[0]);
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.Fav.FavApiLogic", "parseSnsNoteInfoXml , FavItemInfo exception:+%s", e16.toString());
                return null;
            }
        }
        if (str == null || str.isEmpty()) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.Fav.FavApiLogic", "parseSnsNoteInfoXml but xml is null", null);
        } else {
            String strR = wk5.i0.r(wk5.i0.r(wk5.i0.r(wk5.i0.r(wk5.i0.r(wk5.i0.r(wk5.i0.r(wk5.i0.r(wk5.i0.r(wk5.i0.r(wk5.i0.r(wk5.i0.r(str, "cdndataurl", "cdn_dataurl", false), "cdndatakey", "cdn_datakey", false), "cdnthumburl", "cdn_thumburl", false), "cdnthumbkey", "cdn_thumbkey", false), "datasize", "fullsize", false), "thumbsize", "thumbfullsize", false), "sourcename", "datasrcname", false), "sourcetime", "datasrctime", false), "streamlowbandurl", "stream_lowbandurl", false), "streamdataurl", "stream_dataurl", false), "streamweburl", "stream_weburl", false), "sourceheadurl", "datasrcheadurl", false);
            yz1.z zVar = new yz1.z();
            zVar.fromXml(strR);
            d2Var = new d2();
            d2Var.c1();
            tl0 tl0Var = d2Var.field_favProto;
            if (zVar.k().size() != 0 && (linkedList = tl0Var.f410838f) != null) {
                linkedList.clear();
                Iterator it = zVar.k().iterator();
                while (it.hasNext()) {
                    yz1.d dVar = (yz1.d) it.next();
                    LinkedList linkedList2 = tl0Var.f410838f;
                    kotlin.jvm.internal.o.d(dVar);
                    linkedList2.add(yz1.e.a(dVar));
                }
            }
            ll0 ll0Var2 = new ll0();
            String strR2 = zVar.r();
            if (strR2 == null) {
                strR2 = "";
            }
            ll0Var2.f404200e = strR2;
            String strP = zVar.p();
            if (strP == null) {
                strP = "";
            }
            ll0Var2.f404199d = strP;
            d2Var.field_favProto.k(ll0Var2);
            d2Var.field_favProto.f(zVar.m());
            d2Var.field_type = 18;
            d2Var.field_localId = x8.U(zVar.o(), System.currentTimeMillis());
        }
        return d2Var;
    }

    public static boolean k(long j16, Runnable runnable, int i16) {
        return m(((com.tencent.mm.plugin.fav.o) ((g4) bv4.n0.c(g4.class))).Ta().v(j16), true, runnable, i16);
    }

    public static void k0(Context context, zk0 zk0Var, String str, Boolean bool, boolean z16, vc0 vc0Var, String str2, Boolean bool2, String str3, String str4) {
        jx jxVar;
        kb0 kb0VarW = W(zk0Var, str, bool);
        boolean zBooleanValue = bool.booleanValue();
        int i16 = vc0Var.f245476d;
        x74.e eVar = new x74.e();
        eVar.f421297c = i16;
        eVar.f421298d = zBooleanValue;
        eVar.f421305k = str2 == null ? "" : str2;
        boolean zBooleanValue2 = bool2.booleanValue();
        x74.f fVar = eVar.f421313s;
        if (zBooleanValue2) {
            fVar.f421321d.put("chat", eVar.f421305k);
        } else {
            fVar.f421321d.put("favid", eVar.f421305k);
        }
        if (!x8.K0(str3)) {
            fVar.f421321d.put("msgid", str3);
        }
        if (!x8.K0(str4)) {
            fVar.f421321d.put("sourceuser", str4);
        }
        if (bool2.booleanValue() || !D()) {
            jxVar = null;
        } else if (x74.l.g(kb0VarW.d().f240146e)) {
            ((pa0.m4) ((k9) bv4.n0.c(k9.class))).getClass();
            jxVar = new jx();
            jxVar.j("1025");
            jxVar.m(16);
            jxVar.k(1);
        } else {
            ((pa0.m4) ((k9) bv4.n0.c(k9.class))).getClass();
            jxVar = new jx();
            jxVar.j("1024");
            jxVar.m(0);
            jxVar.k(1);
        }
        ((f74.a) ((o6) bv4.n0.c(o6.class))).ya(context, z16, kb0VarW, eVar, jxVar, null, vc0Var, null, Boolean.FALSE, null, null);
        ((b6) ((g9) bv4.n0.c(g9.class))).ma(kb0VarW, vc0Var);
    }

    public static boolean l(gl.j3 j3Var, Runnable runnable, int i16) {
        return m(j3Var, true, runnable, i16);
    }

    public static boolean l0(vc0 vc0Var, zk0 zk0Var, String str) {
        if (zk0Var == null) {
            return false;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Fav.FavApiLogic", "playLocalFileWithTing title: %s, fileExt: %s, filePath: %s", zk0Var.f416077d, zk0Var.K, str);
        String strI = w6.i(str, false);
        if (!w6.k(strI)) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.Fav.FavApiLogic", "playLocalFileWithTing filePath not exist: %s", strI);
            return false;
        }
        if (!((pa0.f2) ((j8) bv4.n0.c(j8.class))).da(zk0Var.K)) {
            return false;
        }
        vz vzVarAa = ((pa0.f2) ((j8) bv4.n0.c(j8.class))).aa(str, zk0Var.K, zk0Var.f416077d, null);
        x74.e eVar = new x74.e();
        eVar.f421297c = vc0Var.f245476d;
        eVar.f421298d = false;
        return ((pa0.f2) ((j8) bv4.n0.c(j8.class))).sa(vzVarAa, eVar);
    }

    public static boolean m(gl.j3 j3Var, boolean z16, Runnable runnable, int i16) throws NoSuchAlgorithmException {
        if (j3Var == null) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.Fav.FavApiLogic", "delete fav item fail, item is null", null);
            com.tencent.mm.sdk.platformtools.x3.h(runnable);
            return false;
        }
        boolean z17 = Looper.myLooper() == rg0.j1.e().a();
        boolean z18 = x8.f182599a;
        String strB = com.tencent.mm.sdk.platformtools.c4.b(true);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Fav.FavApiLogic", "deleteFavItem execute favid:%d, localId:%d, needBatchDel:%B, isInWorkerThread:%s" + strB, Integer.valueOf(j3Var.field_id), Long.valueOf(j3Var.field_localId), Boolean.valueOf(z16), Boolean.valueOf(z17));
        if (z17) {
            n(j3Var, z16, strB, i16);
            com.tencent.mm.sdk.platformtools.x3.h(runnable);
            p(j3Var);
        } else {
            rg0.j1.e().j(new m1(j3Var, z16, strB, i16, runnable));
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x000a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void m0(wq4.zk0 r4, java.lang.String r5, java.lang.Boolean r6, int r7, java.lang.String r8, java.lang.Boolean r9, java.lang.String r10, java.lang.String r11) {
        /*
            java.lang.String r0 = ""
            if (r4 == 0) goto La
            java.lang.String r1 = r4.T
            boolean r2 = com.tencent.mm.sdk.platformtools.x8.f182599a
            if (r1 != 0) goto Lb
        La:
            r1 = r0
        Lb:
            java.lang.Class<vj.i9> r2 = vj.i9.class
            bv4.m r3 = bv4.n0.c(r2)
            vj.i9 r3 = (vj.i9) r3
            f74.k8 r3 = (f74.k8) r3
            boolean r3 = r3.Ta(r1)
            if (r3 == 0) goto L27
            bv4.m r4 = bv4.n0.c(r2)
            vj.i9 r4 = (vj.i9) r4
            f74.k8 r4 = (f74.k8) r4
            r4.Mb()
            goto L92
        L27:
            bv4.m r2 = bv4.n0.c(r2)
            vj.i9 r2 = (vj.i9) r2
            f74.k8 r2 = (f74.k8) r2
            boolean r1 = r2.hb(r1)
            if (r1 != 0) goto L92
            gf5.kb0 r4 = W(r4, r5, r6)
            boolean r5 = r6.booleanValue()
            x74.e r6 = new x74.e
            r6.<init>()
            r6.f421297c = r7
            r6.f421298d = r5
            if (r8 != 0) goto L49
            r8 = r0
        L49:
            r6.f421305k = r8
            boolean r5 = r9.booleanValue()
            x74.f r7 = r6.f421313s
            if (r5 == 0) goto L5d
            java.util.Map r5 = r7.f421321d
            java.lang.String r8 = r6.f421305k
            java.lang.String r9 = "chat"
            r5.put(r9, r8)
            goto L66
        L5d:
            java.util.Map r5 = r7.f421321d
            java.lang.String r8 = r6.f421305k
            java.lang.String r9 = "favid"
            r5.put(r9, r8)
        L66:
            boolean r5 = com.tencent.mm.sdk.platformtools.x8.K0(r10)
            if (r5 != 0) goto L73
            java.util.Map r5 = r7.f421321d
            java.lang.String r8 = "msgid"
            r5.put(r8, r10)
        L73:
            boolean r5 = com.tencent.mm.sdk.platformtools.x8.K0(r11)
            if (r5 != 0) goto L81
            java.util.Map r5 = r7.f421321d
            java.lang.String r7 = "sourceuser"
            r5.put(r7, r11)
        L81:
            java.lang.Class<vj.o6> r5 = vj.o6.class
            bv4.m r5 = bv4.n0.c(r5)
            vj.o6 r5 = (vj.o6) r5
            java.lang.String r7 = r4.b()
            f74.a r5 = (f74.a) r5
            r5.Ba(r7, r4, r6)
        L92:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vz1.o1.m0(wq4.zk0, java.lang.String, java.lang.Boolean, int, java.lang.String, java.lang.Boolean, java.lang.String, java.lang.String):void");
    }

    public static void n(gl.j3 j3Var, boolean z16, String str, int i16) throws NoSuchAlgorithmException {
        j(j3Var);
        ((com.tencent.mm.plugin.fav.o) ((g4) bv4.n0.c(g4.class))).cb().H1(j3Var.field_localId);
        ((com.tencent.mm.plugin.fav.o) ((g4) bv4.n0.c(g4.class))).Ta().c1(j3Var);
        ((com.tencent.mm.plugin.fav.o) ((g4) bv4.n0.c(g4.class))).Ma().H8(j3Var.field_localId);
        d2 d2Var = (d2) j3Var;
        ((com.tencent.mm.plugin.fav.o) ((g4) bv4.n0.c(g4.class))).sb().f(d2Var);
        if (z16) {
            Set setN = N();
            ((HashSet) setN).add(j3Var.field_id + "");
            w0(setN);
            HashMap map = new HashMap();
            map.put(Integer.valueOf(j3Var.field_id), j3Var.field_transferCtx);
            q(map);
        }
        ((com.tencent.mm.plugin.fav.o) ((g4) bv4.n0.c(g4.class))).Pa().a(d2Var, str, i16, z16 ? 3 : 2);
        if (j3Var.field_type == 18) {
            long j16 = j3Var.field_localId;
            if (j16 <= 0) {
                return;
            }
            DeleteFavItemEvent deleteFavItemEvent = new DeleteFavItemEvent();
            deleteFavItemEvent.f51430g.f214442a = j16;
            deleteFavItemEvent.e();
        }
    }

    public static void n0(zk0 zk0Var, String str, Boolean bool, int i16, String str2, int i17) {
        jx jxVar;
        if (i17 == f387411f) {
            return;
        }
        kb0 kb0VarW = W(zk0Var, str, bool);
        if (i17 == f387410e) {
            ((pa0.m4) ((k9) bv4.n0.c(k9.class))).getClass();
            jxVar = new jx();
            jxVar.j("1025");
            jxVar.m(16);
            jxVar.k(1);
        } else {
            ((pa0.m4) ((k9) bv4.n0.c(k9.class))).getClass();
            jxVar = new jx();
            jxVar.j("1024");
            jxVar.m(0);
            jxVar.k(1);
        }
        boolean zBooleanValue = bool.booleanValue();
        x74.e eVar = new x74.e();
        eVar.f421297c = i16;
        eVar.f421298d = zBooleanValue;
        if (str2 == null) {
            str2 = "";
        }
        eVar.f421305k = str2;
        eVar.f421313s.f421321d.put("favid", str2);
        ((f74.a) ((o6) bv4.n0.c(o6.class))).Ca(kb0VarW, null, jxVar, null, eVar);
    }

    public static boolean o(List list, int i16) throws NoSuchAlgorithmException {
        if (list == null || list.isEmpty()) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.Fav.FavApiLogic", "delete fav item fail, item is null", null);
            return false;
        }
        boolean z16 = x8.f182599a;
        String strB = com.tencent.mm.sdk.platformtools.c4.b(true);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Fav.FavApiLogic", "deleteFavItems execute items:%s" + strB, Integer.valueOf(list.size()));
        Set setN = N();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            d2 d2Var = (d2) it.next();
            j(d2Var);
            ((com.tencent.mm.plugin.fav.o) ((g4) bv4.n0.c(g4.class))).cb().H1(d2Var.field_localId);
            ((com.tencent.mm.plugin.fav.o) ((g4) bv4.n0.c(g4.class))).Ta().c1(d2Var);
            ((com.tencent.mm.plugin.fav.o) ((g4) bv4.n0.c(g4.class))).Ma().H8(d2Var.field_localId);
            ((com.tencent.mm.plugin.fav.o) ((g4) bv4.n0.c(g4.class))).sb().f(d2Var);
            ((HashSet) setN).add(d2Var.field_id + "");
        }
        w0(setN);
        q(new HashMap());
        ((com.tencent.mm.plugin.fav.o) ((g4) bv4.n0.c(g4.class))).Pa().c(list, strB, i16, 3);
        return true;
    }

    public static boolean o0(d2 d2Var) throws NoSuchAlgorithmException {
        zk0 zk0VarG;
        boolean z16;
        int iA;
        int i16 = 0;
        boolean zUpdate = false;
        if (d2Var == null || (zk0VarG = G(d2Var)) == null) {
            return false;
        }
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        String strX = x(zk0VarG);
        ((n90.e) ((com.tencent.mm.feature.sight.api.o) bv4.n0.c(com.tencent.mm.feature.sight.api.o.class))).getClass();
        com.tencent.mm.plugin.sight.base.b bVarC = com.tencent.mm.plugin.sight.base.e.c(strX, true);
        if (bVarC != null) {
            iA = bVarC.a();
            int i17 = zk0VarG.f416120y;
            if (i17 <= 0 || Math.abs(i17 - iA) >= 2) {
                zk0VarG.r0(iA);
                zUpdate = ((com.tencent.mm.plugin.fav.o) ((g4) bv4.n0.c(g4.class))).Ta().update(d2Var, gl.d4.COL_LOCALID);
            }
            z16 = zUpdate;
            i16 = i17;
        } else {
            z16 = false;
            iA = 0;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Fav.FavApiLogic", "repair video duration[%d TO %d] %b cost time %d", Integer.valueOf(i16), Integer.valueOf(iA), Boolean.valueOf(z16), Long.valueOf(SystemClock.elapsedRealtime() - jElapsedRealtime));
        return z16;
    }

    public static void p(gl.j3 j3Var) {
        if (j3Var != null && 5 == j3Var.field_type) {
            tl0 tl0Var = j3Var.field_favProto;
            lm0 lm0Var = tl0Var.f410842m;
            String str = lm0Var != null ? lm0Var.f404222h : "";
            if (tl0Var.f410836d != null && x8.K0(str)) {
                str = j3Var.field_favProto.f410836d.f395721y;
            }
            FavDeleteEvent favDeleteEvent = new FavDeleteEvent();
            favDeleteEvent.f51583g.f214146a = str;
            favDeleteEvent.e();
        }
    }

    public static void p0(d2 d2Var, zk0 zk0Var, boolean z16) {
        if (d2Var == null || x8.K0(zk0Var.T)) {
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Fav.FavApiLogic", "restart cdndata download, favId %d, favLocalId %d, dataId %s", Integer.valueOf(d2Var.field_id), Long.valueOf(d2Var.field_localId), zk0Var.T);
        s1 s1VarB8 = ((com.tencent.mm.plugin.fav.o) ((g4) bv4.n0.c(g4.class))).Ma().B8(zk0Var.T);
        if (s1VarB8 != null && s1VarB8.field_status == 3) {
            ((com.tencent.mm.plugin.fav.o) ((g4) bv4.n0.c(g4.class))).Ma().delete(s1VarB8, "dataId");
            s1VarB8 = null;
        }
        if (s1VarB8 != null && (x8.K0(s1VarB8.field_cdnUrl) || x8.K0(s1VarB8.field_cdnKey) || x8.K0(s1VarB8.field_dataId) || !s1VarB8.field_cdnUrl.equals(zk0Var.f416107s) || !s1VarB8.field_cdnKey.equals(zk0Var.f416111u) || !s1VarB8.field_dataId.equals(zk0Var.T))) {
            ((com.tencent.mm.plugin.fav.o) ((g4) bv4.n0.c(g4.class))).Ma().delete(s1VarB8, "dataId");
            s1VarB8 = null;
        }
        if (s1VarB8 != null && s1VarB8.field_type == 1) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Fav.FavApiLogic", "klem data not download completed.", null);
            s1VarB8.field_status = 1;
            s1VarB8.field_path = x(zk0Var);
            s1VarB8.field_modifyTime = kc.c();
            ((com.tencent.mm.plugin.fav.o) ((g4) bv4.n0.c(g4.class))).Ma().update(s1VarB8, "dataId");
            ((g02.q) ((com.tencent.mm.plugin.fav.o) ((g4) bv4.n0.c(g4.class))).Ka()).K3();
            return;
        }
        z7 z7VarA = z7.a(x(zk0Var));
        String str = z7VarA.f199965f;
        if (str != null) {
            String strK = e8.k(str, false, false);
            if (!str.equals(strK)) {
                z7VarA = new z7(z7VarA.f199963d, z7VarA.f199964e, strK, z7VarA.f199966g, z7VarA.f199967h);
            }
        }
        if (x8.K0(zk0Var.f416111u) || x8.K0(zk0Var.f416107s)) {
            return;
        }
        com.tencent.mm.vfs.z2 z2VarO = com.tencent.mm.vfs.a3.f199467a.o(z7VarA, null);
        if (z2VarO.a() ? z2VarO.f199952a.B(z2VarO.f199953b) : false) {
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Fav.FavApiLogic", "klem big img not exist, start download.", null);
        long jCurrentTimeMillis = System.currentTimeMillis();
        Z(zk0Var, d2Var, 1, true);
        ((g02.q) ((com.tencent.mm.plugin.fav.o) ((g4) bv4.n0.c(g4.class))).Ka()).K3();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Fav.FavApiLogic", "insert cdn item use %d ms", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
    }

    public static void q(Map map) {
        Set setN = N();
        HashSet hashSet = (HashSet) setN;
        if (hashSet.size() == 0) {
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Fav.FavApiLogic", "doBatchDel idList:%s", setN.toString());
        LinkedList linkedList = new LinkedList();
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            try {
                linkedList.add(Integer.valueOf(x8.O((String) it.next(), 0)));
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.Fav.FavApiLogic", e16, "", new Object[0]);
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.Fav.FavApiLogic", "doBatchDel parseInt error:%s", e16.getMessage());
            }
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Fav.FavApiLogic", "doBatchDel after parse, total size %d", Integer.valueOf(linkedList.size()));
        if (linkedList.size() > 0) {
            rg0.j1.d().g(new j4(linkedList, map));
        }
    }

    public static void q0(zk0 zk0Var, boolean z16, int i16, long j16) {
        int i17;
        if (x8.K0(zk0Var.T)) {
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Fav.FavApiLogic", "restart cdndata download, dataId %s", zk0Var.T);
        s1 s1VarB8 = ((com.tencent.mm.plugin.fav.o) ((g4) bv4.n0.c(g4.class))).Ma().B8(zk0Var.T);
        if (s1VarB8 != null && ((i17 = s1VarB8.field_status) == 3 || i17 == 4)) {
            ((com.tencent.mm.plugin.fav.o) ((g4) bv4.n0.c(g4.class))).Ma().delete(s1VarB8, "dataId");
            s1VarB8 = null;
        }
        if (s1VarB8 != null && s1VarB8.field_type == 1) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Fav.FavApiLogic", "klem data not download completed.", null);
            s1VarB8.field_status = 1;
            s1VarB8.field_modifyTime = kc.c();
            ((com.tencent.mm.plugin.fav.o) ((g4) bv4.n0.c(g4.class))).Ma().update(s1VarB8, "dataId");
            if (z16) {
                ((com.tencent.mm.plugin.fav.o) ((g4) bv4.n0.c(g4.class))).Ka();
            }
            ((g02.q) ((com.tencent.mm.plugin.fav.o) ((g4) bv4.n0.c(g4.class))).Ka()).K3();
            return;
        }
        z7 z7VarA = z7.a(x(zk0Var));
        String str = z7VarA.f199965f;
        if (str != null) {
            String strK = e8.k(str, false, false);
            if (!str.equals(strK)) {
                z7VarA = new z7(z7VarA.f199963d, z7VarA.f199964e, strK, z7VarA.f199966g, z7VarA.f199967h);
            }
        }
        if (x8.K0(zk0Var.f416111u) || x8.K0(zk0Var.f416107s)) {
            return;
        }
        com.tencent.mm.vfs.z2 z2VarO = com.tencent.mm.vfs.a3.f199467a.o(z7VarA, null);
        if (z2VarO.a() ? z2VarO.f199952a.B(z2VarO.f199953b) : false) {
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Fav.FavApiLogic", "klem big img not exist, start download.", null);
        long jCurrentTimeMillis = System.currentTimeMillis();
        d2 d2Var = new d2();
        d2Var.field_localId = j16;
        d2Var.field_id = -1;
        d2Var.field_type = i16;
        Z(zk0Var, d2Var, 1, true);
        if (z16) {
            ((com.tencent.mm.plugin.fav.o) ((g4) bv4.n0.c(g4.class))).Ka();
        }
        ((g02.q) ((com.tencent.mm.plugin.fav.o) ((g4) bv4.n0.c(g4.class))).Ka()).K3();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Fav.FavApiLogic", "insert cdn item use %d ms", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
    }

    public static r6 r(String str) {
        r6 r6Var = new r6(String.format("%s%s/%d/", rg0.j1.u().e(), "favorite", Integer.valueOf(str.hashCode() & 255)));
        if (!r6Var.m() || !r6Var.w()) {
            r6Var.H();
        }
        return r6Var;
    }

    public static void r0(d2 d2Var, zk0 zk0Var, boolean z16) {
        if (x8.K0(zk0Var.T)) {
            return;
        }
        s1 s1VarB8 = ((com.tencent.mm.plugin.fav.o) ((g4) bv4.n0.c(g4.class))).Ma().B8(T(zk0Var.T));
        if (s1VarB8 != null && s1VarB8.field_status == 3) {
            ((com.tencent.mm.plugin.fav.o) ((g4) bv4.n0.c(g4.class))).Ma().delete(s1VarB8, "dataId");
            s1VarB8 = null;
        }
        if (s1VarB8 != null && s1VarB8.field_type == 1) {
            s1VarB8.field_status = 1;
            s1VarB8.field_modifyTime = kc.c();
            ((com.tencent.mm.plugin.fav.o) ((g4) bv4.n0.c(g4.class))).Ma().update(s1VarB8, "dataId");
            if (z16) {
                ((com.tencent.mm.plugin.fav.o) ((g4) bv4.n0.c(g4.class))).Ka();
            }
            ((g02.q) ((com.tencent.mm.plugin.fav.o) ((g4) bv4.n0.c(g4.class))).Ka()).K3();
            return;
        }
        z7 z7VarA = z7.a(U(zk0Var));
        String str = z7VarA.f199965f;
        if (str != null) {
            String strK = e8.k(str, false, false);
            if (!str.equals(strK)) {
                z7VarA = new z7(z7VarA.f199963d, z7VarA.f199964e, strK, z7VarA.f199966g, z7VarA.f199967h);
            }
        }
        if (x8.K0(zk0Var.f416093m) || x8.K0(zk0Var.f416085h)) {
            return;
        }
        com.tencent.mm.vfs.z2 z2VarO = com.tencent.mm.vfs.a3.f199467a.o(z7VarA, null);
        if (z2VarO.a() ? z2VarO.f199952a.B(z2VarO.f199953b) : false) {
            return;
        }
        a0(zk0Var, d2Var, 1);
        if (z16) {
            ((com.tencent.mm.plugin.fav.o) ((g4) bv4.n0.c(g4.class))).Ka();
        }
        ((g02.q) ((com.tencent.mm.plugin.fav.o) ((g4) bv4.n0.c(g4.class))).Ka()).K3();
    }

    public static String s(zk0 zk0Var) {
        al0 al0Var = zk0Var.A1;
        int i16 = zk0Var.I;
        if (i16 == 1) {
            return b("", zk0Var.f416081f);
        }
        if (i16 == 8) {
            return b("", al0Var.f394866m);
        }
        if (i16 == 33) {
            String strB = b("", al0Var.f394866m);
            a96 a96Var = al0Var.G;
            if (a96Var == null) {
                return strB;
            }
            String strN = x74.d.n(com.tencent.mm.sdk.platformtools.a3.f181960a, a96Var);
            return !x8.K0(strN) ? b(strB, strN) : strB;
        }
        if (i16 == 4) {
            em0 em0Var = al0Var.f394864h;
            return em0Var != null ? b("", em0Var.f398288d) : "";
        }
        if (i16 == 5) {
            lm0 lm0Var = al0Var.f394862f;
            return lm0Var != null ? b("", lm0Var.f404218d) : "";
        }
        if (i16 == 6) {
            String strB2 = b("", al0Var.f394865i);
            il0 il0Var = al0Var.f394861e;
            return il0Var != null ? b(b(strB2, il0Var.f401695o), al0Var.f394861e.f401693m) : strB2;
        }
        if (i16 != 10 && i16 != 11) {
            return b(b("", al0Var.f394866m), al0Var.f394867n);
        }
        sl0 sl0Var = al0Var.f394863g;
        return sl0Var != null ? b(b("", sl0Var.f409983d), al0Var.f394863g.f409985f) : "";
    }

    public static void s0(zk0 zk0Var, boolean z16, int i16, long j16) {
        int i17;
        if (x8.K0(zk0Var.T) || x8.K0(zk0Var.f416093m) || x8.K0(zk0Var.f416085h)) {
            return;
        }
        s1 s1VarB8 = ((com.tencent.mm.plugin.fav.o) ((g4) bv4.n0.c(g4.class))).Ma().B8(T(zk0Var.T));
        if (s1VarB8 != null && ((i17 = s1VarB8.field_status) == 3 || i17 == 4)) {
            ((com.tencent.mm.plugin.fav.o) ((g4) bv4.n0.c(g4.class))).Ma().delete(s1VarB8, "dataId");
            s1VarB8 = null;
        }
        if (s1VarB8 != null && s1VarB8.field_type == 1) {
            s1VarB8.field_status = 1;
            s1VarB8.field_modifyTime = kc.c();
            ((com.tencent.mm.plugin.fav.o) ((g4) bv4.n0.c(g4.class))).Ma().update(s1VarB8, "dataId");
            if (z16) {
                ((com.tencent.mm.plugin.fav.o) ((g4) bv4.n0.c(g4.class))).Ka();
            }
            ((g02.q) ((com.tencent.mm.plugin.fav.o) ((g4) bv4.n0.c(g4.class))).Ka()).K3();
            return;
        }
        z7 z7VarA = z7.a(U(zk0Var));
        String str = z7VarA.f199965f;
        if (str != null) {
            String strK = e8.k(str, false, false);
            if (!str.equals(strK)) {
                z7VarA = new z7(z7VarA.f199963d, z7VarA.f199964e, strK, z7VarA.f199966g, z7VarA.f199967h);
            }
        }
        if (x8.K0(zk0Var.f416093m) || x8.K0(zk0Var.f416085h)) {
            return;
        }
        com.tencent.mm.vfs.z2 z2VarO = com.tencent.mm.vfs.a3.f199467a.o(z7VarA, null);
        if (z2VarO.a() ? z2VarO.f199952a.B(z2VarO.f199953b) : false) {
            return;
        }
        d2 d2Var = new d2();
        d2Var.field_localId = j16;
        d2Var.field_id = -1;
        d2Var.field_type = i16;
        a0(zk0Var, d2Var, 1);
        if (z16) {
            ((com.tencent.mm.plugin.fav.o) ((g4) bv4.n0.c(g4.class))).Ka();
        }
        ((g02.q) ((com.tencent.mm.plugin.fav.o) ((g4) bv4.n0.c(g4.class))).Ka()).K3();
    }

    /* JADX WARN: Removed duplicated region for block: B:103:0x0076 A[Catch: Exception -> 0x00db, TryCatch #0 {Exception -> 0x00db, blocks: (B:77:0x0024, B:81:0x002f, B:83:0x0035, B:85:0x003f, B:87:0x0047, B:90:0x004e, B:92:0x0054, B:94:0x005a, B:95:0x005e, B:97:0x0064, B:103:0x0076, B:107:0x00c2, B:110:0x00cd, B:111:0x00d4, B:88:0x004a), top: B:116:0x0024 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.util.ArrayList t(java.util.List r11, java.util.ArrayList r12, int r13, int r14) {
        /*
            Method dump skipped, instructions count: 250
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: vz1.o1.t(java.util.List, java.util.ArrayList, int, int):java.util.ArrayList");
    }

    public static void t0(d2 d2Var, boolean z16) {
        if (d2Var == null) {
            return;
        }
        int i16 = d2Var.field_itemStatus;
        if (i16 != 8 && i16 != 10) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.Fav.FavApiLogic", "status not download failed or done!", null);
            return;
        }
        d2Var.field_itemStatus = 7;
        LinkedList<zk0> linkedList = d2Var.field_favProto.f410838f;
        if (linkedList.size() == 0) {
            return;
        }
        for (zk0 zk0Var : linkedList) {
            p0(d2Var, zk0Var, z16);
            r0(d2Var, zk0Var, z16);
        }
    }

    public static List u() {
        List listV3 = ((com.tencent.mm.plugin.fav.o) ((g4) bv4.n0.c(g4.class))).cb().V3(new ArrayList(1), new ArrayList(1), new ArrayList(1));
        return listV3 == null ? new ArrayList() : listV3;
    }

    public static void u0(d2 d2Var, boolean z16) throws NoSuchAlgorithmException {
        LinkedList linkedList;
        LinkedList linkedList2;
        if (!d2Var.S0()) {
            com.tencent.mm.sdk.platformtools.m2.f("MicroMsg.Fav.FavApiLogic", "restartItemUpload status not upload failed!", null);
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Fav.FavApiLogic", "restartItemUpload, force:%b, itemStatus:%d, item_xml:%s", Boolean.valueOf(z16), Integer.valueOf(d2Var.field_itemStatus), !x8.K0(d2.O0(d2Var)) ? d2.O0(d2Var) : "");
        int i16 = d2Var.field_itemStatus;
        if (i16 == 3) {
            d2Var.field_itemStatus = 1;
            ((com.tencent.mm.plugin.fav.o) ((g4) bv4.n0.c(g4.class))).Ta().update(d2Var, gl.d4.COL_LOCALID);
            ((g02.g0) ((com.tencent.mm.plugin.fav.o) ((g4) bv4.n0.c(g4.class))).Fa()).I3();
            return;
        }
        if (i16 == 6) {
            List listA1 = ((com.tencent.mm.plugin.fav.o) ((g4) bv4.n0.c(g4.class))).Ma().A1(d2Var.field_localId);
            if (listA1 == null || listA1.size() == 0) {
                d2Var.field_itemStatus = 9;
                ((com.tencent.mm.plugin.fav.o) ((g4) bv4.n0.c(g4.class))).Ta().update(d2Var, gl.d4.COL_LOCALID);
                rg0.j1.d().g(new i4(d2Var));
                return;
            }
            d2Var.field_itemStatus = 4;
            ((com.tencent.mm.plugin.fav.o) ((g4) bv4.n0.c(g4.class))).Ma().y8(d2Var);
            ((com.tencent.mm.plugin.fav.o) ((g4) bv4.n0.c(g4.class))).Ta().update(d2Var, gl.d4.COL_LOCALID);
            if (z16) {
                for (s1 s1Var : ((com.tencent.mm.plugin.fav.o) ((g4) bv4.n0.c(g4.class))).Ma().A1(d2Var.field_localId)) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Fav.FavApiLogic", "force upload favItem[last failed], favid:%d localId:%d, dataId:%s, dataType:%d totalLength %d", Integer.valueOf(d2Var.field_id), Long.valueOf(d2Var.field_localId), s1Var.field_dataId, Integer.valueOf(s1Var.field_dataType), Integer.valueOf(s1Var.field_totalLen));
                    if (!w6.k(s1Var.field_path)) {
                        String str = s1Var.field_path;
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Fav.FavApiLogic", "cdnInfo.field_path (%s) not exists, exportPath:%s", str, w6.i(str, false));
                        tl0 tl0Var = d2Var.field_favProto;
                        if (tl0Var != null && (linkedList = tl0Var.f410838f) != null) {
                            Iterator it = linkedList.iterator();
                            while (it.hasNext()) {
                                zk0 zk0Var = (zk0) it.next();
                                String strX = x(zk0Var);
                                String strI = w6.i(strX, false);
                                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Fav.FavApiLogic", "toPath:%s, trueDataPath:%s", strX, strI);
                                if (strX.equals(s1Var.field_path) || strI.equals(s1Var.field_path)) {
                                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Fav.FavApiLogic", "copy ret:%s", Long.valueOf(w6.d(zk0Var.V, s1Var.field_path, false)));
                                }
                            }
                        }
                    }
                    ((com.tencent.mm.plugin.fav.o) ((g4) bv4.n0.c(g4.class))).Ka();
                }
            }
            ((g02.q) ((com.tencent.mm.plugin.fav.o) ((g4) bv4.n0.c(g4.class))).Ka()).K3();
            return;
        }
        if (i16 == 11) {
            d2Var.field_itemStatus = 9;
            ((com.tencent.mm.plugin.fav.o) ((g4) bv4.n0.c(g4.class))).Ta().update(d2Var, gl.d4.COL_LOCALID);
            ((g02.x0) ((com.tencent.mm.plugin.fav.o) ((g4) bv4.n0.c(g4.class))).Mb()).c();
            return;
        }
        if (i16 == 14) {
            ((com.tencent.mm.plugin.fav.o) ((g4) bv4.n0.c(g4.class))).Ta().F2(12, d2Var.field_localId);
            ((g02.x0) ((com.tencent.mm.plugin.fav.o) ((g4) bv4.n0.c(g4.class))).Mb()).c();
            return;
        }
        if (i16 != 16) {
            if (i16 != 18) {
                return;
            }
            ((com.tencent.mm.plugin.fav.o) ((g4) bv4.n0.c(g4.class))).Ta().F2(17, d2Var.field_localId);
            ((com.tencent.mm.plugin.fav.o) ((g4) bv4.n0.c(g4.class))).Jb().c();
            return;
        }
        ((com.tencent.mm.plugin.fav.o) ((g4) bv4.n0.c(g4.class))).Ta().F2(15, d2Var.field_localId);
        ((com.tencent.mm.plugin.fav.o) ((g4) bv4.n0.c(g4.class))).Ma().y8(d2Var);
        if (z16) {
            for (s1 s1Var2 : ((com.tencent.mm.plugin.fav.o) ((g4) bv4.n0.c(g4.class))).Ma().A1(d2Var.field_localId)) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Fav.FavApiLogic", "force upload favItem[last mod failed], favid:%d localId:%d, dataId:%s, dataType:%d totalLength %d", Integer.valueOf(d2Var.field_id), Long.valueOf(d2Var.field_localId), s1Var2.field_dataId, Integer.valueOf(s1Var2.field_dataType), Integer.valueOf(s1Var2.field_totalLen));
                if (!w6.k(s1Var2.field_path)) {
                    String str2 = s1Var2.field_path;
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Fav.FavApiLogic", "cdnInfo.field_path (%s) not exists, exportPath:%s", str2, w6.i(str2, false));
                    tl0 tl0Var2 = d2Var.field_favProto;
                    if (tl0Var2 != null && (linkedList2 = tl0Var2.f410838f) != null) {
                        Iterator it5 = linkedList2.iterator();
                        while (it5.hasNext()) {
                            zk0 zk0Var2 = (zk0) it5.next();
                            String strX2 = x(zk0Var2);
                            String strI2 = w6.i(strX2, false);
                            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Fav.FavApiLogic", "toPath:%s, trueDataPath:%s", strX2, strI2);
                            if (strX2.equals(s1Var2.field_path) || strI2.equals(s1Var2.field_path)) {
                                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Fav.FavApiLogic", "copy ret:%s", Long.valueOf(w6.d(zk0Var2.V, s1Var2.field_path, false)));
                            }
                        }
                    }
                }
                ((com.tencent.mm.plugin.fav.o) ((g4) bv4.n0.c(g4.class))).Ka();
            }
        }
        ((g02.q) ((com.tencent.mm.plugin.fav.o) ((g4) bv4.n0.c(g4.class))).Ka()).K3();
    }

    public static String v(Context context, String str) {
        return ((cs.c) ((ds.i0) bv4.n0.c(ds.i0.class))).Ca(context, str);
    }

    public static void v0(List list) {
        if (list == null || list.size() == 0) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.Fav.FavApiLogic", "setDeleted list null", null);
            return;
        }
        Set setN = N();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Fav.FavApiLogic", "setDeleted before del:%s", setN.toString());
        Iterator it = list.iterator();
        while (it.hasNext()) {
            Integer num = (Integer) it.next();
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Fav.FavApiLogic", "setDeleted id:%d, ret:%b", num, Boolean.valueOf(((HashSet) setN).remove(num.toString())));
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Fav.FavApiLogic", "setDeleted after del:%s", setN.toString());
        w0(setN);
    }

    public static String w(String str) {
        com.tencent.mm.storage.d3 d3VarN = ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).fa().n(str, true);
        return d3VarN != null ? !x8.K0(d3VarN.F0()) ? d3VarN.F0() : !x8.K0(d3VarN.S0()) ? d3VarN.S0() : d3VarN.h1() : str;
    }

    public static void w0(Set set) {
        StringBuffer stringBuffer = new StringBuffer();
        Iterator it = set.iterator();
        while (it.hasNext()) {
            stringBuffer.append((String) it.next());
            stringBuffer.append(",");
        }
        String strSubstring = stringBuffer.length() > 0 ? stringBuffer.substring(0, stringBuffer.length() - 1) : "";
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Fav.FavApiLogic", "set need del IDs: %s", strSubstring);
        rg0.j1.u().d().w(225282, strSubstring);
    }

    public static String x(zk0 zk0Var) throws NoSuchAlgorithmException {
        boolean z16;
        if (zk0Var == null) {
            return "";
        }
        String str = zk0Var.T;
        if (x8.K0(str) || !rg0.j1.a()) {
            return "";
        }
        r6 r6VarR = r(str);
        if (zk0Var.I != 8 || x8.K0(zk0Var.f416077d)) {
            z16 = false;
        } else {
            str = zk0Var.f416077d;
            r6VarR = r(zk0Var.T);
            z16 = true;
        }
        String str2 = zk0Var.K;
        if (str2 != null && str2.trim().length() > 0 && !z16) {
            str = str + "." + zk0Var.K;
        }
        r6 r6Var = new r6(r6VarR, str);
        if (r6Var.m() || x8.K0(zk0Var.M)) {
            return r6Var.o();
        }
        String strG = rj.k.g((zk0Var.M + zk0Var.T).getBytes());
        if (x8.K0(strG)) {
            return r6Var.o();
        }
        String str3 = zk0Var.K;
        if (str3 != null && str3.trim().length() > 0) {
            strG = strG + "." + zk0Var.K;
        }
        r6 r6Var2 = new r6(r6VarR, strG);
        if (r6Var2.m()) {
            return r6Var2.o();
        }
        String str4 = zk0Var.T;
        String str5 = zk0Var.K;
        if (str5 != null && str5.trim().length() > 0) {
            str4 = str4 + "." + zk0Var.K;
        }
        return new r6(r6VarR, str4).o();
    }

    public static void x0(d2 d2Var, boolean z16) {
        ll0 ll0Var = new ll0();
        if (!z16) {
            ll0Var.f404199d = nt0.w1.s();
        }
        ll0Var.f404200e = nt0.w1.s();
        d2Var.field_favProto.f(x8.i1());
        d2Var.field_favProto.k(ll0Var);
    }

    public static String y(String str) {
        com.tencent.mm.storage.d3 d3VarN = ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).fa().n(str, true);
        if (d3VarN == null) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.Fav.FavApiLogic", "get contact null, username %s", str);
            return "";
        }
        String strL2 = d3VarN.l2();
        if (!com.tencent.mm.storage.d3.E4(strL2)) {
            return strL2;
        }
        List listM = nt0.s1.m(str);
        String strS = nt0.w1.s();
        if (listM == null || listM.isEmpty()) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.Fav.FavApiLogic", "get members from username error, content empty", null);
            return strL2;
        }
        LinkedList linkedList = (LinkedList) listM;
        linkedList.remove(strS);
        linkedList.add(0, strS);
        return nt0.s1.i(listM, 3, "");
    }

    public static void y0(long j16) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Fav.FavApiLogic", "setTotalCapacity:%d", Long.valueOf(j16));
        rg0.j1.u().d().x(com.tencent.mm.storage.y2.USERFINO_FAV_TOTAL_CAPACITY_LONG, Long.valueOf(j16));
    }

    public static String z(tl0 tl0Var) {
        LinkedList linkedList;
        StringBuilder sb6 = new StringBuilder();
        if (tl0Var != null && (linkedList = tl0Var.f410838f) != null) {
            Iterator it = linkedList.iterator();
            while (it.hasNext()) {
                sb6.append(((zk0) it.next()).T);
                sb6.append(";");
            }
        }
        return sb6.toString();
    }

    public static void z0(long j16) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Fav.FavApiLogic", "setUsedCapacity:%d", Long.valueOf(j16));
        rg0.j1.u().d().x(com.tencent.mm.storage.y2.USERFINO_FAV_USED_CAPACITY_LONG, Long.valueOf(j16));
    }
}
