package s3;

import android.app.RemoteInput;
import android.content.Intent;
import android.net.Uri;
import java.util.Map;
import java.util.Set;

/* loaded from: classes9.dex */
public abstract class r1 {
    public static void a(t1 t1Var, Intent intent, Map<String, Uri> map) {
        RemoteInput.addDataResultToIntent(t1.a(t1Var), intent, map);
    }

    public static Set<String> b(Object obj) {
        return ((RemoteInput) obj).getAllowedDataTypes();
    }

    public static Map<String, Uri> c(Intent intent, String str) {
        return RemoteInput.getDataResultsFromIntent(intent, str);
    }

    public static RemoteInput.Builder d(RemoteInput.Builder builder, String str, boolean z16) {
        return builder.setAllowDataType(str, z16);
    }
}
