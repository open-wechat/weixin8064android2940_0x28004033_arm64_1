package wr;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import com.tencent.mm.app.n7;
import com.tencent.mm.autogen.events.SDKOpenWebviewEvent;
import com.tencent.mm.plugin.base.stub.WXBizEntryActivity;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.platformtools.x8;
import dl.ls;
import java.security.NoSuchAlgorithmException;

/* loaded from: classes9.dex */
public class d5 extends com.tencent.mm.sdk.event.n {
    public d5() {
        super(0);
    }

    @Override // com.tencent.mm.sdk.event.n
    public boolean callback(IEvent iEvent) throws NoSuchAlgorithmException {
        String str;
        String strG;
        boolean z16;
        String str2;
        String str3;
        boolean z17;
        SDKOpenWebviewEvent sDKOpenWebviewEvent = (SDKOpenWebviewEvent) iEvent;
        n7 n7Var = n7.f50963f;
        ls lsVar = sDKOpenWebviewEvent.f52068g;
        Context context = lsVar.f213539c;
        if (context == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.WorkerProfile", "context is null", null);
            return false;
        }
        String[] strArr = lsVar.f213537a;
        if (strArr == null || strArr.length <= 0) {
            str = null;
            strG = null;
        } else {
            str = strArr[0];
            strG = rj.k.g(com.tencent.mm.pluginsdk.model.app.c.a(context, str, false)[0].toByteArray());
        }
        ls lsVar2 = sDKOpenWebviewEvent.f52068g;
        String[] strArr2 = lsVar2.f213538b;
        if (strArr2 == null || strArr2.length < 1) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.WorkerProfile", "args is null", null);
            return false;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WorkerProfile", "SDKOpenWebviewEvent handle event, withType = %b", Boolean.valueOf(lsVar2.f213540d));
        if (lsVar2.f213540d) {
            if (strArr2.length < 1) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.WorkerProfile", "SDKOpenWebviewEvent handle fail, selectionArgs length invalid", null);
                return false;
            }
            String str4 = strArr2[0];
            String str5 = strArr2[1];
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WorkerProfile", "SDKOpenWebviewEvent, typeStr = %s, appid = %s", str5, str4);
            int iD1 = x8.D1(str5, 0);
            if (iD1 == 1) {
                String str6 = strG;
                if (strArr2.length < 5) {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.WorkerProfile", "SDKOpenWebviewEvent handle subscribe message, lenght = %d", Integer.valueOf(strArr2.length));
                }
                String str7 = strArr2[2];
                String str8 = strArr2[3];
                String str9 = strArr2[4];
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WorkerProfile", "openwebviewwithtype, appid = %s, type = %s, scene = %s, templateID = %s, reserved = %s", str4, Integer.valueOf(iD1), str7, str8, str9);
                if (x8.K0(str4)) {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.WorkerProfile", "openwebviewwithtype fail, appId is null", null);
                } else {
                    String str10 = String.format("weixin://dl/businessWebview/link?appid=%s&type=%d&query=%s", str4, Integer.valueOf(iD1), Uri.encode(String.format("scene=%s&template_id=%s&reserved=%s", str7, str8, str9)));
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WorkerProfile", "openwebviewwithtype url format = %s", str10);
                    Intent intent = new Intent(context, (Class<?>) WXBizEntryActivity.class);
                    intent.setData(Uri.parse(str10));
                    intent.addFlags(268435456);
                    intent.putExtra("key_package_name", str);
                    z17 = true;
                    intent.putExtra("translate_link_scene", 1);
                    intent.putExtra("key_package_signature", str6);
                    intent.putExtra("key_command_id", 12);
                    nt0.i2 i2VarC = nt0.k2.d().c("key_data_center_session_id", true);
                    i2VarC.i("key_package_name", str);
                    i2VarC.i("key_package_signature", str6);
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WorkerProfile", "sava packagename and signature to data center, package ; %s, sig : %s", str, str6);
                    com.tencent.mm.plugin.base.stub.e0.s(intent, context);
                }
            } else if (iD1 == 5) {
                if (strArr2.length < 5) {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.WorkerProfile", "SDKOpenWebviewEvent handle subscribe message, lenght = %d", Integer.valueOf(strArr2.length));
                }
                String str11 = strArr2[2];
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WorkerProfile", "openwebviewwithtype, appid = %s, type = %s, miniProgramAppid = %s", str4, Integer.valueOf(iD1), str11);
                if (x8.K0(str4)) {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.WorkerProfile", "openwebviewwithtype fail, appId is null", null);
                } else {
                    if (!x8.K0(str11)) {
                        String str12 = String.format("weixin://dl/businessWebview/link?appid=%s&type=%d&query=%s", str4, Integer.valueOf(iD1), Uri.encode(String.format("miniProgramAppid=%s", str11)));
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WorkerProfile", "openwebviewwithtype url format = %s", str12);
                        Intent intent2 = new Intent(context, (Class<?>) WXBizEntryActivity.class);
                        intent2.setData(Uri.parse(str12));
                        intent2.addFlags(268435456);
                        intent2.putExtra("key_package_name", str);
                        intent2.putExtra("translate_link_scene", 1);
                        intent2.putExtra("key_package_signature", strG);
                        intent2.putExtra("key_command_id", 12);
                        nt0.i2 i2VarC2 = nt0.k2.d().c("key_data_center_session_id", true);
                        i2VarC2.i("key_package_name", str);
                        i2VarC2.i("key_package_signature", strG);
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WorkerProfile", "sava packagename and signature to data center, package ; %s, sig : %s", str, strG);
                        com.tencent.mm.plugin.base.stub.e0.s(intent2, context);
                        return true;
                    }
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.WorkerProfile", "openwebviewwithtype fail, miniProgramAppid is null", null);
                }
            } else {
                if (strArr2.length >= 3) {
                    String str13 = String.format("weixin://dl/businessWebview/link?appid=%s&type=%d&query=%s", str4, Integer.valueOf(iD1), strArr2[2]);
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WorkerProfile", "default url format = %s", str13);
                    Intent intent3 = new Intent(context, (Class<?>) WXBizEntryActivity.class);
                    intent3.setData(Uri.parse(str13));
                    intent3.addFlags(268435456);
                    intent3.putExtra("key_package_name", str);
                    intent3.putExtra("translate_link_scene", 1);
                    intent3.putExtra("key_package_signature", strG);
                    intent3.putExtra("key_command_id", 12);
                    nt0.i2 i2VarC3 = nt0.k2.d().c("key_data_center_session_id", true);
                    i2VarC3.i("key_package_name", str);
                    i2VarC3.i("key_package_signature", strG);
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WorkerProfile", "sava packagename and signature to data center, package ; %s, sig : %s", str, strG);
                    com.tencent.mm.plugin.base.stub.e0.s(intent3, context);
                    return true;
                }
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.WorkerProfile", "SDKOpenWebviewEvent fail, unknown type = %d", Integer.valueOf(iD1));
            }
            return false;
        }
        String str14 = strG;
        if (strArr2.length > 1) {
            z16 = false;
            str3 = strArr2[0];
            str2 = strArr2[1];
        } else {
            z16 = false;
            str2 = null;
            str3 = null;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WorkerProfile", "open webview, appid = %s, url = %s", str3, str2);
        if (x8.K0(str3) || x8.K0(str2)) {
            return z16;
        }
        String str15 = String.format("weixin://dl/businessWebview/link?appid=%s&url=%s", str3, str2);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WorkerProfile", "url format = %s", str15);
        Intent intent4 = new Intent(context, (Class<?>) WXBizEntryActivity.class);
        intent4.setData(Uri.parse(str15));
        intent4.addFlags(268435456);
        intent4.putExtra("key_package_name", str);
        z17 = true;
        intent4.putExtra("translate_link_scene", 1);
        intent4.putExtra("key_package_signature", str14);
        intent4.putExtra("key_command_id", 12);
        nt0.i2 i2VarC4 = nt0.k2.d().c("key_data_center_session_id", true);
        i2VarC4.i("key_package_name", str);
        i2VarC4.i("key_package_signature", str14);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WorkerProfile", "sava packagename and signature to data center, package ; %s, sig : %s", str, str14);
        com.tencent.mm.plugin.base.stub.e0.s(intent4, context);
        return z17;
    }
}
