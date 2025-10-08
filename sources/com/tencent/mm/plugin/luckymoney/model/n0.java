package com.tencent.mm.plugin.luckymoney.model;

import android.os.SystemClock;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.vfs.w6;

/* loaded from: classes.dex */
public class n0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f136799d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f136800e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f136801f;

    public n0(String str, int i16, int i17) {
        this.f136799d = str;
        this.f136800e = i16;
        this.f136801f = i17;
    }

    @Override // java.lang.Runnable
    public void run() throws Throwable {
        String str = this.f136799d;
        int i16 = this.f136800e;
        int i17 = this.f136801f;
        try {
            boolean z16 = x8.f182599a;
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            String str2 = "null" + i17;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckMoneyEffectResourceMgr", "on saveEffectResource: %s %s %s %s", str, Integer.valueOf(i16), Integer.valueOf(i17), str2);
            w6.R(str, str2);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckMoneyEffectResourceMgr", "saveEffectResource used %s", Long.valueOf(SystemClock.elapsedRealtime() - jElapsedRealtime));
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.LuckMoneyEffectResourceMgr", e16, "saveEffectResourceImpl error: %s", e16.getMessage());
        }
    }
}
