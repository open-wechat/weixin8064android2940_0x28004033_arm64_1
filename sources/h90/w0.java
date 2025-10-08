package h90;

import android.content.Context;
import com.tencent.midas.comm.log.util.APLogFileUtil;
import com.tencent.mm.autogen.mmdata.rpt.VoiceToTextChatInterfaceStruct;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.r2;
import com.tencent.mm.storage.y2;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import java.util.HashMap;

@cv4.b
/* loaded from: classes7.dex */
public final class w0 extends bv4.w implements i90.r0 {
    public void aa(Integer num, String str, Integer num2, Integer num3) {
        VoiceToTextChatInterfaceStruct voiceToTextChatInterfaceStruct = new VoiceToTextChatInterfaceStruct();
        voiceToTextChatInterfaceStruct.f58775d = num != null ? num.intValue() : 0L;
        if (str == null) {
            str = "";
        }
        voiceToTextChatInterfaceStruct.f58776e = voiceToTextChatInterfaceStruct.b("tips", str, true);
        voiceToTextChatInterfaceStruct.f58777f = num2 != null ? num2.intValue() : 0L;
        voiceToTextChatInterfaceStruct.f58778g = num3 != null ? num3.intValue() : 0L;
        voiceToTextChatInterfaceStruct.k();
        String strN = voiceToTextChatInterfaceStruct.n();
        kotlin.jvm.internal.o.f(strN, "toShowString(...)");
        m2.j("MicroMsg.ReportFeatureService", "report%s %s", 28807, wk5.i0.r(strN, APLogFileUtil.SEPARATOR_LINE, " ", false));
    }

    @Override // bv4.w
    public void onAccountInitialized(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        r2 r2VarD = rg0.j1.u().d();
        y2 y2Var = y2.USERINFO_CHATTING_SEND_BUTTON_LIKE_IOS_REPORT_NEW_INT;
        if (kotlin.jvm.internal.o.b(r2VarD.m(y2Var, 0), 0)) {
            boolean zN = rg0.j1.u().d().n(66832, false);
            HashMap map = new HashMap();
            map.put(TPReportKeys.LiveExKeys.LIVE_EX_DEFINATION_SWICH, Boolean.valueOf(zN));
            map.put("init_report", 1);
            ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).yc("independent_send_msg_setting_btn", "view_clk", map, 30529);
            rg0.j1.u().d().x(y2Var, 1);
        }
    }
}
