package w63;

import android.media.MediaRecorder;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;
import java.io.IOException;

/* loaded from: classes13.dex */
public class w implements j {

    /* renamed from: a, reason: collision with root package name */
    public MediaRecorder f389351a;

    /* renamed from: b, reason: collision with root package name */
    public h f389352b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f389353c = false;

    /* renamed from: d, reason: collision with root package name */
    public final q3 f389354d = new v(this);

    /* renamed from: e, reason: collision with root package name */
    public final int f389355e;

    /* renamed from: f, reason: collision with root package name */
    public final int f389356f;

    /* renamed from: g, reason: collision with root package name */
    public final int f389357g;

    public w(int i16, int i17, int i18) {
        this.f389355e = i16;
        this.f389356f = i17;
        this.f389357g = i18;
        if (i18 <= 0) {
            this.f389357g = 1;
        }
        m2.j("MicroMsg.MMSightAACMediaRecorder", "MMSightAACMediaRecorder, sampleRate: %s, bitrate: %s, audioChannelCount: %s", Integer.valueOf(i16), Integer.valueOf(i17), Integer.valueOf(i18));
    }

    @Override // w63.j
    public int a(h hVar) {
        q3 q3Var = this.f389354d;
        m2.j("MicroMsg.MMSightAACMediaRecorder", "start, onPcmReady: %s", hVar);
        this.f389352b = hVar;
        try {
            try {
                MediaRecorder mediaRecorder = this.f389351a;
                if (mediaRecorder != null && !this.f389353c) {
                    mediaRecorder.start();
                }
                return 0;
            } catch (Exception e16) {
                m2.n("MicroMsg.MMSightAACMediaRecorder", e16, "start record aac.mp4 error:%s", e16.getMessage());
                q3Var.sendEmptyMessage(0);
                return -1;
            }
        } finally {
            q3Var.sendEmptyMessage(0);
        }
    }

    @Override // w63.j
    public void b(boolean z16) {
        this.f389353c = z16;
    }

    @Override // w63.j
    public int c(int i16, String str) throws IllegalStateException, IOException {
        int i17 = this.f389355e;
        m2.j("MicroMsg.MMSightAACMediaRecorder", "MMSightAACMediaRecorder init tempPath[%s], sampleRate[%d]", str, Integer.valueOf(i17));
        fo.e eVar = new fo.e();
        this.f389351a = eVar;
        eVar.setAudioSource(1);
        this.f389351a.setOutputFormat(2);
        this.f389351a.setAudioEncoder(3);
        this.f389351a.setAudioChannels(this.f389357g);
        this.f389351a.setAudioEncodingBitRate(this.f389356f);
        this.f389351a.setAudioSamplingRate(i17);
        this.f389351a.setOutputFile(str);
        try {
            this.f389351a.prepare();
            return 0;
        } catch (Exception e16) {
            m2.n("MicroMsg.MMSightAACMediaRecorder", e16, "mediaRecorder prepare error: %s", e16.getMessage());
            return -1;
        }
    }

    @Override // w63.j
    public void clear() throws IllegalStateException {
        try {
            MediaRecorder mediaRecorder = this.f389351a;
            if (mediaRecorder != null) {
                if (!this.f389353c) {
                    mediaRecorder.stop();
                    this.f389351a.release();
                }
                this.f389351a = null;
            }
        } catch (Exception e16) {
            m2.n("MicroMsg.MMSightAACMediaRecorder", e16, "clear error: %s", e16.getMessage());
        }
    }

    @Override // w63.j
    public void d() {
    }

    @Override // w63.j
    public wk.v e() {
        return null;
    }

    @Override // w63.j
    public int f(i iVar) throws IllegalStateException {
        m2.j("MicroMsg.MMSightAACMediaRecorder", "stop, mediaRecorder: %s, callback: %s", this.f389351a, iVar);
        MediaRecorder mediaRecorder = this.f389351a;
        if (mediaRecorder == null) {
            if (iVar != null) {
                iVar.a();
            }
            return 0;
        }
        try {
            if (!this.f389353c) {
                mediaRecorder.stop();
                this.f389351a.release();
            }
            this.f389351a = null;
            if (iVar != null) {
                iVar.a();
            }
            return 0;
        } catch (Exception e16) {
            m2.n("MicroMsg.MMSightAACMediaRecorder", e16, "stop record aac.mp4 error:%s", e16.getMessage());
            return -1;
        }
    }
}
