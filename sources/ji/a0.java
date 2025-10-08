package ji;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;

/* loaded from: classes11.dex */
public class a0 extends BroadcastReceiver {

    /* renamed from: a */
    public final /* synthetic */ b0 f280103a;

    public a0(b0 b0Var) {
        this.f280103a = b0Var;
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        boolean zEquals = "android.intent.action.SCREEN_OFF".equals(intent.getAction());
        b0 b0Var = this.f280103a;
        if (zEquals) {
            b0Var.f280106f = true;
            vi.j.c("Matrix.LeakProcessor.SilenceAnalyse", "[ACTION_SCREEN_OFF]", new Object[0]);
        } else if ("android.intent.action.SCREEN_ON".equals(intent.getAction())) {
            b0Var.f280106f = false;
            vi.j.c("Matrix.LeakProcessor.SilenceAnalyse", "[ACTION_SCREEN_ON]", new Object[0]);
        }
    }
}
