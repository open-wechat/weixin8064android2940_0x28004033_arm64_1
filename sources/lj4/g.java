package lj4;

import android.content.Intent;
import android.os.Bundle;
import com.tencent.mm.ui.MMActivity;

/* loaded from: classes6.dex */
public abstract class g {
    public static void a(MMActivity mMActivity, Bundle bundle, Class cls, e eVar) {
        Intent intent = new Intent();
        intent.putExtra("task_class_name", cls.getName());
        intent.putExtra("input_data", bundle);
        intent.putExtra("orientation", -1);
        mMActivity.mmSetOnActivityResultCallback(new f(eVar));
        oq4.l.n(mMActivity, "webview", ".luggage.ipc.IpcProxyUI", intent, 3456);
    }
}
