package com.tencent.mm.plugin.xlabeffect;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import com.tencent.mm.sdk.platformtools.m2;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import wm4.p3;
import wm4.v2;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/plugin/xlabeffect/WeVisUpdateReceiver;", "Landroid/content/BroadcastReceiver;", "<init>", "()V", "plugin-xlabeffect_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes6.dex */
public final class WeVisUpdateReceiver extends BroadcastReceiver {

    /* renamed from: a */
    public static final /* synthetic */ int f178379a = 0;

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        o.g(context, "context");
        o.g(intent, "intent");
        String action = intent.getAction();
        if (o.b("com.tencent.mm.WeVisUpdate", action)) {
            String stringExtra = intent.getStringExtra("type");
            m2.j("MicroMsg.WeVisUpdateReceiver", "onReceive: " + action + ", " + stringExtra, null);
            if (o.b(stringExtra, "wevis_model")) {
                p3.f393888a.c();
            } else if (o.b(stringExtra, "effect_config")) {
                v2.f393946d.ga();
            }
        }
    }
}
