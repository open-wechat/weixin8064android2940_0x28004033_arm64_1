package bg1;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import java.util.Objects;

/* loaded from: classes14.dex */
public class g0 extends BroadcastReceiver {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ e0 f15453a;

    public g0(e0 e0Var) {
        this.f15453a = e0Var;
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        if (intent != null && Objects.equals(intent.getAction(), "android.net.conn.CONNECTIVITY_CHANGE")) {
            this.f15453a.a(true);
        }
    }
}
