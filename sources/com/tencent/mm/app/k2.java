package com.tencent.mm.app;

import android.os.Handler;

/* loaded from: classes11.dex */
public abstract class k2 implements l2 {
    l2 wrapper = new j2(this);

    public void alive() {
        x.INSTANCE.a(this.wrapper);
    }

    public void dead() {
        x.INSTANCE.p(this.wrapper);
    }

    public Handler getHandler() {
        return null;
    }
}
