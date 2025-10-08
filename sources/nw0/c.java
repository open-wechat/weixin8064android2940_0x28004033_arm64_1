package nw0;

import com.tencent.mm.msgsubscription.SubscribeMsgRequestDialogUiData;
import com.tencent.mm.msgsubscription.SubscribeMsgTmpItem;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import gl.d4;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.i;
import kotlin.jvm.internal.o;
import org.json.JSONObject;
import wq4.o46;

/* loaded from: classes13.dex */
public final class c {
    public c(i iVar) {
    }

    public final f a(String username, String appId, String subscribeUrl, List templateIds, String extInfo, e eVar) {
        o.g(username, "username");
        o.g(appId, "appId");
        o.g(subscribeUrl, "subscribeUrl");
        o.g(templateIds, "templateIds");
        o.g(extInfo, "extInfo");
        f fVar = new f(username, appId, 2);
        e(extInfo, fVar);
        fVar.f314853f = eVar;
        fVar.f314855h = subscribeUrl;
        Iterator it = templateIds.iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            List list = fVar.f314851d;
            o46 o46Var = new o46();
            o46Var.f406275d = str;
            ((ArrayList) list).add(o46Var);
        }
        return fVar;
    }

    public final f b(String username, String appId, List templates, String extInfo, e eVar, boolean z16, byte[] byteArray, SubscribeMsgRequestDialogUiData subscribeMsgRequestDialogUiData) {
        o.g(username, "username");
        o.g(appId, "appId");
        o.g(templates, "templates");
        o.g(extInfo, "extInfo");
        o.g(byteArray, "byteArray");
        return c(username, appId, z16, eVar, templates, 6, byteArray, subscribeMsgRequestDialogUiData, extInfo);
    }

    public final f c(String str, String str2, boolean z16, e eVar, List list, int i16, byte[] bArr, SubscribeMsgRequestDialogUiData subscribeMsgRequestDialogUiData, String str3) {
        f fVar = new f(str, i16, z16);
        o.g(str2, "<set-?>");
        fVar.f314849b = str2;
        fVar.f314853f = eVar;
        o.g(bArr, "<set-?>");
        fVar.f314860m = bArr;
        fVar.f314856i = subscribeMsgRequestDialogUiData;
        e(str3, fVar);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            SubscribeMsgTmpItem subscribeMsgTmpItem = (SubscribeMsgTmpItem) it.next();
            List list2 = fVar.f314851d;
            o46 o46Var = new o46();
            o46Var.f406275d = subscribeMsgTmpItem.f67683f;
            o46Var.f406276e = subscribeMsgTmpItem.f67684g;
            o46Var.f406280i = subscribeMsgTmpItem.f67687m;
            o46Var.f406288t = subscribeMsgTmpItem.f67695u ? 1 : 0;
            o46Var.f406291w = subscribeMsgTmpItem.f67698x ? 1 : 0;
            o46Var.f406282n = subscribeMsgTmpItem.f67688n ? 1 : 0;
            o46Var.f406293y = subscribeMsgTmpItem.f67699y;
            ((ArrayList) list2).add(o46Var);
        }
        return fVar;
    }

    public final void e(String str, f fVar) {
        if (str.length() > 0) {
            fVar.f314859l = str;
            try {
                JSONObject jSONObject = new JSONObject(str);
                fVar.f314857j = jSONObject.optInt(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE);
                String strOptString = jSONObject.optString("sessionid");
                o.f(strOptString, "optString(...)");
                fVar.f314858k = strOptString;
                String strOptString2 = jSONObject.optString(d4.COL_USERNAME);
                o.d(strOptString2);
                if (strOptString2.length() > 0) {
                    fVar.f314848a = strOptString2;
                }
                m2.j("NetSceneSubscribeMsg", "parseExtInfo scene: %s, sessionId: %s, username: %s, extInfo: %s", Integer.valueOf(fVar.f314857j), fVar.f314858k, fVar.f314848a, str);
            } catch (Exception e16) {
                m2.n("NetSceneSubscribeMsg", e16, "parse extInfo exception", new Object[0]);
            }
        }
    }
}
