package com.tencent.mm.plugin.datareport.cgi;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.HashMap;

/* loaded from: classes9.dex */
public class h {

    /* renamed from: b */
    public static h f91283b;

    /* renamed from: a */
    public final HashMap f91284a;

    public h() {
        HashMap map = new HashMap();
        this.f91284a = map;
        map.put("1:finder_feed_item_view:view_unexp", "clicfg_finder_stats_cgi_report");
        map.put("1:share_menu:view_clk", "clicfg_finder_stats_cgi_report");
        map.put("1:no_interest:view_clk", "clicfg_finder_stats_cgi_report");
        map.put("1:feed_avatar:view_clk", "clicfg_finder_stats_cgi_report");
        map.put("1:finder_comment_view:enter_comment", "clicfg_finder_stats_cgi_report");
        map.put("1:feed_living_item:view_clk", "clicfg_finder_stats_cgi_report");
        map.put("16:1123:session_in", "clicfg_livetips_session3_report");
        map.put("16:1123:session_out", "clicfg_livetips_session3_report");
        map.put("16:1003:page_in", "clicfg_livetips_session3_report");
        map.put("16:1001:page_in", "clicfg_livetips_session3_report");
        map.put("16:app_in:app_in", "clicfg_livetips_session3_report");
        map.put("16:live_notify_get_config:live_notify_get_config", "clicfg_livetips_session3_report");
        a();
    }

    public void a() {
        String strJ = qy1.d.g().j("clicfg_data_report_sdk_cgi_controll", "", false, false);
        if (x8.K0(strJ)) {
            return;
        }
        try {
            String[] strArrSplit = strJ.split(";");
            if (strArrSplit == null || strArrSplit.length <= 0) {
                return;
            }
            for (String str : strArrSplit) {
                String[] strArrSplit2 = str.split("@");
                this.f91284a.put(strArrSplit2[0], strArrSplit2[1]);
            }
        } catch (Exception e16) {
            m2.e("MicroMsg.DataReportController", "read expt config error [%s] [%s]", strJ, e16.toString());
        }
    }
}
