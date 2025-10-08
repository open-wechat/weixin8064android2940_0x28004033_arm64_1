package com.tencent.mm.plugin.game.luggage.page;

import com.tencent.mm.pointers.PBool;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes6.dex */
public class e0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ PBool f131467d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Runnable f131468e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ x0 f131469f;

    public e0(x0 x0Var, PBool pBool, Runnable runnable) {
        this.f131469f = x0Var;
        this.f131467d = pBool;
        this.f131468e = runnable;
    }

    @Override // java.lang.Runnable
    public void run() {
        synchronized (this.f131467d) {
            if (this.f131467d.value) {
                return;
            }
            m2.j("MicroMsg.GameWebPage", "activeIpcTask, time out, callback", null);
            this.f131467d.value = true;
            this.f131469f.F(new d0(this));
        }
    }
}
