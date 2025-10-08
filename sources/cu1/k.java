package cu1;

import android.content.Context;
import android.content.Intent;
import nt0.k2;

/* loaded from: classes7.dex */
public abstract class k {
    public static void a(Context context, String str, String str2, String str3, String str4, String str5, int i16) throws ClassNotFoundException {
        Intent intent = new Intent();
        intent.putExtra("Ksnsupload_title", str);
        intent.putExtra("KContentObjDesc", str2);
        intent.putExtra("Ksnsupload_imgurl", str3);
        intent.putExtra("Ksnsupload_link", str4);
        intent.putExtra("KUploadProduct_UserData", str5);
        intent.putExtra("Ksnsupload_type", i16);
        String strA = k2.a("emoje_stroe");
        k2.d().c(strA, true).i("prePublishId", "emoje_stroe");
        intent.putExtra("reportSessionId", strA);
        oq4.l.k(context, "sns", ".ui.SnsUploadUI", intent, false);
    }
}
