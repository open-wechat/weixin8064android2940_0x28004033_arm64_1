package p22;

import android.content.Intent;
import android.view.MenuItem;
import androidx.appcompat.app.AppCompatActivity;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.activity.poi.uic.u0;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.plugin.location.model.LocationInfo;
import com.tencent.mm.sdk.platformtools.b0;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.MMFragmentActivity;
import d05.z;
import fk2.f3;
import java.util.HashMap;
import kotlin.jvm.internal.o;
import lq1.v;
import nt0.w1;
import ph5.b1;
import pp2.f5;
import tw4.t4;
import tw4.u7;
import wq4.al2;
import wq4.kw5;

/* loaded from: classes2.dex */
public final class j implements t4 {

    /* renamed from: d */
    public final /* synthetic */ m f323769d;

    /* renamed from: e */
    public final /* synthetic */ kw5 f323770e;

    public j(m mVar, kw5 kw5Var) {
        this.f323769d = mVar;
        this.f323770e = kw5Var;
    }

    @Override // tw4.t4
    public final void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        int i17;
        String str;
        String str2;
        String string;
        String string2;
        m mVar = this.f323769d;
        long j16 = mVar.f323773f > 0 ? 1L : 0L;
        AppCompatActivity activity = mVar.f441035d;
        o.g(activity, "activity");
        String str3 = ((u0) z.f207384a.a(activity).a(u0.class)).f96286n;
        HashMap map = new HashMap();
        int itemId = menuItem.getItemId();
        String str4 = "";
        int i18 = 3;
        kw5 kw5Var = this.f323770e;
        if (itemId != 20002) {
            if (itemId == 20006) {
                mVar.f323774g.invoke();
                ((f5) n0.c(f5.class)).getClass();
                map.put("view_id", "click_report_addr_in_menu_in_poi_page");
                ((kq1.a) ((v) n0.c(v.class))).hc("view_clk", null, map, 27051);
                i18 = 2;
            } else if (itemId != 20007) {
                str = "view_clk";
                i18 = 1;
            } else {
                StringBuilder sb6 = new StringBuilder();
                if (kw5Var == null || (string = kw5Var.getString(3)) == null) {
                    string = "";
                }
                sb6.append(string);
                sb6.append(' ');
                if (kw5Var != null && (string2 = kw5Var.getString(4)) != null) {
                    str4 = string2;
                }
                sb6.append(str4);
                b0.e(sb6.toString());
                co.a.makeText(mVar.f441035d, R.string.st, 0).show();
            }
            str = "view_clk";
        } else {
            if (kw5Var == null) {
                u7.makeText(mVar.f441035d, R.string.f3u, 0).show();
                str = "view_clk";
                i17 = 1;
            } else {
                bv4.m mVarC = n0.c(f3.class);
                o.f(mVarC, "getService(...)");
                f3 f3Var = (f3) mVarC;
                com.tencent.mm.plugin.finder.activity.poi.ui.l lVar = com.tencent.mm.plugin.finder.activity.poi.ui.l.f96171f;
                AppCompatActivity context = mVar.f441035d;
                o.g(context, "context");
                jz jzVar = context instanceof MMFragmentActivity ? (jz) z.f207384a.a(context).a(jz.class) : null;
                al2 al2VarJ3 = jzVar != null ? jzVar.J3() : null;
                String string3 = kw5Var.getString(5);
                String stringExtra = mVar.f441035d.getIntent().getStringExtra("key_sns_feed_id");
                if (stringExtra == null) {
                    stringExtra = w1.s();
                }
                i17 = 1;
                str = "view_clk";
                f3.Ze(f3Var, lVar, j16, al2VarJ3, string3, str3, stringExtra, 0L, 64, null);
                LocationInfo locationInfo = new LocationInfo();
                locationInfo.f135915e = kw5Var.getFloat(1);
                locationInfo.f135916f = kw5Var.getFloat(0);
                locationInfo.f135920m = kw5Var.getString(3);
                locationInfo.f135918h = kw5Var.getString(4);
                locationInfo.f135923p = kw5Var.getString(5);
                locationInfo.f135922o = kw5Var.getInteger(6);
                locationInfo.f135925r = kw5Var.getString(17);
                locationInfo.f135926s = kw5Var.getString(18);
                locationInfo.f135927t = kw5Var.getString(19);
                locationInfo.f135928u = kw5Var.getFloat(20);
                locationInfo.f135917g = kw5Var.getInteger(8);
                Intent intent = new Intent();
                mVar.getClass();
                if (locationInfo.f135920m == null) {
                    str2 = "";
                    locationInfo.f135920m = str2;
                } else {
                    str2 = "";
                }
                StringBuilder sb7 = new StringBuilder("<msg><location x=\"");
                sb7.append(locationInfo.f135915e);
                sb7.append("\" y=\"");
                sb7.append(locationInfo.f135916f);
                sb7.append("\" scale=\"");
                sb7.append(locationInfo.f135917g);
                sb7.append("\" label=\"");
                sb7.append(x8.p(locationInfo.f135918h));
                sb7.append("\" poiname=\"");
                sb7.append(x8.p(locationInfo.f135920m));
                sb7.append("\" maptype=\"0\" poiid=\"");
                sb7.append(locationInfo.f135923p);
                sb7.append("\" isFromPoiList=\"");
                sb7.append(locationInfo.f135924q);
                sb7.append("\" poiCategoryTips=\"");
                String str5 = locationInfo.f135925r;
                if (str5 == null) {
                    str5 = str2;
                }
                sb7.append(str5);
                sb7.append("\" poiBusinessHour=\"");
                String str6 = locationInfo.f135926s;
                if (str6 == null) {
                    str6 = str2;
                }
                sb7.append(str6);
                sb7.append("\" poiPhone=\"");
                String str7 = locationInfo.f135927t;
                if (str7 == null) {
                    str7 = str2;
                }
                sb7.append(str7);
                sb7.append("\" poiPriceTips=\"");
                sb7.append(locationInfo.f135928u);
                sb7.append("\" buildingId=\"");
                sb7.append(locationInfo.f135929v);
                sb7.append("\" floorName=\"");
                sb7.append(locationInfo.f135930w);
                sb7.append("\" /></msg>");
                intent.putExtra("Retr_Msg_content", sb7.toString());
                intent.putExtra("Retr_Msg_Type", 9);
                oq4.l.u(mVar.f441035d, ".ui.transmit.MsgRetransmitUI", intent, null);
            }
            i18 = i17;
        }
        mVar.w("poi_forward_actionsheet", str, b1.d(new oh5.l("click_actionsheet_button", Integer.valueOf(i18))));
    }
}
