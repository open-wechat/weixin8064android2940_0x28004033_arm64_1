package ef1;

import android.media.AudioDeviceCallback;
import android.media.AudioDeviceInfo;
import android.media.AudioManager;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import rd5.t0;

/* loaded from: classes13.dex */
public final class o extends AudioDeviceCallback implements AudioManager.OnCommunicationDeviceChangedListener {

    /* renamed from: a */
    public final String f220835a = "AudioDeviceCache";

    /* renamed from: b */
    public Boolean f220836b;

    /* renamed from: c */
    public Boolean f220837c;

    /* renamed from: d */
    public Boolean f220838d;

    /* renamed from: e */
    public Boolean f220839e;

    /* renamed from: f */
    public Boolean f220840f;

    /* renamed from: g */
    public final AudioManager f220841g;

    public o() {
        Object systemService = a3.f181960a.getSystemService("audio");
        kotlin.jvm.internal.o.e(systemService, "null cannot be cast to non-null type android.media.AudioManager");
        this.f220841g = (AudioManager) systemService;
        ((t0) t0.f344539d).h(new Runnable() { // from class: ef1.f
            @Override // java.lang.Runnable
            public final void run() {
                this.f220826d.a();
            }
        }, "AudioDeviceCache");
    }

    public final void a() {
        AudioManager audioManager = this.f220841g;
        kotlin.jvm.internal.o.g(audioManager, "audioManager");
        this.f220836b = Boolean.valueOf(audioManager.isSpeakerphoneOn());
        AudioManager audioManager2 = this.f220841g;
        kotlin.jvm.internal.o.g(audioManager2, "audioManager");
        this.f220837c = Boolean.valueOf(audioManager2.isBluetoothScoOn());
        AudioManager audioManager3 = this.f220841g;
        kotlin.jvm.internal.o.g(audioManager3, "audioManager");
        this.f220838d = Boolean.valueOf(audioManager3.isBluetoothA2dpOn());
        pf1.d dVar = pf1.d.f326874a;
        AudioManager audioManager4 = this.f220841g;
        kotlin.jvm.internal.o.g(audioManager4, "audioManager");
        this.f220839e = Boolean.valueOf(audioManager4.isWiredHeadsetOn());
        this.f220840f = Boolean.valueOf(dVar.a(this.f220841g));
        m2.j("AudioDeviceCache", "update cache: speakerOn=" + this.f220836b + ", BTSocOn=" + this.f220837c + ", BTA2dpOn=" + this.f220838d + ", wiredHeadsetOn=" + this.f220839e + ", headsetPlugged=" + this.f220840f, null);
    }

    @Override // android.media.AudioDeviceCallback
    public void onAudioDevicesAdded(AudioDeviceInfo[] audioDeviceInfoArr) {
        ((t0) t0.f344539d).A(this.f220835a);
        ((t0) t0.f344539d).h(new Runnable() { // from class: ef1.l
            @Override // java.lang.Runnable
            public final void run() {
                this.f220832d.a();
            }
        }, this.f220835a);
    }

    @Override // android.media.AudioDeviceCallback
    public void onAudioDevicesRemoved(AudioDeviceInfo[] audioDeviceInfoArr) {
        ((t0) t0.f344539d).A(this.f220835a);
        ((t0) t0.f344539d).h(new Runnable() { // from class: ef1.m
            @Override // java.lang.Runnable
            public final void run() {
                this.f220833d.a();
            }
        }, this.f220835a);
    }

    @Override // android.media.AudioManager.OnCommunicationDeviceChangedListener
    public void onCommunicationDeviceChanged(AudioDeviceInfo audioDeviceInfo) {
        ((t0) t0.f344539d).A(this.f220835a);
        ((t0) t0.f344539d).h(new Runnable() { // from class: ef1.n
            @Override // java.lang.Runnable
            public final void run() {
                this.f220834d.a();
            }
        }, this.f220835a);
    }
}
