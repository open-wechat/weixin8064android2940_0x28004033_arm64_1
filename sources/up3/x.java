package up3;

import android.content.BroadcastReceiver;
import android.media.AudioManager;
import com.tencent.mm.sdk.platformtools.a3;
import i90.y0;

@cv4.b
/* loaded from: classes13.dex */
public final class x extends bv4.w implements y0 {

    /* renamed from: d, reason: collision with root package name */
    public int f374725d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f374726e;

    /* renamed from: f, reason: collision with root package name */
    public int f374727f;

    /* renamed from: g, reason: collision with root package name */
    public BroadcastReceiver f374728g;

    /* renamed from: h, reason: collision with root package name */
    public di5.a f374729h;

    /* renamed from: i, reason: collision with root package name */
    public final oh5.g f374730i = oh5.h.a(w.f374724d);

    public final AudioManager aa() {
        return (AudioManager) ((oh5.n) this.f374730i).getValue();
    }

    public void fa() {
        if (this.f374726e) {
            this.f374726e = false;
            BroadcastReceiver broadcastReceiver = this.f374728g;
            if (broadcastReceiver != null) {
                a3.f181960a.unregisterReceiver(broadcastReceiver);
                this.f374728g = null;
            }
        }
    }
}
