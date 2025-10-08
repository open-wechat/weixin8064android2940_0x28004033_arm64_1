package com.tencent.matrix.resource.processor;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import ji.i;
import ji.j;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\b\n\u0018\u00002\u00020\u0001\u00a8\u0006\u0002"}, d2 = {"com/tencent/matrix/resource/processor/NativeForkAnalyzeProcessor$screenStateReceiver$2$1", "Landroid/content/BroadcastReceiver;", "matrix-resource-canary-android_release"}, k = 1, mv = {1, 4, 2})
/* loaded from: classes11.dex */
public final class NativeForkAnalyzeProcessor$screenStateReceiver$2$1 extends BroadcastReceiver {

    /* renamed from: a */
    public final /* synthetic */ j f34377a;

    public NativeForkAnalyzeProcessor$screenStateReceiver$2$1(j jVar) {
        this.f34377a = jVar;
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        this.f34377a.f280119e.f34398j.post(new i(this));
    }
}
