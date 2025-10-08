package com.tencent.mm.matrix.trigger;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import com.tencent.mm.sdk.platformtools.a3;
import di5.l;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import ol0.c;
import ol0.d;
import rd5.t0;

@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u00c6\u0002\u0018\u00002\u00020\u00012\u00020\u0002B\t\b\u0002\u00a2\u0006\u0004\b\u0003\u0010\u0004\u00a8\u0006\u0005"}, d2 = {"Lcom/tencent/mm/matrix/trigger/RemoteTrigger;", "Landroid/content/BroadcastReceiver;", "Lol0/c;", "<init>", "()V", "plugin-performance_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes6.dex */
public final class RemoteTrigger extends BroadcastReceiver implements c {

    /* renamed from: d */
    public static final RemoteTrigger f64839d = new RemoteTrigger();

    private RemoteTrigger() {
    }

    @Override // ol0.c
    public boolean b(boolean z16, int i16, l lVar) {
        Intent intent = new Intent("com.tencent.mm.RemoteTrigger");
        intent.putExtra("KEY_FORCE_PULL", z16);
        intent.putExtra("KEY_PULL_TYPE", i16);
        a3.f181960a.sendBroadcast(intent);
        return true;
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        if (intent == null || !o.b("com.tencent.mm.RemoteTrigger", intent.getAction())) {
            return;
        }
        boolean booleanExtra = intent.getBooleanExtra("KEY_FORCE_PULL", false);
        int intExtra = intent.getIntExtra("KEY_PULL_TYPE", -2);
        ((t0) t0.f344539d).p(new d(booleanExtra, intExtra));
    }
}
