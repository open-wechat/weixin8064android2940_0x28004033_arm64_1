package ti4;

import android.content.Intent;
import android.os.Bundle;
import com.google.android.gms.common.Scopes;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.x8;
import java.io.IOException;
import mh4.n2;
import org.json.JSONObject;
import wq4.i70;

/* loaded from: classes9.dex */
public final class w {
    public w(kotlin.jvm.internal.i iVar) {
    }

    public static final void a(w wVar, String str, String str2, int i16, String str3, int i17, int i18, String str4) {
        wVar.getClass();
        Intent intent = new Intent();
        intent.putExtra("rawUrl", str);
        intent.putExtra("convertActivityFromTranslucent", false);
        intent.putExtra("from_scence", i17);
        intent.putExtra("subtype", i18);
        intent.putExtra("key_h5pay_cookie", str4);
        if (!x8.K0(str2)) {
            intent.putExtra("prePublishId", str2);
            intent.putExtra("KPublisherId", str2);
        }
        if (i16 > 0) {
            intent.putExtra("pay_channel", i16);
        }
        intent.putExtra("geta8key_scene", 65);
        intent.putExtra("preChatTYPE", 10);
        if (!x8.K0(str3)) {
            intent.putExtra("srcUsername", str3);
        }
        oq4.l.j(a3.f181960a, "webview", ".ui.tools.fts.MMSosWebViewUI", intent, null);
    }

    public final void b(JSONObject requestObj) {
        kotlin.jvm.internal.o.g(requestObj, "requestObj");
        String strOptString = requestObj.optString("userName", "");
        String strOptString2 = requestObj.optString("nickName", "");
        String strOptString3 = requestObj.optString("headHDImgUrl", "");
        int iOptInt = requestObj.optInt("verifyFlag", 0);
        String strOptString4 = requestObj.optString("signature", "");
        i70 i70Var = new i70();
        i70Var.f401386d = requestObj.optInt("brandFlag", 0);
        i70Var.f401389g = requestObj.optString("iconUrl", "");
        i70Var.f401388f = requestObj.optString("brandInfo", "");
        i70Var.f401387e = requestObj.optString("externalInfo", "");
        String strOptString5 = requestObj.optString("searchId", "");
        String strOptString6 = requestObj.optString("query", "");
        int iOptInt2 = requestObj.optInt("position", 0);
        String strOptString7 = requestObj.optString("extraParams", "");
        n2.a(strOptString);
        Intent intent = new Intent();
        intent.putExtra("Contact_User", strOptString);
        intent.putExtra("Contact_Nick", strOptString2);
        intent.putExtra("Contact_BrandIconURL", strOptString3);
        intent.putExtra("Contact_Signature", strOptString4);
        intent.putExtra("Contact_VUser_Info_Flag", iOptInt);
        intent.putExtra("Contact_Scene", 0);
        try {
            intent.putExtra("Contact_customInfo", i70Var.toByteArray());
        } catch (IOException unused) {
        }
        Bundle bundle = new Bundle();
        bundle.putString("Contact_Ext_Args_Search_Id", strOptString5);
        bundle.putString("Contact_Ext_Args_Query_String", strOptString6);
        bundle.putInt("Contact_Scene", 0);
        bundle.putInt("Contact_Ext_Args_Index", iOptInt2);
        bundle.putString("Contact_Ext_Extra_Params", strOptString7);
        intent.putExtra("preChatTYPE", 10);
        intent.putExtra("Contact_Ext_Args", bundle);
        oq4.l.j(a3.f181960a, Scopes.PROFILE, ".ui.ContactInfoUI", intent, null);
    }
}
