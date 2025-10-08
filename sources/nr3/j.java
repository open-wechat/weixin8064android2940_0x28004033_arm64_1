package nr3;

import android.app.Activity;
import android.content.Context;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import tw4.u7;

/* loaded from: classes.dex */
public class j implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Context f313693d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f313694e;

    public j(Context context, String str) {
        this.f313693d = context;
        this.f313694e = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        Context context = this.f313693d;
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.ad.helper.AdClipboardHelper$1");
        if ((context instanceof Activity) && ((Activity) context).isFinishing()) {
            SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ad.helper.AdClipboardHelper$1");
        } else {
            u7.h(context, this.f313694e);
            SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ad.helper.AdClipboardHelper$1");
        }
    }
}
