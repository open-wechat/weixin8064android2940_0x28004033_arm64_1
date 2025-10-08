package l14;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import rd5.t0;
import rg0.j1;

/* loaded from: classes14.dex */
public class q extends BroadcastReceiver {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ r f295123a;

    public q(r rVar) {
        this.f295123a = rVar;
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        if ("com.tencent.mm.plugin.sport.uploadstep".equals(intent.getAction()) && j1.a()) {
            ((t0) t0.f344539d).h(new p(this), "UploadSportStepEventHandle");
        }
    }
}
