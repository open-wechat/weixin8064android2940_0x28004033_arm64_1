package dp3;

import android.content.Context;
import android.os.Looper;
import bv4.n0;
import com.tencent.mm.autogen.events.RevokeHistoryInjoinRoomMsgEvent;
import com.tencent.mm.modelbase.p0;
import com.tencent.mm.modelbase.q0;
import com.tencent.mm.plugin.messenger.foundation.u1;
import com.tencent.mm.pluginsdk.ui.span.a0;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.d3;
import com.tencent.mm.storage.e2;
import com.tencent.mm.storage.i8;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import nt0.g9;
import nt0.w1;
import r53.a4;
import r53.i3;
import rg0.j1;
import x90.x;

/* loaded from: classes4.dex */
public class e implements a4 {

    /* renamed from: d, reason: collision with root package name */
    public static final Pattern f215293d = Pattern.compile("\\$\\{(.+)\\}");

    public static CharSequence b(String str, String str2, boolean z16) {
        String strI0;
        j1.i();
        d3 d3VarN = ((u1) ((i3) j1.s(i3.class))).fa().n(str2, true);
        if (!z16 || x8.K0(d3VarN.F0())) {
            String strH1 = d3VarN.h1();
            e2 e2VarG0 = ((zn1.a) ((ao1.f) j1.s(ao1.f.class))).a().G0(str);
            strI0 = e2VarG0 == null ? null : e2VarG0.I0(strH1);
        } else {
            strI0 = d3VarN.F0();
        }
        if (x8.K0(strI0)) {
            strI0 = d3VarN.F0();
        }
        if (x8.K0(strI0)) {
            strI0 = d3VarN.k2();
        }
        if (x8.K0(strI0)) {
            strI0 = d3VarN.h1();
        }
        x xVar = (x) n0.c(x.class);
        Context context = a3.f181960a;
        ((w90.e) xVar).getClass();
        return a0.i(context, strI0);
    }

    @Override // r53.a4
    public q0 B6(String str, Map map, p0 p0Var) {
        boolean z16;
        boolean z17 = x8.f182599a;
        String str2 = "";
        if ((str == null ? "" : str).equals("revokehistoryinjoinroommsg") && map != null) {
            try {
                if (map.containsKey(".sysmsg.revokehistoryinjoinroommsg.historyid")) {
                    String str3 = (String) map.get(".sysmsg.revokehistoryinjoinroommsg.historyid");
                    if (str3 == null) {
                        str3 = "";
                    }
                    String strTrim = str3.trim();
                    String str4 = (String) map.get(".sysmsg.revokehistoryinjoinroommsg.roomname");
                    if (str4 == null) {
                        str4 = "";
                    }
                    String strTrim2 = str4.trim();
                    String str5 = (String) map.get(".sysmsg.revokehistoryinjoinroommsg.template");
                    if (str5 == null) {
                        str5 = "";
                    }
                    String strTrim3 = str5.trim();
                    String str6 = (String) map.get(".sysmsg.revokehistoryinjoinroommsg.inviterusername");
                    if (str6 != null) {
                        str2 = str6;
                    }
                    String strTrim4 = str2.trim();
                    int iO = x8.O((String) map.get(".sysmsg.revokehistoryinjoinroommsg.oper"), 0);
                    if (iO == 1 || (iO == 2 && !x8.D0(strTrim4, w1.s()))) {
                        i8 i8VarG0 = ((zo3.e) n0.c(zo3.e.class)).aa().G0(strTrim);
                        m2.j("MicroMsg.recordSelect.RevokeHistoryInjoinRoomMsgNewXmlConsumer", "historyId:%s deleteRelatedMsgs res:%s", strTrim, Boolean.valueOf(((zo3.e) n0.c(zo3.e.class)).aa().x0(strTrim)));
                        i8VarG0.t1(i8VarG0.F | 4096);
                        ((u1) ((i3) j1.s(i3.class))).Ka().vb(i8VarG0.getMsgId(), i8VarG0, true);
                        RevokeHistoryInjoinRoomMsgEvent revokeHistoryInjoinRoomMsgEvent = new RevokeHistoryInjoinRoomMsgEvent();
                        revokeHistoryInjoinRoomMsgEvent.f52059g.f212512a = i8VarG0.getMsgId();
                        revokeHistoryInjoinRoomMsgEvent.b(Looper.getMainLooper());
                        z16 = true;
                    } else {
                        z16 = false;
                    }
                    Matcher matcher = f215293d.matcher(strTrim3);
                    if (matcher.find()) {
                        String strGroup = matcher.group(0);
                        if (!x8.K0(strGroup) && strGroup.length() > 3) {
                            strTrim3 = strTrim3.replace(strGroup, b(strTrim2, strGroup.substring(2, strGroup.length() - 1), true));
                        }
                    }
                    i8 i8Var = new i8();
                    i8Var.p1(0);
                    i8Var.G1(strTrim2);
                    i8Var.C1(3);
                    i8Var.g1(strTrim3);
                    i8Var.h1(g9.m(strTrim2, System.currentTimeMillis() / 1000));
                    i8Var.setType(10000);
                    i8Var.i1(i8Var.F0() | 8);
                    m2.j("MicroMsg.recordSelect.RevokeHistoryInjoinRoomMsgNewXmlConsumer", "consumeNewXml roomName:%s oper:%s historyId:%s template msgId:%s inviterUsername:%s revokeHistroy:%s", strTrim2, Integer.valueOf(iO), strTrim, Long.valueOf(g9.x(i8Var)), strTrim4, Boolean.valueOf(z16));
                } else {
                    m2.j("MicroMsg.recordSelect.RevokeHistoryInjoinRoomMsgNewXmlConsumer", "no contains historyid", null);
                }
            } catch (Exception e16) {
                m2.e("MicroMsg.recordSelect.RevokeHistoryInjoinRoomMsgNewXmlConsumer", "consumeNewXml Exception:%s %s", e16.getClass().getSimpleName(), e16.getMessage());
            }
        }
        return null;
    }
}
