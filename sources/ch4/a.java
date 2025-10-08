package ch4;

import android.content.Intent;
import android.os.Bundle;
import com.tencent.mm.sdk.platformtools.a3;

/* loaded from: classes4.dex */
public abstract class a {
    public static void a(Bundle bundle) {
        Intent intent = new Intent();
        intent.setPackage(a3.f181960a.getPackageName());
        intent.setAction("com.tencent.mm.wear.message");
        intent.putExtras(bundle);
        a3.f181960a.sendBroadcast(intent);
    }
}
