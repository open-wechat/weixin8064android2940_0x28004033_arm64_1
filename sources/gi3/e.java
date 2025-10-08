package gi3;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import com.tencent.mm.plugin.mediabasic.data.MediaResultInfo;
import com.tencent.mm.plugin.recordvideo.jumper.CaptureDataManager$CaptureVideoNormalModel;
import com.tencent.mm.plugin.recordvideo.jumper.RecordMediaReportInfo;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes10.dex */
public class e {

    /* renamed from: c, reason: collision with root package name */
    public static final e f247261c = new e();

    /* renamed from: a, reason: collision with root package name */
    public c f247262a = null;

    /* renamed from: b, reason: collision with root package name */
    public final Bundle f247263b = new Bundle();

    public void a(Context context, CaptureDataManager$CaptureVideoNormalModel captureDataManager$CaptureVideoNormalModel) {
        c cVar = this.f247262a;
        Bundle bundle = this.f247263b;
        if (cVar != null && context != null) {
            m2.j("MicroMsg.CaptureDataManager", "doSend, generateCallback:%s", Integer.valueOf(cVar.hashCode()));
            this.f247262a.h3(context, captureDataManager$CaptureVideoNormalModel, new Bundle(bundle));
            bundle.clear();
            return;
        }
        m2.j("MicroMsg.CaptureDataManager", "doSend, generateCallback null, finish", null);
        Intent intent = new Intent();
        intent.putExtra("key_extra_data", bundle);
        intent.putExtra("KSEGMENTMEDIAINFO", captureDataManager$CaptureVideoNormalModel);
        Activity activity = (Activity) context;
        activity.setResult(-1, intent);
        activity.finish();
    }

    public void b(Context context, int i16, MediaResultInfo mediaResultInfo) {
        Intent intent = new Intent();
        intent.putExtra("media_basic_extra_bundle", this.f247263b);
        intent.putExtra("media_basic_out_model", mediaResultInfo);
        Activity activity = (Activity) context;
        activity.setResult(i16, intent);
        activity.finish();
    }

    public Bundle c() {
        return this.f247263b;
    }

    public void d(boolean z16, RecordMediaReportInfo recordMediaReportInfo) {
        c cVar = this.f247262a;
        if (cVar == null) {
            return;
        }
        cVar.n3(z16, recordMediaReportInfo, this.f247263b);
    }

    public void e(int i16) {
        m2.j("MicroMsg.CaptureDataManager", "updateSoundTrackTypeOnExtData: %d", Integer.valueOf(i16));
        f247261c.f247263b.putInt("SOUND_TRACK_TYPE", i16);
    }
}
