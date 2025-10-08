package u74;

import android.content.IntentFilter;
import com.tencent.mm.plugin.ting.media.TingHeadsetChangeReceiver;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes9.dex */
public final class a extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public static final a f370781d = new a();

    public a() {
        super(0);
    }

    @Override // di5.a
    public Object invoke() {
        TingHeadsetChangeReceiver tingHeadsetChangeReceiver = new TingHeadsetChangeReceiver(null);
        m2.j("MicroMsg.TingApp.HeadsetChangeReceiver", "registerHeadsetReceiver", null);
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.intent.action.HEADSET_PLUG");
        intentFilter.addAction("android.media.AUDIO_BECOMING_NOISY");
        intentFilter.addAction("android.bluetooth.headset.profile.action.CONNECTION_STATE_CHANGED");
        a3.f181960a.registerReceiver(tingHeadsetChangeReceiver, intentFilter);
        return tingHeadsetChangeReceiver;
    }
}
