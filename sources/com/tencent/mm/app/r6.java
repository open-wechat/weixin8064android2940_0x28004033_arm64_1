package com.tencent.mm.app;

import android.content.SharedPreferences;
import com.tencent.tinker.entry.ApplicationLike;
import com.tencent.tinker.loader.shareutil.ShareTinkerInternals;
import java.lang.Thread;

/* loaded from: classes9.dex */
public final class r6 {

    /* renamed from: a, reason: collision with root package name */
    public ApplicationLike f51153a = null;

    /* renamed from: b, reason: collision with root package name */
    public volatile boolean f51154b = false;

    /* renamed from: c, reason: collision with root package name */
    public volatile boolean f51155c = false;

    /* renamed from: d, reason: collision with root package name */
    public boolean f51156d = false;

    /* renamed from: e, reason: collision with root package name */
    public final Thread.UncaughtExceptionHandler f51157e = new p6(this);

    public synchronized boolean a() {
        boolean z16 = true;
        if (!this.f51154b) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.TinkerEnsuranceOnFault", "[!] Uninitialized or install failed, canApplyPatch will return true.", null);
            return true;
        }
        SharedPreferences sharedPreferences = this.f51153a.getApplication().getSharedPreferences("tinker_ensurance_info", 4);
        boolean z17 = ShareTinkerInternals.isTinkerEnabled(z.f51270a.getTinkerFlags()) && ShareTinkerInternals.isTinkerEnableWithSharedPreferences(com.tencent.mm.sdk.platformtools.a3.f181960a);
        if (sharedPreferences.getInt(vj0.a.f383343c + "_clean_patch_count", 0) > 3) {
            z16 = false;
        }
        if (z17 && z16) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TinkerEnsuranceOnFault", "[tomys] ensurance logic says: we can apply patch.", null);
        } else {
            if (!z17) {
                com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.TinkerEnsuranceOnFault", "[tomys] ensurance logic says: patch was disabled by compile options or fuse logic, we CANNOT apply patch !!", null);
            }
            if (!z16) {
                com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.TinkerEnsuranceOnFault", "[tomys] ensurance logic says: mm ensurance logic blocked patch function, we CANNOT apply patch !!", null);
            }
        }
        return z16;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public synchronized void b(ApplicationLike applicationLike) {
        try {
        } finally {
        }
        if (this.f51154b) {
            return;
        }
        this.f51153a = applicationLike;
        this.f51156d = applicationLike.getApplication().getPackageName().equals(this.f51153a.getApplication().getApplicationInfo().processName);
        SharedPreferences sharedPreferences = this.f51153a.getApplication().getSharedPreferences("tinker_ensurance_info", 4);
        String string = sharedPreferences.getString("tinker_last_clientversion", null);
        if (string == null) {
            sharedPreferences.edit().putString("tinker_last_clientversion", vj0.a.f383343c).commit();
        } else if (!vj0.a.f383343c.equals(string)) {
            sharedPreferences.edit().remove(string.concat("_clean_patch_count")).putString("tinker_last_clientversion", vj0.a.f383343c).commit();
        }
        a4.a(new o6(this));
        this.f51154b = true;
    }

    public final synchronized boolean c() {
        if (!this.f51154b) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.TinkerEnsuranceOnFault", "[!] Uninitialized or install failed, isBlockApplyPatchReported will return false.", null);
            return false;
        }
        SharedPreferences sharedPreferences = this.f51153a.getApplication().getSharedPreferences("tinker_ensurance_info", 4);
        StringBuilder sb6 = new StringBuilder();
        sb6.append(vj0.a.f383343c);
        sb6.append("_block_apply_patch_reported");
        return sharedPreferences.getInt(sb6.toString(), 0) != 0;
    }

    public final synchronized boolean d() {
        if (!this.f51154b) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.TinkerEnsuranceOnFault", "[!] Uninitialized or install failed, isCleanPatchReported will return false.", null);
            return false;
        }
        SharedPreferences sharedPreferences = this.f51153a.getApplication().getSharedPreferences("tinker_ensurance_info", 4);
        StringBuilder sb6 = new StringBuilder();
        sb6.append(vj0.a.f383343c);
        sb6.append("_clean_patch_reported");
        return sharedPreferences.getInt(sb6.toString(), 0) != 0;
    }

    public final synchronized boolean e() {
        if (!this.f51154b) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.TinkerEnsuranceOnFault", "[!] Uninitialized or install failed, isCleanPatchTriggered will return false.", null);
            return false;
        }
        int i16 = this.f51153a.getApplication().getSharedPreferences("tinker_ensurance_info", 4).getInt(vj0.a.f383343c + "_clean_patch_count", 0);
        boolean z16 = i16 > 0;
        if (z16) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.TinkerEnsuranceOnFault", "[tomys] ensurance logic says: we have cleaned patch by %s times !!", Integer.valueOf(i16));
        } else {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TinkerEnsuranceOnFault", "[tomys] ensurance logic says: clean patch logic is not being triggered.", null);
        }
        return z16;
    }

    public synchronized void f() {
        this.f51155c = false;
    }
}
