package pa0;

import android.content.Context;
import android.content.IntentFilter;
import android.media.AudioManager;
import com.tencent.mm.plugin.ting.audiopush.TingAudioPushConfigLogic;
import f74.v4;
import java.util.Iterator;

@cv4.b
/* loaded from: classes9.dex */
public final class t1 extends bv4.w {

    /* renamed from: d, reason: collision with root package name */
    public final oh5.g f326076d = oh5.h.a(s1.f326067d);

    @Override // bv4.w
    public void onAccountInitialized(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        v4.g("TingAudioPushConfigService onAccountInitialized", null);
        TingAudioPushConfigLogic tingAudioPushConfigLogic = (TingAudioPushConfigLogic) ((oh5.n) this.f326076d).getValue();
        com.tencent.mm.sdk.platformtools.m2.j(tingAudioPushConfigLogic.f164643a, "isOutdoorOpenFeature " + tingAudioPushConfigLogic.d(), null);
        if (tingAudioPushConfigLogic.d()) {
            IntentFilter intentFilter = new IntentFilter();
            Iterator it = tingAudioPushConfigLogic.L.iterator();
            while (it.hasNext()) {
                intentFilter.addAction((String) it.next());
            }
            Iterator it5 = tingAudioPushConfigLogic.M.iterator();
            while (it5.hasNext()) {
                intentFilter.addAction((String) it5.next());
            }
            com.tencent.mm.sdk.platformtools.a3.f181960a.registerReceiver(tingAudioPushConfigLogic, intentFilter);
            ((AudioManager) ((oh5.n) tingAudioPushConfigLogic.H).getValue()).registerAudioDeviceCallback(new i74.i(tingAudioPushConfigLogic), null);
        }
        super.onAccountInitialized(context);
    }

    @Override // bv4.w
    public void onAccountReleased(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        TingAudioPushConfigLogic tingAudioPushConfigLogic = (TingAudioPushConfigLogic) ((oh5.n) this.f326076d).getValue();
        if (tingAudioPushConfigLogic.d()) {
            com.tencent.mm.sdk.platformtools.a3.f181960a.unregisterReceiver(tingAudioPushConfigLogic);
        }
        super.onAccountReleased(context);
    }

    @Override // bv4.w
    public void onCreate(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        v4.g("TingAudioPushConfigService onCreate", null);
    }
}
