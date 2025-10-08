package r11;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes8.dex */
public class v extends BroadcastReceiver {

    /* renamed from: a */
    public final /* synthetic */ w f341463a;

    public v(w wVar) {
        this.f341463a = wVar;
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        if (intent == null || !"android.intent.action.USER_PRESENT".equals(intent.getAction())) {
            return;
        }
        w wVar = this.f341463a;
        m2.j(wVar.f341466c.f341404u, "onReceive(%s)", "android.intent.action.USER_PRESENT");
        wVar.f341466c.t(u.ON_SYSTEM_SCREEN_ON, null);
    }
}
