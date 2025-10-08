package tk2;

import android.content.Intent;
import com.tencent.mm.plugin.finder.video.FinderAudioVolumeController;
import di5.l;
import kotlin.jvm.internal.o;
import kotlin.jvm.internal.q;
import oh5.f0;

/* loaded from: classes9.dex */
public final class e extends q implements l {

    /* renamed from: d */
    public final /* synthetic */ g f365180d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(g gVar) {
        super(1);
        this.f365180d = gVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        Intent intent = (Intent) obj;
        o.g(intent, "intent");
        this.f365180d.getClass();
        float floatExtra = intent.getFloatExtra("sysPercent", 0.0f);
        float floatExtra2 = intent.getFloatExtra("playerGainPercent", 0.0f);
        float floatExtra3 = intent.getFloatExtra("targetGainPercent", 0.0f);
        FinderAudioVolumeController.f122713x = floatExtra;
        FinderAudioVolumeController.f122714y = floatExtra2;
        FinderAudioVolumeController.f122715z = floatExtra3;
        return f0.f319900a;
    }
}
