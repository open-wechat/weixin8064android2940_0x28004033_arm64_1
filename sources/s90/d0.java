package s90;

import android.text.TextUtils;
import com.tencent.mm.plugin.sns.model.l4;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.SnsUploadUI;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.protocal.protobuf.TimeLineObject;
import java.util.regex.Matcher;
import pw3.x0;

/* loaded from: classes4.dex */
public class d0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ long f354052d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f354053e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ e0 f354054f;

    public d0(e0 e0Var, long j16, String str) {
        this.f354054f = e0Var;
        this.f354052d = j16;
        this.f354053e = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.feature.sns.extension.SnsCoreOnUploadListener$1$1");
        SnsInfo snsInfoG1 = l4.ic().G1(this.f354054f.f354055a);
        if (snsInfoG1 == null || snsInfoG1.field_snsId == 0) {
            SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.feature.sns.extension.SnsCoreOnUploadListener$1$1");
            return;
        }
        TimeLineObject timeLine = snsInfoG1.getTimeLine();
        if (timeLine == null) {
            SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.feature.sns.extension.SnsCoreOnUploadListener$1$1");
            return;
        }
        String str = timeLine.ContentDesc;
        if (TextUtils.isEmpty(str)) {
            SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.feature.sns.extension.SnsCoreOnUploadListener$1$1");
            return;
        }
        String strT0 = x0.t0(snsInfoG1.field_snsId);
        Matcher matcher = com.tencent.mm.pluginsdk.ui.span.z.f180870u.matcher(str);
        while (matcher.find()) {
            SnsUploadUI.a7(3, matcher.group(), strT0, this.f354052d, this.f354053e);
        }
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.feature.sns.extension.SnsCoreOnUploadListener$1$1");
    }
}
