package ef1;

import android.database.ContentObserver;
import android.media.AudioManager;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.HashMap;
import rd5.t0;

/* loaded from: classes13.dex */
public final class w extends ContentObserver {

    /* renamed from: a */
    public final String f220852a;

    /* renamed from: b */
    public final int[] f220853b;

    /* renamed from: c */
    public final AudioManager f220854c;

    /* renamed from: d */
    public final HashMap f220855d;

    /* renamed from: e */
    public final HashMap f220856e;

    public w() {
        super(null);
        this.f220852a = "AudioVolumeCache";
        this.f220853b = new int[]{0, 1, 2, 3, 4, 5, 8, 10};
        Object systemService = a3.f181960a.getSystemService("audio");
        kotlin.jvm.internal.o.e(systemService, "null cannot be cast to non-null type android.media.AudioManager");
        this.f220854c = (AudioManager) systemService;
        this.f220855d = new HashMap();
        this.f220856e = new HashMap();
        ((t0) t0.f344539d).h(new Runnable() { // from class: ef1.t
            @Override // java.lang.Runnable
            public final void run() {
                this.f220847d.b();
            }
        }, "AudioVolumeCache");
    }

    public final int a(int i16, HashMap map) {
        Integer num = (Integer) map.get(Integer.valueOf(i16));
        if (num != null) {
            ((t0) t0.f344539d).h(new u(map, this, i16), this.f220852a);
        } else {
            num = null;
        }
        if (num != null) {
            return num.intValue();
        }
        boolean z16 = map == this.f220855d;
        AudioManager audioManager = this.f220854c;
        int streamMaxVolume = z16 ? audioManager.getStreamMaxVolume(i16) : audioManager.getStreamVolume(i16);
        map.put(Integer.valueOf(i16), Integer.valueOf(streamMaxVolume));
        return streamMaxVolume;
    }

    public final void b() {
        for (int i16 : this.f220853b) {
            Integer numValueOf = Integer.valueOf(i16);
            HashMap map = this.f220856e;
            AudioManager audioManager = this.f220854c;
            map.put(numValueOf, Integer.valueOf(audioManager.getStreamVolume(i16)));
            this.f220855d.put(Integer.valueOf(i16), Integer.valueOf(audioManager.getStreamMaxVolume(i16)));
        }
        m2.j("AudioVolumeCache", "update audio volume", null);
    }

    @Override // android.database.ContentObserver
    public void onChange(boolean z16) {
        ((t0) t0.f344539d).A(this.f220852a);
        ((t0) t0.f344539d).h(new Runnable() { // from class: ef1.v
            @Override // java.lang.Runnable
            public final void run() {
                this.f220851d.b();
            }
        }, this.f220852a);
    }
}
