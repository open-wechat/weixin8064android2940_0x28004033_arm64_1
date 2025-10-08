package ea1;

import android.content.Context;
import android.content.Intent;
import bv4.n0;
import bv4.w;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.da;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.y2;
import j11.h0;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import nt0.kc;
import rg0.j1;

@cv4.b
/* loaded from: classes7.dex */
public final class c extends w implements h0 {

    /* renamed from: d */
    public static final c f219970d = new c();

    public final void aa(int i16) {
        m2.j("MicroMsg.DyeingTemplateMsgHandler", "handleForcePushJump2ServiceNotify", null);
        Intent intent = new Intent();
        intent.setClassName(a3.f181961b, "com.tencent.mm.ui.LauncherUI");
        intent.putExtra("Main_User", "notifymessage");
        intent.putExtra("force_notify_type", "force_notify_wxa_subscribemsg");
        intent.putExtra("MainUI_User_Last_Msg_Type", i16);
        intent.putExtra("MainUI_FromFinderNotification", false);
        intent.addFlags(536870912);
        intent.addFlags(67108864);
        intent.addFlags(268435456);
        nl.w.g(intent, "forcePushJumpToServiceNotify");
        Context context = a3.f181960a;
        ArrayList arrayList = new ArrayList();
        arrayList.add(intent);
        Collections.reverse(arrayList);
        ie0.a.d(context, arrayList.toArray(), "com/tencent/mm/plugin/appbrand/msg/dyeingtemplate/DyeingTemplateMsgHandler", "handleForcePushJump2ServiceNotify", "(I)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        context.startActivity((Intent) arrayList.get(0));
        ie0.a.f(context, "com/tencent/mm/plugin/appbrand/msg/dyeingtemplate/DyeingTemplateMsgHandler", "handleForcePushJump2ServiceNotify", "(I)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
    }

    public final e10.m da(String str, int i16) {
        Map mapC = da.c(str, "msg", null);
        if (x8.O((String) mapC.get(".msg.appmsg.mmreader.template_detail.template_ext.is_accept_with_force_push"), 0) != 1) {
            return null;
        }
        String str2 = (String) mapC.get(".msg.appmsg.mmreader.category.item.weapp_username");
        if (str2 == null) {
            str2 = "";
        }
        lf0.g gVar = new lf0.g((String) mapC.get(".msg.appmsg.mmreader.template_detail.template_ext.force_push_info"));
        String strOptString = gVar.optString("description");
        String strOptString2 = gVar.optString("forcePushId");
        String strOptString3 = gVar.optString("nickName");
        HashMap map = new HashMap();
        map.put("weAppUsername", str2);
        bv4.m mVarC = n0.c(e10.o.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        kotlin.jvm.internal.o.d(strOptString2);
        kotlin.jvm.internal.o.d(strOptString);
        kotlin.jvm.internal.o.d(strOptString3);
        return e10.o.E7((e10.o) mVarC, strOptString2, strOptString, strOptString3, map, a3.f181960a.getResources().getString(R.string.fex), null, 0, false, false, new a(str2, strOptString2, i16), 480, null);
    }

    public final e10.m fa(String str, int i16) {
        m2.j("MicroMsg.DyeingTemplateMsgHandler", "parseGameForceNotifyInfo", null);
        Map mapC = da.c(str, "msgsource", null);
        String str2 = (String) mapC.get(".msgsource.forcepushinfov2.forcepushinfoid");
        int iO = x8.O((String) mapC.get(".msgsource.forcepushinfov2.forcepushinfocontent.expiretime"), Integer.MAX_VALUE);
        int iE = kc.e();
        int iO2 = x8.O((String) mapC.get(".msgsource.forcepushinfov2.forcepushinfocontent.jumptype"), 0);
        boolean z16 = x8.O((String) mapC.get(".msgsource.forcepushinfov2.forcepushinfocontent.soundflag"), 1) > 0;
        boolean z17 = x8.O((String) mapC.get(".msgsource.forcepushinfov2.forcepushinfocontent.vibrateflag"), 1) > 0;
        if (x8.K0(str2) || iE >= iO) {
            m2.e("MicroMsg.DyeingTemplateMsgHandler", "parseGameForceNotifyInfo fail, infoId: " + str2 + ", expireTime: " + iO + ", nowSecond: " + iE, null);
            return null;
        }
        e10.o oVar = (e10.o) n0.c(e10.o.class);
        kotlin.jvm.internal.o.d(str2);
        String str3 = (String) mapC.get(".msgsource.forcepushinfov2.forcepushinfocontent.title");
        String str4 = str3 == null ? "" : str3;
        String str5 = (String) mapC.get(".msgsource.forcepushinfov2.forcepushinfocontent.introduce");
        String str6 = str5 == null ? "" : str5;
        String str7 = (String) mapC.get(".msgsource.forcepushinfov2.forcepushinfocontent.topictitle");
        String str8 = str7 == null ? "" : str7;
        kotlin.jvm.internal.o.d(oVar);
        e10.m mVarE7 = e10.o.E7(oVar, str2, str4, str6, null, str8, null, 1, z16, z17, new b(iO2, str2, mapC, i16), 40, null);
        m2.j("MicroMsg.DyeingTemplateMsgHandler", "build force notify item finish, infoId: " + str2 + ", expireTime: " + iO + ", jumpType: " + iO2 + ", jumpInfo: " + ((String) mapC.get(".msgsource.forcepushinfov2.forcepushinfocontent.jumpinfo")), null);
        return mVarE7;
    }

    public final String ga(String str) {
        String str2;
        boolean zO = j1.u().d().o(y2.USERINFO_SUBSCRIBEMSG_VOICE_BROADCAST_BOOLEAN, true);
        m2.j("MicroMsg.DyeingTemplateMsgHandler", "[DyeingTemplateMsgHandler]  subscribeMsgVoiceBroadcastEnable=" + zO, null);
        str2 = "";
        if (!zO) {
            return "";
        }
        Map mapC = da.c(str, "msg", null);
        if (x8.O((String) mapC.get(".msg.appmsg.mmreader.template_detail.template_ext.is_audio_template"), 0) == 1) {
            String str3 = (String) mapC.get(".msg.appmsg.mmreader.template_detail.template_ext.audio_template_url");
            str2 = str3 != null ? str3 : "";
            m2.j("MicroMsg.DyeingTemplateMsgHandler", "DyeingTemplateMsgReceiveEvent  audio_template_url=".concat(str2), null);
        }
        return str2;
    }

    public boolean ma(String xml) {
        kotlin.jvm.internal.o.g(xml, "xml");
        return x8.O((String) da.c(xml, "msg", null).get(".msg.appmsg.mmreader.template_detail.msg_control_info.need_fold"), 0) == 1;
    }
}
