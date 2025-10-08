package wk;

import android.media.MediaRecorder;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes13.dex */
public class i implements MediaRecorder.OnErrorListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ t f392578a;

    public i(t tVar) {
        this.f392578a = tVar;
    }

    @Override // android.media.MediaRecorder.OnErrorListener
    public void onError(MediaRecorder mediaRecorder, int i16, int i17) {
        t tVar = this.f392578a;
        a aVar = tVar.f392650e;
        if (aVar != null) {
            aVar.a();
        }
        try {
            tVar.f392660o.release();
        } catch (Exception e16) {
            m2.e("MicroMsg.MMAudioRecorder", e16.getMessage(), null);
        }
        tVar.f392663r = s.ERROR;
    }
}
