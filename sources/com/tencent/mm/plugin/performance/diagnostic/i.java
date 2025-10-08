package com.tencent.mm.plugin.performance.diagnostic;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import com.tencent.mm.opensdk.constants.ConstantsAPI;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import rd5.t0;

/* loaded from: classes11.dex */
public class i extends BroadcastReceiver {

    /* renamed from: a, reason: collision with root package name */
    public final String f144131a;

    /* renamed from: b, reason: collision with root package name */
    public boolean f144132b;

    /* renamed from: c, reason: collision with root package name */
    public final d f144133c;

    /* renamed from: d, reason: collision with root package name */
    public long f144134d;

    public i(d dVar) {
        this.f144133c = dVar;
        this.f144131a = "com.tencent.mm.report." + dVar.j();
    }

    public synchronized void a() {
        if (this.f144132b) {
            return;
        }
        IntentFilter intentFilter = new IntentFilter(this.f144131a);
        if (eo.h.a(33)) {
            a3.f181960a.registerReceiver(this, intentFilter, ConstantsAPI.WXApp.WXAPP_BROADCAST_PERMISSION, null);
        } else {
            a3.f181960a.registerReceiver(this, intentFilter, ConstantsAPI.WXApp.WXAPP_BROADCAST_PERMISSION, null, 4);
        }
        this.f144132b = true;
        m2.j(d.f144111e, "register Reporter for [%s]", this.f144133c.j());
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        long longExtra = intent.getLongExtra("PARAM_KEY_TOKEN", 0L);
        String action = intent.getAction();
        String str = d.f144111e;
        m2.j(str, "[%s] received token [%s], action [%s]", this.f144133c.j(), Long.valueOf(longExtra), action);
        if (longExtra == 0) {
            m2.e(str, "[%s] ERR: report token should not be 0", this.f144133c.j());
            return;
        }
        if (longExtra <= this.f144134d) {
            m2.j(str, "[%s] already reported, xfer to next process, token [%s]", this.f144133c.j(), Long.valueOf(longExtra));
            return;
        }
        this.f144134d = longExtra;
        ((t0) t0.f344539d).h(new h(this), "HookReporter");
    }
}
