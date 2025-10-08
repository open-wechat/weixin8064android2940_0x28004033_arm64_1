package com.tencent.mm.plugin.game.model;

import android.os.Build;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.vfs.w6;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Set;

/* loaded from: classes9.dex */
public class b0 {

    /* renamed from: a */
    public static b0 f131794a;

    /* renamed from: b */
    public static final Set f131795b = Collections.synchronizedSet(new HashSet());

    /* renamed from: c */
    public static final HashMap f131796c = new HashMap();

    public static b0 b() {
        if (f131794a == null) {
            f131794a = new b0();
        }
        return f131794a;
    }

    public static void g(String str, String str2, int i16, String str3, String str4, String str5) {
        if (x8.K0(str)) {
            return;
        }
        f131796c.put(str, new a0(str2, i16, str3, str4, str5));
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:62:0x004f. Please report as an issue. */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0112  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x011c  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0129  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x013a  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0157  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void a(long r19, int r21) {
        /*
            Method dump skipped, instructions count: 408
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.game.model.b0.a(long, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:72:0x00ed  */
    /* JADX WARN: Removed duplicated region for block: B:89:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void c(long r10, int r12, boolean r13) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 302
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.game.model.b0.c(long, int, boolean):void");
    }

    public final void d(long j16) {
        ((gx.p1) ((hx.q1) bv4.n0.c(hx.q1.class))).getClass();
        os1.a aVarC = com.tencent.mm.plugin.downloader.model.m0.c(j16);
        if (aVarC == null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ReportDownloadAppState", "report, info is null", null);
            return;
        }
        if (!aVarC.field_fromWeApp) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ReportDownloadAppState", "report,not from weApp, return", null);
            return;
        }
        if (aVarC.field_status == 3 && !w6.k(aVarC.field_filePath)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ReportDownloadAppState", "download success, but file not exist", null);
            return;
        }
        wt2.h hVar = new wt2.h();
        hVar.f417205d = aVarC.field_appId;
        int i16 = aVarC.field_status;
        if (i16 == 3) {
            hVar.f417206e = 1;
        } else if (i16 == 4) {
            hVar.f417206e = 2;
        }
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66577d = 2683;
        lVar.f66576c = "/cgi-bin/mmgame-bin/reportappdownloadstatus";
        lVar.f66574a = hVar;
        lVar.f66575b = new wt2.i();
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        com.tencent.mm.modelbase.c3.d(lVar.a(), new zu2.k(), false);
    }

    public void e(String str, int i16, boolean z16, String str2) {
        if (i16 == 710 || i16 == 711) {
            i16 = 804;
        }
        int i17 = i16;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.GameDownloadEventBus", "appid = %s, errCode = %d", str, Integer.valueOf(i17));
        if (z16) {
            td0.a.a().c(str, 4, i17, null, str2);
        } else {
            td0.a.a().c(str, 2, i17, null, str2);
        }
    }

    public final void f(long j16) {
        int i16;
        int i17;
        zu2.i iVar = zu2.i.f447572a;
        ((gx.p1) ((hx.q1) bv4.n0.c(hx.q1.class))).getClass();
        os1.a aVarC = com.tencent.mm.plugin.downloader.model.m0.c(j16);
        if (aVarC == null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.GameResourceDownloadReporter", "report, info is null", null);
            return;
        }
        int i18 = 3;
        if (aVarC.field_fileType != 3) {
            return;
        }
        int i19 = aVarC.field_status;
        if (i19 != 1) {
            i16 = 4;
            if (i19 == 3) {
                String field_packageName = aVarC.field_packageName;
                kotlin.jvm.internal.o.f(field_packageName, "field_packageName");
                iVar.a(field_packageName);
                i17 = 0;
            } else if (i19 != 4) {
                i18 = 5;
                if (i19 != 5) {
                    return;
                }
                zu2.g gVar = zu2.g.f447568a;
                String field_packageName2 = aVarC.field_packageName;
                kotlin.jvm.internal.o.f(field_packageName2, "field_packageName");
                gVar.b(field_packageName2);
                i16 = i18;
                i17 = 0;
            } else {
                String field_packageName3 = aVarC.field_packageName;
                kotlin.jvm.internal.o.f(field_packageName3, "field_packageName");
                iVar.a(field_packageName3);
                i17 = 1;
            }
        } else {
            i16 = i18;
            i17 = 0;
        }
        String str = aVarC.field_filePath;
        boolean z16 = x8.f182599a;
        if (str == null) {
            str = "";
        }
        wt2.j jVar = new wt2.j();
        jVar.f417207d = aVarC.field_packageName;
        jVar.f417208e = i16;
        jVar.f417209f = i17;
        String strSubstring = str.substring(wk5.n0.M(str, "/", 0, false, 6, null) + 1);
        kotlin.jvm.internal.o.f(strSubstring, "substring(...)");
        jVar.f417210g = strSubstring;
        jVar.f417211h = aVarC.field_md5;
        String strSubstring2 = str.substring(0, wk5.n0.M(str, "/", 0, false, 6, null) + 1);
        kotlin.jvm.internal.o.f(strSubstring2, "substring(...)");
        jVar.f417212i = strSubstring2;
        jVar.f417213m = aVarC.field_errCode;
        jVar.f417214n = vn.w0.g(false);
        jVar.f417215o = vn.w0.n();
        jVar.f417216p = "";
        jVar.f417217q = String.valueOf(aw2.f.j(jVar.f417207d));
        jVar.f417218r = aw2.f.k(jVar.f417207d);
        jVar.f417219s = vn.w0.m();
        jVar.f417220t = Build.MANUFACTURER;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.GameResourceDownloadReporter", "PackageName:" + jVar.f417207d + ", Stage:" + jVar.f417208e + ", Status:" + jVar.f417209f + ", FileName:" + jVar.f417210g + ", FileMd5:" + jVar.f417211h + ", DownloadPath:" + jVar.f417212i + ", errorCode:" + jVar.f417213m + ", Imei:" + jVar.f417214n + ", Oaid:" + jVar.f417215o + ", Xid:" + jVar.f417216p + ", VersionCode:" + jVar.f417217q + ", VersionName:" + jVar.f417218r + ", Model:" + jVar.f417219s + ", Manufacturer:" + jVar.f417220t, null);
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66577d = 4100;
        lVar.f66576c = "/cgi-bin/mmgame-bin/reportgameresourcedownload";
        lVar.f66574a = jVar;
        lVar.f66575b = new wt2.k();
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        com.tencent.mm.modelbase.c3.d(lVar.a(), zu2.h.f447571d, false);
    }
}
