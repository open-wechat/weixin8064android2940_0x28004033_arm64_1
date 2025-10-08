package com.tencent.mm.plugin.game;

import android.content.Context;

@cv4.b
/* loaded from: classes9.dex */
public class m1 extends bv4.w implements vt2.r1 {

    /* renamed from: d */
    public com.tencent.mm.plugin.game.model.a f131610d;

    /* renamed from: e */
    public com.tencent.mm.plugin.game.model.i1 f131611e;

    /* renamed from: f */
    public com.tencent.mm.plugin.game.model.a2 f131612f;

    public com.tencent.mm.plugin.game.model.a aa() {
        rg0.j1.b().c();
        if (this.f131610d == null) {
            synchronized (this) {
                if (this.f131610d == null) {
                    this.f131610d = new com.tencent.mm.plugin.game.model.a();
                }
            }
        }
        return this.f131610d;
    }

    public com.tencent.mm.plugin.game.model.i1 da() {
        rg0.j1.b().c();
        if (this.f131611e == null) {
            synchronized (this) {
                if (this.f131611e == null) {
                    this.f131611e = new com.tencent.mm.plugin.game.model.i1();
                }
            }
        }
        return this.f131611e;
    }

    public com.tencent.mm.plugin.game.model.a2 fa() {
        rg0.j1.b().c();
        if (this.f131612f == null) {
            synchronized (this) {
                if (this.f131612f == null) {
                    this.f131612f = new com.tencent.mm.plugin.game.model.a2();
                }
            }
        }
        return this.f131612f;
    }

    @Override // bv4.w
    public void onAccountInitialized(Context context) {
        super.onAccountInitialized(context);
        ((rd5.t0) rd5.t0.f344539d).B(new l1(this));
    }
}
