package an1;

import android.content.Context;
import android.media.AudioFormat;
import android.media.AudioPlaybackCaptureConfiguration;
import android.media.AudioRecord;
import android.media.projection.MediaProjection;
import android.os.Build;
import com.tencent.mm.sdk.platformtools.m2;
import kotlinx.coroutines.o2;
import kotlinx.coroutines.q2;
import kotlinx.coroutines.y0;

/* loaded from: classes13.dex */
public final class g implements u {

    /* renamed from: a, reason: collision with root package name */
    public final Context f4615a;

    /* renamed from: b, reason: collision with root package name */
    public final ym1.a f4616b;

    /* renamed from: c, reason: collision with root package name */
    public final di5.l f4617c;

    /* renamed from: d, reason: collision with root package name */
    public q2 f4618d;

    /* renamed from: e, reason: collision with root package name */
    public final AudioRecord f4619e;

    public g(MediaProjection mp5, Context context, ym1.a cfg, di5.l callback) {
        kotlin.jvm.internal.o.g(mp5, "mp");
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(cfg, "cfg");
        kotlin.jvm.internal.o.g(callback, "callback");
        this.f4615a = context;
        this.f4616b = cfg;
        this.f4617c = callback;
        if (Build.VERSION.SDK_INT < 29 || u3.j.a(context, "android.permission.RECORD_AUDIO") != 0) {
            return;
        }
        AudioPlaybackCaptureConfiguration audioPlaybackCaptureConfigurationBuild = new AudioPlaybackCaptureConfiguration.Builder(mp5).addMatchingUsage(0).addMatchingUsage(14).addMatchingUsage(1).build();
        kotlin.jvm.internal.o.f(audioPlaybackCaptureConfigurationBuild, "build(...)");
        this.f4619e = new AudioRecord.Builder().setAudioPlaybackCaptureConfig(audioPlaybackCaptureConfigurationBuild).setAudioFormat(new AudioFormat.Builder().setSampleRate(cfg.f437779b).setEncoding(2).setChannelMask(cfg.f437780c == 2 ? 12 : 16).build()).build();
    }

    @Override // an1.u
    public void a() {
        q2 q2Var = this.f4618d;
        boolean z16 = false;
        if (q2Var != null && q2Var.a()) {
            z16 = true;
        }
        if (z16) {
            m2.e("ScreenCastDirectlyEncoder", "startRecord cannot start twice", null);
        } else {
            this.f4618d = kotlinx.coroutines.l.d(y0.a(sd5.a.f354954f), null, null, new f(this, null), 3, null);
        }
    }

    @Override // an1.u
    public void stopRecord() {
        q2 q2Var = this.f4618d;
        if (q2Var != null) {
            o2.a(q2Var, null, 1, null);
        }
        AudioRecord audioRecord = this.f4619e;
        if (audioRecord != null) {
            audioRecord.release();
        }
    }
}
