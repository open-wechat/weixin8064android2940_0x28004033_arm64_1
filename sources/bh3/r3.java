package bh3;

import android.os.Bundle;
import android.view.View;
import com.tencent.mm.plugin.qqmail.ui.ReadMailUI;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes6.dex */
public class r3 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ Bundle f16100d;

    /* renamed from: e */
    public final /* synthetic */ s3 f16101e;

    public r3(s3 s3Var, Bundle bundle) {
        this.f16101e = s3Var;
        this.f16100d = bundle;
    }

    @Override // java.lang.Runnable
    public void run() {
        Bundle bundle = this.f16100d;
        if (bundle != null) {
            s3 s3Var = this.f16101e;
            s3Var.f16119d.C = bundle.getString("mail_app_download_url", "");
            s3Var.f16119d.L = bundle.getString("mail_app_enter_url", "");
            s3Var.f16119d.B = bundle.getBoolean("mail_app_show_recommend", false);
            ReadMailUI readMailUI = s3Var.f16119d;
            if (readMailUI.B) {
                return;
            }
            View view = readMailUI.f145727x;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/qqmail/ui/ReadMailUI$13$1", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/qqmail/ui/ReadMailUI$13$1", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ReadMailUI", "promote qq mail error:MailAppRecomend = %s", Boolean.valueOf(s3Var.f16119d.B));
        }
    }
}
