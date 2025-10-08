package m04;

import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.os.SystemClock;
import b45.u5;
import com.tencent.mm.R;
import com.tencent.mm.plugin.messenger.foundation.PluginMessengerFoundation;
import com.tencent.mm.plugin.scanner.ScanCodeSheetItemLogic;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.rtmp.TXLiveConstants;
import java.util.HashMap;
import java.util.List;
import nt0.u6;
import tw4.g4;
import tw4.t4;
import wq4.n85;
import wq4.q84;

/* loaded from: classes9.dex */
public final class l1 {

    /* renamed from: g, reason: collision with root package name */
    public static final z0 f301762g = new z0(null);

    /* renamed from: h, reason: collision with root package name */
    public static final HashMap f301763h;

    /* renamed from: a, reason: collision with root package name */
    public final Activity f301764a;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f301765b;

    /* renamed from: c, reason: collision with root package name */
    public final oh5.g f301766c;

    /* renamed from: d, reason: collision with root package name */
    public long f301767d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f301768e;

    /* renamed from: f, reason: collision with root package name */
    public w80.g2 f301769f;

    static {
        HashMap map = new HashMap();
        f301763h = map;
        map.put(-1, new y0(R.string.j9y, R.raw.icons_outlined_delete, 0, null, 12, null));
        map.put(1000, new y0(R.string.jeg, R.raw.icons_outlined_lock, 0, null, 12, null));
        map.put(1002, new y0(R.string.i89, R.raw.icons_outlined_download, 0, null, 12, null));
        map.put(1003, new y0(R.string.jdx, R.raw.icons_filled_share, R.color.f35342m, null, 8, null));
        map.put(1004, new y0(R.string.j_w, 0, 0, null, 14, null));
        map.put(1005, new y0(R.string.jef, R.raw.icons_outlined_lock_on, 0, null, 12, null));
        map.put(1015, new y0(R.string.j_c, R.raw.icons_outlined_group_detail, 0, null, 12, null));
        map.put(1017, new y0(R.string.jf9, R.raw.sns_icons_outlined_top, 0, null, 12, null));
        map.put(1018, new y0(R.string.jez, R.raw.sns_icons_outlined_top_off, 0, null, 12, null));
        map.put(Integer.valueOf(TXLiveConstants.PUSH_EVT_ROOM_OUT), new y0(R.string.jdv, -1, 0, null, 12, null));
        map.put(1006, new y0(R.string.hjg, R.raw.bottomsheet_icon_fav, R.color.a9e, null, 8, null));
        map.put(1008, new y0(R.string.f46479x2, R.raw.icons_outlined_open, 0, null, 12, null));
        map.put(1009, new y0(R.string.b2f, R.raw.icons_outlined_translate, 0, null, 12, null));
        map.put(1010, new y0(R.string.f47173cg4, R.raw.icons_filled_search_logo, R.color.f35373ac, null, 8, null));
        String strGa = ((sb0.e) ((tb0.p0) bv4.n0.c(tb0.p0.class))).ga(2, 2);
        int iFa = ((sb0.e) ((tb0.p0) bv4.n0.c(tb0.p0.class))).fa(2, 2);
        int iFa2 = ((sb0.e) ((tb0.p0) bv4.n0.c(tb0.p0.class))).fa(2, 2);
        map.put(Integer.valueOf(TXLiveConstants.PUSH_EVT_ROOM_USERLIST), new y0(-1, iFa, iFa2 == R.raw.icons_filled_image_recognize_logo ? R.color.f35342m : iFa2 == R.raw.icons_filled_search_logo ? R.color.f35373ac : R.color.f35393an, strGa));
        map.put(1011, new y0(R.string.b2c, R.raw.icons_outlined_ocr, 0, null, 12, null));
        map.put(1012, new y0(R.string.b2d, R.raw.icons_outlined_pencil, 0, null, 12, null));
        map.put(1013, new y0(R.string.i8d, R.raw.icons_outlined_download, 0, null, 12, null));
        map.put(1014, new y0(R.string.f49001je4, R.raw.icons_outlined_download, 0, null, 12, null));
    }

    public l1(Activity activity, int i16, boolean z16, int i17) {
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f301764a = activity;
        this.f301765b = z16;
        this.f301766c = oh5.h.a(new d1(this));
        n85 n85VarF = f();
        if (n85VarF == null) {
            return;
        }
        n85VarF.f405505i = i16;
    }

    public static final void a(l1 l1Var, Context context, int[] iArr, g4 g4Var) throws Resources.NotFoundException {
        String string;
        SnsMethodCalculate.markStartTimeMs("access$addMenu", "com.tencent.mm.plugin.sns.ui.sheet.ShareSheet");
        l1Var.getClass();
        SnsMethodCalculate.markStartTimeMs("addMenu", "com.tencent.mm.plugin.sns.ui.sheet.ShareSheet");
        g4Var.clear();
        for (int i16 : iArr) {
            y0 y0Var = (y0) f301763h.get(Integer.valueOf(i16));
            if (y0Var != null) {
                SnsMethodCalculate.markStartTimeMs("getNameResId", "com.tencent.mm.plugin.sns.ui.sheet.MenuItem");
                SnsMethodCalculate.markEndTimeMs("getNameResId", "com.tencent.mm.plugin.sns.ui.sheet.MenuItem");
                int i17 = y0Var.f301874a;
                if (i17 == -1) {
                    SnsMethodCalculate.markStartTimeMs("getRawName", "com.tencent.mm.plugin.sns.ui.sheet.MenuItem");
                    SnsMethodCalculate.markEndTimeMs("getRawName", "com.tencent.mm.plugin.sns.ui.sheet.MenuItem");
                    string = y0Var.f301877d;
                } else {
                    SnsMethodCalculate.markStartTimeMs("getNameResId", "com.tencent.mm.plugin.sns.ui.sheet.MenuItem");
                    SnsMethodCalculate.markEndTimeMs("getNameResId", "com.tencent.mm.plugin.sns.ui.sheet.MenuItem");
                    string = context.getString(i17);
                    kotlin.jvm.internal.o.f(string, "getString(...)");
                }
                SnsMethodCalculate.markStartTimeMs("getRawResId", "com.tencent.mm.plugin.sns.ui.sheet.MenuItem");
                SnsMethodCalculate.markEndTimeMs("getRawResId", "com.tencent.mm.plugin.sns.ui.sheet.MenuItem");
                int i18 = y0Var.f301875b;
                if (i18 == -1) {
                    g4Var.f(i16, string);
                } else {
                    SnsMethodCalculate.markStartTimeMs("getColorResId", "com.tencent.mm.plugin.sns.ui.sheet.MenuItem");
                    SnsMethodCalculate.markEndTimeMs("getColorResId", "com.tencent.mm.plugin.sns.ui.sheet.MenuItem");
                    int i19 = y0Var.f301876c;
                    if (i19 == -1) {
                        SnsMethodCalculate.markStartTimeMs("getRawResId", "com.tencent.mm.plugin.sns.ui.sheet.MenuItem");
                        SnsMethodCalculate.markEndTimeMs("getRawResId", "com.tencent.mm.plugin.sns.ui.sheet.MenuItem");
                        g4Var.g(i16, string, i18);
                    } else {
                        SnsMethodCalculate.markStartTimeMs("getRawResId", "com.tencent.mm.plugin.sns.ui.sheet.MenuItem");
                        SnsMethodCalculate.markEndTimeMs("getRawResId", "com.tencent.mm.plugin.sns.ui.sheet.MenuItem");
                        Resources resources = context.getResources();
                        SnsMethodCalculate.markStartTimeMs("getColorResId", "com.tencent.mm.plugin.sns.ui.sheet.MenuItem");
                        SnsMethodCalculate.markEndTimeMs("getColorResId", "com.tencent.mm.plugin.sns.ui.sheet.MenuItem");
                        g4Var.h(i16, string, i18, resources.getColor(i19));
                    }
                }
            }
        }
        SnsMethodCalculate.markEndTimeMs("addMenu", "com.tencent.mm.plugin.sns.ui.sheet.ShareSheet");
        SnsMethodCalculate.markEndTimeMs("access$addMenu", "com.tencent.mm.plugin.sns.ui.sheet.ShareSheet");
    }

    public final void b(SnsInfo snsInfo, q84 media) {
        SnsMethodCalculate.markStartTimeMs("addQuickShare", "com.tencent.mm.plugin.sns.ui.sheet.ShareSheet");
        kotlin.jvm.internal.o.g(snsInfo, "snsInfo");
        kotlin.jvm.internal.o.g(media, "media");
        boolean zIsPhoto = snsInfo.isPhoto();
        n85 n85VarF = f();
        if (n85VarF != null) {
            n85VarF.f405506m = zIsPhoto ? "3" : "43";
        }
        n85 n85VarF2 = f();
        if (n85VarF2 != null) {
            n85VarF2.f405507n = "0";
        }
        ((com.tencent.mm.pluginsdk.forward.m) ((qo4.w1) bv4.n0.c(qo4.w1.class))).getClass();
        new com.tencent.mm.pluginsdk.forward.m().ga(this.f301764a, d(), 4, null, new c1(this, zIsPhoto, media, snsInfo));
        SnsMethodCalculate.markEndTimeMs("addQuickShare", "com.tencent.mm.plugin.sns.ui.sheet.ShareSheet");
    }

    public final Activity c() {
        SnsMethodCalculate.markStartTimeMs("getActivity", "com.tencent.mm.plugin.sns.ui.sheet.ShareSheet");
        SnsMethodCalculate.markEndTimeMs("getActivity", "com.tencent.mm.plugin.sns.ui.sheet.ShareSheet");
        return this.f301764a;
    }

    public final com.tencent.mm.ui.widget.dialog.i1 d() {
        SnsMethodCalculate.markStartTimeMs("getBottomSheet", "com.tencent.mm.plugin.sns.ui.sheet.ShareSheet");
        com.tencent.mm.ui.widget.dialog.i1 i1Var = (com.tencent.mm.ui.widget.dialog.i1) ((oh5.n) this.f301766c).getValue();
        SnsMethodCalculate.markEndTimeMs("getBottomSheet", "com.tencent.mm.plugin.sns.ui.sheet.ShareSheet");
        return i1Var;
    }

    public final w80.g2 e() {
        SnsMethodCalculate.markStartTimeMs("getImgScanCodeLogic", "com.tencent.mm.plugin.sns.ui.sheet.ShareSheet");
        if (this.f301769f == null) {
            ((v80.q2) ((w80.n2) bv4.n0.c(w80.n2.class))).getClass();
            this.f301769f = new ScanCodeSheetItemLogic(this.f301764a);
        }
        w80.g2 g2Var = this.f301769f;
        kotlin.jvm.internal.o.d(g2Var);
        SnsMethodCalculate.markEndTimeMs("getImgScanCodeLogic", "com.tencent.mm.plugin.sns.ui.sheet.ShareSheet");
        return g2Var;
    }

    public final n85 f() {
        SnsMethodCalculate.markStartTimeMs("getRecentReportInfo", "com.tencent.mm.plugin.sns.ui.sheet.ShareSheet");
        n85 n85Var = (n85) ((y80.e) ((z80.e) bv4.n0.c(z80.e.class))).da(this.f301764a, 14, n85.class);
        SnsMethodCalculate.markEndTimeMs("getRecentReportInfo", "com.tencent.mm.plugin.sns.ui.sheet.ShareSheet");
        return n85Var;
    }

    public final boolean g() {
        SnsMethodCalculate.markStartTimeMs("isShowing", "com.tencent.mm.plugin.sns.ui.sheet.ShareSheet");
        boolean zI = d().i();
        SnsMethodCalculate.markEndTimeMs("isShowing", "com.tencent.mm.plugin.sns.ui.sheet.ShareSheet");
        return zI;
    }

    public final void h(boolean z16, String str, SnsInfo snsInfo, String str2, boolean z17, q84 media) throws NumberFormatException {
        SnsMethodCalculate.markStartTimeMs("quickShareInternal", "com.tencent.mm.plugin.sns.ui.sheet.ShareSheet");
        kotlin.jvm.internal.o.g(snsInfo, "snsInfo");
        kotlin.jvm.internal.o.g(media, "media");
        boolean z18 = snsInfo.getTimeLine().isExcerpt && !x8.K0(snsInfo.getTimeLine().snsExcerptUrl);
        n85 n85VarF = f();
        if (n85VarF != null) {
            n85VarF.f405500d = 3;
            if (z16) {
                n85VarF.f405510q = str2;
            }
            n85VarF.f405508o = (int) (SystemClock.elapsedRealtime() - n85VarF.f405511r);
        }
        rp4.a aVar = rp4.a.f347724a;
        Activity activity = this.f301764a;
        aVar.a(activity);
        if (!z16 || x8.K0(str2)) {
            SnsMethodCalculate.markEndTimeMs("quickShareInternal", "com.tencent.mm.plugin.sns.ui.sheet.ShareSheet");
            return;
        }
        lq4.a aVar2 = lq4.b.f299301a;
        if (z18) {
            Activity activity2 = this.f301764a;
            kotlin.jvm.internal.o.d(str2);
            String snsExcerptUrl = snsInfo.getTimeLine().snsExcerptUrl;
            kotlin.jvm.internal.o.f(snsExcerptUrl, "snsExcerptUrl");
            String localid = snsInfo.getLocalid();
            kotlin.jvm.internal.o.f(localid, "getLocalid(...)");
            SnsMethodCalculate.markStartTimeMs("shareExceprt", "com.tencent.mm.plugin.sns.ui.sheet.ShareSheet");
            aVar2.a(str2, str, 0);
            String strL = com.tencent.mm.plugin.sns.model.i1.l(media);
            p53.z0 z0VarA = p53.s1.a();
            u6 u6Var = new u6();
            u6Var.f314489d = localid;
            ((u5) z0VarA).sa(activity2, str2, strL, 1, snsExcerptUrl, "", "", u6Var);
            com.tencent.mm.ui.widget.snackbar.j.b(activity2.getString(R.string.fw6), null, activity2, null, null);
            SnsMethodCalculate.markEndTimeMs("shareExceprt", "com.tencent.mm.plugin.sns.ui.sheet.ShareSheet");
        } else if (z17) {
            kotlin.jvm.internal.o.d(str2);
            String localid2 = snsInfo.getLocalid();
            kotlin.jvm.internal.o.f(localid2, "getLocalid(...)");
            SnsMethodCalculate.markStartTimeMs("shareSendImg", "com.tencent.mm.plugin.sns.ui.sheet.ShareSheet");
            kotlin.jvm.internal.o.g(activity, "activity");
            aVar2.a(str2, str, 0);
            String strL2 = com.tencent.mm.plugin.sns.model.i1.l(media);
            p53.z0 z0VarA2 = p53.s1.a();
            u6 u6Var2 = new u6();
            u6Var2.f314489d = localid2;
            ((u5) z0VarA2).ya(activity, str2, strL2, 0, "", "", u6Var2);
            com.tencent.mm.ui.widget.snackbar.j.b(activity.getString(R.string.fw6), null, activity, null, null);
            SnsMethodCalculate.markEndTimeMs("shareSendImg", "com.tencent.mm.plugin.sns.ui.sheet.ShareSheet");
        } else {
            z0 z0Var = f301762g;
            Activity activity3 = this.f301764a;
            kotlin.jvm.internal.o.d(str2);
            String localid3 = snsInfo.getLocalid();
            kotlin.jvm.internal.o.f(localid3, "getLocalid(...)");
            z0Var.c(activity3, str2, str, media, localid3);
        }
        ((PluginMessengerFoundation) bv4.n0.c(PluginMessengerFoundation.class)).da().g(str2);
        SnsMethodCalculate.markEndTimeMs("quickShareInternal", "com.tencent.mm.plugin.sns.ui.sheet.ShareSheet");
    }

    public final void i(int i16) {
        SnsMethodCalculate.markStartTimeMs("reportMenuType", "com.tencent.mm.plugin.sns.ui.sheet.ShareSheet");
        if (i16 == 1003) {
            n85 n85VarF = f();
            if (n85VarF != null) {
                n85VarF.f405500d = 2;
            }
        } else {
            n85 n85VarF2 = f();
            if (n85VarF2 != null) {
                n85VarF2.f405500d = 4;
            }
        }
        n85 n85VarF3 = f();
        if (n85VarF3 != null) {
            n85VarF3.f405508o = (int) (SystemClock.elapsedRealtime() - this.f301767d);
        }
        rp4.a.f347724a.a(this.f301764a);
        SnsMethodCalculate.markEndTimeMs("reportMenuType", "com.tencent.mm.plugin.sns.ui.sheet.ShareSheet");
    }

    public final void j(t4 listener) {
        SnsMethodCalculate.markStartTimeMs("setOnFooterMenuSelectedListener", "com.tencent.mm.plugin.sns.ui.sheet.ShareSheet");
        kotlin.jvm.internal.o.g(listener, "listener");
        d().f198481w = new e1(listener);
        SnsMethodCalculate.markEndTimeMs("setOnFooterMenuSelectedListener", "com.tencent.mm.plugin.sns.ui.sheet.ShareSheet");
    }

    public final void k(di5.a dismissCb) {
        SnsMethodCalculate.markStartTimeMs("setOnSheetDismissListener", "com.tencent.mm.plugin.sns.ui.sheet.ShareSheet");
        kotlin.jvm.internal.o.g(dismissCb, "dismissCb");
        d().p(new f1(dismissCb, this));
        SnsMethodCalculate.markEndTimeMs("setOnSheetDismissListener", "com.tencent.mm.plugin.sns.ui.sheet.ShareSheet");
    }

    public final void l(t4 menuItemSelectedListener) {
        SnsMethodCalculate.markStartTimeMs("setSheetSelectedListener", "com.tencent.mm.plugin.sns.ui.sheet.ShareSheet");
        kotlin.jvm.internal.o.g(menuItemSelectedListener, "menuItemSelectedListener");
        d().f198469q = new g1(menuItemSelectedListener, this);
        d().f198475t = new h1(menuItemSelectedListener, this);
        SnsMethodCalculate.markEndTimeMs("setSheetSelectedListener", "com.tencent.mm.plugin.sns.ui.sheet.ShareSheet");
    }

    public final void m() {
        SnsMethodCalculate.markStartTimeMs("tryShow", "com.tencent.mm.plugin.sns.ui.sheet.ShareSheet");
        d().u();
        this.f301767d = SystemClock.elapsedRealtime();
        SnsMethodCalculate.markEndTimeMs("tryShow", "com.tencent.mm.plugin.sns.ui.sheet.ShareSheet");
    }

    public final void n(List firstMenuItems, List sencondItems, di5.a aVar) {
        SnsMethodCalculate.markStartTimeMs("updateSheetMenus", "com.tencent.mm.plugin.sns.ui.sheet.ShareSheet");
        kotlin.jvm.internal.o.g(firstMenuItems, "firstMenuItems");
        kotlin.jvm.internal.o.g(sencondItems, "sencondItems");
        z0 z0Var = f301762g;
        o(z0Var.a(firstMenuItems), z0Var.a(sencondItems), aVar);
        SnsMethodCalculate.markEndTimeMs("updateSheetMenus", "com.tencent.mm.plugin.sns.ui.sheet.ShareSheet");
    }

    public final void o(int[] iArr, int[] sencondItems, di5.a aVar) {
        SnsMethodCalculate.markStartTimeMs("updateSheetMenus", "com.tencent.mm.plugin.sns.ui.sheet.ShareSheet");
        kotlin.jvm.internal.o.g(sencondItems, "sencondItems");
        if (iArr != null) {
            d().f198461i = new i1(this, iArr);
        }
        d().f198463m = new j1(this, sencondItems);
        d().f198481w = new k1(aVar);
        SnsMethodCalculate.markEndTimeMs("updateSheetMenus", "com.tencent.mm.plugin.sns.ui.sheet.ShareSheet");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public l1(Activity context, int i16) {
        this(context, i16, false, 0);
        kotlin.jvm.internal.o.g(context, "context");
    }
}
