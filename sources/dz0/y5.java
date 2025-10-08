package dz0;

import android.provider.Settings;
import com.tencent.mm.autogen.events.MusicPostSelectEvent;
import com.tencent.mm.autogen.mmdata.rpt.FinderStreamTrackStruct;
import com.tencent.mm.plugin.finder.viewmodel.component.di;
import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import dl.jk;
import java.util.Arrays;
import nt0.kc;
import org.json.JSONException;
import org.json.JSONObject;
import tq4.lf;

/* loaded from: classes9.dex */
public final class y5 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ w6 f217528d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y5(w6 w6Var) {
        super(0);
        this.f217528d = w6Var;
    }

    @Override // di5.a
    public Object invoke() throws JSONException {
        boolean z16;
        sp2.h hVar = new sp2.h();
        com.tencent.mm.storage.r2 r2VarD = rg0.j1.u().d();
        com.tencent.mm.storage.y2 y2Var = com.tencent.mm.storage.y2.USERINFO_FINDER_LAST_WX_VERSION_STRING_SYNC;
        String strV = r2VarD.v(y2Var, "");
        boolean zB = kotlin.jvm.internal.o.b(com.tencent.mm.sdk.platformtools.z.f182622g, strV);
        String str = sp2.h.f357894b;
        if (zB) {
            z16 = false;
        } else {
            com.tencent.mm.sdk.platformtools.m2.j(str, "change version " + strV + " => " + com.tencent.mm.sdk.platformtools.z.f182622g, null);
            rg0.j1.u().d().x(y2Var, com.tencent.mm.sdk.platformtools.z.f182622g);
            z16 = true;
        }
        com.tencent.mm.storage.r2 r2VarD2 = rg0.j1.u().d();
        com.tencent.mm.storage.y2 y2Var2 = com.tencent.mm.storage.y2.USERINFO_FINDER_LAST_WX_VERSION2_STRING_SYNC;
        String strV2 = r2VarD2.v(y2Var2, "");
        String str2 = String.format("%08x", Arrays.copyOf(new Object[]{Integer.valueOf(lf.f366626g)}, 1));
        kotlin.jvm.internal.o.f(str2, "format(...)");
        if (!kotlin.jvm.internal.o.b(str2, strV2)) {
            com.tencent.mm.sdk.platformtools.m2.j(str, "change wechatv " + strV2 + " => " + str2, null);
            rg0.j1.u().d().x(y2Var2, str2);
            z16 = true;
        }
        com.tencent.mm.storage.r2 r2VarD3 = rg0.j1.u().d();
        com.tencent.mm.storage.y2 y2Var3 = com.tencent.mm.storage.y2.USERINFO_FINDER_LAST_WX_TAG_STRING_SYNC;
        String strV3 = r2VarD3.v(y2Var3, "");
        if (!kotlin.jvm.internal.o.b(com.tencent.mm.sdk.platformtools.z.f182616a, strV3)) {
            com.tencent.mm.sdk.platformtools.m2.j(str, "change tag " + strV3 + " => " + com.tencent.mm.sdk.platformtools.z.f182616a, null);
            rg0.j1.u().d().x(y2Var3, com.tencent.mm.sdk.platformtools.z.f182616a);
            z16 = true;
        }
        if (z16) {
            kotlin.jvm.internal.o.d(strV);
            kotlin.jvm.internal.o.d(strV2);
            kotlin.jvm.internal.o.d(strV3);
            hVar.f357895a.a();
            FinderStreamTrackStruct finderStreamTrackStruct = new FinderStreamTrackStruct();
            finderStreamTrackStruct.f55033d = 8;
            finderStreamTrackStruct.f55034e = 10000L;
            finderStreamTrackStruct.f55035f = finderStreamTrackStruct.b("actionName", "wx_change", true);
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("lastVersion", strV);
            jSONObject.put("lastVersion2", strV2);
            jSONObject.put("lastTag", strV3);
            jSONObject.put("ver", com.tencent.mm.sdk.platformtools.z.f182622g);
            jSONObject.put("ver_init", vj0.a.f383343c);
            String str3 = String.format("%08x", Arrays.copyOf(new Object[]{Integer.valueOf(lf.f366626g)}, 1));
            kotlin.jvm.internal.o.f(str3, "format(...)");
            jSONObject.put("CLIENT_VERSION", str3);
            jSONObject.put("tag", com.tencent.mm.sdk.platformtools.z.f182616a);
            jSONObject.put("rev", com.tencent.mm.sdk.platformtools.z.f182620e);
            String string = jSONObject.toString();
            kotlin.jvm.internal.o.f(string, "toString(...)");
            finderStreamTrackStruct.f55036g = finderStreamTrackStruct.b("actionExt", wk5.i0.r(string, ",", ";", false), true);
            finderStreamTrackStruct.f55042m = kc.a();
            finderStreamTrackStruct.f55037h = 0;
            JSONObject jSONObject2 = new JSONObject();
            String strA = com.tencent.mm.sdk.platformtools.z.a();
            jSONObject2.put("result", strA != null ? wk5.i0.r(strA, "\n", ";", false) : null);
            String string2 = jSONObject2.toString();
            kotlin.jvm.internal.o.f(string2, "toString(...)");
            finderStreamTrackStruct.f55038i = finderStreamTrackStruct.b("resultExt", wk5.i0.r(string2, ",", ";", false), true);
            finderStreamTrackStruct.f55039j = 0;
            finderStreamTrackStruct.f55041l = 0L;
            q12.b bVarV2 = k12.a.v2(k12.b.f285577e, false, 1, null);
            String str4 = bVarV2 != null ? bVarV2.field_nickname : null;
            finderStreamTrackStruct.f55040k = finderStreamTrackStruct.b("snn", str4 != null ? str4 : "", true);
            com.tencent.mm.sdk.platformtools.m2.j(str, "report value " + finderStreamTrackStruct.n(), null);
            finderStreamTrackStruct.k();
        }
        com.tencent.mm.plugin.finder.assist.a2 a2Var = com.tencent.mm.plugin.finder.assist.a2.f96508a;
        com.tencent.mm.sdk.platformtools.r4 r4VarG = com.tencent.mm.sdk.platformtools.r4.G();
        for (com.tencent.mm.plugin.finder.assist.z1 z1Var : com.tencent.mm.plugin.finder.assist.a2.f96510c) {
            kotlin.jvm.internal.o.d(r4VarG);
            z1Var.getClass();
            String str5 = z1Var.f97241c;
            if (r4VarG.getLong(str5, 0L) != 0) {
                r4VarG.putLong(str5, 0L);
                com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderCrashChecker", "clean " + str5, null);
                com.tencent.mm.plugin.report.service.g0.INSTANCE.B(z1Var.f97239a, z1Var.f97240b, 1L);
                com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderCrashChecker", "check " + str5 + ", hit!", null);
            }
        }
        w6 w6Var = this.f217528d;
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderDraftStorage", "clearInvalidData DELETE FROM FinderDraftItem WHERE finderItem IS NULL, succ:" + w6Var.Wc().f214855i.i("FinderDraftItem", "DELETE FROM FinderDraftItem WHERE finderItem IS NULL"), null);
        di.H = Settings.System.getInt(com.tencent.mm.sdk.platformtools.a3.f181960a.getContentResolver(), "accelerometer_rotation", 1) == 1;
        com.tencent.mm.sdk.platformtools.m2.j("FinderVideoOrientationUIC", "checkSysAllowRotate: systemEnableLandscape = " + di.H, null);
        final com.tencent.mm.plugin.finder.assist.q3 q3Var = (com.tencent.mm.plugin.finder.assist.q3) ((oh5.n) w6Var.f217489x0).getValue();
        q3Var.a();
        final com.tencent.mm.app.b0 b0Var = com.tencent.mm.app.b0.f50648d;
        new IListener<MusicPostSelectEvent>(b0Var) { // from class: com.tencent.mm.plugin.finder.assist.FinderLiteAppStoreHelper$registerStoreMethod$1
            {
                this.__eventId = 1366460297;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) throws JSONException {
                JSONObject jSONObject3;
                MusicPostSelectEvent event = (MusicPostSelectEvent) iEvent;
                kotlin.jvm.internal.o.g(event, "event");
                q3 q3Var2 = q3Var;
                q3Var2.a();
                StringBuilder sb6 = new StringBuilder("MusicPostSelectEvent callback: url=");
                jk jkVar = event.f51858g;
                sb6.append(jkVar.f213282a);
                sb6.append(", isCancel=");
                sb6.append(jkVar.f213284c);
                sb6.append(", errCode=");
                sb6.append(jkVar.f213285d);
                com.tencent.mm.sdk.platformtools.m2.j("FinderLiteAppStoreUtils", sb6.toString(), null);
                if (jkVar.f213285d != 0) {
                    jSONObject3 = new JSONObject();
                    jSONObject3.put("errCode", jkVar.f213285d);
                    jSONObject3.put("errMsg", "");
                    jSONObject3.put("audioUrl", "");
                    jSONObject3.put("isCancel", 0);
                } else {
                    jSONObject3 = new JSONObject();
                    jSONObject3.put("errCode", 0);
                    jSONObject3.put("errMsg", "");
                    String str6 = jkVar.f213282a;
                    jSONObject3.put("audioUrl", str6 != null ? str6 : "");
                    jSONObject3.put("isCancel", jkVar.f213284c ? 1 : 0);
                    jSONObject3.put("duration", jkVar.f213286e);
                    jSONObject3.put(FFmpegMetadataRetriever.METADATA_KEY_FILESIZE, jkVar.f213287f);
                    long j16 = jkVar.f213283b;
                    if (j16 != 0) {
                        jSONObject3.put("feedId", ah0.v.t(j16));
                    }
                }
                com.tencent.mm.plugin.lite.s sVar = q3Var2.f97010a;
                if (sVar != null) {
                    p3 p3Var = q3Var2.f97011b;
                    sVar.c(p3Var != null ? p3Var.f96973a : 0L, p3Var != null ? p3Var.f96974b : 0, jSONObject3.toString());
                }
                return false;
            }
        }.alive();
        return oh5.f0.f319900a;
    }
}
