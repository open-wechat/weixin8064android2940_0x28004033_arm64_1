package uz4;

import android.content.res.Resources;
import android.view.View;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.i8;
import com.tencent.mm.ui.chatting.viewitems.en;
import gl.l4;
import java.util.Map;

/* loaded from: classes9.dex */
public final class f extends f0 {

    /* renamed from: i, reason: collision with root package name */
    public static final /* synthetic */ int f377205i = 0;

    /* renamed from: h, reason: collision with root package name */
    public final String f377206h = "FinderLiveGameTeamUpNotifyTmpl";

    @Override // uz4.f0, uz4.h0
    public void a(en enVar, Map values, i8 i8Var, nx4.c ui6) throws Resources.NotFoundException {
        kotlin.jvm.internal.o.g(values, "values");
        kotlin.jvm.internal.o.g(ui6, "ui");
        i iVar = enVar != null ? (i) enVar.a("TipsTempl_GamePurchaseTeamUp_Live") : null;
        String str = (String) values.get(".msg.appmsg.extinfo.notifymsg.tipsinfo.object_id");
        boolean z16 = x8.f182599a;
        if (str == null) {
            str = "";
        }
        long jY = ah0.v.Y(str);
        String str2 = (String) values.get(".msg.appmsg.extinfo.notifymsg.tipsinfo.live_id");
        if (str2 == null) {
            str2 = "";
        }
        long jY2 = ah0.v.Y(str2);
        String str3 = (String) values.get(".msg.appmsg.extinfo.notifymsg.tipsinfo.object_nonce_id");
        String str4 = str3 == null ? "" : str3;
        String str5 = (String) values.get(".msg.appmsg.extinfo.notifymsg.tipsinfo.tips_id");
        String str6 = str5 == null ? "" : str5;
        String str7 = (String) values.get(".msg.appmsg.extinfo.notifymsg.tipsinfo.notice_id");
        String str8 = str7 == null ? "" : str7;
        String str9 = (String) values.get(".msg.appmsg.extinfo.notifymsg.tipsinfo.finder_username");
        String str10 = str9 == null ? "" : str9;
        String str11 = (String) values.get(".msg.appmsg.extinfo.notifymsg.tipsinfo.msg_type");
        String str12 = str11 != null ? str11 : "";
        boolean z17 = f0.f377207g.getBoolean(str10.concat("_game_team"), false);
        m2.j(this.f377206h, "msgType: " + str12 + ", " + x8.D1(str12, 0), null);
        String str13 = str10;
        i iVar2 = iVar;
        f(values, ".msg.appmsg.extinfo.notifymsg", iVar, z17, "", str8, ui6, jY, jY2, str4, i8Var, str13, str6, x8.D1(str12, 0));
        View view = iVar2.f377227e;
        if (view != null) {
            view.setOnClickListener(new e(this, ui6, str13, values, ".msg.appmsg.extinfo.notifymsg", jY2, jY, iVar2));
        }
    }

    @Override // uz4.f0
    public String d() {
        return this.f377206h;
    }

    @Override // uz4.f0
    public void e(String str, long j16, long j17, l4 info, long j18, String tipsId, String noticeId, i iVar, String str2, int i16, String str3) {
        kotlin.jvm.internal.o.g(info, "info");
        kotlin.jvm.internal.o.g(tipsId, "tipsId");
        kotlin.jvm.internal.o.g(noticeId, "noticeId");
    }
}
