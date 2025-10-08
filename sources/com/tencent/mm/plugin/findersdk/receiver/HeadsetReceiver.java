package com.tencent.mm.plugin.findersdk.receiver;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.text.TextUtils;
import bv4.n0;
import com.tencent.mm.sdk.platformtools.m2;
import jt.o0;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import mf1.h;
import vp2.a;
import vp2.b;

@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u00012\u00020\u0002B\u0007\u00a2\u0006\u0004\b\u0003\u0010\u0004\u00a8\u0006\u0005"}, d2 = {"Lcom/tencent/mm/plugin/findersdk/receiver/HeadsetReceiver;", "Landroid/content/BroadcastReceiver;", "Lvp2/a;", "<init>", "()V", "plugin-finder-base_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes8.dex */
public final class HeadsetReceiver extends BroadcastReceiver implements a {

    /* renamed from: d */
    public b f128780d;

    /* renamed from: e */
    public boolean f128781e;

    public boolean a() {
        h hVar = (h) ((ht.a) ((o0) n0.c(o0.class))).aa();
        boolean zK = hVar.k();
        boolean zI = hVar.i();
        m2.j("HeadsetReceiver", "isHeadsetOn isHeadsetPlugged:" + zK + " isBluetoothOn:" + zI, null);
        return zK || zI;
    }

    public void b(Context context, b bVar) {
        o.g(context, "context");
        m2.j("HeadsetReceiver", "register stateChangeListener\uff1a" + bVar, null);
        this.f128780d = bVar;
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.media.AUDIO_BECOMING_NOISY");
        context.registerReceiver(this, intentFilter);
        intentFilter.addAction("android.intent.action.HEADSET_PLUG");
        context.registerReceiver(this, intentFilter);
        this.f128781e = true;
        intentFilter.addAction("android.bluetooth.headset.profile.action.CONNECTION_STATE_CHANGED");
        context.registerReceiver(this, intentFilter);
        b bVar2 = this.f128780d;
        if (bVar2 != null) {
            bVar2.X3(a());
        }
    }

    public void c(Context context) {
        o.g(context, "context");
        m2.j("HeadsetReceiver", "unRegister", null);
        try {
            if (this.f128781e) {
                context.unregisterReceiver(this);
                this.f128781e = false;
            }
        } catch (Exception e16) {
            m2.e("HeadsetReceiver", "unregisterReceiver(HeadsetPlugReceiver.this) error:%s", e16.getMessage());
        }
        this.f128780d = null;
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        o.g(context, "context");
        o.g(intent, "intent");
        m2.j("HeadsetReceiver", "headset onReceive %s  %d", intent.getAction(), Integer.valueOf(intent.getIntExtra("state", 0)));
        String action = intent.getAction();
        if (o.b("android.media.AUDIO_BECOMING_NOISY", action)) {
            m2.j("HeadsetReceiver", "headset onReceive \u8033\u673a\u65ad\u5f00", null);
            b bVar = this.f128780d;
            if (bVar != null) {
                o.d(bVar);
                bVar.X3(false);
                return;
            }
            return;
        }
        if (intent.getAction() != null && o.b(intent.getAction(), "android.intent.action.HEADSET_PLUG")) {
            if (intent.getIntExtra("state", -1) == 1) {
                m2.j("HeadsetReceiver", "headset onReceive \u6709\u7ebf\u8033\u673a\u8fde\u63a5", null);
                b bVar2 = this.f128780d;
                if (bVar2 != null) {
                    o.d(bVar2);
                    bVar2.X3(true);
                    return;
                }
                return;
            }
            return;
        }
        if (TextUtils.equals(action, "android.bluetooth.headset.profile.action.CONNECTION_STATE_CHANGED") && intent.getIntExtra("android.bluetooth.profile.extra.STATE", -1) == 2) {
            m2.j("HeadsetReceiver", "headset onReceive \u84dd\u7259\u8033\u673a\u8fde\u63a5", null);
            b bVar3 = this.f128780d;
            if (bVar3 != null) {
                o.d(bVar3);
                bVar3.X3(true);
            }
        }
    }
}
