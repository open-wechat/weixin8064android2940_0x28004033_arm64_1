package ef1;

import android.media.AudioManager;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import rd5.t0;

/* loaded from: classes13.dex */
public final class s implements AudioManager.OnModeChangedListener {

    /* renamed from: a, reason: collision with root package name */
    public Integer f220845a;

    /* renamed from: b, reason: collision with root package name */
    public final AudioManager f220846b;

    public s() {
        Object systemService = a3.f181960a.getSystemService("audio");
        kotlin.jvm.internal.o.e(systemService, "null cannot be cast to non-null type android.media.AudioManager");
        this.f220846b = (AudioManager) systemService;
        ((t0) t0.f344539d).h(new Runnable() { // from class: ef1.p
            @Override // java.lang.Runnable
            public final void run() {
                this.f220842d.a();
            }
        }, "AudioMiscCache");
    }

    public final void a() {
        this.f220845a = Integer.valueOf(this.f220846b.getMode());
        m2.j("AudioMiscCache", "update audio: mode=" + this.f220845a, null);
    }

    @Override // android.media.AudioManager.OnModeChangedListener
    public void onModeChanged(int i16) {
        ((t0) t0.f344539d).A("AudioMiscCache");
        ((t0) t0.f344539d).h(new Runnable() { // from class: ef1.r
            @Override // java.lang.Runnable
            public final void run() {
                this.f220844d.a();
            }
        }, "AudioMiscCache");
    }
}
