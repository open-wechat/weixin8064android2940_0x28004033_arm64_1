package com.tencent.mm.plugin.ting.media;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.u2;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import kotlin.jvm.internal.o;
import oh5.g;
import oh5.h;
import oh5.n;
import u74.a;
import u74.b;
import u74.c;
import u74.d;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0006"}, d2 = {"Lcom/tencent/mm/plugin/ting/media/TingHeadsetChangeReceiver;", "Landroid/content/BroadcastReceiver;", "<init>", "()V", "u74/b", "u74/c", "plugin-ting_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes9.dex */
public final class TingHeadsetChangeReceiver extends BroadcastReceiver {

    /* renamed from: c, reason: collision with root package name */
    public static final b f164692c = new b(null);

    /* renamed from: d, reason: collision with root package name */
    public static final g f164693d = h.a(a.f370781d);

    /* renamed from: a, reason: collision with root package name */
    public boolean f164694a;

    /* renamed from: b, reason: collision with root package name */
    public final g f164695b;

    public /* synthetic */ TingHeadsetChangeReceiver(i iVar) {
        this();
    }

    public final void a(c callback) {
        o.g(callback, "callback");
        ((u2) ((n) this.f164695b).getValue()).put(Integer.valueOf(callback.hashCode()), callback);
    }

    public final void b(boolean z16) {
        Iterator it = ((u2) ((n) this.f164695b).getValue()).values().iterator();
        while (it.hasNext()) {
            ((c) it.next()).k(z16);
        }
    }

    public final void c(c callback) {
        o.g(callback, "callback");
        ((u2) ((n) this.f164695b).getValue()).remove(Integer.valueOf(callback.hashCode()));
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        o.g(context, "context");
        o.g(intent, "intent");
        String action = intent.getAction();
        if (TextUtils.equals(action, "android.media.AUDIO_BECOMING_NOISY")) {
            b(false);
            m2.j("MicroMsg.TingApp.HeadsetChangeReceiver", "Headset off by ACTION_AUDIO_BECOMING_NOISY", null);
            this.f164694a = false;
            return;
        }
        if ((TextUtils.equals(action, "android.intent.action.HEADSET_PLUG") || TextUtils.equals(action, "android.bluetooth.headset.profile.action.CONNECTION_STATE_CHANGED")) && intent.hasExtra("state")) {
            if (intent.getIntExtra("state", 2) == 0) {
                if (this.f164694a) {
                    b(false);
                    m2.j("MicroMsg.TingApp.HeadsetChangeReceiver", "Headset off", null);
                    this.f164694a = false;
                    return;
                }
                return;
            }
            if (intent.getIntExtra("state", 2) != 1 || this.f164694a) {
                return;
            }
            b(true);
            m2.j("MicroMsg.TingApp.HeadsetChangeReceiver", "Headset on", null);
            this.f164694a = true;
        }
    }

    private TingHeadsetChangeReceiver() {
        this.f164695b = h.a(d.f370782d);
    }
}
