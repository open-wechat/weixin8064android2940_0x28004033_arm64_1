package ci3;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import com.tencent.mm.plugin.recordvideo.jumper.CaptureDataManager$CaptureVideoNormalModel;
import com.tencent.mm.plugin.recordvideo.jumper.RecordMediaReportInfo;
import kotlin.jvm.internal.o;

/* loaded from: classes3.dex */
public final class a implements gi3.c {
    @Override // gi3.c
    public boolean F0(Context context, Bundle extData, gi3.b finishController) {
        o.g(context, "context");
        o.g(extData, "extData");
        o.g(finishController, "finishController");
        return false;
    }

    @Override // gi3.c
    public void h3(Context context, CaptureDataManager$CaptureVideoNormalModel model, Bundle extData) {
        o.g(context, "context");
        o.g(model, "model");
        o.g(extData, "extData");
        Intent intent = new Intent();
        intent.putExtra("key_extra_data", extData);
        intent.putExtra("KSEGMENTMEDIAINFO", model);
        Activity activity = (Activity) context;
        activity.setResult(-1, intent);
        activity.finish();
    }

    @Override // gi3.c
    public void n3(boolean z16, RecordMediaReportInfo reportInfo, Bundle extData) {
        o.g(reportInfo, "reportInfo");
        o.g(extData, "extData");
    }
}
