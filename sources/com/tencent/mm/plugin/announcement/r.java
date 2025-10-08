package com.tencent.mm.plugin.announcement;

import gl.x1;
import rg0.j1;

/* loaded from: classes7.dex */
public class r implements jt4.b {

    /* renamed from: e */
    public static final r f70369e = new r();

    /* renamed from: d */
    public volatile boolean f70370d = false;

    @Override // jt4.b
    public ht4.i0 L2() {
        if (!this.f70370d) {
            synchronized (this) {
                if (!this.f70370d) {
                    x1.createTable(j1.u().f345459f);
                }
                this.f70370d = true;
            }
        }
        return j1.u().f345459f;
    }
}
