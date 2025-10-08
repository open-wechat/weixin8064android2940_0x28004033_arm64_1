package qd0;

import android.app.Application;
import android.app.PendingIntent;
import android.content.Intent;
import android.net.Uri;
import com.tencent.mm.R;
import com.tencent.mm.app.h5;
import com.tencent.mm.sdk.platformtools.w9;
import com.tencent.mm.sdk.platformtools.z;
import com.tencent.mm.ui.NoRomSpaceDexUI;
import com.tencent.tinker.entry.ApplicationLike;
import eo.g0;
import java.util.ArrayList;
import java.util.Collections;
import vn.w0;

/* loaded from: classes6.dex */
public class a extends b {
    @Override // qd0.b
    public int b(ApplicationLike applicationLike) {
        if (h5.a(applicationLike.getApplication()) == h5.f50849x || !z.f182626k || w0.q()) {
            return 0;
        }
        Application application = applicationLike.getApplication();
        Intent intentPutExtra = new Intent(application, (Class<?>) NoRomSpaceDexUI.class).addFlags(268435456).putExtra("titleRes", R.string.a6i).putExtra("messageRes", R.string.a6h).putExtra("buttonRes", R.string.a6g).putExtra("action", PendingIntent.getActivity(application, 0, new Intent("android.intent.action.VIEW", Uri.parse("http://" + w9.a(R.string.fyt) + "/")).addFlags(268435456), g0.a(0)));
        ArrayList arrayList = new ArrayList();
        arrayList.add(intentPutExtra);
        Collections.reverse(arrayList);
        ie0.a.d(application, arrayList.toArray(), "com/tencent/mm/fuse/AbiCompatFuse", "checkForFuseAction", "(Lcom/tencent/tinker/entry/ApplicationLike;)I", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        application.startActivity((Intent) arrayList.get(0));
        ie0.a.f(application, "com/tencent/mm/fuse/AbiCompatFuse", "checkForFuseAction", "(Lcom/tencent/tinker/entry/ApplicationLike;)I", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        return 2;
    }

    @Override // qd0.b
    public String c() {
        return "abi-compat";
    }
}
