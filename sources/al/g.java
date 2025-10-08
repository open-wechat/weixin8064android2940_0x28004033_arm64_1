package al;

import android.media.AudioRecord;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* loaded from: classes14.dex */
public class g {

    /* renamed from: a */
    public AudioRecord f4121a;

    /* renamed from: b */
    public final int f4122b;

    /* renamed from: c */
    public final int f4123c;

    /* renamed from: f */
    public byte[] f4126f;

    /* renamed from: h */
    public f f4128h;

    /* renamed from: d */
    public final ExecutorService f4124d = Executors.newSingleThreadExecutor();

    /* renamed from: e */
    public final Runnable f4125e = new e(this);

    /* renamed from: g */
    public boolean f4127g = false;

    public g(int i16, int i17, int i18, int i19) {
        this.f4122b = 12;
        if (i18 == 2) {
            this.f4122b = 12;
        } else {
            this.f4122b = 16;
        }
        int minBufferSize = AudioRecord.getMinBufferSize(i17, this.f4122b, i19) * 10;
        this.f4123c = minBufferSize;
        this.f4121a = new AudioRecord(i16, i17, this.f4122b, i19, minBufferSize);
        m2.j("MicroMsg.RecorderPcm", "mAudioSource:%d, mSampleRate:%d mAudioChannel:%d mAudioFormat:%d mBufferSize:%d", Integer.valueOf(i16), Integer.valueOf(i17), Integer.valueOf(this.f4122b), Integer.valueOf(i19), Integer.valueOf(minBufferSize));
    }
}
