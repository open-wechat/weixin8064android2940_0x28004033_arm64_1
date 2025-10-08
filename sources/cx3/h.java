package cx3;

import android.os.SystemClock;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.x8;
import java.security.NoSuchAlgorithmException;

/* loaded from: classes.dex */
public final class h extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public static final h f206720d = new h();

    public h() {
        super(0);
    }

    @Override // di5.a
    public Object invoke() throws NoSuchAlgorithmException {
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.model.upload.livephoto.SnsLivePhotoUploadManager$livePhotoUUId$2");
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.model.upload.livephoto.SnsLivePhotoUploadManager$livePhotoUUId$2");
        StringBuilder sb6 = new StringBuilder("");
        boolean z16 = x8.f182599a;
        sb6.append(SystemClock.elapsedRealtime());
        byte[] bytes = sb6.toString().getBytes(wk5.c.f393260a);
        kotlin.jvm.internal.o.f(bytes, "getBytes(...)");
        String strG = rj.k.g(bytes);
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.model.upload.livephoto.SnsLivePhotoUploadManager$livePhotoUUId$2");
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.model.upload.livephoto.SnsLivePhotoUploadManager$livePhotoUUId$2");
        return strG;
    }
}
