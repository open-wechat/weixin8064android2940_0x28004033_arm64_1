package vn;

import android.content.ContentResolver;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes6.dex */
public class n0 extends r0 {
    @Override // vn.r0
    public String b() {
        try {
            ContentResolver contentResolver = a3.f181960a.getContentResolver();
            ArrayList arrayList = new ArrayList();
            arrayList.add("android_id");
            arrayList.add(contentResolver);
            Object obj = new Object();
            Collections.reverse(arrayList);
            return (String) ie0.a.k(obj, arrayList.toArray(), "com/tencent/mm/compatible/deviceinfo/DeviceInfo$8", "newValue", "()Ljava/lang/String;", "android/provider/Settings$Secure", "getString", "(Landroid/content/ContentResolver;Ljava/lang/String;)Ljava/lang/String;");
        } catch (Throwable th6) {
            m2.n("MicroMsg.DeviceInfo", th6, "[-] Fail to get android id.", new Object[0]);
            return "";
        }
    }
}
