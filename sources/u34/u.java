package u34;

import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import com.tencent.mm.plugin.talkroom.model.TalkRoomReceiver;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.w2;

/* loaded from: classes11.dex */
public class u implements w2 {
    @Override // com.tencent.mm.sdk.platformtools.w2
    public void cancel() {
        Context context = a3.f181960a;
        int i16 = TalkRoomReceiver.f162547a;
        PendingIntent pendingIntentB = qj.b.b(context, 107, new Intent(context, (Class<?>) TalkRoomReceiver.class).putExtra("MMBoot_Bump", true), eo.g0.a(536870912), true);
        if (pendingIntentB != null) {
            qj.b.a(context, 107, pendingIntentB);
            pendingIntentB.cancel();
        }
    }

    @Override // com.tencent.mm.sdk.platformtools.w2
    public void prepare() {
        TalkRoomReceiver.a(a3.f181960a);
    }
}
