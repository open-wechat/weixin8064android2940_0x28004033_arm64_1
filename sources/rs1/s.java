package rs1;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import com.tencent.mars.cdn.CdnLogic;
import com.tencent.mm.ipcinvoker.d0;
import com.tencent.mm.ipcinvoker.wx_extension.h0;
import com.tencent.mm.ipcinvoker.wx_extension.service.MainProcessIPCService;
import com.tencent.mm.plugin.downloader.model.CloudGameAppInfo;
import com.tencent.mm.plugin.downloader.model.CloudGameAppInfoWrapper;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.w4;
import com.tencent.tmassistantsdk.protocol.ProtocolPackage;
import hx.w1;
import java.net.URLEncoder;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public final class s {

    /* renamed from: a, reason: collision with root package name */
    public static final s f348964a = new s();

    public static final void a(Context context, w1 w1Var, js1.e eVar, String str, String str2, String str3, int i16) {
        ks1.c cVar;
        ks1.c cVar2;
        ks1.c cVar3;
        ks1.c cVar4;
        ks1.c cVar5;
        ks1.c cVar6;
        ks1.c cVar7;
        ks1.c cVar8;
        ks1.c cVar9;
        ks1.c cVar10;
        ks1.c cVar11;
        ks1.c cVar12;
        ks1.d dVar;
        ks1.d dVar2;
        ks1.g gVar;
        ks1.c cVar13;
        int i17 = 0;
        if (i16 == 1) {
            String str4 = MainProcessIPCService.f64459e;
            Bundle bundle = new Bundle();
            bundle.putString("appid", str3);
            if (((Bundle) d0.f(str4, bundle, n.class)).getBoolean("isDownloaded", false)) {
                m2.j("GameDetainManager", "gamelog.download, downloader , back, gameId = " + str3 + " app downloaded", null);
                if (w1Var != null) {
                    w1Var.onDismiss();
                    return;
                }
                return;
            }
        }
        if (!(!(str2 == null || str2.length() == 0))) {
            ks1.k kVar = eVar.f283848d;
            String str5 = (kVar == null || (gVar = kVar.f293920f) == null || (cVar13 = gVar.f293903d) == null) ? null : cVar13.f293867e;
            if (((str5 == null || str5.length() == 0) || zc1.b.a(context, str5) == null) ? false : true) {
                m2.j("GameDetainManager", "gamelog.download, downloader , back, gameId = " + str3 + " app installed", null);
                if (w1Var != null) {
                    w1Var.onDismiss();
                    return;
                }
                return;
            }
        }
        Intent intent = new Intent();
        ks1.k kVar2 = eVar.f283848d;
        String str6 = (kVar2 == null || (dVar2 = kVar2.f293918d) == null) ? null : dVar2.f293887e;
        String str7 = (kVar2 == null || (dVar = kVar2.f293918d) == null) ? null : dVar.f293888f;
        String str8 = kVar2.f293918d.f293886d;
        ks1.g gVar2 = kVar2.f293920f;
        String str9 = (gVar2 == null || (cVar12 = gVar2.f293903d) == null) ? null : cVar12.f293867e;
        String str10 = (gVar2 == null || (cVar11 = gVar2.f293903d) == null) ? null : cVar11.f293881v;
        String str11 = (gVar2 == null || (cVar10 = gVar2.f293903d) == null) ? null : cVar10.f293884y;
        String str12 = (gVar2 == null || (cVar9 = gVar2.f293903d) == null) ? null : cVar9.f293878s;
        String str13 = (gVar2 == null || (cVar8 = gVar2.f293903d) == null) ? null : cVar8.f293883x;
        String str14 = (gVar2 == null || (cVar7 = gVar2.f293903d) == null) ? null : cVar7.f293882w;
        String str15 = (gVar2 == null || (cVar6 = gVar2.f293903d) == null) ? null : cVar6.A;
        long j16 = (gVar2 == null || (cVar5 = gVar2.f293903d) == null) ? 0L : cVar5.f293868f;
        String str16 = (gVar2 == null || (cVar4 = gVar2.f293903d) == null) ? null : cVar4.f293866d;
        String str17 = (gVar2 == null || (cVar3 = gVar2.f293903d) == null) ? null : cVar3.f293874o;
        String str18 = (gVar2 == null || (cVar2 = gVar2.f293903d) == null) ? null : cVar2.f293869g;
        if (gVar2 != null && (cVar = gVar2.f293903d) != null) {
            i17 = cVar.f293870h;
        }
        intent.putExtra("appInfoWrapper", new CloudGameAppInfoWrapper(str2, str3, str, i16, new CloudGameAppInfo(str6, str7, str8, str9, str10, str11, str12, str13, str14, str15, j16, str16, str17, str18, i17)));
        if (context instanceof Activity) {
            oq4.l.n(context, "downloader", ".ui.GameCloudAppDownloadUI", intent, CdnLogic.kMediaTypeBeatificFile);
        } else {
            oq4.l.j(context, "downloader", ".ui.GameCloudAppDownloadUI", intent, null);
        }
    }

    public static final void b(Context context, String appId, int i16) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(appId, "appId");
        m2.j("GameDetainManager", "gamelog.download, downloader , detain, appId = ".concat(appId), null);
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        js1.n nVar = new js1.n();
        nVar.f283865d = 2;
        nVar.f283867f = appId;
        lVar.f66574a = nVar;
        lVar.f66575b = new js1.o();
        lVar.f66576c = "/cgi-bin/mmgame-bin/getcloudgameretainconf";
        lVar.f66577d = 4568;
        h0.a(lVar.a(), new r(appId, i16));
    }

    public final void c(long j16, String str, String str2, String str3) {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("ActID", str3);
        jSONObject.put("appid", str2);
        String string = jSONObject.toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        g0 g0Var = g0.INSTANCE;
        Object[] objArr = new Object[8];
        objArr[0] = Integer.valueOf(w4.y(a3.f181960a) ? 0 : w4.q(a3.f181960a) ? 4 : w4.p(a3.f181960a) ? 3 : w4.o(a3.f181960a) ? 2 : 1);
        objArr[1] = 16;
        objArr[2] = 1601;
        objArr[3] = 1;
        objArr[4] = Long.valueOf(j16);
        objArr[5] = str;
        objArr[6] = "";
        objArr[7] = URLEncoder.encode(string, ProtocolPackage.ServerEncoding);
        g0Var.c(16099, objArr);
    }
}
