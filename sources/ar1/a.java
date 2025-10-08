package ar1;

import iw1.d0;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import oy1.e;
import ym5.l;

/* loaded from: classes9.dex */
public class a {

    /* renamed from: c */
    public static volatile a f8782c;

    /* renamed from: a */
    public final Map f8783a;

    /* renamed from: b */
    public List f8784b;

    /* JADX WARN: Removed duplicated region for block: B:134:0x0126  */
    /* JADX WARN: Removed duplicated region for block: B:159:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public a() throws org.json.JSONException, java.lang.NumberFormatException {
        /*
            Method dump skipped, instructions count: 327
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: ar1.a.<init>():void");
    }

    public static a a() {
        if (f8782c == null) {
            synchronized (a.class) {
                if (f8782c == null) {
                    f8782c = new a();
                }
            }
        }
        return f8782c;
    }

    public final void b() {
        this.f8784b = new ArrayList();
        String strFa = e.Hb().Fa(d0.clicfg_data_report_filter_page_config, "sFinderMultiTaskRouterUI|ccom.tencent.mm.ui.LauncherUI|ccom.tencent.mm.ui.vas.VASCommonActivity|sAPMidasDistributeActivity|ccom.tencent.mm.ui.chatting.ChattingUI|sLiveEntranceFragment|sFinderLiveVisitorFragment|sWalletOfflineEntranceUI|sPermissionActivity|sGalleryEntryUI|sOccupyFinderUI2|sGameCenterUI|sAppBrandLaunchProxyUI|sAppBrandLauncherUI|sAlertActivity|sFinderHomeAnimUI", true);
        if (l.e(strFa)) {
            return;
        }
        for (String str : strFa.split("\\|")) {
            if (!this.f8784b.contains(str)) {
                this.f8784b.add(str);
            }
        }
    }

    public boolean c(or1.a aVar) {
        if (aVar == null) {
            return false;
        }
        if (this.f8784b == null) {
            b();
        }
        String str = "s" + aVar.f321473c;
        String str2 = "c" + aVar.f321474d;
        for (String str3 : this.f8784b) {
            if (l.c(str3, str) || l.c(str3, str2)) {
                return true;
            }
        }
        return false;
    }
}
