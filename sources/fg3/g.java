package fg3;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.util.Base64;
import com.tencent.mm.plugin.profile.l1;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.i1;

/* loaded from: classes13.dex */
public abstract class g {
    public static f a(String str) {
        f fVar = new f();
        if (!x8.K0(str)) {
            try {
                Uri uri = Uri.parse(str);
                fVar.f229207a = x8.U(uri.getQueryParameter("mid"), 0L);
                fVar.f229208b = x8.O(uri.getQueryParameter("idx"), 0);
                fVar.f229209c = x8.U(new String(Base64.decode(uri.getQueryParameter("__biz"), 2)), 0L);
            } catch (Exception unused) {
            }
        }
        return fVar;
    }

    public static final void b(String str, int i16, int i17, long j16, Intent intent) {
        c(str, i16, i17, j16, intent, 0, "", null);
    }

    public static final void c(String str, int i16, int i17, long j16, Intent intent, int i18, String str2, String str3) {
        Bundle bundleExtra;
        eg3.b bVarX0 = l1.da().x0(str);
        String string = "";
        String str4 = bVarX0 != null ? bVarX0.field_decryptUserName : "";
        if (intent != null && (bundleExtra = intent.getBundleExtra("Contact_Ext_Args")) != null) {
            string = bundleExtra.getString("Contact_Ext_Args_Search_Click_Id", "");
        }
        String str5 = string;
        f fVarA = a(str3);
        g0.INSTANCE.c(13307, str, 3, Integer.valueOf(i16), 4, str4, Integer.valueOf(i1.f183472b), Integer.valueOf(i17), Long.valueOf(j16), str5, Long.valueOf(System.currentTimeMillis()), Integer.valueOf(i18), str2, Long.valueOf(fVarA.f229207a), Integer.valueOf(fVarA.f229208b), Long.valueOf(fVarA.f229209c));
    }

    public static final void d(String str, int i16, long j16, Intent intent) {
        e(str, i16, j16, intent, 0, null);
    }

    public static final void e(String str, int i16, long j16, Intent intent, int i17, String str2) {
        Bundle bundleExtra;
        eg3.b bVarX0 = l1.da().x0(str);
        String string = "";
        String str3 = bVarX0 != null ? bVarX0.field_decryptUserName : "";
        if (intent != null && (bundleExtra = intent.getBundleExtra("Contact_Ext_Args")) != null) {
            string = bundleExtra.getString("Contact_Ext_Args_Search_Click_Id", "");
        }
        String str4 = string;
        f fVarA = a(str2);
        g0.INSTANCE.c(13307, str, 3, Integer.valueOf(i16), 4, str3, Integer.valueOf(i1.f183472b), 0, Long.valueOf(j16), str4, Long.valueOf(System.currentTimeMillis()), Integer.valueOf(i17), "", Long.valueOf(fVarA.f229207a), Integer.valueOf(fVarA.f229208b), Long.valueOf(fVarA.f229209c));
    }
}
