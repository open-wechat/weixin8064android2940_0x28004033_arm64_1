package f73;

import com.tencent.mm.plugin.report.kvdata.HeavyDetailInfo;
import com.tencent.mm.plugin.report.kvdata.log_14375;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.r2;
import com.tencent.mm.storage.y2;
import com.tencent.mm.vfs.w6;
import com.tencent.youtu.sdkkitframework.common.StateEvent;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes11.dex */
public class w1 extends de5.b {

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ g2 f226573e;

    public w1(g2 g2Var) {
        this.f226573e = g2Var;
    }

    @Override // de5.g
    public String getKey() {
        return "reportHeavyUser";
    }

    @Override // java.lang.Runnable
    public void run() throws JSONException, IllegalAccessException, IllegalArgumentException {
        m2.j("MicroMsg.SubCoreBaseMonitor", "summerhv reportHeavyUserRunnable run", null);
        if (!rg0.j1.a() || this.f226573e.f226420x == 0) {
            return;
        }
        rg0.j1.i();
        r2 r2VarD = rg0.j1.u().d();
        y2 y2Var = y2.USERINFO_HEAVY_USER_REPORT_TIME_LONG;
        long jLongValue = ((Long) r2VarD.m(y2Var, 0L)).longValue();
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - jLongValue > 86400000 || jLongValue > jCurrentTimeMillis) {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(509L, 17L, 1L, true);
            rg0.j1.i();
            rg0.j1.u().d().x(y2Var, Long.valueOf(jCurrentTimeMillis));
            rg0.j1.i();
            long jLongValue2 = ((Long) rg0.j1.u().d().m(y2.USERINFO_HEAVY_USER_FLAG_LONG, 0L)).longValue();
            log_14375 log_14375Var = new log_14375();
            log_14375Var.type_ = 4;
            HeavyDetailInfo heavyDetailInfo = new HeavyDetailInfo();
            log_14375Var.heavyDetailInfo_ = heavyDetailInfo;
            heavyDetailInfo.flag_ = jLongValue2;
            rg0.j1.i();
            long jLongValue3 = ((Long) rg0.j1.u().d().m(y2.USERINFO_HEAVY_USER_REPORT_TYPE_SD_FILE_SIZE_LONG, 0L)).longValue();
            heavyDetailInfo.sdFileSize_ = jLongValue3;
            String str = ("" + jLongValue2) + ";" + jLongValue3;
            rg0.j1.i();
            long jLongValue4 = ((Long) rg0.j1.u().d().m(y2.USERINFO_HEAVY_USER_REPORT_TYPE_SD_FILE_RATIO_LONG, 0L)).longValue();
            heavyDetailInfo.sdFileRatio_ = jLongValue4;
            String str2 = str + ";" + jLongValue4;
            rg0.j1.i();
            long jLongValue5 = ((Long) rg0.j1.u().d().m(y2.USERINFO_HEAVY_USER_REPORT_TYPE_DB_SIZE_LONG, 0L)).longValue();
            heavyDetailInfo.dbSize_ = jLongValue5;
            String str3 = str2 + ";" + jLongValue5;
            rg0.j1.i();
            long jLongValue6 = ((Long) rg0.j1.u().d().m(y2.USERINFO_HEAVY_USER_REPORT_TYPE_DB_MESSAGE_LONG, 0L)).longValue();
            heavyDetailInfo.message_ = jLongValue6;
            String str4 = str3 + ";" + jLongValue6;
            rg0.j1.i();
            long jLongValue7 = ((Long) rg0.j1.u().d().m(y2.USERINFO_HEAVY_USER_REPORT_TYPE_DB_CONVERSATION_LONG, 0L)).longValue();
            heavyDetailInfo.conversation_ = jLongValue7;
            String str5 = str4 + ";" + jLongValue7;
            rg0.j1.i();
            long jLongValue8 = ((Long) rg0.j1.u().d().m(y2.USERINFO_HEAVY_USER_REPORT_TYPE_DB_CONTACT_LONG, 0L)).longValue();
            heavyDetailInfo.contact_ = jLongValue8;
            String str6 = str5 + ";" + jLongValue8;
            rg0.j1.i();
            long jLongValue9 = ((Long) rg0.j1.u().d().m(y2.USERINFO_HEAVY_USER_REPORT_TYPE_DB_CHATROOM_LONG, 0L)).longValue();
            heavyDetailInfo.chatroom_ = jLongValue9;
            String str7 = str6 + ";" + jLongValue9;
            rg0.j1.i();
            long jLongValue10 = ((Long) rg0.j1.u().d().m(y2.USERINFO_HEAVY_USER_REPORT_TYPE_FAV_DB_SIZE_LONG, 0L)).longValue();
            heavyDetailInfo.favDbSize_ = jLongValue10;
            String str8 = str7 + ";" + jLongValue10;
            a3.f181960a.getSharedPreferences("heavyDetailInfo", 0).edit().putLong("sdFileSize", heavyDetailInfo.sdFileSize_).putLong("sdFileRatio", heavyDetailInfo.sdFileRatio_).putLong("dbSize", heavyDetailInfo.dbSize_).putLong(StateEvent.Name.MESSAGE, heavyDetailInfo.message_).putLong("conversation", heavyDetailInfo.conversation_).putLong("contact", heavyDetailInfo.contact_).putLong("chatroom", heavyDetailInfo.chatroom_).putLong("favDbSize", heavyDetailInfo.favDbSize_).putLong("flag", heavyDetailInfo.flag_).apply();
            try {
                w6.S(rg0.j1.u().h() + "heavyDetailInfo", new JSONObject().put("sdFileSize", heavyDetailInfo.sdFileSize_).put("sdFileRatio", heavyDetailInfo.sdFileRatio_).put("dbSize", heavyDetailInfo.dbSize_).put(StateEvent.Name.MESSAGE, heavyDetailInfo.message_).put("conversation", heavyDetailInfo.conversation_).put("contact", heavyDetailInfo.contact_).put("chatroom", heavyDetailInfo.chatroom_).put("favDbSize", heavyDetailInfo.favDbSize_).put("flag", heavyDetailInfo.flag_).toString().getBytes());
            } catch (JSONException unused) {
                m2.e("MicroMsg.SubCoreBaseMonitor", "Failed to write heavyDetailInfo", null);
            }
            com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
            g0Var.g(13778, false, false, true, 4, 1, str8);
            g0Var.H(14375, log_14375Var, false, false);
            m2.j("MicroMsg.SubCoreBaseMonitor", "summerhv reportHeavyUser report heavy result[%s]", str8);
        }
    }
}
