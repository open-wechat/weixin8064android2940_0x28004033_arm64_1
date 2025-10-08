package p22;

import android.content.Intent;
import android.view.MenuItem;
import androidx.appcompat.app.AppCompatActivity;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.activity.poi.uic.u0;
import com.tencent.mm.plugin.finder.assist.a7;
import com.tencent.mm.plugin.finder.assist.r7;
import com.tencent.mm.plugin.finder.assist.z6;
import com.tencent.mm.plugin.finder.view.je;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.MMFragmentActivity;
import d05.z;
import fk2.f3;
import kotlin.jvm.internal.o;
import nt0.w1;
import org.json.JSONException;
import org.json.JSONObject;
import pp2.h4;
import q90.z4;
import r90.s4;
import rn0.q;
import tw4.t4;
import tw4.u7;
import wk5.i0;
import wq4.al2;
import wq4.fx4;
import wq4.kw5;
import wq4.nx4;
import wq4.vm2;
import wq4.yw4;
import wq4.zg2;
import wq4.zw5;

/* loaded from: classes2.dex */
public final class e implements t4 {

    /* renamed from: d */
    public final /* synthetic */ h f323762d;

    /* renamed from: e */
    public final /* synthetic */ kw5 f323763e;

    public e(h hVar, kw5 kw5Var) {
        this.f323762d = hVar;
        this.f323763e = kw5Var;
    }

    @Override // tw4.t4
    public final void onMMMenuItemSelected(MenuItem menuItem, int i16) throws JSONException {
        int i17;
        al2 al2VarJ3;
        int i18;
        al2 al2VarJ32;
        nx4 nx4Var;
        zw5 zw5Var;
        fx4 fx4Var;
        yw4 yw4Var;
        zw5 zw5Var2;
        fx4 fx4Var2;
        yw4 yw4Var2;
        h hVar = this.f323762d;
        zg2 zg2Var = hVar.f323766f;
        String str = (zg2Var == null || (zw5Var2 = (zw5) zg2Var.getCustom(4)) == null || (fx4Var2 = zw5Var2.f416444d) == null || (yw4Var2 = fx4Var2.f399475d) == null) ? null : yw4Var2.f415576e;
        String str2 = str == null ? "" : str;
        zg2 zg2Var2 = hVar.f323766f;
        String str3 = (zg2Var2 == null || (zw5Var = (zw5) zg2Var2.getCustom(4)) == null || (fx4Var = zw5Var.f416444d) == null || (yw4Var = fx4Var.f399475d) == null) ? null : yw4Var.f415580i;
        String str4 = str3 == null ? "" : str3;
        int integer = zg2Var2 != null ? zg2Var2.getInteger(8) : 0;
        long j16 = integer > 0 ? 1L : 0L;
        AppCompatActivity context = hVar.f441035d;
        o.g(context, "activity");
        z zVar = z.f207384a;
        String str5 = ((u0) zVar.a(context).a(u0.class)).f96286n;
        int itemId = menuItem.getItemId();
        xp2.d dVar = xp2.d.f425846a;
        r7 r7Var = r7.f97042a;
        int i19 = integer;
        String str6 = str2;
        kw5 kw5Var = this.f323763e;
        switch (itemId) {
            case 20002:
                if (kw5Var != null) {
                    bv4.m mVarC = n0.c(f3.class);
                    o.f(mVarC, "getService(...)");
                    f3 f3Var = (f3) mVarC;
                    com.tencent.mm.plugin.finder.activity.poi.ui.l lVar = com.tencent.mm.plugin.finder.activity.poi.ui.l.f96171f;
                    o.g(context, "context");
                    jz jzVar = context instanceof MMFragmentActivity ? (jz) zVar.a(context).a(jz.class) : null;
                    if (jzVar != null) {
                        al2VarJ3 = jzVar.J3();
                        i17 = 5;
                    } else {
                        i17 = 5;
                        al2VarJ3 = null;
                    }
                    String string = kw5Var.getString(i17);
                    String stringExtra = context.getIntent().getStringExtra("key_sns_feed_id");
                    if (stringExtra == null) {
                        stringExtra = w1.s();
                    }
                    f3.Ze(f3Var, lVar, j16, al2VarJ3, string, str5, stringExtra, 0L, 64, null);
                    MMActivity mMActivity = context instanceof MMActivity ? (MMActivity) context : null;
                    if (mMActivity != null) {
                        String strW = hVar.w();
                        if (!dVar.a(oa.a.SHARE)) {
                            q qVar = new q();
                            pp2.k kVar = new pp2.k();
                            kVar.f329492b = r7Var.h(kw5Var, str4, strW, str6, i19);
                            qVar.f(kVar);
                            qVar.f347435i = 75;
                            qVar.A2 = 2;
                            qVar.f347423f = a3.f181960a.getString(R.string.giz);
                            qVar.f347439j = a3.f181960a.getString(R.string.gj0);
                            Intent intent = new Intent();
                            intent.putExtra("Retr_Msg_Type", 28);
                            intent.putExtra("Multi_Retr", true);
                            intent.putExtra("Retr_Msg_content", q.t(qVar, null, null));
                            intent.putExtra("Retr_go_to_chattingUI", false);
                            intent.putExtra("Retr_show_success_tips", true);
                            oq4.l.w(mMActivity, ".ui.transmit.MsgRetransmitUI", intent, 1001, new z6(kVar));
                            break;
                        }
                    }
                } else {
                    u7.makeText(context, R.string.f3u, 0).show();
                    break;
                }
                break;
            case 20003:
                if (kw5Var != null) {
                    bv4.m mVarC2 = n0.c(f3.class);
                    o.f(mVarC2, "getService(...)");
                    f3 f3Var2 = (f3) mVarC2;
                    com.tencent.mm.plugin.finder.activity.poi.ui.l lVar2 = com.tencent.mm.plugin.finder.activity.poi.ui.l.f96172g;
                    o.g(context, "context");
                    jz jzVar2 = context instanceof MMFragmentActivity ? (jz) zVar.a(context).a(jz.class) : null;
                    if (jzVar2 != null) {
                        al2VarJ32 = jzVar2.J3();
                        i18 = 5;
                    } else {
                        i18 = 5;
                        al2VarJ32 = null;
                    }
                    String string2 = kw5Var.getString(i18);
                    String stringExtra2 = context.getIntent().getStringExtra("key_sns_feed_id");
                    if (stringExtra2 == null) {
                        stringExtra2 = w1.s();
                    }
                    f3.Ze(f3Var2, lVar2, j16, al2VarJ32, string2, str5, stringExtra2, 0L, 64, null);
                    MMActivity mMActivity2 = context instanceof MMActivity ? (MMActivity) context : null;
                    if (mMActivity2 != null) {
                        String strW2 = hVar.w();
                        if (!dVar.a(oa.a.SHARE)) {
                            Intent intent2 = new Intent();
                            ((z4) ((s4) n0.c(s4.class))).getClass();
                            SnsMethodCalculate.markStartTimeMs("createSnsFinderSharePoi", "com.tencent.mm.feature.sns.SnsShareObjectService");
                            new vm2();
                            SnsMethodCalculate.markEndTimeMs("createSnsFinderSharePoi", "com.tencent.mm.feature.sns.SnsShareObjectService");
                            intent2.putExtra("ksnsupload_finder_poi_xml", h4.a(2, h4.g(r7Var.h(kw5Var, str4, strW2, str6, i19))));
                            intent2.putExtra("Ksnsupload_type", 29);
                            intent2.putExtra("need_result", true);
                            oq4.l.w(mMActivity2, ".plugin.sns.ui.SnsUploadUI", intent2, 1002, new a7(mMActivity2));
                            break;
                        }
                    }
                } else {
                    u7.makeText(context, R.string.f3v, 0).show();
                    break;
                }
                break;
            case 20005:
                new je(context).setPoiPrepare(zg2Var2 != null ? (nx4) zg2Var2.getCustom(9) : null);
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("click_option", "channelclaim");
                bv4.m mVarC3 = n0.c(f3.class);
                o.f(mVarC3, "getService(...)");
                f3 f3Var3 = (f3) mVarC3;
                String string3 = jSONObject.toString();
                o.f(string3, "toString(...)");
                String strR = i0.r(string3, ",", ";", false);
                o.g(context, "context");
                jz jzVar3 = context instanceof MMFragmentActivity ? (jz) zVar.a(context).a(jz.class) : null;
                f3.Ma(f3Var3, 1, "poi_detail_panel", strR, jzVar3 != null ? jzVar3.J3() : null, null, 16, null);
                break;
            case 20006:
                if (zg2Var2 != null && (nx4Var = (nx4) zg2Var2.getCustom(9)) != null) {
                    Intent intent3 = new Intent();
                    intent3.putExtra("rawUrl", nx4Var.getString(6));
                    oq4.l.j(context, "webview", ".ui.tools.WebViewUI", intent3, null);
                    break;
                }
                break;
        }
    }
}
