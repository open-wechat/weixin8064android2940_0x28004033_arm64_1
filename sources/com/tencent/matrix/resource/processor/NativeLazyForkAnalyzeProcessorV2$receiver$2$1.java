package com.tencent.matrix.resource.processor;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.os.Handler;
import ji.v;
import ji.w;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import oh5.n;
import pg.d;
import vi.j;

@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\b\n\u0018\u00002\u00020\u0001\u00a8\u0006\u0002"}, d2 = {"com/tencent/matrix/resource/processor/NativeLazyForkAnalyzeProcessorV2$receiver$2$1", "Landroid/content/BroadcastReceiver;", "matrix-resource-canary-android_release"}, k = 1, mv = {1, 4, 2})
/* loaded from: classes11.dex */
public final class NativeLazyForkAnalyzeProcessorV2$receiver$2$1 extends BroadcastReceiver {

    /* renamed from: a */
    public volatile boolean f34380a;

    /* renamed from: b */
    public final /* synthetic */ w f34381b;

    public NativeLazyForkAnalyzeProcessorV2$receiver$2$1(w wVar) {
        this.f34381b = wVar;
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        if (!o.b(intent != null ? intent.getAction() : null, "android.intent.action.SCREEN_OFF")) {
            if (!o.b(intent != null ? intent.getAction() : null, "com.tencent.matrix.force.analyze")) {
                if (o.b(intent != null ? intent.getAction() : null, "android.intent.action.SCREEN_ON")) {
                    this.f34380a = false;
                    return;
                }
                return;
            }
        }
        this.f34380a = true;
        if (d.c()) {
            ((Handler) ((n) this.f34381b.f280131d.f280134f).getValue()).post(new v(this));
        } else {
            j.b("Matrix.LeakProcessor.NativeLazyForkAnalyze", "onReceive: Matrix NOT installed yet", new Object[0]);
        }
    }
}
